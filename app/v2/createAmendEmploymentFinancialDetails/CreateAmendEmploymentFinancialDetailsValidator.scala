/*
 * Copyright 2024 HM Revenue & Customs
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

package v2.createAmendEmploymentFinancialDetails

import api.controllers.validators.Validator
import api.controllers.validators.resolvers.*
import api.models.domain.TaxYear
import api.models.errors.MtdError
import cats.data.Validated
import cats.implicits.*
import config.EmploymentsAppConfig
import play.api.libs.json.JsValue
import model.request.{CreateAmendEmploymentFinancialDetailsRequest, CreateAmendEmploymentFinancialDetailsRequestBody}
import v2.common.validators.resolvers.ResolveEmploymentId

object CreateAmendEmploymentFinancialDetailsValidator {
  private val resolveJson = ResolveNonEmptyJsonObject.resolver[CreateAmendEmploymentFinancialDetailsRequestBody]
}

class CreateAmendEmploymentFinancialDetailsValidator(nino: String,
                                                     taxYear: String,
                                                     employmentId: String,
                                                     body: JsValue,
                                                     temporalValidationEnabled: Boolean,
                                                     appConfig: EmploymentsAppConfig)
    extends Validator[CreateAmendEmploymentFinancialDetailsRequest]
    with ResolverSupport {
  import CreateAmendEmploymentFinancialDetailsValidator.*

  private val resolveTaxYear = ResolveDetailedTaxYear(
    minimumTaxYear = appConfig.minimumPermittedTaxYear,
    allowIncompleteTaxYear = !temporalValidationEnabled
  )

  override def validate: Validated[Seq[MtdError], CreateAmendEmploymentFinancialDetailsRequest] =
    (
      ResolveNino(nino),
      resolveTaxYear(taxYear),
      ResolveEmploymentId(employmentId),
      resolveJson(body)
    ).mapN(CreateAmendEmploymentFinancialDetailsRequest.apply) andThen CreateAmendEmploymentFinancialDetailsRulesValidator.validateBusinessRules

}
