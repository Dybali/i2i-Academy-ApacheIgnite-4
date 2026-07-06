package com.i2i.ignite;

import org.apache.ignite.client.IgniteClient;

import java.util.Random;

public class IgniteSubscriberApp {

    private static final String IGNITE_ADDRESS = "host.docker.internal:10800";

    public static void main(String[] args) {
        try (IgniteClient client = IgniteClient.builder()
                .addresses(IGNITE_ADDRESS)
                .build()) {

            System.out.println("Connected to Apache Ignite node.");

            createTable(client);
            clearTable(client);
            insertInitialSubscribers(client);
            simulateUsageUpdates(client);
            printFinalSubscribers(client);

            System.out.println("Application finished successfully.");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static void createTable(IgniteClient client) {
        client.sql().execute(null,
                "CREATE TABLE IF NOT EXISTS Subscriber (" +
                        "customerId INT PRIMARY KEY, " +
                        "dataUsage DOUBLE, " +
                        "smsUsage INT, " +
                        "callUsage INT" +
                        ")"
        );

        System.out.println("Subscriber table created.");
    }

    private static void clearTable(IgniteClient client) {
        client.sql().execute(null, "DELETE FROM Subscriber");
        System.out.println("Subscriber table cleared.");
    }

    private static void insertInitialSubscribers(IgniteClient client) {
        for (int i = 1; i <= 5; i++) {
            client.sql().execute(null,
                    "INSERT INTO Subscriber (customerId, dataUsage, smsUsage, callUsage) VALUES (?, ?, ?, ?)",
                    i,
                    0.0,
                    0,
                    0
            );
        }

        System.out.println("5 dummy subscribers inserted.");
    }

    private static void simulateUsageUpdates(IgniteClient client) {
        Random random = new Random();

        for (int i = 1; i <= 5; i++) {
            double addedDataUsage = 100 + random.nextInt(900);
            int addedSmsUsage = 1 + random.nextInt(50);
            int addedCallUsage = 10 + random.nextInt(300);

            client.sql().execute(null,
                    "UPDATE Subscriber " +
                            "SET dataUsage = dataUsage + ?, " +
                            "smsUsage = smsUsage + ?, " +
                            "callUsage = callUsage + ? " +
                            "WHERE customerId = ?",
                    addedDataUsage,
                    addedSmsUsage,
                    addedCallUsage,
                    i
            );

            System.out.println("Updated subscriber " + i);
        }
    }

    private static void printFinalSubscribers(IgniteClient client) {
        System.out.println();
        System.out.println("Final Subscriber List:");

        client.sql().execute(null,
                "SELECT customerId, dataUsage, smsUsage, callUsage FROM Subscriber ORDER BY customerId"
        ).forEachRemaining(row -> {
            Subscriber subscriber = new Subscriber(
                    row.intValue("customerId"),
                    row.doubleValue("dataUsage"),
                    row.intValue("smsUsage"),
                    row.intValue("callUsage")
            );

            System.out.println(subscriber);
        });
    }
}