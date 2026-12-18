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

package uk.gov.hmrc.ui.pages.submission

import uk.gov.hmrc.ui.pages.common.Page

object RejectedSubmissionPage extends Page {

  override def title(args: String*): String = "Your IE507(a) has been rejected"

  def assertMrnShown(mrn: String): Unit =
    checkForContent(s"The Customs Declaration Service rejected your IE507(a) for MRN $mrn")

  def clickSubmitNewNotification(): Unit =
    clickByPartialLinkText("Submit a new IE507(a) notification")

}
