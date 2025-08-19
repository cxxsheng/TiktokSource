package com.bytedance.android.shopping.anchorv3.guessulike.model;

import com.bytedance.android.ec.model.api.CommerceBaseResponse;
import com.google.gson.annotations.SerializedName;
import java.util.Map;

/* loaded from: classes53.dex */
public final class GULFeedbackResponseDTO extends CommerceBaseResponse {

    @SerializedName("neg_feedback_styles")
    public final Map<String, NegFeedbackStyle> negFeedbackStyles;

    public final Map<String, NegFeedbackStyle> getNegFeedbackStyles() {
        return this.negFeedbackStyles;
    }
}
