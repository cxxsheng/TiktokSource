package com.bytedance.android.shopping.orderlist.common.eventcenter.function;

import X.C0E62;
import X.C0E64;
import X.C0E66;
import X.C0E67;
import X.C0E6Y;
import com.bytedance.android.shopping.orderlist.common.utils.OrderCommonLog;
import java.util.Map;
import kotlin.Lazy;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class OrderSelfUpdateCustomFieldFunction extends C0E64 {
    @Override // X.C0E64
    public final C0E66 LIZJ(C0E62 input) {
        Map<String, ? extends Object> map;
        Intrinsics.checkNotNullParameter(input, "input");
        Lazy lazy = OrderCommonLog.LIZ;
        OrderCommonLog.LIZ("selfUpdateCustomFields", new ALambdaS838S0100000_7(input, 779));
        C0E6Y c0e6yLJIJI = input.LJIJI();
        if (c0e6yLJIJI != null) {
            Object objLJIILJJIL = input.LJIILJJIL();
            if (objLJIILJJIL instanceof Map) {
                map = (Map) objLJIILJJIL;
            } else {
                map = null;
            }
            c0e6yLJIJI.LJJIIJ(map);
        }
        OrderCommonLog.LIZ("selfUpdateCustomFields", AFLambdaS303S0000000_7.get$arr$(481));
        return C0E67.LIZJ(false, null, null, 7);
    }
}
