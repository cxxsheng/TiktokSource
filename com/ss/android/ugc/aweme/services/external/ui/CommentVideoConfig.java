package com.ss.android.ugc.aweme.services.external.ui;

import com.ss.android.ugc.aweme.comment.model.CommentSelfPublishModel;
import com.ss.android.ugc.aweme.comment.model.CommentVideoModel;
import java.io.Serializable;

/* loaded from: classes5.dex */
public final class CommentVideoConfig implements Serializable {
    public CommentSelfPublishModel commentSelfPublishModel;
    public CommentVideoModel commentVideoModel;

    public final CommentSelfPublishModel getCommentSelfPublishModel() {
        return this.commentSelfPublishModel;
    }

    public final CommentVideoModel getCommentVideoModel() {
        return this.commentVideoModel;
    }

    public final void setCommentSelfPublishModel(CommentSelfPublishModel commentSelfPublishModel) {
        this.commentSelfPublishModel = commentSelfPublishModel;
    }

    public final void setCommentVideoModel(CommentVideoModel commentVideoModel) {
        this.commentVideoModel = commentVideoModel;
    }
}
