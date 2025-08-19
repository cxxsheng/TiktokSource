package com.bytedance.android.shopping.mall.feed.help;

import X.C586130Ms4;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;

/* loaded from: classes7.dex */
public final class ECMallGulRefresh {
    public static final Lazy<C586130Ms4> LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(245));
    public final boolean LIZ;
    public final Long LIZIZ;
    public int LIZLLL;
    public final Object LIZJ = new Object();
    public String LJ = "init";

    public static final class Companion {
    }

    public final void LIZIZ() {
        synchronized (this.LIZJ) {
            this.LJ = "init";
        }
    }

    public final void LIZJ() {
        synchronized (this.LIZJ) {
            this.LJ = "finish";
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LIZ() {
        /*
            r3 = this;
            java.lang.Object r2 = r3.LIZJ
            monitor-enter(r2)
            java.lang.String r1 = r3.LJ     // Catch: java.lang.Throwable -> L1c
            java.lang.String r0 = "init"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)     // Catch: java.lang.Throwable -> L1c
            if (r0 != 0) goto L19
            java.lang.String r1 = r3.LJ     // Catch: java.lang.Throwable -> L1c
            java.lang.String r0 = "finish"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)     // Catch: java.lang.Throwable -> L1c
            if (r0 != 0) goto L19
            r0 = 0
            goto L1a
        L19:
            r0 = 1
        L1a:
            monitor-exit(r2)
            return r0
        L1c:
            r0 = move-exception
            monitor-exit(r2)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.mall.feed.help.ECMallGulRefresh.LIZ():boolean");
    }

    public ECMallGulRefresh(boolean z, Long l) {
        this.LIZ = z;
        this.LIZIZ = l;
    }
}
