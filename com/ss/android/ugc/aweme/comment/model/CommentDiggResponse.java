package com.ss.android.ugc.aweme.comment.model;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes18.dex */
public final class CommentDiggResponse extends BaseCommentResponse {
    public String cid;

    @SerializedName("intention")
    public final CommentIntentionStruct commentIntentionStruct;

    @SerializedName("display_guiding_reply_box")
    public final Boolean isDisplayReplyGuideBox;

    public final CommentIntentionStruct LJJLIIIJLLLLLLLZ() {
        return this.commentIntentionStruct;
    }

    public final Boolean LJJLIIJ() {
        return this.isDisplayReplyGuideBox;
    }

    public final String getCid() {
        return this.cid;
    }

    public final void setCid(String str) {
        this.cid = str;
    }
}
