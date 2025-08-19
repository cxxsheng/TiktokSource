package com.ss.android.ugc.aweme.ml.impl.model_selection;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.ml.infra.SmartSceneConfig;

/* loaded from: classes36.dex */
public final class SmartBlockPredictionConfig extends SmartSceneConfig {

    @SerializedName("trigger_by_default")
    public final boolean triggerByDefault;

    public final boolean getTriggerByDefault() {
        return this.triggerByDefault;
    }

    @Override // com.ss.android.ugc.aweme.ml.infra.SmartSceneConfig
    public String toString() {
        return super.toString();
    }

    public SmartBlockPredictionConfig() {
        setScene("smart_block_prediction");
        this.outType = "classify";
        this.nextRealCnt = 5;
        this.triggerByDefault = true;
    }
}
