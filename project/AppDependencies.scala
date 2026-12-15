import sbt.ModuleID
import play.sbt.PlayImport.*
import sbt.*

object AppDependencies {

  private val bootstrapPlayVersion = "10.10.0"
  private val playVersion = "play-30"

  val compile: Seq[ModuleID] = Seq(
    ws,
    "uk.gov.hmrc"                       %% s"bootstrap-backend-$playVersion" % bootstrapPlayVersion,
    "uk.gov.hmrc"                       %% s"domain-$playVersion"            % "13.0.0",
    "com.networknt"                     %  "json-schema-validator"           % "3.0.9"
  )

  val test: Seq[ModuleID] = Seq(
    "uk.gov.hmrc"       %% s"bootstrap-test-$playVersion" % bootstrapPlayVersion,
    "org.mockito"       %  "mockito-core"                 % "5.25.0",
    "org.scalacheck"    %% "scalacheck"                   % "1.20.0",
    "org.scalatestplus" %% "scalacheck-1-17"              % "3.2.18.0"
  ).map(_ % "test")

  val all: Seq[ModuleID] = compile ++ test
}
