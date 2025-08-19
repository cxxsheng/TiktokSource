package com.ss.android.ugc.aweme.ml.impl.c2_ctr;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.ml.infra.SmartSceneConfig;

/* loaded from: classes36.dex */
public final class SmartC2ClickPredictConfig extends SmartSceneConfig {

    @SerializedName("trigger_by_default")
    public boolean triggerByDefault;

    public final boolean getTriggerByDefault() {
        return this.triggerByDefault;
    }

    @Override // com.ss.android.ugc.aweme.ml.infra.SmartSceneConfig
    public String toString() {
        return super.toString();
    }

    public SmartC2ClickPredictConfig() {
        setScene("smart_c2_click_predict");
        this.outType = "multi_task";
        this.triggerByDefault = true;
    }

    public final void setTriggerByDefault(boolean z) {
        this.triggerByDefault = z;
    }
}
