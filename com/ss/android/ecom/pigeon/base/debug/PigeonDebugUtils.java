package com.ss.android.ecom.pigeon.base.debug;

import X.InterfaceC1100100ecn;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class PigeonDebugUtils {
    public static final /* synthetic */ int LIZ = 0;

    public static final class PigeonError extends Throwable {
        public PigeonError(String str) {
            super(str);
        }
    }

    public static void LIZIZ(InterfaceC1100100ecn context, Throwable th) {
        Intrinsics.checkNotNullParameter(context, "context");
        IPigeonDebugDepend iPigeonDebugDependEd1 = context.Ed1();
        if (iPigeonDebugDependEd1 != null) {
            iPigeonDebugDependEd1.throwOnDebug("ReportChainError", null, th);
        }
    }

    public static void LIZ(InterfaceC1100100ecn context, String str, String str2) {
        Intrinsics.checkNotNullParameter(context, "context");
        IPigeonDebugDepend iPigeonDebugDependEd1 = context.Ed1();
        if (iPigeonDebugDependEd1 != null) {
            iPigeonDebugDependEd1.throwOnDebug(str, str2, new PigeonError(str));
        }
    }
}
