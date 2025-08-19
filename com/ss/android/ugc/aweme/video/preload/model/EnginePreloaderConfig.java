package com.ss.android.ugc.aweme.video.preload.model;

import X.C02TQ;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes36.dex */
public class EnginePreloaderConfig {

    @SerializedName("enable_extern_dns")
    public int enableExternDns = 1;

    @SerializedName("enable_socket_reuse")
    public int enableSocketReuse = 1;

    @SerializedName("enable_socket_idle_timeout")
    public int enableSocketIdleTimeout = 120;

    public Class getGsonSetClass() {
        return EnginePreloaderConfig.class;
    }

    public void setGsonField(String str, Object obj) {
        int iHashCode = str.hashCode();
        if (iHashCode == -1653264250) {
            if (str.equals("enable_socket_idle_timeout")) {
                this.enableSocketIdleTimeout = C02TQ.LIZLLL(obj);
            }
        } else if (iHashCode == -962177978) {
            if (str.equals("enable_extern_dns")) {
                this.enableExternDns = C02TQ.LIZLLL(obj);
            }
        } else if (iHashCode == 511743972 && str.equals("enable_socket_reuse")) {
            this.enableSocketReuse = C02TQ.LIZLLL(obj);
        }
    }
}
