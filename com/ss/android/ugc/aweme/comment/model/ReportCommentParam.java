package com.ss.android.ugc.aweme.comment.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class ReportCommentParam {
    public final Aweme aweme;
    public final Comment comment;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ReportCommentParam)) {
            return false;
        }
        ReportCommentParam reportCommentParam = (ReportCommentParam) obj;
        return Intrinsics.areEqual(this.comment, reportCommentParam.comment) && Intrinsics.areEqual(this.aweme, reportCommentParam.aweme);
    }

    public final int hashCode() {
        Comment comment = this.comment;
        int iHashCode = (comment == null ? 0 : comment.hashCode()) * 31;
        Aweme aweme = this.aweme;
        return iHashCode + (aweme != null ? aweme.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ReportCommentParam(comment=");
        sb.append(this.comment);
        sb.append(", aweme=");
        sb.append(this.aweme);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Aweme LIZ() {
        return this.aweme;
    }

    public final Comment LIZIZ() {
        return this.comment;
    }

    public ReportCommentParam(Aweme aweme, Comment comment) {
        this.comment = comment;
        this.aweme = aweme;
    }
}
