package com.ss.android.ugc.aweme.ml.impl.mtcf;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.ml.infra.SmartSceneConfig;

/* loaded from: classes36.dex */
public final class SmartMultiTaskConfig extends SmartSceneConfig {

    @SerializedName("group_name")
    public final String groupName;

    @SerializedName("params_name")
    public final String paramsName;

    @SerializedName("result_num")
    public final int resultNum;

    public final String getGroupName() {
        return this.groupName;
    }

    public final String getParamsName() {
        return this.paramsName;
    }

    public final int getResultNum() {
        return this.resultNum;
    }

    @Override // com.ss.android.ugc.aweme.ml.infra.SmartSceneConfig
    public String toString() {
        return super.toString();
    }

    public SmartMultiTaskConfig() {
        setScene("smart_multi_task_joint");
        this.outType = "multi_task";
        this.paramsName = "target_aweme_list";
        this.resultNum = 1;
        this.groupName = "play_time_bucket";
    }
}
