# Configuración local

Copia `.env.example` a `.env` junto a docker-compose.yml. El archivo local queda fuera de Git.

- Define `MYSQL_ROOT_PASSWORD`. Si ya hay un volumen, cambia también la contraseña en MySQL. Conserva el volumen.
- Genera una clave exclusiva con `openssl rand -hex 32` y asigna el resultado a `JWT_SECRET`. Las sesiones anteriores dejan de ser válidas al cambiarla.
- Para una base nueva, define `INITIAL_ADMIN_PASSWORD` solo durante el primer arranque. Retírala y recrea el contenedor del backend tras comprobar el acceso. En bases existentes, cambia la contraseña del administrador por separado.

Ejecuta `docker compose config --quiet` y luego `docker compose up --build`. El puerto 3307 de MySQL está disponible en localhost. El archivo SQL solo contiene el esquema. Evita importarlo en una base con datos.

Si arrancas Spring sin Docker, exporta JWT_SECRET y las variables SPRING_DATASOURCE_URL, SPRING_DATASOURCE_USERNAME y SPRING_DATASOURCE_PASSWORD en el entorno del proceso. El archivo .env de Compose no se carga automáticamente en Java.
