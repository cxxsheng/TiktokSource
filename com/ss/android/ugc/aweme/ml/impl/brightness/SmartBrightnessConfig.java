package com.ss.android.ugc.aweme.ml.impl.brightness;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.ml.infra.SmartSceneConfig;

/* loaded from: classes36.dex */
public final class SmartBrightnessConfig extends SmartSceneConfig {

    @SerializedName("trigger_by_default")
    public boolean triggerByDefault;

    public final boolean getTriggerByDefault() {
        return this.triggerByDefault;
    }

    @Override // com.ss.android.ugc.aweme.ml.infra.SmartSceneConfig
    public String toString() {
        return super.toString();
    }

    public SmartBrightnessConfig() {
        setScene("smart_brightness");
        this.outType = "classify";
    }

    public final void setTriggerByDefault(boolean z) {
        this.triggerByDefault = z;
    }
}
