package com.ss.android.ugc.aweme.ml.impl.volume;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.ml.infra.SmartSceneConfig;
import java.util.List;

/* loaded from: classes36.dex */
public final class SmartLoudnessPredictConfig extends SmartSceneConfig {

    @SerializedName("trigger_event_type")
    public List<String> a;

    @SerializedName("params_name")
    public final String b;

    @SerializedName("advanced_num")
    public final int c;

    @SerializedName("result_num")
    public final int d;

    @SerializedName("task_name_list")
    public final List<String> e;

    public final int LIZ() {
        return this.c;
    }

    public final String getParamsName() {
        return this.b;
    }

    public final int getResultNum() {
        return this.d;
    }

    public final List<String> getTaskNameList() {
        return this.e;
    }

    public final List<String> getTriggerEventType() {
        return this.a;
    }

    @Override // com.ss.android.ugc.aweme.ml.infra.SmartSceneConfig
    public final String toString() {
        return super.toString();
    }

    public SmartLoudnessPredictConfig() {
        setScene("smart_loudness_predict");
        this.outType = "multi_task";
        this.b = "target_aweme_list";
        this.c = 1;
        this.d = 1;
    }
}
