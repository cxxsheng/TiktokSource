package com.bytedance.pia.core.utils;

import X.C19869612hv;
import android.os.Handler;
import android.os.Looper;
import com.bytedance.pia.core.setting.Settings;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS306S0000000_10;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.AFLambdaS339S0000000_41;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class ThreadUtil {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS339S0000000_41.get$arr$(73));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS339S0000000_41.get$arr$(72));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(129));
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(128));
    public static final Lazy LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS306S0000000_10.get$arr$(93));

    public static Handler LIZ() {
        return (Handler) LIZJ.getValue();
    }

    @JvmStatic
    public static final void LIZIZ(Runnable runnable) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        Lazy lazy = LJ;
        if (Intrinsics.areEqual(((Handler) lazy.getValue()).getLooper(), Looper.myLooper())) {
            runnable.run();
        } else {
            ((Handler) lazy.getValue()).post(runnable);
        }
    }

    @JvmStatic
    public static final void LIZJ(Runnable runnable) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        if (Intrinsics.areEqual(LIZ().getLooper(), Looper.myLooper())) {
            runnable.run();
        } else {
            LIZ().post(runnable);
        }
    }

    @JvmStatic
    public static final void LIZLLL(Runnable runnable) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        Lazy<Settings> lazy = Settings.LJJIII;
        if (C19869612hv.LIZJ()) {
            Lazy lazy2 = LIZLLL;
            if (Intrinsics.areEqual(((Handler) lazy2.getValue()).getLooper(), Looper.myLooper())) {
                runnable.run();
                return;
            } else {
                ((Handler) lazy2.getValue()).post(runnable);
                return;
            }
        }
        LIZJ(runnable);
    }
}
