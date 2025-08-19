package com.bytedance.ies.ugc.nunki.impl.monitor;

import X.C818850VxY;
import X.InterfaceC20170513pM;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class NunkiLog {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(80));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(79));

    @JvmStatic
    public static final void LIZIZ(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (C818850VxY.LIZ.LJII) {
            ((InterfaceC20170513pM) LIZ.getValue()).e(msg);
        }
    }

    @JvmStatic
    public static final void LIZ(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (C818850VxY.LIZ.LJII && ((Boolean) LIZIZ.getValue()).booleanValue()) {
            ((InterfaceC20170513pM) LIZ.getValue()).d(msg);
        }
    }
}
