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

package v2.createAmendOtherEmploymentIncome

import api.controllers.validators.Validator
import api.controllers.validators.resolvers.{ResolveDetailedTaxYear, ResolveNino, ResolveNonEmptyJsonObject, ResolverSupport}
import api.models.errors.MtdError
import cats.data.Validated
import cats.implicits.*
import config.EmploymentsAppConfig
import play.api.libs.json.JsValue
import v2.createAmendOtherEmploymentIncome.model.request.{CreateAmendOtherEmploymentIncomeRequest, CreateAmendOtherEmploymentIncomeRequestBody}

object CreateAmendOtherEmploymentIncomeValidator {
  private val resolveJson = ResolveNonEmptyJsonObject.resolver[CreateAmendOtherEmploymentIncomeRequestBody]
}

class CreateAmendOtherEmploymentIncomeValidator(nino: String, taxYear: String, body: JsValue, appConfig: EmploymentsAppConfig)
    extends Validator[CreateAmendOtherEmploymentIncomeRequest]
    with ResolverSupport {
  import CreateAmendOtherEmploymentIncomeValidator.*

  private val resolveTaxYear = ResolveDetailedTaxYear(minimumTaxYear = appConfig.minimumPermittedTaxYear)

  override def validate: Validated[Seq[MtdError], CreateAmendOtherEmploymentIncomeRequest] =
    (
      ResolveNino(nino),
      resolveTaxYear(taxYear),
      resolveJson(body)
    ).mapN(CreateAmendOtherEmploymentIncomeRequest.apply) andThen CreateAmendOtherEmploymentIncomeRulesValidator.validateBusinessRules

}
