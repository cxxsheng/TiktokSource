package com.ss.android.ugc.aweme.commerce.sdk.feed.videotomall;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes17.dex */
public final class PitayaAlgInfo implements Serializable {

    @SerializedName("click_product_ids")
    public final List<String> clickProductIds;

    @SerializedName("comment_buz_intention_score")
    public final Double commentBuzIntentionScore;

    @SerializedName("should_wait_comment_close")
    public final Boolean shouldWaitCommentClose;

    @SerializedName("submit_order")
    public final Boolean submitOrder;

    public final List<String> getClickProductIds() {
        return this.clickProductIds;
    }

    public final Double getCommentBuzIntentionScore() {
        return this.commentBuzIntentionScore;
    }

    public final Boolean getShouldWaitCommentClose() {
        return this.shouldWaitCommentClose;
    }

    public final Boolean getSubmitOrder() {
        return this.submitOrder;
    }
}
