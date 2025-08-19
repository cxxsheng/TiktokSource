package com.ss.android.ugc.aweme.cert.preload;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes43.dex */
public final class CertPluginInstallWhenUseConfig {

    @SerializedName("open")
    public Boolean open;

    @SerializedName("teen_mode_open")
    public Boolean teenModeOpen;

    public CertPluginInstallWhenUseConfig() {
        Boolean bool = Boolean.TRUE;
        this.open = bool;
        this.teenModeOpen = bool;
    }

    public final boolean open() {
        Boolean bool = this.open;
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public final boolean teenModeOpen() {
        Boolean bool = this.teenModeOpen;
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }
}
