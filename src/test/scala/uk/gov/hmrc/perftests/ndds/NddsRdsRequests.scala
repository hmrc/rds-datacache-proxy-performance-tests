package uk.gov.hmrc.perftests.ndds

import io.gatling.core.Predef._
import io.gatling.http.Predef._
import io.gatling.http.request.builder.HttpRequestBuilder
import uk.gov.hmrc.performance.conf.ServicesConfiguration
import uk.gov.hmrc.perftests.BaseRequests

object NddsRdsRequests extends ServicesConfiguration with BaseRequests {
  val getDirectDebitsUrl            = s"$rdsNddsUrl"
  val getDirectDebitInsRefNumberUrl = s"$rdsNddsUrl/direct-debit-reference"
  val getPaymentPlansUrl            = s"$rdsNddsUrl/99055022/payment-plans"
  val getPaymentPlanInfoUrl         = s"$rdsNddsUrl/99055023/payment-plans/200000801"
  val putLockPaymentPlanUrl         = s"$rdsNddsUrl/99055024/payment-plans/200000801/lock"
  val getDuplicateCheckStatusUrl    = s"$rdsNddsUrl/99055025/duplicate-plan-check"
  val getFutureWorkingDaysUrl       = s"$rdsNddsUrl/future-working-days"
  val getAdvanceNoticeDetailsUrl    = s"$rdsNddsUrl/99055022/payment-plans/200000802/advance-notice-details"

  def commonHeaders: Map[CharSequence, String] = Map(
    HttpHeaderNames.Authorization -> "#{bearerToken}",
    HttpHeaderNames.ContentType   -> "application/json",
    "X-Session-ID"                -> "693b2579c9ae70489252dba5"
  )

  val getDirectDebits: HttpRequestBuilder =
    http("GET Direct debits")
      .get(getDirectDebitsUrl)
      .headers(commonHeaders)
      .check(status.is(200))

  val getDirectDebitInsRefNumber: HttpRequestBuilder =
    http("GET Direct debit reference number")
      .post(getDirectDebitInsRefNumberUrl)
      .headers(commonHeaders)
      .body(
        StringBody(
          """{
            | "paymentReference": "99055021"
            |}""".stripMargin
        )
      )
      .asJson
      .check(status.is(200))

  val getPaymentPlans: HttpRequestBuilder =
    http("GET Payment plans")
      .get(getPaymentPlansUrl)
      .headers(commonHeaders)
      .check(status.is(200))

  val getPaymentPlanInfo: HttpRequestBuilder =
    http("GET Payment plan info")
      .get(getPaymentPlanInfoUrl)
      .headers(commonHeaders)
      .check(status.is(200))

  val putLockPaymentPlan: HttpRequestBuilder =
    http("PUT Lock payment plan")
      .put(putLockPaymentPlanUrl)
      .headers(commonHeaders)
      .check(status.is(200))

  val getDuplicateCheckStatus: HttpRequestBuilder =
    http("GET Duplicate check status")
      .post(getDuplicateCheckStatusUrl)
      .headers(commonHeaders)
      .body(
        StringBody(
          """{
            |"directDebitReference": "99055025",
            |"paymentPlanReference": "200000803",
            |"planType": "02",
            |"paymentService": "COTA",
            |"paymentReference": "3400256374K",
            |"paymentAmount": 100,
            |"totalLiability": 1200,
            |"paymentFrequency": 5,
            |"paymentStartDate": "2026-12-07"
            |}""".stripMargin
        )
      )
      .asJson
      .check(status.is(200))

  val getFutureWorkingDays: HttpRequestBuilder =
    http("GET Future working days date")
      .post(getFutureWorkingDaysUrl)
      .headers(commonHeaders)
      .body(
        StringBody(
          """{
            |"baseDate": "2026-12-03",
            |"offsetWorkingDays": 10
            |}""".stripMargin
        )
      )
      .asJson
      .check(status.is(200))

  val getAdvanceNoticeDetails: HttpRequestBuilder =
    http("Get Advance notice details")
      .get(getAdvanceNoticeDetailsUrl)
      .headers(commonHeaders)
      .check(status.is(200))
}
