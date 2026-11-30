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

package v2.createAmendEmploymentFinancialDetails

import api.controllers.RequestContext
import api.services.ServiceOutcome
import org.scalamock.handlers.CallHandler
import org.scalamock.scalatest.MockFactory
import org.scalatest.TestSuite
import v2.createAmendEmploymentFinancialDetails.model.request.CreateAmendEmploymentFinancialDetailsRequest

import scala.concurrent.{ExecutionContext, Future}

trait MockCreateAmendEmploymentFinancialDetailsService extends TestSuite with MockFactory {

  val mockCreateAmendEmploymentFinancialDetailsService: CreateAmendEmploymentFinancialDetailsService =
    mock[CreateAmendEmploymentFinancialDetailsService]

  object MockCreateAmendEmploymentFinancialDetailsService {

    def amendFinancialDetails(requestData: CreateAmendEmploymentFinancialDetailsRequest): CallHandler[Future[ServiceOutcome[Unit]]] = {
      (
        mockCreateAmendEmploymentFinancialDetailsService
          .amendFinancialDetails(_: CreateAmendEmploymentFinancialDetailsRequest)(
            _: RequestContext,
            _: ExecutionContext
          )
        )
        .expects(requestData, *, *)
    }

  }

}
