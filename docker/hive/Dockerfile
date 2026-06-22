# Hive 3.1.3 con un driver JDBC de PostgreSQL moderno.
# El driver que trae la imagen (postgresql-9.4) NO soporta la autenticación
# SCRAM-SHA-256 de Postgres 15 ("authentication type 10 is not supported"),
# por lo que el metastore caía silenciosamente a Derby (efímero).
FROM apache/hive:3.1.3

USER root
RUN rm -f /opt/hive/lib/postgresql-9.4*.jar
ADD https://repo1.maven.org/maven2/org/postgresql/postgresql/42.7.4/postgresql-42.7.4.jar \
    /opt/hive/lib/postgresql-42.7.4.jar
RUN chmod 644 /opt/hive/lib/postgresql-42.7.4.jar
USER hive
