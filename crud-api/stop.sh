#!/bin/bash

echo "Stopping Spring Boot application..."
if [ -f application.pid ]; then
    kill $(cat application.pid)
    rm application.pid
    echo "Spring Boot application stopped."
else
    echo "application.pid not found. Is the application running?"
fi

echo "Stopping and removing MongoDB Docker container..."
docker stop crud-mongodb > /dev/null 2>&1 || true
docker rm crud-mongodb > /dev/null 2>&1 || true

echo "MongoDB container stopped and removed."
