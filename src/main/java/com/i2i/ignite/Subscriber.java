package com.i2i.ignite;

public class Subscriber {
    private Integer customerId;
    private Double dataUsage;
    private Integer smsUsage;
    private Integer callUsage;

    public Subscriber() {
    }

    public Subscriber(Integer customerId, Double dataUsage, Integer smsUsage, Integer callUsage) {
        this.customerId = customerId;
        this.dataUsage = dataUsage;
        this.smsUsage = smsUsage;
        this.callUsage = callUsage;
    }

    public Integer getCustomerId() {
        return customerId;
    }

    public Double getDataUsage() {
        return dataUsage;
    }

    public Integer getSmsUsage() {
        return smsUsage;
    }

    public Integer getCallUsage() {
        return callUsage;
    }

    @Override
    public String toString() {
        return "Subscriber{" +
                "customerId=" + customerId +
                ", dataUsage=" + dataUsage +
                ", smsUsage=" + smsUsage +
                ", callUsage=" + callUsage +
                '}';
    }
}