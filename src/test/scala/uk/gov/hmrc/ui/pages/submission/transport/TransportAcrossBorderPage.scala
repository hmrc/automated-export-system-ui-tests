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

import uk.gov.hmrc.ui.pages.common.StringPage

object TransportAcrossBorderPage extends StringPage {

  override def title(args: String*): String =
    "Transport across the border"

  def selectTransportType(answer: String): this.type = {
    val description = answer match {
      case "IMO"            => "IMO Ship Identification Number"
      case "SeaGoingVessel" => "Name of the sea-going vessel"
      case "Train"          => "Train Number"
      case "RoadVehicle"    => "Registration Number of the Road Vehicle"
      case "Flight"         => "IATA flight number"
      case "Aircraft"       => "Registration Number of the Aircraft"
      case "ENI"            => "European Vessel Identification Number (ENI Code)"
      case "InlandWaterway" => "Name of the inland waterways vessel"
      case other            =>
        throw new IllegalArgumentException(
          s"Unknown transport type option: $other"
        )
    }

    selectById("transportType", description)
    this
  }

  def selectNationality(search: String, description: String): this.type = {
    fillInputById("countryOfRegistration", search)
    clickByXPath(
      s"//ul[@id='countryOfRegistration__listbox']/li[@role='option' and normalize-space(.)='$description']"
    )
    this
  }
}
