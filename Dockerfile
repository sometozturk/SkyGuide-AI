# Java 17 tabanlı bir görüntü kullanıyoruz
FROM openjdk:17-jdk-slim

# Uygulama için bir çalışma klasörü oluşturuyoruz
WORKDIR /app

# Maven ile derlediğimiz .jar dosyasını konteynerin içine kopyalıyoruz
COPY target/*.jar app.jar

# Uygulamanın çalışacağı portu belirtiyoruz
EXPOSE 8080

# Uygulamayı başlatıyoruz
ENTRYPOINT ["java", "-jar", "app.jar"]