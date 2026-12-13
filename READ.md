# Docker commands
Docker compose file: have to configurations for Docker
Dockerfile: Has all the docker commands
#commands to connect the external mysql docker image
    docker network create auth-db-net - Create the network
    docker network connect auth-db-net mysqldb - connect the network