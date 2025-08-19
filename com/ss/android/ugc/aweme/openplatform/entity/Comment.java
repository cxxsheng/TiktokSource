package com.ss.android.ugc.aweme.openplatform.entity;

import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes47.dex */
public final class Comment {

    @SerializedName(UGCMonitor.EVENT_COMMENT)
    public final String comment;

    @SerializedName("comment_id")
    public final String commentId;

    @SerializedName("scopes")
    public final String[] scopes;

    @SerializedName("show_comment_message")
    public final String showCommentMessage;

    @SerializedName("show_comment_status")
    public final Integer showCommentStatus;

    public final String getComment() {
        return this.comment;
    }

    public final String getCommentId() {
        return this.commentId;
    }

    public final String[] getScopes() {
        return this.scopes;
    }

    public final String getShowCommentMessage() {
        return this.showCommentMessage;
    }

    public final Integer getShowCommentStatus() {
        return this.showCommentStatus;
    }
}
