package com.ss.android.ugc.aweme.util;

import X.C1392400mEF;
import X.InterfaceC1392410mEG;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class CKBeautyLog {
    public static InterfaceC1392410mEG LIZ;
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(726));

    public static void LIZ(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        InterfaceC1392410mEG interfaceC1392410mEG = LIZ;
        if (interfaceC1392410mEG == null) {
            interfaceC1392410mEG = (C1392400mEF) LIZIZ.getValue();
        }
        interfaceC1392410mEG.d(msg);
    }

    public static void LIZIZ(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        InterfaceC1392410mEG interfaceC1392410mEG = LIZ;
        if (interfaceC1392410mEG == null) {
            interfaceC1392410mEG = (C1392400mEF) LIZIZ.getValue();
        }
        interfaceC1392410mEG.e(msg);
    }
}
