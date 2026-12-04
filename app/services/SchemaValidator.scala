/*
 * Copyright 2023 HM Revenue & Customs
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package services

import com.google.inject.Inject
import com.networknt.schema.{InputFormat, Schema, SchemaLocation, SchemaRegistry, SpecificationVersion}
import play.api.Logger
import play.api.libs.json.{JsValue, Json}

import scala.jdk.CollectionConverters.*

class SchemaValidator @Inject()() {

  private val logger: Logger = Logger(this.getClass)

  private val schemaLocation = "classpath:/schemas/des-request-schema-v1.json"
  
  private val requestSchema: Schema =
    SchemaRegistry
      .withDefaultDialect(SpecificationVersion.DRAFT_4)
      .getSchema(SchemaLocation.of(schemaLocation))

  def isJsonValid(json: JsValue): Boolean = {
    val errors = requestSchema.validate(Json.stringify(json), InputFormat.JSON).asScala.toList
    if (errors.nonEmpty) logger.debug(s"Json request is not valid: ${errors.mkString(", ")}")
    errors.isEmpty
  }

}
