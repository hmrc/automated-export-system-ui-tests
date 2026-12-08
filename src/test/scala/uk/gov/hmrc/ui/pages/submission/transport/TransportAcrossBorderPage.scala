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

package uk.gov.hmrc.ui.pages.submission.transport

import org.openqa.selenium.support.ui.Select
import uk.gov.hmrc.ui.pages.common.StringPage

object TransportAcrossBorderPage extends StringPage {

  override def title(args: String*): String =
    "Transport across the border"

  def selectTransportType(answer: String): this.type = {
    val transportType = answer match {
      case "IMO"            => "10"
      case "SeaGoingVessel" => "11"
      case "Train"          => "21"
      case "RoadVehicle"    => "30"
      case "Flight"         => "40"
      case "Aircraft"       => "41"
      case "ENI"            => "80"
      case "InlandWaterway" => "81"
      case other            =>
        throw new IllegalArgumentException(
          s"Unknown transport type option: $other"
        )
    }

    new Select(findById("transportType")).selectByValue(transportType)
    this
  }
}
