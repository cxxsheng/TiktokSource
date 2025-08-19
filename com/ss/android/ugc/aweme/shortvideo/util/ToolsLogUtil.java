package com.ss.android.ugc.aweme.shortvideo.util;

import X.C530450KkS;
import com.ss.android.ugc.aweme.log.ToolsLogBusiness;
import com.ss.android.ugc.aweme.log.ToolsLogService;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS348S0000000_50;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class ToolsLogUtil {
    public static final ToolsLogUtil LIZ = new ToolsLogUtil();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS348S0000000_50.get$arr$(458));

    public static ToolsLogService LIZJ() {
        return (ToolsLogService) LIZIZ.getValue();
    }

    @Deprecated(message = "this method is deprecated, use new method")
    @JvmStatic
    public static final void LIZ(String str) {
        LIZ.getClass();
        LIZJ().LIZ(C530450KkS.LIZIZ, str);
    }

    @Deprecated(message = "this method is deprecated, use new method")
    @JvmStatic
    public static final void LIZIZ(String str) {
        LIZ.getClass();
        LIZJ().LIZIZ(C530450KkS.LIZIZ, str);
    }

    @Deprecated(message = "this method is deprecated, use new method")
    @JvmStatic
    public static final void LIZLLL(String str) {
        LIZ.getClass();
        LIZJ().LIZJ(C530450KkS.LIZIZ, str);
    }

    @JvmStatic
    public static final void d(ToolsLogBusiness logBusiness, String str) {
        Intrinsics.checkNotNullParameter(logBusiness, "logBusiness");
        LIZ.getClass();
        LIZJ().LIZ(logBusiness, str);
    }

    @JvmStatic
    public static final void e(ToolsLogBusiness logBusiness, String str) {
        Intrinsics.checkNotNullParameter(logBusiness, "logBusiness");
        LIZ.getClass();
        LIZJ().LIZIZ(logBusiness, str);
    }

    @JvmStatic
    public static final void i(ToolsLogBusiness logBusiness, String str) {
        Intrinsics.checkNotNullParameter(logBusiness, "logBusiness");
        LIZ.getClass();
        LIZJ().LIZJ(logBusiness, str);
    }

    @JvmStatic
    public static final void w(ToolsLogBusiness logBusiness, String str) {
        Intrinsics.checkNotNullParameter(logBusiness, "logBusiness");
        LIZ.getClass();
        LIZJ().LIZLLL(logBusiness, str);
    }

    @JvmStatic
    public static final void e(ToolsLogBusiness logBusiness, Throwable th) {
        Intrinsics.checkNotNullParameter(logBusiness, "logBusiness");
        LIZ.getClass();
        LIZJ().LJIIIZ(logBusiness, th);
    }

    @JvmStatic
    public static final void d(ToolsLogBusiness logBusiness, String subTag, String str) {
        Intrinsics.checkNotNullParameter(logBusiness, "logBusiness");
        Intrinsics.checkNotNullParameter(subTag, "subTag");
        LIZ.getClass();
        LIZJ().LJFF(logBusiness, subTag, str);
    }

    @JvmStatic
    public static final void i(ToolsLogBusiness logBusiness, String subTag, String str) {
        Intrinsics.checkNotNullParameter(logBusiness, "logBusiness");
        Intrinsics.checkNotNullParameter(subTag, "subTag");
        LIZ.getClass();
        LIZJ().LJII(logBusiness, subTag, str);
    }

    @JvmStatic
    public static final void w(ToolsLogBusiness logBusiness, String subTag, String str) {
        Intrinsics.checkNotNullParameter(logBusiness, "logBusiness");
        Intrinsics.checkNotNullParameter(subTag, "subTag");
        LIZ.getClass();
        LIZJ().LJIIIIZZ(logBusiness, subTag, str);
    }

    @JvmStatic
    public static final void e(ToolsLogBusiness logBusiness, String subTag, Throwable th) {
        Intrinsics.checkNotNullParameter(logBusiness, "logBusiness");
        Intrinsics.checkNotNullParameter(subTag, "subTag");
        LIZ.getClass();
        LIZJ().LJ(logBusiness, subTag, th);
    }

    @JvmStatic
    public static final void e(ToolsLogBusiness logBusiness, String subTag, String str) {
        Intrinsics.checkNotNullParameter(logBusiness, "logBusiness");
        Intrinsics.checkNotNullParameter(subTag, "subTag");
        LIZ.getClass();
        LIZJ().LJI(logBusiness, subTag, str);
    }
}
