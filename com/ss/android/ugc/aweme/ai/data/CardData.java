package com.ss.android.ugc.aweme.ai.data;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes45.dex */
public final class CardData {

    @SerializedName("ai_guide_info")
    public final AiGuideInfo aiGuideInfo;

    @SerializedName("ai_input_box")
    public final AiInputBox aiInputBox;

    @SerializedName("ai_sug_info")
    public final AiSugInfo aiSugInfo;

    public final AiGuideInfo getAiGuideInfo() {
        return this.aiGuideInfo;
    }

    public final AiInputBox getAiInputBox() {
        return this.aiInputBox;
    }

    public final AiSugInfo getAiSugInfo() {
        return this.aiSugInfo;
    }

    public CardData() {
        this(null, null, null);
    }

    public CardData(AiInputBox aiInputBox, AiGuideInfo aiGuideInfo, AiSugInfo aiSugInfo) {
        this.aiInputBox = aiInputBox;
        this.aiGuideInfo = aiGuideInfo;
        this.aiSugInfo = aiSugInfo;
    }
}
