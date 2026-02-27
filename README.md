# Encurta-Link

Projeto simples de encurtador de links em Java (Spring Boot).

## Pré-requisitos

- Java 17+
- Maven 3.6+
- (Opcional) Docker

## Rodando localmente

1. Compilar e executar com Maven:

```bash
mvn clean package
java -jar target/encurta-link-0.0.1-SNAPSHOT.jar
```

A API ficará disponível em `http://localhost:8080`.

Endpoints:

- `POST /api/shorten` { "url": "https://exemplo.com" } → cria link curto
- `GET /{code}` → redireciona para a URL original

Exemplo com curl:

```bash
curl -X POST -H "Content-Type: application/json" -d '{"url":"https://example.com"}' http://localhost:8080/api/shorten
```

Resposta esperada:

```json
{
  "shortCode": "abc123",
  "shortLink": "/abc123"
}
```

Para testar redirecionamento, abra `http://localhost:8080/abc123` no navegador.

## Gerar artefato (produto pronto)

O produto pronto é o arquivo JAR gerado pelo Maven:

```bash
mvn clean package
# Executar
java -jar target/encurta-link-0.0.1-SNAPSHOT.jar
```

## Docker

Gerar imagem Docker:

```bash
mvn clean package
docker build -t encurta-link:latest .
```

Executar contêiner:

```bash
docker run -p 8080:8080 encurta-link:latest
```

## Testes

Executar testes com:

```bash
mvn test
```

## Observações

- Banco em memória (H2) para desenvolvimento. Para produção, configure um banco externo no `application.properties`.
