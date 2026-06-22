
ThisBuild / scalaVersion := "2.13.12"
ThisBuild / organization := "com.cesar"


ThisBuild / scalafixScalaBinaryVersion := "2.13"

val sparkVer = "4.0.1"

Compile/mainClass := Some("com.cesar.Main")
lazy val commonSettings = Seq(
  resolvers += "Akka library repository".at("https://repo.akka.io/maven"),
  libraryDependencies ++= commonDependencies
)

lazy val commonDependencies = Seq(
  "com.fasterxml.uuid" % "java-uuid-generator" % "4.3.0",
)


lazy val business = (project in file("business")).settings(
  name := "spark-business",
  libraryDependencies ++= Seq(
    "com.github.scopt" %% "scopt" % "4.0.1",
//    "org.scala.lang" %% "scala.compiler" % "2.12.10",
  ) ,
  commonSettings
)

lazy val spark = (project in file("spark"))
  .dependsOn(business)
  .settings(
    name := "spark",
    resolvers += "typesafe".at("https://repo1.maven.org/maven2/"),
    libraryDependencies ++= Seq(
    "org.apache.spark" %% "spark-core" % sparkVer % "provided"
    ),
    commonSettings
  )


lazy val root = (project in file(".")).
  settings(
    name := "ejemplo_spark",
    commonSettings,
    assembly / mainClass := Some("com.cesar.Main"),
    assembly / assemblyJarName := "ejemplo_spark.jar",
    assembly / assemblyMergeStrategy := {
      case PathList("META-INF", "services", _ @ _*) => MergeStrategy.concat
      case PathList("META-INF", _ @ _*)             => MergeStrategy.discard
      case "reference.conf"                         => MergeStrategy.concat
      case _                                        => MergeStrategy.first
    }
  ).dependsOn(business, spark)
  .aggregate(business, spark)
