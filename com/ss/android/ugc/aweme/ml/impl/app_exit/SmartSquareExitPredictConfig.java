package com.ss.android.ugc.aweme.ml.impl.app_exit;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.ml.infra.SmartSceneConfig;

/* loaded from: classes36.dex */
public final class SmartSquareExitPredictConfig extends SmartSceneConfig {

    @SerializedName("predict_target")
    public long predictTarget;

    public final long getPredictTarget() {
        return this.predictTarget;
    }

    @Override // com.ss.android.ugc.aweme.ml.infra.SmartSceneConfig
    public String toString() {
        return super.toString();
    }

    public SmartSquareExitPredictConfig() {
        setScene("smart_square_exit_predict");
        this.outType = "regression";
        this.runTimeGap = 5000L;
        this.nextRealCnt = 1;
        this.predictTarget = 60000L;
    }

    public final void setPredictTarget(long j) {
        this.predictTarget = j;
    }
}
