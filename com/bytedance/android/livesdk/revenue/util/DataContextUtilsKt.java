package com.bytedance.android.livesdk.revenue.util;

import X.C1487360ohP;
import X.C1630090sPc;
import X.C1630100sPd;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162704Zy;
import X.InterfaceC1630080sPb;
import X.InterfaceC1702406ep;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class DataContextUtilsKt {
    public static final ConstantNullableTransformer LIZ(InterfaceC1702406ep interfaceC1702406ep, C1487360ohP transformer) {
        Intrinsics.checkNotNullParameter(interfaceC1702406ep, "<this>");
        Intrinsics.checkNotNullParameter(transformer, "transformer");
        return new ConstantNullableTransformer(interfaceC1702406ep, new DataContextUtilsKt$transform$5(transformer), new DataContextUtilsKt$transform$6(transformer));
    }

    public static final <T, U> C1630090sPc<T, U> LIZIZ(InterfaceC1162204Zt<T> interfaceC1162204Zt, InterfaceC1630080sPb<T, U> transformer) {
        Intrinsics.checkNotNullParameter(interfaceC1162204Zt, "<this>");
        Intrinsics.checkNotNullParameter(transformer, "transformer");
        return new C1630090sPc<>(interfaceC1162204Zt, new DataContextUtilsKt$transform$1(transformer), new DataContextUtilsKt$transform$2(transformer));
    }

    public static final <T, U> C1630100sPd<T, U> LIZJ(InterfaceC1162704Zy<T> interfaceC1162704Zy, InterfaceC1630080sPb<T, U> transformer) {
        Intrinsics.checkNotNullParameter(interfaceC1162704Zy, "<this>");
        Intrinsics.checkNotNullParameter(transformer, "transformer");
        return new C1630100sPd<>(interfaceC1162704Zy, new DataContextUtilsKt$transform$3(transformer), new DataContextUtilsKt$transform$4(transformer));
    }
}
