package com.ss.android.ugc.aweme.ml.feature.producer.memory;

import com.google.gson.annotations.SerializedName;
import org.json.JSONObject;

/* loaded from: classes36.dex */
public final class JavaMemorySignalConfig {

    @SerializedName("enable")
    public boolean enable;

    @SerializedName("pitaya_business_config")
    public JSONObject pitayaBusinessConfig;

    public final boolean getEnable() {
        return this.enable;
    }

    public final JSONObject getPitayaBusinessConfig() {
        return this.pitayaBusinessConfig;
    }

    public final void setEnable(boolean z) {
        this.enable = z;
    }

    public final void setPitayaBusinessConfig(JSONObject jSONObject) {
        this.pitayaBusinessConfig = jSONObject;
    }
}
