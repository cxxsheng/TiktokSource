package com.ss.android.ugc.aweme.im.sdk.share;

import X.C568800MCl;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class ShareStyle {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(722));
    public static int LIZIZ = -1;
    public static volatile boolean LIZJ;

    @JvmStatic
    public static final int LIZIZ() {
        if (LIZIZ != -1 && C568800MCl.LJ()) {
            return LIZIZ;
        }
        return 0;
    }

    @JvmStatic
    public static final synchronized void LIZ(Runnable task) {
        Intrinsics.checkNotNullParameter(task, "task");
        if (LIZJ && LIZIZ == -1 && C568800MCl.LJ()) {
            ((List) LIZ.getValue()).add(task);
        } else {
            task.run();
        }
    }

    @JvmStatic
    public static final synchronized void LIZJ(boolean z) {
        LIZIZ = z ? 1 : 0;
        LIZJ = false;
        Iterator it = ((List) LIZ.getValue()).iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
        ((List) LIZ.getValue()).clear();
    }
}
