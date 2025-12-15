#!/bin/bash

# Wait for app to be ready
echo "Waiting for server to start..."
for i in {1..30}; do
    if curl -s http://localhost:8080/ >/dev/null 2>&1; then
        echo "Server is ready!"
        break
    fi
    sleep 1
done

echo ""
echo "========== TEST 1: Valid above-price request =========="
echo "Request: GET /api/flights/above-price?price=10"
curl -s -i http://localhost:8080/api/flights/above-price?price=10 2>&1 | head -20
echo ""

echo "========== TEST 2: Invalid above-price (price=0) =========="
echo "Request: GET /api/flights/above-price?price=0"
curl -s -i http://localhost:8080/api/flights/above-price?price=0 2>&1 | head -20
echo ""

echo "========== TEST 3: Invalid lowest (blank origin) =========="
echo "Request: GET /api/flights/lowest?origin=&destination=JFK"
curl -s -i http://localhost:8080/api/flights/lowest?origin=&destination=JFK 2>&1 | head -20
echo ""

echo "========== TEST 4: Invalid departure time (bad format) =========="
echo "Request: GET /api/flights/by-departure?time=invalid"
curl -s -i http://localhost:8080/api/flights/by-departure?time=invalid 2>&1 | head -20
echo ""

echo "========== TEST 5: Valid departure time (HH:mm format) =========="
echo "Request: GET /api/flights/by-departure?time=14:30"
curl -s -i http://localhost:8080/api/flights/by-departure?time=14:30 2>&1 | head -20
echo ""
