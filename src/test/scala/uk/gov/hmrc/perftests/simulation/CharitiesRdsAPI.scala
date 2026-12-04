package uk.gov.hmrc.perftests.simulation

import io.gatling.core.action.builder.ActionBuilder
import uk.gov.hmrc.performance.simulation.PerformanceTestRunner
import uk.gov.hmrc.perftests.AuthLogin.AuthLoginRequests._
import uk.gov.hmrc.perftests.BaseRequests
import uk.gov.hmrc.perftests.charities.CharitiesRdsRequests._

trait CharitiesRdsAPI extends PerformanceTestRunner with BaseRequests {
  val charitiesRdsDatacache: List[ActionBuilder] =
    getAuthToken(() => authPayloadCharitiesAgent) ++
      List[ActionBuilder](
        getAgentName,
        getOrganisationName
      )

  setup(
    "charities-rds-datacache",
    "Charities RDS Datacache Proxy Requests"
  ) withActions (
    charitiesRdsDatacache: _*
  )
}
