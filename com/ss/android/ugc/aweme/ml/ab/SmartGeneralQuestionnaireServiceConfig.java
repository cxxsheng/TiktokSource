package com.ss.android.ugc.aweme.ml.ab;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.ml.infra.SmartSceneConfig;
import java.util.List;

/* loaded from: classes36.dex */
public final class SmartGeneralQuestionnaireServiceConfig extends SmartSceneConfig {

    @SerializedName("inner_in_action_name")
    public String a;

    @SerializedName("inner_exit_action_name")
    public String b;

    @SerializedName("detail_page_refer_strings")
    public List<String> c;

    @SerializedName("triggers")
    public List<String> d;

    @SerializedName("use_questionnaire_info")
    public boolean e;

    public final String LIZ() {
        return this.b;
    }

    public final String LIZIZ() {
        return this.a;
    }

    public final List<String> getTriggers() {
        return this.d;
    }

    public final boolean getUseQuestionnaireInfo() {
        return this.e;
    }

    @Override // com.ss.android.ugc.aweme.ml.infra.SmartSceneConfig
    public final String toString() {
        return super.toString();
    }

    public SmartGeneralQuestionnaireServiceConfig() {
        setScene("smart_general_questionnaire");
        this.outType = "regression";
    }
}
