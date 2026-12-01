/*
 * Copyright 2025 HM Revenue & Customs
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

package v2.deleteNonPayeEmploymentIncome

import api.models.domain.{Nino, TaxYear}
import api.models.outcomes.ResponseWrapper
import common.connectors.EmploymentsConnectorSpec
import config.MockEmploymentsAppConfig
import uk.gov.hmrc.http.StringContextOps
import v2.deleteNonPayeEmploymentIncome.model.request.DeleteNonPayeEmploymentIncomeRequest

import scala.concurrent.Future

class DeleteNonPayeEmploymentIncomeConnectorSpec extends EmploymentsConnectorSpec {

  val nino: String = "AA111111A"

  "DeleteNonPayeEmploymentIncomeConnector" when {
    "deleteNonPayeEmployment is called" must {
      "return a 200 for success scenario" in new Api1661Test with Test {
        def taxYear: TaxYear = TaxYear.fromMtd("2018-19")

        val outcome = Right(ResponseWrapper(correlationId, ()))

        willDelete(url"$baseUrl/income-tax/employments/non-paye/$nino/2018-19")
          .returns(Future.successful(outcome))

        await(connector.deleteNonPayeEmployment(request)) shouldBe outcome

      }
    }

    "deleteNonPayeEmployment is called for a TaxYearSpecific tax year" must {
      "return a 200 for success scenario" in new MockEmploymentsAppConfig with IfsTest with Test {
        def taxYear: TaxYear = TaxYear.fromMtd("2023-24")

        val outcome = Right(ResponseWrapper(correlationId, ()))

        willDelete(url"$baseUrl/income-tax/employments/non-paye/23-24/$nino")
          .returns(Future.successful(outcome))

        await(connector.deleteNonPayeEmployment(request)) shouldBe outcome
      }
    }
  }

  trait Test {
    self: ConnectorTest & MockEmploymentsAppConfig =>
    def taxYear: TaxYear

    protected val connector: DeleteNonPayeEmploymentIncomeConnector =
      new DeleteNonPayeEmploymentIncomeConnector(http = mockHttpClient, appConfig = mockAppConfig, employmentsAppConfig = mockEmploymentsConfig)

    protected val request: DeleteNonPayeEmploymentIncomeRequest =
      DeleteNonPayeEmploymentIncomeRequest(Nino("AA111111A"), taxYear = taxYear)

  }

}
