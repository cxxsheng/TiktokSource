package com.ss.android.ugc.aweme.ml.impl.task_page;

import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.ml.infra.SmartSceneConfig;

/* loaded from: classes36.dex */
public class SmartTaskPagePredictV1Experiment$SmartTaskPagePredictMLV1Model extends SmartSceneConfig {

    @SerializedName("task_name_config")
    public JsonObject taskNameConfig;

    @SerializedName("track_target")
    public String trackTarget = "null";

    @SerializedName("self_trigger")
    public Boolean selfTrigger = Boolean.FALSE;

    @SerializedName("ad_task_id")
    public String adTaskId = "111";

    @Override // com.ss.android.ugc.aweme.ml.infra.SmartSceneConfig
    public String toString() {
        return super.toString();
    }

    public SmartTaskPagePredictV1Experiment$SmartTaskPagePredictMLV1Model() {
        this.outType = "multi_task";
    }
}
