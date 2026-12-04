package uk.gov.hmrc.perftests.simulation

import io.gatling.core.action.builder.ActionBuilder
import uk.gov.hmrc.performance.simulation.PerformanceTestRunner
import uk.gov.hmrc.perftests.AuthLogin.AuthLoginRequests._
import uk.gov.hmrc.perftests.BaseRequests
import uk.gov.hmrc.perftests.ndds.NddsRdsRequests._

trait NddsRdsAPI extends PerformanceTestRunner with BaseRequests {
  val nddsRdsDatacache: List[ActionBuilder] =
    getAuthToken(() => authPayloadNddsIndividual) ++
      List[ActionBuilder](
        getDirectDebits,
        getDirectDebitInsRefNumber,
        getPaymentPlans,
        getPaymentPlanInfo,
        putLockPaymentPlan,
        getDuplicateCheckStatus,
        getFutureWorkingDays,
        getAdvanceNoticeDetails
      )

  setup(
    "ndds-rds-datacache",
    "NDDS RDS Datacache Proxy Requests"
  ) withActions (
    nddsRdsDatacache: _*
  )
}
