/*
 * Copyright 2026 Graphene Messenger, LLC
 * SPDX-License-Identifier: AGPL-3.0-only
 */

package org.signal.registration.screens.signallogincredentials

sealed interface SignalLoginCredentialEntryScreenActions {
  companion object {
    /** The article explaining where to find your Signal Login. */
    const val NEED_HELP_ARTICLE_URL = "https://%73%75%70%70%6F%72%74.%73%69%67%6E%61%6C.%6F%72%67/hc/articles/11197884108826"
  }

  /** Open the article explaining where to find your Signal Login. */
  data object OpenNeedHelpArticle : SignalLoginCredentialEntryScreenActions
}
