FROM mcr.microsoft.com/devcontainers/java:21-bullseye

# Instalar utilitários extras se necessário (ex: cliente do postgres para testar conexão)
RUN apt-get update && export DEBIAN_FRONTEND=noninteractive \
    && apt-get -y install postgresql-client
