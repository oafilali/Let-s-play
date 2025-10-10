#!/bin/bash

echo "Starting MongoDB Docker container..."
docker stop crud-mongodb > /dev/null 2>&1 || true
docker rm crud-mongodb > /dev/null 2>&1 || true
mkdir -p mongo-data
docker run --name crud-mongodb -p 27017:27017 -v "$(pwd)/mongo-data":/data/db -d mongo:latest

echo "Waiting for MongoDB to start..."
sleep 10 # Give MongoDB some time to initialize

echo "Starting Spring Boot application..."
./mvnw spring-boot:run &
echo $! > application.pid

echo "Application and MongoDB started."
echo "Spring Boot application PID stored in application.pid"
