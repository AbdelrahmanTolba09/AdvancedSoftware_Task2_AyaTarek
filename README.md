# Food Delivery – Microservices

| Service | Port | Owns | Team |
|---|---|---|---|
| restaurant-service | 8081 | menu + prices | Restaurant |
| orders-service | 8082 | orders | Orders |

orders-service calls `GET restaurant-service/menu/price?item=...` over HTTP; it never touches the menu data directly.

## Run
    cd restaurant-service && mvn spring-boot:run     # terminal 1
    cd orders-service && mvn spring-boot:run         # terminal 2
    ./test.sh
Or: `docker compose up --build`
