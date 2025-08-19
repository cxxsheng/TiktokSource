package com.bytedance.android.shopping.new_cart.eventcenter.event;

import X.C0E62;
import X.C0E64;
import X.C0E66;
import X.C0E67;
import X.C0E6Y;
import X.C357620DtN;
import X.C360930Dyi;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class CartSelfRecommendReset extends C0E64 {
    public final C360930Dyi LIZ;
    public final Lazy LIZIZ;

    public CartSelfRecommendReset(C360930Dyi objectContainer) {
        Intrinsics.checkNotNullParameter(objectContainer, "objectContainer");
        this.LIZ = objectContainer;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 708));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C0E64
    public final C0E66 LIZJ(C0E62 input) {
        Object obj;
        Function1<String, Unit> function1;
        Map<String, Object> mapLJIILLIIL;
        Intrinsics.checkNotNullParameter(input, "input");
        C0E6Y c0e6yLJIJI = input.LJIJI();
        if (c0e6yLJIJI != null && (mapLJIILLIIL = c0e6yLJIJI.LJIILLIIL()) != null) {
            obj = mapLJIILLIIL.get("selected_tab_type");
        } else {
            obj = null;
        }
        if (!(obj instanceof String)) {
            obj = null;
        }
        C357620DtN c357620DtN = (C357620DtN) this.LIZIZ.getValue();
        if (c357620DtN != null && (function1 = c357620DtN.LIZJ) != 0) {
            function1.invoke(obj);
        }
        return C0E67.LIZJ(false, null, null, 7);
    }
}
