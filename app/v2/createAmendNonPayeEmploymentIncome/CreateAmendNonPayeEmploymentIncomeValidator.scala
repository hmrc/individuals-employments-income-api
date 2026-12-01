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

package v2.createAmendNonPayeEmploymentIncome

import api.controllers.validators.Validator
import api.controllers.validators.resolvers.{ResolveDetailedTaxYear, ResolveNino, ResolveNonEmptyJsonObject, ResolverSupport}
import api.models.domain.TaxYear
import api.models.errors.MtdError
import cats.data.Validated
import cats.implicits.*
import config.EmploymentsAppConfig
import play.api.libs.json.JsValue
import model.request.{CreateAmendNonPayeEmploymentIncomeRequest, CreateAmendNonPayeEmploymentIncomeRequestBody}

import java.time.Clock

object CreateAmendNonPayeEmploymentIncomeValidator {
  private val resolveJson = ResolveNonEmptyJsonObject.resolver[CreateAmendNonPayeEmploymentIncomeRequestBody]

}

class CreateAmendNonPayeEmploymentIncomeValidator(nino: String,
                                                  taxYear: String,
                                                  body: JsValue,
                                                  temporalValidationEnabled: Boolean,
                                                  appConfig: EmploymentsAppConfig)(implicit clock: Clock = Clock.systemUTC)
    extends Validator[CreateAmendNonPayeEmploymentIncomeRequest]
    with ResolverSupport {
  import CreateAmendNonPayeEmploymentIncomeValidator.*

  private val resolveTaxYear = ResolveDetailedTaxYear(
    minimumTaxYear = appConfig.minimumPermittedTaxYear,
    allowIncompleteTaxYear = !temporalValidationEnabled
  )

  override def validate: Validated[Seq[MtdError], CreateAmendNonPayeEmploymentIncomeRequest] =
    (
      ResolveNino(nino),
      resolveTaxYear(taxYear),
      resolveJson(body)
    ).mapN(CreateAmendNonPayeEmploymentIncomeRequest.apply) andThen CreateAmendNonPayeEmploymentIncomeRulesValidator.validateBusinessRules

}
