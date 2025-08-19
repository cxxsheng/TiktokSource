package com.bytedance.ies.bullet.web.pia;

import X.C1526050pho;
import X.InterfaceC1526170pi0;
import X.InterfaceC1528540plp;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS329S0000000_31;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class PiaCustomContext implements InterfaceC1526170pi0 {
    public final C1526050pho LIZ;
    public final Lazy LIZIZ;

    public PiaCustomContext() {
        this(null);
    }

    public PiaCustomContext(C1526050pho c1526050pho) {
        this.LIZ = c1526050pho;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS329S0000000_31.get$arr$(169));
    }

    @Override // X.InterfaceC1526170pi0
    public final <T> T get(Class<? extends T> type) {
        T t2;
        Intrinsics.checkNotNullParameter(type, "type");
        if (Intrinsics.areEqual(type, InterfaceC1528540plp.class)) {
            T t3 = (T) this.LIZIZ.getValue();
            if (t3 != null) {
                return t3;
            }
        } else if (Intrinsics.areEqual(type, C1526050pho.class) && (t2 = (T) this.LIZ) != null) {
            return t2;
        }
        return null;
    }
}
