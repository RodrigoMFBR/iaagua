# Alterado de 17-bullseye para 21-bullseye
FROM mcr.microsoft.com/devcontainers/java:21-bullseye

# Remove o repositório do Yarn que causa erro de chave expirada no Debian Bullseye
RUN rm -f /etc/apt/sources.list.d/yarn.list

# Instala o cliente do Postgres e limpa o cache para reduzir o tamanho da imagem
RUN apt-get update && export DEBIAN_FRONTEND=noninteractive \
    && apt-get -y install postgresql-client \
    && apt-get clean -y && rm -rf /var/lib/apt/lists/*