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

import uk.gov.hmrc.ui.pages.submission.transport.*
import uk.gov.hmrc.ui.pages.submission.goods.*
import uk.gov.hmrc.ui.steps.LoginSteps.*
import uk.gov.hmrc.ui.steps.SubmissionSteps.*
import uk.gov.hmrc.ui.pages.submission.*
import uk.gov.hmrc.ui.util.TestDataGenerators

class SubmissionDiscrepanciesLoopSpec extends BaseSpec with DiscrepancyJourney {

  Feature("IE507(a) Submission with discrepancies - add another answers") {

    Scenario("E2E Journey: Submit a IE507(a) Declaration and declare a split discrepancy") {

      val mrn                    = TestDataGenerators.generateMrn()
      val ducr                   = "5GB000000000000-12345"
      val mucr                   = "GB/000000000000-12345"
      val goodsLocation          = "Larne GVMS Port (GBAULARBELGVM)"
      val transportIdNumber      = "IDNUMBER123"
      val countryOfRegistration  = "Germany"
      val nationalityDescription = "Germany (DE)"
      val secondGoodsItemNumber  = "5"
      val secondGoodsItemDucr    = "5GB00000000000067890"
      val secondGrossMass        = "45"
      val secondNetMass          = "40"

      Given("I login with ID GB12345679")
      andILoginWithIDX("GB12345679")

      And("I am on the page titled 'Submit an IE507(a) before goods exit Northern Ireland'")
      AutomatedExportSystemPage.loadPage()

      When("I click on the 'Start Now' button")
      startNewSubmissionByButton()

      Then("I am on the page titled 'What is the EU Movement Reference Number (MRN)?'")
      MRNPage.loadPage()

      When(s"I enter a valid MRN $mrn")
      MRNPage.fillInput(mrn)

      And("I click the Continue button")
      MRNPage.submitPageByType()

      Then("I am on the page titled 'Do the goods have a Declaration Unique Consignment Reference (DUCR)?'")
      IsThereADUCRPage.loadPage()

      When("I click 'Yes'")
      IsThereADUCRPage.select("Yes")

      And("I click the Continue button")
      IsThereADUCRPage.submitPageByType()

      Then("I am on the page titled 'What is the Declaration Unique Consignment Reference (DUCR)?'")
      DUCRPage.loadPage()

      When("I enter a valid DUCR")
      DUCRPage.fillInput(ducr)

      And("I click the Continue button")
      DUCRPage.submitPageByType()

      Then("I am on the page titled 'Do the goods have a Master Unique Consignment Reference (MUCR)?'")
      DoGoodsHaveMUCRPage.loadPage()

      When("I click 'Yes'")
      DoGoodsHaveMUCRPage.select("Yes")

      And("I click the Continue button")
      DoGoodsHaveMUCRPage.submitPageByType()

      Then("I am on the page titled 'What is the Master Unique Consignment Reference (MUCR)?'")
      EnterMUCRPage.loadPage()

      And("I enter the MUCR")
      EnterMUCRPage.fillInput(mucr)

      And("I click the Continue button")
      EnterMUCRPage.submitPageByType()

      Then("I am on the page titled 'Where will the goods exit Northern Ireland?'")
      GoodsLocationPage.loadPage()

      When(s"I select $goodsLocation")
      selectGoodsLocation(goodsLocation)

      And("I click the Save and continue button")
      GoodsLocationPage.submitPageByType()

      Then("I am on the discrepancies page")
      AreThereAnyDiscrepanciesPage.loadPage()

      When("I select Yes")
      AreThereAnyDiscrepanciesPage.select("Yes")

      And("I click the Continue button")
      AreThereAnyDiscrepanciesPage.submitPageByType()

      Then("I am on the page titled 'Is this a split exit?'")
      IsThisSplitExitPage.loadPage()

      When("I click 'Yes, this is a split exit'")
      IsThisSplitExitPage.select("Yes")

      And("I click the Continue button")
      IsThisSplitExitPage.submitPageByType()

      Then("I am on the page titled 'How will the goods cross the border?'")
      ModeOfTransportBorderPage.loadPage()

      When("I click 'Rail'")
      ModeOfTransportBorderPage.select("Rail")

      And("I click the Continue button")
      ModeOfTransportBorderPage.submitPageByType()

      Then("I am on the page titled 'Transport across the border'")
      TransportAcrossBorderPage.loadPage()

      When("I enter valid transport details")
      TransportAcrossBorderPage.selectTransportType("IMO")
      TransportAcrossBorderPage.fillInputById("transportIdNumber", transportIdNumber)

      And("I search and select nationality by country description")
      TransportAcrossBorderPage.selectNationality(countryOfRegistration, nationalityDescription)

      And("I click the Continue button")
      TransportAcrossBorderPage.submitPageByType()

      Then("I am on the Goods item number page for the first goods item")
      TellUsWhatChangedPage.loadPage()

      When("I enter and submit the first goods item")
      TellUsWhatChangedPage.fillInputById("declarationGoodsItemNumber", "4")
      TellUsWhatChangedPage.fillInputById("declarationUniqueConsignmentReference", ducr)
      TellUsWhatChangedPage.submitPageByType()
      GoodsItemWeightPage.loadPage()
      GoodsItemWeightPage.fillInputById("grossMass", "30")
      GoodsItemWeightPage.fillInputById("netMass", "28")
      GoodsItemWeightPage.submitPageByType()

      Then("I review the first goods item")
      GoodsItemCYAPage.loadPage("1")
      GoodsItemCYAPage.clickContinue()
      Then("I review the first goods item and choose to add another")
      AddAnotherGoodsItemPage.loadPage("1")
      answerAddAnother(AddAnotherGoodsItemPage, "Yes")

      Then("I am on the Goods item number page for the second goods item")
      TellUsWhatChangedPage.loadPage("2")

      When("I enter and submit the second goods item")
      TellUsWhatChangedPage.fillInputById("declarationGoodsItemNumber", secondGoodsItemNumber)
      TellUsWhatChangedPage.fillInputById("declarationUniqueConsignmentReference", secondGoodsItemDucr)
      TellUsWhatChangedPage.submitPageByType()
      GoodsItemWeightPage.loadPage()
      GoodsItemWeightPage.fillInputById("grossMass", secondGrossMass)
      GoodsItemWeightPage.fillInputById("netMass", secondNetMass)
      GoodsItemWeightPage.submitPageByType()

      Then("I review the second goods item")
      GoodsItemCYAPage.loadPage("2")
      GoodsItemCYAPage.clickContinue()

      Then("I review the second goods item and choose not to add another")
      AddAnotherGoodsItemPage.loadPage("2")
      answerAddAnother(AddAnotherGoodsItemPage, "No")

      Then("I am on the Check Your Answers page")
      CheckYourAnswersPage.loadPage()

      When("I accept and submit the declaration")
      CheckYourAnswersPage.clickAcceptAndSubmit()

      Then("I am shown the submission confirmation page")
      SubmissionConfirmationPage.loadPage()
    }
  }
}
