package com.bytedance.android.shopping.commentfeed.model;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class CommentDetailParams implements Serializable {
    public long commentCursor;
    public String commentEntrance;
    public String commentId;
    public String productId;

    public final Object[] LIZ() {
        return new Object[]{this.productId, this.commentId, Long.valueOf(this.commentCursor), this.commentEntrance};
    }

    public final CommentDetailParams copy(String productId, String commentId, long j, String commentEntrance) {
        Intrinsics.checkNotNullParameter(productId, "productId");
        Intrinsics.checkNotNullParameter(commentId, "commentId");
        Intrinsics.checkNotNullParameter(commentEntrance, "commentEntrance");
        return new CommentDetailParams(productId, commentId, j, commentEntrance);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof CommentDetailParams) {
            return CheckNpe.checkEqual(((CommentDetailParams) obj).LIZ(), LIZ());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(LIZ());
    }

    public String toString() {
        return CheckNpe.toStringFormat("CommentDetailParams:%s,%s,%s,%s", LIZ());
    }

    public final long getCommentCursor() {
        return this.commentCursor;
    }

    public final String getCommentEntrance() {
        return this.commentEntrance;
    }

    public final String getCommentId() {
        return this.commentId;
    }

    public final String getProductId() {
        return this.productId;
    }

    public CommentDetailParams() {
        this("", "", 0L, "");
    }

    public final void setCommentCursor(long j) {
        this.commentCursor = j;
    }

    public final void setCommentEntrance(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.commentEntrance = str;
    }

    public final void setCommentId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.commentId = str;
    }

    public final void setProductId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.productId = str;
    }

    public CommentDetailParams(String productId, String commentId, long j, String commentEntrance) {
        Intrinsics.checkNotNullParameter(productId, "productId");
        Intrinsics.checkNotNullParameter(commentId, "commentId");
        Intrinsics.checkNotNullParameter(commentEntrance, "commentEntrance");
        this.productId = productId;
        this.commentId = commentId;
        this.commentCursor = j;
        this.commentEntrance = commentEntrance;
    }
}
