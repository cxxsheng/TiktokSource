package com.bytedance.ies.xbridge;

import X.C1479670oV0;
import X.InterfaceC1426230n6o;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS328S0000000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class XBridgeRegister {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS328S0000000_30.get$arr$(468));

    public final Map<String, InterfaceC1426230n6o> LIZ() {
        return MapsKt__MapsKt.toMap(LIZIZ().LIZ);
    }

    public final C1479670oV0 LIZIZ() {
        return (C1479670oV0) this.LIZ.getValue();
    }

    public final void LIZJ(InterfaceC1426230n6o methodProvider, String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(methodProvider, "methodProvider");
        C1479670oV0 c1479670oV0LIZIZ = LIZIZ();
        c1479670oV0LIZIZ.getClass();
        c1479670oV0LIZIZ.LIZ.put(name, methodProvider);
    }
}
