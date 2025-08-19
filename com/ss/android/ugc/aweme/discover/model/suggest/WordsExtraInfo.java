package com.ss.android.ugc.aweme.discover.model.suggest;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes15.dex */
public final class WordsExtraInfo {

    @SerializedName("src_comment_id")
    public final String commentId;

    @SerializedName("empty_reason")
    public final String emptyReason;

    @SerializedName("feedback_url")
    public final String feedBackUrl;

    @SerializedName("src_group_id")
    public final String groupId;

    @SerializedName("hide_words")
    public final String hideWords;

    @SerializedName("msg")
    public final String msg;

    @SerializedName("random_words")
    public final String randomWords;

    @SerializedName("vir_impression_extra_info")
    public final String virImpressionExtraInfo;

    @SerializedName("request_count")
    public final String requestCount = "";

    @SerializedName("mask_type")
    public final String maskType = "";

    @SerializedName("impr_extra")
    public final String imprExtra = "";

    public final String getCommentId() {
        return this.commentId;
    }

    public final String getEmptyReason() {
        return this.emptyReason;
    }

    public final String getFeedBackUrl() {
        return this.feedBackUrl;
    }

    public final String getGroupId() {
        return this.groupId;
    }

    public final String getHideWords() {
        return this.hideWords;
    }

    public final String getImprExtra() {
        return this.imprExtra;
    }

    public final String getMaskType() {
        return this.maskType;
    }

    public final String getMsg() {
        return this.msg;
    }

    public final String getRandomWords() {
        return this.randomWords;
    }

    public final String getRequestCount() {
        return this.requestCount;
    }

    public final String getVirImpressionExtraInfo() {
        return this.virImpressionExtraInfo;
    }
}
