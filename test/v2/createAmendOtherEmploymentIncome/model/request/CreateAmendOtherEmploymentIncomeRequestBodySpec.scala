/*
 * Copyright 2026 HM Revenue & Customs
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

package v2.createAmendOtherEmploymentIncome.model.request

import api.utils.UnitSpec
import play.api.libs.json.{JsError, Json}

class CreateAmendOtherEmploymentIncomeRequestBodySpec extends UnitSpec {

  private val shareOptionModel = Seq(
    AmendShareOptionItem(
      employerName = "Company Ltd",
      employerRef = Some("AB1321/123"),
      schemePlanType = "emi",
      dateOfOptionGrant = "2019-11-20",
      dateOfEvent = "2019-11-20",
      optionNotExercisedButConsiderationReceived = Some(true),
      amountOfConsiderationReceived = 23122.22,
      noOfSharesAcquired = 1,
      classOfSharesAcquired = Some("FIRST"),
      exercisePrice = 12.22,
      amountPaidForOption = 123.22,
      marketValueOfSharesOnExcise = 1232.22,
      profitOnOptionExercised = 1232.33,
      employersNicPaid = 2312.22,
      taxableAmount = 2132.22
    )
  )

  private val sharesAwardedOrReceivedModel = Seq(
    AmendSharesAwardedOrReceivedItem(
      employerName = "Company Ltd",
      employerRef = Some("AB1321/123"),
      schemePlanType = "sip",
      dateSharesCeasedToBeSubjectToPlan = "2019-11-10",
      noOfShareSecuritiesAwarded = 11,
      classOfShareAwarded = "FIRST",
      dateSharesAwarded = "2019-11-20",
      sharesSubjectToRestrictions = true,
      electionEnteredIgnoreRestrictions = false,
      actualMarketValueOfSharesOnAward = 2123.22,
      unrestrictedMarketValueOfSharesOnAward = 123.22,
      amountPaidForSharesOnAward = 123.22,
      marketValueAfterRestrictionsLifted = 1232.22,
      taxableAmount = 12321.22
    )
  )

  private val disability = AmendCommonOtherEmployment(customerReference = Some("cust ref"), amountDeducted = 1223.22)

  private val foreignService = AmendCommonOtherEmployment(customerReference = Some("cust ref"), amountDeducted = 1223.22)

  private val taxableLumpSumsAndCertainIncome = AmendTaxableLumpSumsAndCertainIncomeItem(
    amount = 5000.99,
    taxPaid = Some(3333.33),
    taxTakenOffInEmployment = Some(true)
  )

  private val benefitFromEmployerFinancedRetirementScheme = AmendBenefitFromEmployerFinancedRetirementSchemeItem(
    amount = 5000.99,
    exemptAmount = Some(2345.99),
    taxPaid = Some(3333.33),
    taxTakenOffInEmployment = Some(true)
  )

  private val redundancyCompensationPaymentsOverExemption = AmendRedundancyCompensationPaymentsOverExemptionItem(
    amount = 5000.99,
    taxPaid = Some(3333.33),
    taxTakenOffInEmployment = Some(true)
  )

  private val redundancyCompensationPaymentsUnderExemption = AmendRedundancyCompensationPaymentsUnderExemptionItem(
    amount = 5000.99
  )

  private val lumpSums = Seq(
    AmendLumpSums(
      employerName = "BPDTS Ltd",
      employerRef = "123/AB456",
      taxableLumpSumsAndCertainIncome = Some(taxableLumpSumsAndCertainIncome),
      benefitFromEmployerFinancedRetirementScheme = Some(benefitFromEmployerFinancedRetirementScheme),
      redundancyCompensationPaymentsOverExemption = Some(redundancyCompensationPaymentsOverExemption),
      redundancyCompensationPaymentsUnderExemption = Some(redundancyCompensationPaymentsUnderExemption)
    )
  )

  private val requestBodyModel = CreateAmendOtherEmploymentIncomeRequestBody(
    Some(shareOptionModel),
    Some(sharesAwardedOrReceivedModel),
    Some(disability),
    Some(foreignService),
    Some(lumpSums)
  )

  "CreateAmendOtherEmploymentIncomeRequestBody" when {
    "read from valid JSON" should {
      "produce the expected CreateAmendOtherEmploymentIncomeRequestBody object" in {
        Json
          .parse(
            """
            |{
            |  "shareOption": [
            |      {
            |        "employerName": "Company Ltd",
            |        "employerRef" : "AB1321/123",
            |        "schemePlanType": "emi",
            |        "dateOfOptionGrant": "2019-11-20",
            |        "dateOfEvent": "2019-11-20",
            |        "optionNotExercisedButConsiderationReceived": true,
            |        "amountOfConsiderationReceived": 23122.22,
            |        "noOfSharesAcquired": 1,
            |        "classOfSharesAcquired": "FIRST",
            |        "exercisePrice": 12.22,
            |        "amountPaidForOption": 123.22,
            |        "marketValueOfSharesOnExcise": 1232.22,
            |        "profitOnOptionExercised": 1232.33,
            |        "employersNicPaid": 2312.22,
            |        "taxableAmount" : 2132.22
            |      }
            |  ],
            |  "sharesAwardedOrReceived": [
            |       {
            |        "employerName": "Company Ltd",
            |        "employerRef" : "AB1321/123",
            |        "schemePlanType": "sip",
            |        "dateSharesCeasedToBeSubjectToPlan": "2019-11-10",
            |        "noOfShareSecuritiesAwarded": 11,
            |        "classOfShareAwarded": "FIRST",
            |        "dateSharesAwarded" : "2019-11-20",
            |        "sharesSubjectToRestrictions": true,
            |        "electionEnteredIgnoreRestrictions": false,
            |        "actualMarketValueOfSharesOnAward": 2123.22,
            |        "unrestrictedMarketValueOfSharesOnAward": 123.22,
            |        "amountPaidForSharesOnAward": 123.22,
            |        "marketValueAfterRestrictionsLifted": 1232.22,
            |        "taxableAmount": 12321.22
            |       }
            |  ],
            |  "disability":
            |    {
            |      "customerReference": "cust ref",
            |      "amountDeducted": 1223.22
            |    },
            |  "foreignService":
            |    {
            |      "customerReference": "cust ref",
            |      "amountDeducted": 1223.22
            |    },
            |  "lumpSums": [
            |    {
            |      "employerName": "BPDTS Ltd",
            |      "employerRef": "123/AB456",
            |      "taxableLumpSumsAndCertainIncome":
            |         {
            |           "amount": 5000.99,
            |           "taxPaid": 3333.33,
            |           "taxTakenOffInEmployment": true
            |         },
            |      "benefitFromEmployerFinancedRetirementScheme":
            |         {
            |           "amount": 5000.99,
            |           "exemptAmount": 2345.99,
            |           "taxPaid": 3333.33,
            |           "taxTakenOffInEmployment": true
            |         },
            |      "redundancyCompensationPaymentsOverExemption":
            |         {
            |           "amount": 5000.99,
            |           "taxPaid": 3333.33,
            |           "taxTakenOffInEmployment": true
            |         },
            |      "redundancyCompensationPaymentsUnderExemption":
            |         {
            |           "amount": 5000.99
            |         }
            |      }
            |   ]
            |}
            """.stripMargin
          )
          .as[CreateAmendOtherEmploymentIncomeRequestBody] shouldBe requestBodyModel
      }
    }

    "read from valid JSON with empty shareOption, sharesAwardedOrReceived and/or lumpSums arrays" should {
      "produce an CreateAmendOtherEmploymentIncomeRequestBody object with empty array fields" in {
        val json = Json.parse(
          """
          |{
          |   "shareOption": [ ],
          |   "sharesAwardedOrReceived": [ ],
          |   "lumpSums": [ ]
          |}
        """.stripMargin
        )

        json.as[CreateAmendOtherEmploymentIncomeRequestBody] shouldBe CreateAmendOtherEmploymentIncomeRequestBody(
          shareOption = Some(Seq.empty),
          sharesAwardedOrReceived = Some(Seq.empty),
          disability = None,
          foreignService = None,
          lumpSums = Some(Seq.empty)
        )
      }
    }

    "read from invalid JSON" should {
      "produce a JsError" in {
        val json = Json.parse(
          """
            |{
            |   "shareOption": [
            |      {
            |        "employerName": false,
            |        "employerRef" : "AB1321/123",
            |        "schemePlanType": "emi",
            |        "dateOfOptionGrant": "2019-11-20",
            |        "dateOfEvent": "2019-11-20",
            |        "optionNotExercisedButConsiderationReceived": true,
            |        "amountOfConsiderationReceived": 23122.22,
            |        "noOfSharesAcquired": 1,
            |        "classOfSharesAcquired": "FIRST",
            |        "exercisePrice": 12.22,
            |        "amountPaidForOption": 123.22,
            |        "marketValueOfSharesOnExcise": 1232.22,
            |        "profitOnOptionExercised": 1232.33,
            |        "employersNicPaid": 2312.22,
            |        "taxableAmount" : 2132.22
            |      }
            |   ]
            |}
      """.stripMargin
        )

        json.validate[CreateAmendOtherEmploymentIncomeRequestBody] shouldBe a[JsError]
      }
    }

    "written to JSON" should {
      "produce the expected JsObject" in {
        Json.toJson(requestBodyModel) shouldBe Json.parse(
          """
            |{
            |  "shareOption": [
            |      {
            |        "employerName": "Company Ltd",
            |        "employerRef" : "AB1321/123",
            |        "schemePlanType": "EMI",
            |        "dateOfOptionGrant": "2019-11-20",
            |        "dateOfEvent": "2019-11-20",
            |        "optionNotExercisedButConsiderationReceived": true,
            |        "amountOfConsiderationReceived": 23122.22,
            |        "noOfSharesAcquired": 1,
            |        "classOfSharesAcquired": "FIRST",
            |        "exercisePrice": 12.22,
            |        "amountPaidForOption": 123.22,
            |        "marketValueOfSharesOnExcise": 1232.22,
            |        "profitOnOptionExercised": 1232.33,
            |        "employersNicPaid": 2312.22,
            |        "taxableAmount" : 2132.22
            |      }
            |  ],
            |  "sharesAwardedOrReceived": [
            |       {
            |        "employerName": "Company Ltd",
            |        "employerRef" : "AB1321/123",
            |        "schemePlanType": "SIP",
            |        "dateSharesCeasedToBeSubjectToPlan": "2019-11-10",
            |        "noOfShareSecuritiesAwarded": 11,
            |        "classOfShareAwarded": "FIRST",
            |        "dateSharesAwarded" : "2019-11-20",
            |        "sharesSubjectToRestrictions": true,
            |        "electionEnteredIgnoreRestrictions": false,
            |        "actualMarketValueOfSharesOnAward": 2123.22,
            |        "unrestrictedMarketValueOfSharesOnAward": 123.22,
            |        "amountPaidForSharesOnAward": 123.22,
            |        "marketValueAfterRestrictionsLifted": 1232.22,
            |        "taxableAmount": 12321.22
            |       }
            |  ],
            |  "disability":
            |    {
            |      "customerReference": "cust ref",
            |      "amountDeducted": 1223.22
            |    },
            |  "foreignService":
            |    {
            |      "customerReference": "cust ref",
            |      "amountDeducted": 1223.22
            |    },
            |  "lumpSums": [
            |    {
            |      "employerName": "BPDTS Ltd",
            |      "employerRef": "123/AB456",
            |      "taxableLumpSumsAndCertainIncome":
            |         {
            |           "amount": 5000.99,
            |           "taxPaid": 3333.33,
            |           "taxTakenOffInEmployment": true
            |         },
            |      "benefitFromEmployerFinancedRetirementScheme":
            |         {
            |           "amount": 5000.99,
            |           "exemptAmount": 2345.99,
            |           "taxPaid": 3333.33,
            |           "taxTakenOffInEmployment": true
            |         },
            |      "redundancyCompensationPaymentsOverExemption":
            |         {
            |           "amount": 5000.99,
            |           "taxPaid": 3333.33,
            |           "taxTakenOffInEmployment": true
            |         },
            |      "redundancyCompensationPaymentsUnderExemption":
            |         {
            |           "amount": 5000.99
            |         }
            |      }
            |   ]
            |}
            """.stripMargin
        )
      }
    }
  }

}
