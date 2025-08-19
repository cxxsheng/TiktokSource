package com.ss.android.ugc.aweme.socialnotice.bean;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.comment.model.Comment;
import java.io.Serializable;

/* loaded from: classes44.dex */
public final class AdditionalComment implements Serializable {

    @SerializedName("current_comment")
    public Comment comment;

    @SerializedName("comment_unvisible")
    public int commentUnvisible;

    @SerializedName("is_reply")
    public boolean isReply;

    @SerializedName("level1_comment")
    public Comment level1Comment;

    @SerializedName("parent_id")
    public String parentId;

    public final Comment getComment() {
        return this.comment;
    }

    public final int getCommentUnvisible() {
        return this.commentUnvisible;
    }

    public final Comment getLevel1Comment() {
        return this.level1Comment;
    }

    public final String getParentId() {
        return this.parentId;
    }

    public final boolean isReply() {
        return this.isReply;
    }

    public final void setComment(Comment comment) {
        this.comment = comment;
    }

    public final void setCommentUnvisible(int i) {
        this.commentUnvisible = i;
    }

    public final void setLevel1Comment(Comment comment) {
        this.level1Comment = comment;
    }

    public final void setParentId(String str) {
        this.parentId = str;
    }

    public final void setReply(boolean z) {
        this.isReply = z;
    }
}
