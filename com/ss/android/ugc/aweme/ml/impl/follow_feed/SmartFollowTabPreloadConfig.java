package com.ss.android.ugc.aweme.ml.impl.follow_feed;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.ml.infra.PortraitFilterConfig;
import com.ss.android.ugc.aweme.ml.infra.SmartSceneConfig;
import com.ss.android.ugc.aweme.ml.infra.SmartSceneMonitorConfig;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* loaded from: classes36.dex */
public final class SmartFollowTabPreloadConfig extends SmartSceneConfig {

    @SerializedName("real_wait_ms")
    public int realWaitTimeMs;

    public final int getRealWaitTimeMs() {
        return this.realWaitTimeMs;
    }

    @Override // com.ss.android.ugc.aweme.ml.infra.SmartSceneConfig
    public String toString() {
        return super.toString();
    }

    public SmartFollowTabPreloadConfig() {
        setScene("smart_follow_tab_preload");
        this.outType = "regression";
        SmartSceneMonitorConfig monitor = getMonitor();
        if (monitor != null) {
            monitor.setRateMode(2);
            monitor.setDidEnds(CollectionsKt__CollectionsKt.arrayListOf("5"));
            monitor.setRunRate(0.5f);
        }
        PortraitFilterConfig filters = getFilters();
        if (filters != null) {
            filters.setUseInInit(true);
        }
        this.realWaitTimeMs = 600000;
    }

    public final void setRealWaitTimeMs(int i) {
        this.realWaitTimeMs = i;
    }
}
