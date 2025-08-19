package com.ss.android.ugc.aweme.discover.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.comment.model.Comment;

/* loaded from: classes15.dex */
public final class MixCommentInfo {

    @SerializedName("comment_data")
    public Comment commentData;

    public final Comment LIZ() {
        return this.commentData;
    }
}
