package com.bytedance.locallife.aweme.groupon.guesslike.data;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes17.dex */
public final class GuessLikeCardData {

    @SerializedName("biz_data")
    public GuessLikeBizData bizData;

    @SerializedName("control_info")
    public GuessLikeControlInfo controlInfo;

    @SerializedName("jump_url")
    public String jumpUrl;

    @SerializedName("ui_data")
    public GuessLikeUiData uiData;

    public final GuessLikeBizData getBizData() {
        return this.bizData;
    }

    public final GuessLikeControlInfo getControlInfo() {
        return this.controlInfo;
    }

    public final String getJumpUrl() {
        return this.jumpUrl;
    }

    public final GuessLikeUiData getUiData() {
        return this.uiData;
    }

    public final void setBizData(GuessLikeBizData guessLikeBizData) {
        this.bizData = guessLikeBizData;
    }

    public final void setControlInfo(GuessLikeControlInfo guessLikeControlInfo) {
        this.controlInfo = guessLikeControlInfo;
    }

    public final void setJumpUrl(String str) {
        this.jumpUrl = str;
    }

    public final void setUiData(GuessLikeUiData guessLikeUiData) {
        this.uiData = guessLikeUiData;
    }
}
