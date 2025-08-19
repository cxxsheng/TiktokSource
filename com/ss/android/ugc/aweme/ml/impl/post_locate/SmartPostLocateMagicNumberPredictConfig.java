package com.ss.android.ugc.aweme.ml.impl.post_locate;

import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.ml.infra.PortraitFilterConfig;
import com.ss.android.ugc.aweme.ml.infra.SmartSceneConfig;
import com.ss.android.ugc.aweme.ml.infra.SmartSceneMonitorConfig;

/* loaded from: classes36.dex */
public final class SmartPostLocateMagicNumberPredictConfig extends SmartSceneConfig {

    @SerializedName("cnt_config")
    public JsonObject cntConfig;

    public final JsonObject getCntConfig() {
        return this.cntConfig;
    }

    @Override // com.ss.android.ugc.aweme.ml.infra.SmartSceneConfig
    public String toString() {
        return super.toString();
    }

    public SmartPostLocateMagicNumberPredictConfig() {
        setScene("smart_post_locate_magic_number_predict");
        this.outType = "classify";
        SmartSceneMonitorConfig monitor = getMonitor();
        if (monitor != null) {
            monitor.setUserRate(0.1f);
            monitor.setRunRate(0.5f);
        }
        PortraitFilterConfig filters = getFilters();
        if (filters != null) {
            filters.setUseInInit(true);
        }
    }

    public final void setCntConfig(JsonObject jsonObject) {
        this.cntConfig = jsonObject;
    }
}
