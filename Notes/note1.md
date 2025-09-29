1. do pliku pom.xml

spring-boot-starter-parent to specjalny plik parent POM w Mavenie, który ustawia domyślne konfiguracje projektu Spring Boot. 
Dzięki niemu nie trzeba ręcznie podawać wersji zależności ani pluginów – wszystko jest spójne i zarządzane centralnie. 
to start i utrzymanie projektu, bo wystarczy dodać startery, a reszta działa "z pudełka".

2. DispatcherServlet

serce kazdej apki. Mapuje przychodzący request, przesyła go do HandlerMappingu i tam dokonuje sie rozwiązanie 
do ktorego kontolera ma isc dany request.

3. SPRING DATA JPA

![img.png](img.png)

