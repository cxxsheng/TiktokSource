package com.ss.android.ugc.aweme.comment.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class MultiReplyCommentResp extends CommentResponse {

    @SerializedName("comments")
    public final List<MultiReplyComment> comments;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof MultiReplyCommentResp) && Intrinsics.areEqual(this.comments, ((MultiReplyCommentResp) obj).comments);
    }

    public final int hashCode() {
        List<MultiReplyComment> list = this.comments;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MultiReplyCommentResp(comments=");
        sb.append(this.comments);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<MultiReplyComment> getComments() {
        return this.comments;
    }

    public MultiReplyCommentResp() {
        this(null);
    }

    public MultiReplyCommentResp(List<MultiReplyComment> list) {
        this.comments = list;
    }
}
