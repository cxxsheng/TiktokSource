package com.ss.android.ugc.aweme.adaptation.singlecreation.utils;

import X.C2274131Dt2;
import X.InterfaceC2274141Dt3;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS347S0000000_49;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class SCLogger {
    public static InterfaceC2274141Dt3 LIZ;
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS347S0000000_49.get$arr$(72));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS347S0000000_49.get$arr$(73));

    public static void LIZ(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        InterfaceC2274141Dt3 interfaceC2274141Dt3 = LIZ;
        if (interfaceC2274141Dt3 == null) {
            interfaceC2274141Dt3 = (C2274131Dt2) LIZIZ.getValue();
        }
        interfaceC2274141Dt3.i(msg);
    }
}
