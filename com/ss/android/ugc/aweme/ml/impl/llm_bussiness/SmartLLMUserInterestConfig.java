package com.ss.android.ugc.aweme.ml.impl.llm_bussiness;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.ml.infra.SmartSceneConfig;
import java.util.List;
import java.util.Map;

/* loaded from: classes36.dex */
public final class SmartLLMUserInterestConfig extends SmartSceneConfig {

    @SerializedName("inference_params")
    public final Map<String, String> inferenceParams;

    @SerializedName("max_cache_vv_num")
    public int maxCacheVVNum;

    @SerializedName("run_count_vv_gap")
    public int runCountVVGap;

    @SerializedName("run_sync")
    public boolean runSync;

    @SerializedName("scene_model")
    public String sceneModel;

    @SerializedName("system_prompt")
    public String systemPrompt;

    @SerializedName("timeout_ms")
    public long timeoutMs;

    @SerializedName("trigger_event_type")
    public List<String> triggerEventType;

    @SerializedName("use_prompt_list")
    public boolean usePromptList;

    @SerializedName("use_prompt_map")
    public boolean usePromptMap;

    @SerializedName("user_prompt")
    public String userPrompt;

    public final Map<String, String> getInferenceParams() {
        return this.inferenceParams;
    }

    public final int getMaxCacheVVNum() {
        return this.maxCacheVVNum;
    }

    public final int getRunCountVVGap() {
        return this.runCountVVGap;
    }

    public final boolean getRunSync() {
        return this.runSync;
    }

    public final String getSceneModel() {
        return this.sceneModel;
    }

    public final String getSystemPrompt() {
        return this.systemPrompt;
    }

    public final long getTimeoutMs() {
        return this.timeoutMs;
    }

    public final List<String> getTriggerEventType() {
        return this.triggerEventType;
    }

    public final boolean getUsePromptList() {
        return this.usePromptList;
    }

    public final boolean getUsePromptMap() {
        return this.usePromptMap;
    }

    public final String getUserPrompt() {
        return this.userPrompt;
    }

    @Override // com.ss.android.ugc.aweme.ml.infra.SmartSceneConfig
    public String toString() {
        return super.toString();
    }

    public SmartLLMUserInterestConfig() {
        setScene("smart_llm_user_interest");
        this.outType = "classify";
        this.timeoutMs = -1L;
    }

    public final void setMaxCacheVVNum(int i) {
        this.maxCacheVVNum = i;
    }

    public final void setRunCountVVGap(int i) {
        this.runCountVVGap = i;
    }

    public final void setRunSync(boolean z) {
        this.runSync = z;
    }

    public final void setSceneModel(String str) {
        this.sceneModel = str;
    }

    public final void setSystemPrompt(String str) {
        this.systemPrompt = str;
    }

    public final void setTimeoutMs(long j) {
        this.timeoutMs = j;
    }

    public final void setTriggerEventType(List<String> list) {
        this.triggerEventType = list;
    }

    public final void setUsePromptList(boolean z) {
        this.usePromptList = z;
    }

    public final void setUsePromptMap(boolean z) {
        this.usePromptMap = z;
    }

    public final void setUserPrompt(String str) {
        this.userPrompt = str;
    }
}
