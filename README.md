# Apache Ignite Subscriber Demo

Bu proje, Apache Ignite üzerinde basit bir abonelik verisi örneği oluşturan bir Java uygulamasıdır. Uygulama, Ignite düğümüne bağlanır; `Subscriber` tablosunu oluşturur, örnek kayıtlar ekler ve kullanım artışlarını simüle eder.

## Özellikler

- Apache Ignite client bağlantısı
- Docker ile Ignite düğümünü çalıştırma desteği
- `Subscriber` tablosu oluşturma ve veri güncelleme
- Maven ile derleme ve çalışma

## Gereksinimler

- Java 17
- Maven
- Docker Desktop
- Docker Compose

## Hızlı Başlangıç

### 1) Ignite düğümünü başlatma

```bash
docker compose up -d
```

### 2) Projeyi derleme

```bash
mvn compile
```

### 3) Uygulamayı çalıştırma

```bash
mvn exec:java -Dexec.mainClass=com.i2i.ignite.IgniteSubscriberApp
```

## Proje Yapısı

- `src/main/java/com/i2i/ignite/IgniteSubscriberApp.java` - Ana uygulama sınıfı
- `src/main/java/com/i2i/ignite/Subscriber.java` - `Subscriber` veri modeli
- `docker-compose.yml` - Ignite düğüm yapılandırması
- `pom.xml` - Maven bağımlılıkları ve yapılandırma

## Not

Uygulama, varsayılan olarak `host.docker.internal:10800` adresine bağlanır. Windows ve macOS üzerinde Docker Desktop ile çalışırken bu yapılandırma genellikle sorunsuz çalışır.
