package com.ss.android.ugc.aweme.experiment;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes.dex */
public final class AppLogCommonParamsConfig {

    @SerializedName("configJson")
    public String configJson;

    @SerializedName("enable")
    public boolean enabled;

    public final String getConfigJson() {
        return this.configJson;
    }

    public final boolean getEnabled() {
        return this.enabled;
    }

    public final void setConfigJson(String str) {
        this.configJson = str;
    }

    public final void setEnabled(boolean z) {
        this.enabled = z;
    }
}
