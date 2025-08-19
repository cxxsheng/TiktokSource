package com.ss.android.ugc.aweme.comment.param;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes18.dex */
public final class SlidesDetailCommentParams implements Cloneable, Serializable {
    public final int emptyStatusViewHeight;
    public final boolean isSlidesDetail;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.isSlidesDetail), Integer.valueOf(this.emptyStatusViewHeight)};
    }

    public final SlidesDetailCommentParams copy(boolean z, int i) {
        return new SlidesDetailCommentParams(z, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof SlidesDetailCommentParams) {
            return CheckNpe.checkEqual(((SlidesDetailCommentParams) obj).LIZ(), LIZ());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(LIZ());
    }

    public String toString() {
        return CheckNpe.toStringFormat("SlidesDetailCommentParams:%s,%s", LIZ());
    }

    public final int getEmptyStatusViewHeight() {
        return this.emptyStatusViewHeight;
    }

    public final boolean isSlidesDetail() {
        return this.isSlidesDetail;
    }

    public Object clone() {
        return super.clone();
    }

    public SlidesDetailCommentParams(boolean z, int i) {
        this.isSlidesDetail = z;
        this.emptyStatusViewHeight = i;
    }
}
