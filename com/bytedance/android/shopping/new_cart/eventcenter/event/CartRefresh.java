package com.bytedance.android.shopping.new_cart.eventcenter.event;

import X.C0E62;
import X.C0E66;
import com.bytedance.android.ec.yata.event.common.AbsASyncHandleFunction;
import com.bytedance.android.shopping.new_cart.viewmodel.CartViewModel;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS532S0200000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class CartRefresh extends AbsASyncHandleFunction {
    public final CartViewModel LIZ;

    public CartRefresh(CartViewModel cartViewModel) {
        Intrinsics.checkNotNullParameter(cartViewModel, "cartViewModel");
        this.LIZ = cartViewModel;
    }

    @Override // com.bytedance.android.ec.yata.event.common.AbsASyncHandleFunction
    public final void LIZJ(C0E62 input, Function1<? super C0E66, Unit> chainNextCallback) {
        Object obj;
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(chainNextCallback, "chainNextCallback");
        Map<String, Object> mapLJJII = input.LJJII();
        Object obj2 = null;
        if (mapLJJII != null) {
            obj = mapLJJII.get("query_scene");
        } else {
            obj = null;
        }
        if (!(obj instanceof String)) {
            obj = null;
        }
        String str = "search";
        if (!Intrinsics.areEqual(obj, "search")) {
            str = "reload";
        }
        Map<String, Object> mapLJIIIIZZ = input.LJIIIIZZ();
        if (mapLJIIIIZZ != null) {
            obj2 = mapLJIIIIZZ.get("event_name");
        }
        this.LIZ.bl1(str, new ALambdaS532S0200000_7(chainNextCallback, (Function1<? super C0E66, Unit>) MapsKt__MapsJVMKt.mapOf(TuplesKt.to("event_name", obj2)), (Map<String, ? extends Object>) 142), false);
    }
}
