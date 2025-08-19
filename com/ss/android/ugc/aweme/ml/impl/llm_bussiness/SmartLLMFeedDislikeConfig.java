package com.ss.android.ugc.aweme.ml.impl.llm_bussiness;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.ml.infra.SmartSceneConfig;
import java.util.List;
import java.util.Map;

/* loaded from: classes36.dex */
public final class SmartLLMFeedDislikeConfig extends SmartSceneConfig {

    @SerializedName("inference_params")
    public final Map<String, String> inferenceParams;

    @SerializedName("run_sync")
    public boolean runSync;

    @SerializedName("scene_model")
    public String sceneModel;

    @SerializedName("system_prompt")
    public String systemPrompt;

    @SerializedName("trigger_event_type")
    public List<String> triggerEventType;

    @SerializedName("user_prompt")
    public String userPrompt;

    public final Map<String, String> getInferenceParams() {
        return this.inferenceParams;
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

    public final List<String> getTriggerEventType() {
        return this.triggerEventType;
    }

    public final String getUserPrompt() {
        return this.userPrompt;
    }

    @Override // com.ss.android.ugc.aweme.ml.infra.SmartSceneConfig
    public String toString() {
        return super.toString();
    }

    public SmartLLMFeedDislikeConfig() {
        setScene("smart_llm_feed_dislike");
        this.outType = "classify";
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

    public final void setTriggerEventType(List<String> list) {
        this.triggerEventType = list;
    }

    public final void setUserPrompt(String str) {
        this.userPrompt = str;
    }
}
