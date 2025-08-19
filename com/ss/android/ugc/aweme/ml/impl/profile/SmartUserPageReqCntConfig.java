package com.ss.android.ugc.aweme.ml.impl.profile;

import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.ml.infra.PortraitFilterConfig;
import com.ss.android.ugc.aweme.ml.infra.SmartSceneConfig;
import com.ss.android.ugc.aweme.ml.infra.SmartSceneMonitorConfig;

/* loaded from: classes36.dex */
public final class SmartUserPageReqCntConfig extends SmartSceneConfig {

    @SerializedName("cnt_config")
    public JsonObject cntConfig;

    public final JsonObject getCntConfig() {
        return this.cntConfig;
    }

    @Override // com.ss.android.ugc.aweme.ml.infra.SmartSceneConfig
    public String toString() {
        return super.toString();
    }

    public SmartUserPageReqCntConfig() {
        setScene("smart_user_page_req_cnt");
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
