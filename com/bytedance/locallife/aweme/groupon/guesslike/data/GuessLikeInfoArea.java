package com.bytedance.locallife.aweme.groupon.guesslike.data;

import X.C996440bvb;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes17.dex */
public final class GuessLikeInfoArea {

    @SerializedName("recommend_reason")
    public GuessLikeRecommendReasonArea reason;

    @SerializedName("sale_info")
    public C996440bvb saleInfo;

    @SerializedName("title_info")
    public GuessLikeTitleArea title;

    @SerializedName("user_info")
    public GuessLikeUserArea user;

    public final GuessLikeRecommendReasonArea getReason() {
        return this.reason;
    }

    public final C996440bvb getSaleInfo() {
        return this.saleInfo;
    }

    public final GuessLikeTitleArea getTitle() {
        return this.title;
    }

    public final GuessLikeUserArea getUser() {
        return this.user;
    }

    public final void setReason(GuessLikeRecommendReasonArea guessLikeRecommendReasonArea) {
        this.reason = guessLikeRecommendReasonArea;
    }

    public final void setSaleInfo(C996440bvb c996440bvb) {
        this.saleInfo = c996440bvb;
    }

    public final void setTitle(GuessLikeTitleArea guessLikeTitleArea) {
        this.title = guessLikeTitleArea;
    }

    public final void setUser(GuessLikeUserArea guessLikeUserArea) {
        this.user = guessLikeUserArea;
    }
}
