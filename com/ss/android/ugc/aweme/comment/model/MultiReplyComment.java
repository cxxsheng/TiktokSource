package com.ss.android.ugc.aweme.comment.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class MultiReplyComment {

    @SerializedName("code")
    public final Integer code;

    @SerializedName(UGCMonitor.EVENT_COMMENT)
    public final Comment comment;
    public String fakeCid;

    @SerializedName("reply_to_comment_id")
    public final String replyToCommentId;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MultiReplyComment)) {
            return false;
        }
        MultiReplyComment multiReplyComment = (MultiReplyComment) obj;
        return Intrinsics.areEqual(this.replyToCommentId, multiReplyComment.replyToCommentId) && Intrinsics.areEqual(this.code, multiReplyComment.code) && Intrinsics.areEqual(this.comment, multiReplyComment.comment) && Intrinsics.areEqual(this.fakeCid, multiReplyComment.fakeCid);
    }

    public final int hashCode() {
        String str = this.replyToCommentId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.code;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Comment comment = this.comment;
        int iHashCode3 = (iHashCode2 + (comment == null ? 0 : comment.hashCode())) * 31;
        String str2 = this.fakeCid;
        return iHashCode3 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MultiReplyComment(replyToCommentId=");
        sb.append(this.replyToCommentId);
        sb.append(", code=");
        sb.append(this.code);
        sb.append(", comment=");
        sb.append(this.comment);
        sb.append(", fakeCid=");
        sb.append(this.fakeCid);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Comment LIZ() {
        return this.comment;
    }

    public final String LIZIZ() {
        return this.fakeCid;
    }

    public final String LIZJ() {
        return this.replyToCommentId;
    }

    public MultiReplyComment() {
        this(null, null, null, "");
    }

    public final void LIZLLL(String str) {
        this.fakeCid = str;
    }

    public MultiReplyComment(String str, Integer num, Comment comment, String str2) {
        this.replyToCommentId = str;
        this.code = num;
        this.comment = comment;
        this.fakeCid = str2;
    }
}
