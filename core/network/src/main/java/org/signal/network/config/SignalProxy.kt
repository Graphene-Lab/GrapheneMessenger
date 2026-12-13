/*
 * Copyright 2026 Graphene Messenger, LLC
 * SPDX-License-Identifier: AGPL-3.0-only
 */

package org.signal.network.config

class SignalProxy(val host: String, val port: Int) {
  // GRAPHENE: A user-configured proxy is SOCKS with remote DNS resolution, so hostnames never leak
  // to the local resolver.
  fun toProxyConfig(): ProxyConfig = ProxyConfig.ProxyAddress(ProxyConfig.ProxyScheme.SOCKS_REMOTE_DNS, host, port, ProxyConfig.ProxySource.USER)
}
