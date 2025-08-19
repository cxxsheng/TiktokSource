package com.ss.android.ecom.pigeon.base.utils;

import android.os.Handler;
import com.ss.android.ugc.bytex.async.stack.AsyncStackHandler;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class ThreadUtilsKt {
    public static void LIZIZ(Runnable runnable) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        Lazy lazy = ThreadUtils.LIZ;
        if (ThreadUtils.LIZ()) {
            runnable.run();
        } else {
            AsyncStackHandler.postAtFrontOfQueue((Handler) ThreadUtils.LIZ.getValue(), runnable);
        }
    }

    public static final void LIZ(Runnable runnable, boolean z) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        Lazy lazy = ThreadUtils.LIZ;
        if (z && ThreadUtils.LIZ()) {
            runnable.run();
        } else {
            ((Handler) ThreadUtils.LIZ.getValue()).post(runnable);
        }
    }

    public static void runOnUIThread$default(Runnable runnable, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = true;
        }
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        LIZ(runnable, z);
    }
}
