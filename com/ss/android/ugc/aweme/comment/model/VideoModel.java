package com.ss.android.ugc.aweme.comment.model;

import com.ss.android.ugc.aweme.base.model.UrlModel;

/* loaded from: classes5.dex */
public final class VideoModel extends UrlModel {
    public CommentVideoModel commentVideoModel;
    public String coverPath;
    public long duration;

    public final CommentVideoModel getCommentVideoModel() {
        return this.commentVideoModel;
    }

    public final String getCoverPath() {
        return this.coverPath;
    }

    public final long getDuration() {
        return this.duration;
    }

    public final void setCommentVideoModel(CommentVideoModel commentVideoModel) {
        this.commentVideoModel = commentVideoModel;
    }

    public final void setCoverPath(String str) {
        this.coverPath = str;
    }

    public final void setDuration(long j) {
        this.duration = j;
    }
}
