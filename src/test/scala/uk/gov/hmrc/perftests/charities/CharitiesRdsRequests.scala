package uk.gov.hmrc.perftests.charities

import io.gatling.core.Predef._
import io.gatling.http.Predef._
import io.gatling.http.request.builder.HttpRequestBuilder
import uk.gov.hmrc.performance.conf.ServicesConfiguration
import uk.gov.hmrc.perftests.BaseRequests

object CharitiesRdsRequests extends ServicesConfiguration with BaseRequests {
  val getAgentNameUrl = s"$rdsCharitiesUrl/agents/93100000323698"
  val getOrgNameUrl   = s"$rdsCharitiesUrl/organisations/AB11262"

  def commonHeaders: Map[CharSequence, String] = Map(
    HttpHeaderNames.Authorization -> "#{bearerToken}",
    HttpHeaderNames.ContentType   -> "application/json",
    "X-Session-ID"                -> "693b2579c9ae70489252dba5"
  )

  val getAgentName: HttpRequestBuilder =
    http("GET Agent name")
      .get(getAgentNameUrl)
      .headers(commonHeaders)
      .check(status.is(200))

  val getOrganisationName: HttpRequestBuilder =
    http("GET Organisation name")
      .get(getOrgNameUrl)
      .headers(commonHeaders)
      .check(status.is(200))
}
