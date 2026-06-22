# Imagen base oficial de Apache Spark.
# Spark 4.0.1, Scala 2.13 y Java 17 — Spark 4 dejó de soportar Scala 2.12,
# por lo que coincide con scalaVersion 2.13.12 de scala/build.sbt.
ARG SPARK_VERSION=4.0.1
FROM apache/spark:${SPARK_VERSION}-scala2.13-java17-ubuntu

# Defaults del clúster: así spark-submit / spark-shell ya conocen el master
# y el HDFS sin tener que pasarlos por línea de comandos cada vez.
USER root
COPY spark-defaults.conf /opt/spark/conf/spark-defaults.conf

# --- Punto de extensión ---
# Aquí puedes añadir jars o librerías en el futuro, por ejemplo el driver
# JDBC de Postgres para leer/escribir el metastore:
#   ADD https://jdbc.postgresql.org/download/postgresql-42.7.4.jar /opt/spark/jars/
# o paquetes de Python para PySpark (cuando trabajes la carpeta /python):
#   RUN pip install --no-cache-dir pyspark==4.0.1 pandas

# Volvemos al usuario sin privilegios con el que corre Spark.
USER spark
