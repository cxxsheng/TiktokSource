package com.ss.android.ugc.aweme.ml.impl.content_evaluate;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.ml.infra.SmartSceneConfig;
import java.util.List;

/* loaded from: classes36.dex */
public final class SmartContentEvaluateConfig extends SmartSceneConfig {

    @SerializedName("group_name")
    public final String groupName;

    @SerializedName("group_name_list")
    public final List<String> groupNameList;

    @SerializedName("params_name")
    public final String paramsName;

    @SerializedName("result_num")
    public final int resultNum;

    @SerializedName("run_count_gap")
    public int runCountGap;

    @SerializedName("trigger_by_default")
    public boolean triggerByDefault;

    @SerializedName("trigger_event_type")
    public List<String> triggerEventType;

    public final String getGroupName() {
        return this.groupName;
    }

    public final List<String> getGroupNameList() {
        return this.groupNameList;
    }

    public final String getParamsName() {
        return this.paramsName;
    }

    public final int getResultNum() {
        return this.resultNum;
    }

    public final int getRunCountGap() {
        return this.runCountGap;
    }

    public final boolean getTriggerByDefault() {
        return this.triggerByDefault;
    }

    public final List<String> getTriggerEventType() {
        return this.triggerEventType;
    }

    @Override // com.ss.android.ugc.aweme.ml.infra.SmartSceneConfig
    public String toString() {
        return super.toString();
    }

    public SmartContentEvaluateConfig() {
        setScene("smart_content_evaluate");
        this.outType = "multi_task";
        this.triggerByDefault = true;
        this.paramsName = "target_aweme_list";
        this.resultNum = 1;
        this.groupName = "content_score";
    }

    public final void setRunCountGap(int i) {
        this.runCountGap = i;
    }

    public final void setTriggerByDefault(boolean z) {
        this.triggerByDefault = z;
    }

    public final void setTriggerEventType(List<String> list) {
        this.triggerEventType = list;
    }
}
