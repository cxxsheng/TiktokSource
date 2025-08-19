package com.bytedance.locallife.aweme.groupon.guesslike.data;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/* loaded from: classes17.dex */
public final class GuessLikeRecommendReasonArea {

    @SerializedName("tags")
    public List<GuessLikeBottomTagArea> tags;

    public final List<GuessLikeBottomTagArea> getTags() {
        return this.tags;
    }

    public final void setTags(List<GuessLikeBottomTagArea> list) {
        this.tags = list;
    }
}
