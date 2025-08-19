package com.ss.android.ugc.aweme.comment.model;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class CommentReplyListItem {
    public CommentReplyButtonStruct buttonStruct;
    public Comment comment;
    public List<Comment> replyComments = new ArrayList();

    public final int hashCode() {
        return super.hashCode();
    }

    public final boolean equals(Object obj) {
        Comment comment;
        if ((obj instanceof CommentReplyListItem) && (comment = this.comment) != null) {
            return Intrinsics.areEqual(comment, ((CommentReplyListItem) obj).comment);
        }
        return super.equals(obj);
    }
}
