package com.bytedance.kmp.live.ug.livetab.skylight.util;

import com.bytedance.kmp.live.util.LiveKMPWrapperKt;
import kotlin.jvm.internal.ALambdaS106S1000000_8;
import kotlin.jvm.internal.ALambdaS184S1100000_8;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class OperationPageALogger {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(Throwable th) {
        LiveKMPWrapperKt.LIZ(new ALambdaS184S1100000_8("transitionState error", th, 3));
    }

    public static void LIZIZ(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        LiveKMPWrapperKt.LIZ(new ALambdaS106S1000000_8(msg, 3));
    }
}
