package com.ss.android.ugc.aweme.ml.impl.train_virtual;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.ml.infra.SmartSceneConfig;

/* loaded from: classes36.dex */
public class SmartVirtualPreloadExperiment$SmartVirtualPreloadMLModel extends SmartSceneConfig {

    @SerializedName("threshold_comment")
    public int commentThreshold;

    @SerializedName("threshold_like")
    public int likeThreshold;

    @SerializedName("sub_scene")
    public String subScene = "profile";

    @Override // com.ss.android.ugc.aweme.ml.infra.SmartSceneConfig
    public String toString() {
        return super.toString();
    }

    public SmartVirtualPreloadExperiment$SmartVirtualPreloadMLModel() {
        this.outType = "classify";
        this.nextRealCnt = 2;
    }
}
