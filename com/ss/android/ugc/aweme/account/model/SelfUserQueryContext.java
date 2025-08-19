package com.ss.android.ugc.aweme.account.model;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class SelfUserQueryContext {
    public final int LIZ;
    public final String LIZIZ;
    public final String LIZJ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof SelfUserQueryContext) {
            return CheckNpe.checkEqual(((SelfUserQueryContext) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SelfUserQueryContext:%s,%s,%s", LIZ());
    }

    public SelfUserQueryContext(int i, String querySource, String userId) {
        Intrinsics.checkNotNullParameter(querySource, "querySource");
        Intrinsics.checkNotNullParameter(userId, "userId");
        this.LIZ = i;
        this.LIZIZ = querySource;
        this.LIZJ = userId;
    }
}
