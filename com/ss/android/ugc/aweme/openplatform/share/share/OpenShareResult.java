package com.ss.android.ugc.aweme.openplatform.share.share;

import X.C0LGG;
import com.ss.android.ugc.aweme.common.ShareContext;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS843S0100000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class OpenShareResult {
    public final int LIZ;
    public final String LIZIZ;
    public final int LIZJ;
    public final ShareContext LIZLLL;
    public final C0LGG LJ;
    public Boolean LJFF;
    public final Lazy LJI;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), this.LIZIZ, Integer.valueOf(this.LIZJ), this.LIZLLL, this.LJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof OpenShareResult) {
            return CheckNpe.checkEqual(((OpenShareResult) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("OpenShareResult:%s,%s,%s,%s,%s", LIZ());
    }

    public OpenShareResult(int i, String errMsg, int i2, ShareContext shareContext, C0LGG openShareExtra) {
        Intrinsics.checkNotNullParameter(errMsg, "errMsg");
        Intrinsics.checkNotNullParameter(shareContext, "shareContext");
        Intrinsics.checkNotNullParameter(openShareExtra, "openShareExtra");
        this.LIZ = i;
        this.LIZIZ = errMsg;
        this.LIZJ = i2;
        this.LIZLLL = shareContext;
        this.LJ = openShareExtra;
        this.LJI = LazyKt__LazyJVMKt.lazy(new ALambdaS843S0100000_12(this, 256));
    }
}
