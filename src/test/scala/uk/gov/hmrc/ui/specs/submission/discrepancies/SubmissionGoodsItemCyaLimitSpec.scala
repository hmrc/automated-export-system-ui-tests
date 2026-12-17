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

package uk.gov.hmrc.ui.specs
package submission.discrepancies

import uk.gov.hmrc.ui.pages.submission.*
import uk.gov.hmrc.ui.pages.submission.goods.*
import uk.gov.hmrc.ui.pages.submission.transport.*
import uk.gov.hmrc.selenium.webdriver.Driver
import uk.gov.hmrc.ui.util.TestDataGenerators

class SubmissionGoodsItemCyaLimitSpec extends BaseSpec with DiscrepancyJourney {

  Feature("Goods item count on final Check Your Answers") {

    Scenario("Show ten goods items individually on final CYA") {
      runGoodsItemJourney(10)
      val content = CheckYourAnswersPage.findById("main-content").getText
      (1 to 10).foreach(index => assert(content.contains(s"Goods item $index")))
      assert(!content.contains("goods item numbers"))
    }

    Scenario("Collapse goods items above ten and link to the goods-item list") {
      runGoodsItemJourney(11)
      val content = CheckYourAnswersPage.findById("main-content").getText
      assert(content.contains("11 goods item numbers"))
      assert(!content.contains("Goods item 1"))
      CheckYourAnswersPage.clickByXPath(
        "//div[contains(@class,'govuk-summary-list__row')][.//*[contains(normalize-space(.), '11 goods item numbers')]]//a"
      )
      AddAnotherGoodsItemPage.checkForContent("You have added 11 goods items")
      assert(Driver.instance.getCurrentUrl.contains("/change-add-another-goods-item"))
    }
  }

  private def runGoodsItemJourney(count: Int): Unit = {
    startJourneyUpToContainerDetails(TestDataGenerators.generateMrn())
    addTransportEquipment("1")
    answerAddAnother(AddAnotherTransportEquipmentPage, "No")

    TransportAcrossBorderPage.loadPage()
    TransportAcrossBorderPage.fillInputById("transportType", "IMO Ship Identification Number")
    TransportAcrossBorderPage.fillInputById("transportIdNumber", "IDNUMBER123")
    TransportAcrossBorderPage.fillInputById("countryOfRegistration", "GB")
    TransportAcrossBorderPage.submitPageByType()

    DocumentDetailsPage.loadPage()
    DocumentDetailsPage.submitPageByType()

    for (index <- 1 to count) {
      if (index == 1) TellUsWhatChangedPage.loadPage()
      else TellUsWhatChangedPage.loadPage(index.toString)

      TellUsWhatChangedPage.fillInputById("goodsItem_declarationGoodsItemNumber", index.toString)
      TellUsWhatChangedPage.fillInputById(
        "goodsItem_declarationUniqueConsignmentReference",
        f"5GB000000000000-$index%05d"
      )
      TellUsWhatChangedPage.fillInputById("goodsItem_newGrossMass", (30 + index).toString)
      TellUsWhatChangedPage.fillInputById("goodsItem_newNetMass", (20 + index).toString)
      TellUsWhatChangedPage.submitPageByType()

      GoodsItemCYAPage.loadPage(index.toString)
      GoodsItemCYAPage.clickContinue()
      AddAnotherGoodsItemPage.loadPage(index.toString)
      answerAddAnother(AddAnotherGoodsItemPage, if (index < count) "Yes" else "No")
    }

    CheckYourAnswersPage.loadPage()
  }
}
