package com.ss.android.ugc.aweme.comment.model;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes18.dex */
public final class DeleteCommentResponse extends BaseCommentResponse {
    public String cid;

    @SerializedName("control_comment_check")
    public final Boolean controlCommentCheck;

    @SerializedName("user_guide")
    public final CommentGuideInfo userGuide;

    public final Boolean LJJLIIIJLLLLLLLZ() {
        return this.controlCommentCheck;
    }

    public final CommentGuideInfo LJJLIIJ() {
        return this.userGuide;
    }

    public final String getCid() {
        return this.cid;
    }

    public final void setCid(String str) {
        this.cid = str;
    }
}
