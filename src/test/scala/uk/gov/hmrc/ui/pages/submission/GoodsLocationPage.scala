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

import org.openqa.selenium.By
import uk.gov.hmrc.ui.pages.common.Page

object GoodsLocationPage extends Page {

  override def title(args: String*): String = "Where will the goods exit Northern Ireland?"

  // The page uses accessible-autocomplete: type into the input, then click the matching suggestion
  def selectGoodsLocation(option: String): Unit = {
    fillInputById("value", option)
    click(By.xpath(s"//ul[@id='value__listbox']/li[normalize-space()='$option']"))
  }

}
