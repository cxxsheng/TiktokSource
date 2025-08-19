package com.ss.android.ugc.aweme.comment.event;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes17.dex */
public final class CommentPageStateEvent {
    public final int LIZ;
    public final int LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof CommentPageStateEvent) {
            return CheckNpe.checkEqual(((CommentPageStateEvent) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CommentPageStateEvent:%s,%s", LIZ());
    }

    public CommentPageStateEvent(int i, int i2) {
        this.LIZ = i;
        this.LIZIZ = i2;
    }
}
