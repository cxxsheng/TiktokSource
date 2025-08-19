package com.ss.android.ugc.aweme.frontier.ws.ab;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class WsPrivateProtocolConfig {

    @SerializedName("enable_new_frontier_access")
    public boolean enableNewFrontierAccess;

    @SerializedName("enable_private_protocol")
    public boolean enablePrivateProtocol;

    @SerializedName("private_protocol_url")
    public String privateProtocolUrl;

    @SerializedName("transport_mode")
    public int transportMode;

    @SerializedName("ttnet_timeout_millis")
    public long ttnetTimeoutMillis;

    public final WsPrivateProtocolConfig copy(boolean z, boolean z2, int i, long j, String str) {
        return new WsPrivateProtocolConfig(z, z2, i, j, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof WsPrivateProtocolConfig)) {
            return false;
        }
        WsPrivateProtocolConfig wsPrivateProtocolConfig = (WsPrivateProtocolConfig) obj;
        return this.enablePrivateProtocol == wsPrivateProtocolConfig.enablePrivateProtocol && this.enableNewFrontierAccess == wsPrivateProtocolConfig.enableNewFrontierAccess && this.transportMode == wsPrivateProtocolConfig.transportMode && this.ttnetTimeoutMillis == wsPrivateProtocolConfig.ttnetTimeoutMillis && Intrinsics.areEqual(this.privateProtocolUrl, wsPrivateProtocolConfig.privateProtocolUrl);
    }

    public int hashCode() {
        int i = (((((this.enablePrivateProtocol ? 1231 : 1237) * 31) + (this.enableNewFrontierAccess ? 1231 : 1237)) * 31) + this.transportMode) * 31;
        long j = this.ttnetTimeoutMillis;
        int i2 = (i + ((int) (j ^ (j >>> 32)))) * 31;
        String str = this.privateProtocolUrl;
        return i2 + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("WsPrivateProtocolConfig(enablePrivateProtocol=");
        sb.append(this.enablePrivateProtocol);
        sb.append(", enableNewFrontierAccess=");
        sb.append(this.enableNewFrontierAccess);
        sb.append(", transportMode=");
        sb.append(this.transportMode);
        sb.append(", ttnetTimeoutMillis=");
        sb.append(this.ttnetTimeoutMillis);
        sb.append(", privateProtocolUrl=");
        sb.append(this.privateProtocolUrl);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean getEnableNewFrontierAccess() {
        return this.enableNewFrontierAccess;
    }

    public final boolean getEnablePrivateProtocol() {
        return this.enablePrivateProtocol;
    }

    public final String getPrivateProtocolUrl() {
        return this.privateProtocolUrl;
    }

    public final int getTransportMode() {
        return this.transportMode;
    }

    public final long getTtnetTimeoutMillis() {
        return this.ttnetTimeoutMillis;
    }

    public WsPrivateProtocolConfig() {
        this(false, false, 0, 60000L, WsPrivateProtocolExperiment.DEFAULT_PRIVATE_PROTOCOL_URL);
    }

    public final void setEnableNewFrontierAccess(boolean z) {
        this.enableNewFrontierAccess = z;
    }

    public final void setEnablePrivateProtocol(boolean z) {
        this.enablePrivateProtocol = z;
    }

    public final void setPrivateProtocolUrl(String str) {
        this.privateProtocolUrl = str;
    }

    public final void setTransportMode(int i) {
        this.transportMode = i;
    }

    public final void setTtnetTimeoutMillis(long j) {
        this.ttnetTimeoutMillis = j;
    }

    public WsPrivateProtocolConfig(boolean z, boolean z2, int i, long j, String str) {
        this.enablePrivateProtocol = z;
        this.enableNewFrontierAccess = z2;
        this.transportMode = i;
        this.ttnetTimeoutMillis = j;
        this.privateProtocolUrl = str;
    }
}
