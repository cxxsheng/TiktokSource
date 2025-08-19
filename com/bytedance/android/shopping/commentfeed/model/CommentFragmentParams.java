package com.bytedance.android.shopping.commentfeed.model;

import com.bytedance.android.ec.model.response.PromotionProductCommentDTO;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class CommentFragmentParams implements Serializable {
    public final PromotionProductCommentDTO comment;
    public final int curIndex;

    public final Object[] LIZ() {
        return new Object[]{this.comment, Integer.valueOf(this.curIndex)};
    }

    public final CommentFragmentParams copy(PromotionProductCommentDTO comment, int i) {
        Intrinsics.checkNotNullParameter(comment, "comment");
        return new CommentFragmentParams(comment, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof CommentFragmentParams) {
            return CheckNpe.checkEqual(((CommentFragmentParams) obj).LIZ(), LIZ());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(LIZ());
    }

    public String toString() {
        return CheckNpe.toStringFormat("CommentFragmentParams:%s,%s", LIZ());
    }

    public final PromotionProductCommentDTO getComment() {
        return this.comment;
    }

    public final int getCurIndex() {
        return this.curIndex;
    }

    public CommentFragmentParams(PromotionProductCommentDTO comment, int i) {
        Intrinsics.checkNotNullParameter(comment, "comment");
        this.comment = comment;
        this.curIndex = i;
    }
}
