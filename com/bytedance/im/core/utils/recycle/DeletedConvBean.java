package com.bytedance.im.core.utils.recycle;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class DeletedConvBean {
    public final String LIZ;
    public final long LIZIZ;
    public final int LIZJ;
    public final long LIZLLL;
    public final int LJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Long.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Long.valueOf(this.LIZLLL), Integer.valueOf(this.LJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof DeletedConvBean) {
            return CheckNpe.checkEqual(((DeletedConvBean) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("DeletedConvBean:%s,%s,%s,%s,%s", LIZ());
    }

    public DeletedConvBean(String conversationId, long j, int i, long j2, int i2) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        this.LIZ = conversationId;
        this.LIZIZ = j;
        this.LIZJ = i;
        this.LIZLLL = j2;
        this.LJ = i2;
    }
}
