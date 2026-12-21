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
package submission

import uk.gov.hmrc.ui.pages.dashboard.*
import uk.gov.hmrc.ui.steps.LoginSteps.*
import uk.gov.hmrc.ui.steps.SubmissionSteps.*
import uk.gov.hmrc.ui.pages.submission.*
import uk.gov.hmrc.ui.util.TestDataGenerators

class SubmissionNoDiscrepanciesSpec extends BaseSpec {

  Feature("IE507(a) Submission with no discrepancies") {

    Scenario("E2E Journey: Complete a IE507(a) Declaration with no discrepancies, then view it in the dashboard") {

      val mrn           = TestDataGenerators.generateMrn()
      val ducr          = "5GB000000000000-12345"
      val goodsLocation = "Belfast GVMS Port (GBAUBELBELGVM)"
      // AES-906 fixed the notification pipeline, so status reaches 'Accepted' almost immediately
      val status        = "Accepted"

      Given("I login with ID GB12345679")
      andILoginWithIDX("GB12345679")

      And("I am on the page titled 'Submit an IE507(a) Arrival at Exit pre-notification'")
      AutomatedExportSystemPage.loadPage()

      When("I click on the 'Submit an IE507(a) Submission'")
      startNewSubmissionByLink()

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

      When("I click 'No'")
      DoGoodsHaveMUCRPage.select("No")

      And("I click the Continue button")
      DoGoodsHaveMUCRPage.submitPageByType()

      Then("I am on the page titled 'Where will the goods exit Northern Ireland?'")
      GoodsLocationPage.loadPage()

      When(s"I select $goodsLocation")
      selectGoodsLocation(goodsLocation)

      And("I click the Save and continue button")
      GoodsLocationPage.submitPageByType()

      Then("I am on the page titled 'Is this a split exit?'")
      IsThisSplitExitPage.loadPage()

      When("I click No")
      IsThisSplitExitPage.select("No")

      And("I click the Continue button")
      IsThisSplitExitPage.submitPageByType()

      Then("I am on the discrepancies page")
      AreThereAnyDiscrepanciesPage.loadPage()

      When("I select No")
      AreThereAnyDiscrepanciesPage.select("No")

      And("I click the Continue button")
      AreThereAnyDiscrepanciesPage.submitPageByType()

      Then("I am on the Check Your Answers page")
      CheckYourAnswersPage.loadPage()

      When("I accept and submit the declaration")
      CheckYourAnswersPage.clickAcceptAndSubmit()

      Then("I am shown the submission confirmation page")
      SubmissionConfirmationPage.loadPage()

      When("I click 'View your submissions'")
      viewMySubmissions()

      Then("I am on the page titled 'Your IE507(a) submissions'")
      ViewSubmissionsPage.loadPage()

      And("I can see my submitted IE507(a) notification with the correct details")
      iCanSeeMySubmissionDetails(mrn, status)

    }

    Scenario("View submissions page shows empty state for an EORI with no submissions") {

      val eori = TestDataGenerators.generateEori()

      Given(s"I login with a fresh EORI $eori")
      andILoginWithIDX(eori)

      And("I am on the page titled 'Submit an IE507(a) Arrival at Exit pre-notification'")
      AutomatedExportSystemPage.loadPage()

      When("I click 'View, change or cancel an existing submission'")
      viewExistingSubmissionsFromHomepage()

      Then("I am on the page titled 'Your IE507(a) submissions'")
      ViewSubmissionsPage.loadPage()

      And("I see the no submissions message")
      iSeeNoSubmissionsMessage()
    }
  }
}
