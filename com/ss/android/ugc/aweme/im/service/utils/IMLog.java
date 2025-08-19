package com.ss.android.ugc.aweme.im.service.utils;

import X.InterfaceC1750510vXq;
import android.util.Log;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.ReplaceWith;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;
import kotlin.jvm.internal.Intrinsics;

@Deprecated(message = "弃用，建议使用IMLog2", replaceWith = @ReplaceWith(expression = "IMLog2", imports = {}))
/* loaded from: classes29.dex */
public final class IMLog {
    public static final IMLog LIZ = new IMLog();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(714));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(713));

    @JvmStatic
    public static final void LIZ(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
    }

    @JvmStatic
    public static final void LIZIZ(String tag, String msg) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
    }

    public static InterfaceC1750510vXq LJ() {
        return (InterfaceC1750510vXq) LIZJ.getValue();
    }

    public static boolean LJFF() {
        return ((Boolean) LIZIZ.getValue()).booleanValue();
    }

    @JvmStatic
    public static final void LIZJ(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        LIZ.getClass();
        if (LJFF()) {
            LJ().log(6, "ImLog", msg);
        }
    }

    @JvmStatic
    public static final void LJI(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("msg2 - ");
        sb.append(msg);
        LIZ(StringBuilderCache.release(sb));
    }

    @JvmStatic
    public static final void LJII(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("msg2 - ");
        sb.append(msg);
        i(StringBuilderCache.release(sb));
    }

    @JvmStatic
    public static final void i(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        LIZ.getClass();
        if (LJFF()) {
            LJ().log(4, "ImLog", msg);
        }
    }

    @JvmStatic
    public static final void e(Throwable t2) {
        Intrinsics.checkNotNullParameter(t2, "t");
        LIZ.getClass();
        if (LJFF()) {
            LJ().LIZ(t2);
        }
    }

    @JvmStatic
    public static final void e(String tag, String msg) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        LIZ.getClass();
        if (LJFF()) {
            LJ().log(6, tag, msg);
        }
    }

    @JvmStatic
    public static final void i(String tag, String msg) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        LIZ.getClass();
        if (LJFF()) {
            LJ().log(4, tag, msg);
        }
    }

    @JvmStatic
    public static final void e(String tag, Throwable t2) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(t2, "t");
        LIZ.getClass();
        if (LJFF()) {
            InterfaceC1750510vXq interfaceC1750510vXqLJ = LJ();
            String stackTraceString = Log.getStackTraceString(t2);
            Intrinsics.checkNotNullExpressionValue(stackTraceString, "getStackTraceString(...)");
            interfaceC1750510vXqLJ.log(6, tag, stackTraceString);
        }
    }

    @JvmStatic
    public static final void LIZLLL(String tag, String msg, Throwable t2) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(t2, "t");
        LIZ.getClass();
        if (LJFF()) {
            InterfaceC1750510vXq interfaceC1750510vXqLJ = LJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(msg);
            sb.append(": ");
            sb.append(Log.getStackTraceString(t2));
            interfaceC1750510vXqLJ.log(6, tag, StringBuilderCache.release(sb));
        }
    }
}
