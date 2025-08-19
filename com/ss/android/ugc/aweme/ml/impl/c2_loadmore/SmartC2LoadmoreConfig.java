package com.ss.android.ugc.aweme.ml.impl.c2_loadmore;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.ml.infra.SmartSceneConfig;

/* loaded from: classes36.dex */
public final class SmartC2LoadmoreConfig extends SmartSceneConfig {

    @SerializedName("trigger_by_default")
    public boolean triggerByDefault;

    public final boolean getTriggerByDefault() {
        return this.triggerByDefault;
    }

    @Override // com.ss.android.ugc.aweme.ml.infra.SmartSceneConfig
    public String toString() {
        return super.toString();
    }

    public SmartC2LoadmoreConfig() {
        setScene("smart_c2_loadmore");
        this.outType = "regression";
        this.triggerByDefault = true;
    }

    public final void setTriggerByDefault(boolean z) {
        this.triggerByDefault = z;
    }
}
