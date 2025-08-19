package com.ss.android.ugc.aweme.payment.adcharge;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes28.dex */
public final class PlayletDetailGuideData implements Serializable {

    @SerializedName("aweme")
    public String awemeStr;

    @SerializedName("panel_config")
    public PlayletDetailGuideUIConfig panelConfig;

    @SerializedName("toast")
    public String toast;

    public final String getAwemeStr() {
        return this.awemeStr;
    }

    public final PlayletDetailGuideUIConfig getPanelConfig() {
        return this.panelConfig;
    }

    public final String getToast() {
        return this.toast;
    }

    public final void setAwemeStr(String str) {
        this.awemeStr = str;
    }

    public final void setPanelConfig(PlayletDetailGuideUIConfig playletDetailGuideUIConfig) {
        this.panelConfig = playletDetailGuideUIConfig;
    }

    public final void setToast(String str) {
        this.toast = str;
    }
}
