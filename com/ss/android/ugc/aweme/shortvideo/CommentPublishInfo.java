package com.ss.android.ugc.aweme.shortvideo;

import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.comment.model.Comment;
import java.io.Serializable;

/* loaded from: classes11.dex */
public final class CommentPublishInfo implements Serializable {

    @SerializedName(UGCMonitor.EVENT_COMMENT)
    public Comment comment;

    public final Comment getComment() {
        return this.comment;
    }

    public final void setComment(Comment comment) {
        this.comment = comment;
    }
}
