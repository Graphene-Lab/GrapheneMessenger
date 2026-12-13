/*
 * Copyright 2026 Graphene Messenger, LLC
 * SPDX-License-Identifier: AGPL-3.0-only
 */

package org.signal.appsettings.notifications

/**
 * One-shot side effects that need an Activity, and therefore have to be carried out by the host rather than the screen
 * itself.
 *
 * Actions are logged, so be sure `toString()` contains nothing sensitive.
 */
sealed interface NotificationsSettingsAction {

  /** Explain how to turn notifications back on in the system's settings. */
  data object ShowTurnOnNotificationsSheet : NotificationsSettingsAction

  /** Open the system's settings for the message notification channel. */
  data object OpenMessageChannelSettings : NotificationsSettingsAction

  /** Open a picker for the message notification sound. */
  data object LaunchMessageSoundPicker : NotificationsSettingsAction

  /** Open a picker for the call ringtone. */
  data object LaunchCallRingtonePicker : NotificationsSettingsAction

  /** Open the system's settings for the message notification channel's priority. */
  data object LaunchNotificationPrioritySettings : NotificationsSettingsAction

  /** Walk the user through what's delaying their notifications. */
  data object ShowTroubleshootNotificationsDialog : NotificationsSettingsAction

  /** Scan the QR code that links a GrapheneSocket server. */
  data object LaunchGrapheneSocketQrScanner : NotificationsSettingsAction

  /** Open the GrapheneSocket setup guide in a browser. */
  data object OpenGrapheneSocketSetupGuide : NotificationsSettingsAction

  /** Ask the UnifiedPush distributor to link after a GrapheneSocket QR code was scanned. */
  data object LaunchUnifiedPushDistributorLink : NotificationsSettingsAction
}
