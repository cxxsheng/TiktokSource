package com.ss.android.ugc.aweme.ml.impl.content_evaluate;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.ml.infra.SmartSceneConfig;
import java.util.List;

/* loaded from: classes36.dex */
public final class SmartCloudScoreBiasEvaluateConfig extends SmartSceneConfig {

    @SerializedName("max_feed_evaluate_gap")
    public final int maxFeedEvaluateGap;

    @SerializedName("model_based_trigger_type")
    public List<Integer> modelBasedTriggerType;

    @SerializedName("params_name")
    public final String paramsName;

    @SerializedName("predict_target_type")
    public final int predictTargetType;

    @SerializedName("result_num")
    public final int resultNum;

    @SerializedName("rule_based_feed_count")
    public final int ruleBasedFeedCount;

    @SerializedName("rule_based_threshold")
    public final float ruleBasedThreshold;

    @SerializedName("rule_based_trigger_type")
    public List<Integer> ruleBasedTriggerType;

    @SerializedName("rule_task_name_config_list")
    public final List<String> ruleTaskNameConfigList;

    @SerializedName("run_count_vv_gap")
    public int runCountVVGap;

    @SerializedName("run_sync")
    public int runSync;

    @SerializedName("task_name_list")
    public final List<String> taskNameList;

    @SerializedName("trigger_by_first_frame")
    public int triggerByFirstFrame;

    @SerializedName("trigger_by_load_more_back")
    public int triggerByLoadMoreBack;

    @SerializedName("trigger_by_request_session_end")
    public int triggerByRequestSessionEnd;

    @SerializedName("trigger_event_type")
    public List<String> triggerEventType;

    public final int getMaxFeedEvaluateGap() {
        return this.maxFeedEvaluateGap;
    }

    public final List<Integer> getModelBasedTriggerType() {
        return this.modelBasedTriggerType;
    }

    public final String getParamsName() {
        return this.paramsName;
    }

    public final int getPredictTargetType() {
        return this.predictTargetType;
    }

    public final int getResultNum() {
        return this.resultNum;
    }

    public final int getRuleBasedFeedCount() {
        return this.ruleBasedFeedCount;
    }

    public final float getRuleBasedThreshold() {
        return this.ruleBasedThreshold;
    }

    public final List<Integer> getRuleBasedTriggerType() {
        return this.ruleBasedTriggerType;
    }

    public final List<String> getRuleTaskNameConfigList() {
        return this.ruleTaskNameConfigList;
    }

    public final int getRunCountVVGap() {
        return this.runCountVVGap;
    }

    public final int getRunSync() {
        return this.runSync;
    }

    public final List<String> getTaskNameList() {
        return this.taskNameList;
    }

    public final int getTriggerByFirstFrame() {
        return this.triggerByFirstFrame;
    }

    public final int getTriggerByLoadMoreBack() {
        return this.triggerByLoadMoreBack;
    }

    public final int getTriggerByRequestSessionEnd() {
        return this.triggerByRequestSessionEnd;
    }

    public final List<String> getTriggerEventType() {
        return this.triggerEventType;
    }

    @Override // com.ss.android.ugc.aweme.ml.infra.SmartSceneConfig
    public String toString() {
        return super.toString();
    }

    public SmartCloudScoreBiasEvaluateConfig() {
        setScene("smart_cloud_score_bias_evaluate");
        this.outType = "multi_task";
        this.paramsName = "target_aweme_list";
        this.maxFeedEvaluateGap = -1;
        this.resultNum = 1;
        this.ruleBasedThreshold = 0.5f;
    }

    public final void setModelBasedTriggerType(List<Integer> list) {
        this.modelBasedTriggerType = list;
    }

    public final void setRuleBasedTriggerType(List<Integer> list) {
        this.ruleBasedTriggerType = list;
    }

    public final void setRunCountVVGap(int i) {
        this.runCountVVGap = i;
    }

    public final void setRunSync(int i) {
        this.runSync = i;
    }

    public final void setTriggerByFirstFrame(int i) {
        this.triggerByFirstFrame = i;
    }

    public final void setTriggerByLoadMoreBack(int i) {
        this.triggerByLoadMoreBack = i;
    }

    public final void setTriggerByRequestSessionEnd(int i) {
        this.triggerByRequestSessionEnd = i;
    }

    public final void setTriggerEventType(List<String> list) {
        this.triggerEventType = list;
    }
}
