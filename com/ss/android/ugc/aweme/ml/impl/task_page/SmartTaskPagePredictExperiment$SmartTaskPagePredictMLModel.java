package com.ss.android.ugc.aweme.ml.impl.task_page;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.ml.infra.SmartSceneConfig;

/* loaded from: classes36.dex */
public class SmartTaskPagePredictExperiment$SmartTaskPagePredictMLModel extends SmartSceneConfig {

    @SerializedName("self_trigger")
    public Boolean selfTrigger = Boolean.FALSE;

    @Override // com.ss.android.ugc.aweme.ml.infra.SmartSceneConfig
    public String toString() {
        return super.toString();
    }

    public SmartTaskPagePredictExperiment$SmartTaskPagePredictMLModel() {
        this.outType = "regression";
    }
}
