# Gastos Bot

[![CI](https://github.com/SantLaza/gastos-bot/actions/workflows/ci.yml/badge.svg)](https://github.com/SantLaza/gastos-bot/actions/workflows/ci.yml)

Bot de Telegram para registrar y consultar gastos personales.

## Así se usa

![Conversación con el bot: se anotan dos gastos, uno sin comando y otro con decimales, se rechaza un monto inválido y /mes muestra el total por categoría](docs/demo.png)

## Comandos

| Comando | Qué hace |
|---|---|
| `/gasto <monto> [categoría] [descripción]` | Registra un gasto. También se puede escribir directo: `1500 comida almuerzo` |
| `/lista` | Gastos del mes, numerados |
| `/mes` | Total del mes y por categoría |
| `/editar <#> <monto> [categoría] [descripción]` | Edita un gasto (`-` deja un dato sin cambiar) |
| `/borrar <#>` | Borra un gasto |
| `/ayuda` | Muestra los comandos |

**Tecnologías:** Java 17 · Spring Boot 4 · Spring Data JPA · MySQL 8.4 · Docker Compose · TelegramBots · JUnit 5 + H2 para tests.

## Requisitos

- Java 17 o superior
- [Docker Desktop](https://docs.docker.com/desktop/setup/install/windows-install/), para la base de datos
- Un bot creado con [@BotFather](https://t.me/BotFather) y su token

No hace falta instalar Maven, porque el proyecto trae el wrapper (`mvnw`).

## Cómo levantarlo

### 1. Configurar las variables

Copiá la plantilla y completá las contraseñas que quieras y el token del bot:

```powershell
Copy-Item .env.example .env
```

El archivo `.env` no se sube a git. Lo leen Docker Compose (para crear la base) y Spring (para conectarse a ella).

### 2. Levantar MySQL

```powershell
docker compose up -d
```

La primera vez descarga la imagen de MySQL y crea la base, lo que puede tardar uno o dos minutos. Las veces siguientes arranca en segundos. `-d` (detached) lo deja corriendo en segundo plano.

Para saber si ya está lista, ejecutá el comando siguiente y esperá a que la columna STATUS diga `healthy`:

```powershell
docker compose ps
```

### 3. Arrancar el bot

```powershell
.\mvnw.cmd spring-boot:run
```

Las tablas se crean solas la primera vez.

## Comandos útiles de Docker

| Comando | Qué hace |
|---|---|
| `docker compose up -d` | Crea y arranca el contenedor de MySQL |
| `docker compose ps` | Muestra si está corriendo y si está `healthy` |
| `docker compose logs -f mysql` | Muestra lo que va escribiendo MySQL (Ctrl+C para salir) |
| `docker compose stop` | Frena MySQL sin borrar nada |
| `docker compose down` | Frena y borra el contenedor. **Los datos quedan** en el volumen |
| `docker compose down -v` | Borra el contenedor **y el volumen: se pierden todos los gastos** |

Para entrar a la consola de MySQL dentro del contenedor (te pide la contraseña de `DB_PASSWORD`):

```powershell
docker compose exec mysql mysql -u gastos -p gastosdb
```

También podés conectarte con MySQL Workbench a `localhost`, puerto `3307`.

### Ojo con las variables de la base

`DB_NAME`, `DB_USERNAME`, `DB_PASSWORD` y `DB_ROOT_PASSWORD` se usan **solo la primera vez**, cuando se crea el volumen. Si después las cambiás en `.env`, MySQL sigue con las viejas y la app no se va a poder conectar.

Para aplicar las nuevas hay que borrar el volumen con `docker compose down -v` (se pierden los datos) y volver a levantarlo.

## Tests

```powershell
.\mvnw.cmd test
```

Los tests usan el perfil `test` (`src/test/resources/application-test.properties`), con una base H2 en memoria. No necesitan Docker ni se conectan a Telegram.
