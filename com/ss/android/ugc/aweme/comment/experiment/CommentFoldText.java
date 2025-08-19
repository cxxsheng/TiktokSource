package com.ss.android.ugc.aweme.comment.experiment;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes18.dex */
public final class CommentFoldText implements Serializable {

    @SerializedName("comment_fold_text")
    public String commentFoldText = "已为你折叠疑似低质的评论";

    @SerializedName("comment_collapse_text")
    public String commentCollapseText = "以下是被折叠的评论";

    public final String getCommentCollapseText() {
        return this.commentCollapseText;
    }

    public final String getCommentFoldText() {
        return this.commentFoldText;
    }

    public final void setCommentCollapseText(String str) {
        this.commentCollapseText = str;
    }

    public final void setCommentFoldText(String str) {
        this.commentFoldText = str;
    }
}
