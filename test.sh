#!/usr/bin/env bash
# Run after both services are up. Same answers as the original single app.
echo "--- price pizza (expect 120.0)";     curl -s "localhost:8081/menu/price?item=pizza"; echo
echo "--- order pizza (expect cost 120.0)"; curl -s -X POST "localhost:8082/orders?customer=ali&item=pizza"; echo
echo "--- order sushi (expect Error)";      curl -s -X POST "localhost:8082/orders?customer=ali&item=sushi"; echo
