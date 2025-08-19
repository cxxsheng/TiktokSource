package com.bytedance.locallife.aweme.groupon.guesslike.data;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes17.dex */
public final class GuessLikeUiData {

    @SerializedName("cover_area")
    public GuessLikeCoverArea coverArea;

    @SerializedName("info_area")
    public GuessLikeInfoArea infoArea;

    public final GuessLikeCoverArea getCoverArea() {
        return this.coverArea;
    }

    public final GuessLikeInfoArea getInfoArea() {
        return this.infoArea;
    }

    public final void setCoverArea(GuessLikeCoverArea guessLikeCoverArea) {
        this.coverArea = guessLikeCoverArea;
    }

    public final void setInfoArea(GuessLikeInfoArea guessLikeInfoArea) {
        this.infoArea = guessLikeInfoArea;
    }
}
