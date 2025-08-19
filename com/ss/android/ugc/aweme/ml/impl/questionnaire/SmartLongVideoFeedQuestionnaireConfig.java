package com.ss.android.ugc.aweme.ml.impl.questionnaire;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.ml.infra.SmartSceneConfig;
import java.util.List;

/* loaded from: classes36.dex */
public final class SmartLongVideoFeedQuestionnaireConfig extends SmartSceneConfig {

    @SerializedName("triggers")
    public List<String> triggers;

    @SerializedName("use_questionnaire_info")
    public boolean useQuestionnaireInfo;

    public final List<String> getTriggers() {
        return this.triggers;
    }

    public final boolean getUseQuestionnaireInfo() {
        return this.useQuestionnaireInfo;
    }

    @Override // com.ss.android.ugc.aweme.ml.infra.SmartSceneConfig
    public String toString() {
        return super.toString();
    }

    public SmartLongVideoFeedQuestionnaireConfig() {
        setScene("smart_long_video_feed_questionnaire");
        this.outType = "regression";
    }

    public final void setTriggers(List<String> list) {
        this.triggers = list;
    }

    public final void setUseQuestionnaireInfo(boolean z) {
        this.useQuestionnaireInfo = z;
    }
}
