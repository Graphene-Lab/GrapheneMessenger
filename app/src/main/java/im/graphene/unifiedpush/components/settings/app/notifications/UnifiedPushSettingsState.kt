package im.molly.unifiedpush.components.settings.app.notifications

import im.molly.unifiedpush.model.GrapheneSocketDevice
import im.molly.unifiedpush.model.RegistrationStatus

data class Distributor(
  val applicationId: String,
  val name: String,
)

data class UnifiedPushSettingsState(
  val airGapped: Boolean,
  val device: GrapheneSocketDevice?,
  val aci: String?,
  val registrationStatus: RegistrationStatus,
  val nDistributors: Int,
  val selected: Distributor?,
  val selectedNotAck: Boolean,
  val endpoint: String?,
  val grapheneSocketUrl: String?,
) {
  val serverParameters: String?
    get() {
      return if (aci != null && device != null && endpoint != null) {
        "connection add $aci ${device.deviceId} ${device.password} $endpoint"
      } else null
    }
}
