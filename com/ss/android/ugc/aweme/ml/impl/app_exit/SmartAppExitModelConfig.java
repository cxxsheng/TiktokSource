package com.ss.android.ugc.aweme.ml.impl.app_exit;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.ml.infra.SmartSceneConfig;
import com.ss.android.ugc.aweme.ml.infra.SmartSceneMonitorConfig;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* loaded from: classes36.dex */
public final class SmartAppExitModelConfig extends SmartSceneConfig {

    @SerializedName("background_time")
    public int backgroundTime;

    public final int getBackgroundTime() {
        return this.backgroundTime;
    }

    @Override // com.ss.android.ugc.aweme.ml.infra.SmartSceneConfig
    public String toString() {
        return super.toString();
    }

    public SmartAppExitModelConfig() {
        setScene("smart_app_exit_predict");
        this.outType = "regression";
        this.runTimeGap = 5000L;
        this.nextRealCnt = 4;
        SmartSceneMonitorConfig monitor = getMonitor();
        if (monitor != null) {
            monitor.setRateMode(2);
            monitor.setDidEnds(CollectionsKt__CollectionsKt.arrayListOf("55"));
        }
        this.backgroundTime = 600000;
    }

    public final void setBackgroundTime(int i) {
        this.backgroundTime = i;
    }
}
