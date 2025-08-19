package com.ss.android.ugc.aweme.discover.model.suggest;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.io.Serializable;

/* loaded from: classes20.dex */
public final class Params implements Serializable {

    @SerializedName("extra_info")
    public CommentExtraInfo extraInfo;

    @SerializedName(MiPushCommandMessage.KEY_REASON)
    public String recallSource;

    @SerializedName("image_url")
    public String wordImg;

    @SerializedName("recommend_reason")
    public String recommendReason = "";

    @SerializedName("info")
    public String engineInfo = "";

    public final String getEngineInfo() {
        return this.engineInfo;
    }

    public final CommentExtraInfo getExtraInfo() {
        return this.extraInfo;
    }

    public final String getRecallSource() {
        return this.recallSource;
    }

    public final String getRecommendReason() {
        return this.recommendReason;
    }

    public final String getWordImg() {
        return this.wordImg;
    }

    public final Params copyForStore() {
        CommentExtraInfo commentExtraInfoCopyForStore;
        Params params = new Params();
        params.wordImg = this.wordImg;
        CommentExtraInfo commentExtraInfo = this.extraInfo;
        if (commentExtraInfo != null) {
            commentExtraInfoCopyForStore = commentExtraInfo.copyForStore();
        } else {
            commentExtraInfoCopyForStore = null;
        }
        params.extraInfo = commentExtraInfoCopyForStore;
        params.recallSource = this.recallSource;
        params.engineInfo = this.engineInfo;
        return params;
    }

    public final void setEngineInfo(String str) {
        this.engineInfo = str;
    }

    public final void setExtraInfo(CommentExtraInfo commentExtraInfo) {
        this.extraInfo = commentExtraInfo;
    }

    public final void setRecallSource(String str) {
        this.recallSource = str;
    }

    public final void setRecommendReason(String str) {
        this.recommendReason = str;
    }

    public final void setWordImg(String str) {
        this.wordImg = str;
    }
}
