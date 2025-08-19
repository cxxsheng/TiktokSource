package com.bytedance.android.shopping.orderlist.common.freq.func;

import X.C03OQ;
import X.C0E16;
import X.C0E20;
import X.C0E62;
import X.C0E64;
import X.C0E66;
import X.C0E67;
import X.C0E6Y;
import com.bytedance.android.ecom.arch.slice.action.utils.ExtensionsKt;
import com.bytedance.android.shopping.orderlist.common.freq.FreqStrategy;
import com.bytedance.android.shopping.orderlist.common.freq.OrderFreqControlManager;
import com.bytedance.android.shopping.orderlist.common.freq.ProduceFreq;
import com.bytedance.android.shopping.orderlist.common.monitor.error.OrderCommonErrorMonitorKt;
import com.bytedance.android.shopping.orderlist.common.utils.OrderCommonLog;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;
import kotlin.jvm.internal.ALambdaS136S1200000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class OrderCommonSelfControlFreqFunction extends C0E64 {
    public final C0E16 LIZ;

    public OrderCommonSelfControlFreqFunction(C0E16 ability) {
        Intrinsics.checkNotNullParameter(ability, "ability");
        this.LIZ = ability;
    }

    @Override // X.C0E64
    public final C0E66 LIZJ(C0E62 input) {
        String string;
        Map<String, Object> mapLJIILLIIL;
        Object obj;
        List<FreqStrategy> listLIZIZ;
        Object obj2;
        int iIntValue;
        boolean z;
        String string2;
        Map<String, Object> mapLJIIL;
        Integer num;
        List list;
        Intrinsics.checkNotNullParameter(input, "input");
        Lazy lazy = OrderCommonLog.LIZ;
        OrderCommonLog.LIZJ("OrderCommonSelfControlFreqFunction", AFLambdaS303S0000000_7.get$arr$(483));
        Map<String, Object> mapLJJII = input.LJJII();
        if (mapLJJII != null) {
            string = ExtensionsKt.getString(mapLJJII, "action", null);
        } else {
            string = null;
        }
        C0E6Y c0e6yLJIJI = input.LJIJI();
        if (c0e6yLJIJI != null) {
            mapLJIILLIIL = c0e6yLJIJI.LJIILLIIL();
        } else {
            mapLJIILLIIL = null;
        }
        OrderCommonLog.LIZJ("iesec_orderlist_freq", new ALambdaS136S1200000_7(input, (C0E62) mapLJJII, (Map<String, ? extends Object>) string, (String) 10));
        if (mapLJIILLIIL != null) {
            obj = mapLJIILLIIL.get("freq_limit_strategy");
        } else {
            obj = null;
        }
        if ((obj instanceof List) && (list = (List) obj) != null) {
            listLIZIZ = C0E20.LIZIZ(list);
        } else {
            listLIZIZ = null;
        }
        if (mapLJIILLIIL != null) {
            obj2 = mapLJIILLIIL.get("max_store_num");
        } else {
            obj2 = null;
        }
        if ((obj2 instanceof Integer) && (num = (Integer) obj2) != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 100;
        }
        if (mapLJIILLIIL != null) {
            z = ExtensionsKt.getBoolean(mapLJIILLIIL, "skip_app_frequency", false);
        } else {
            z = false;
        }
        C0E6Y c0e6yLJIJI2 = input.LJIJI();
        if (c0e6yLJIJI2 != null && (mapLJIIL = c0e6yLJIJI2.LJIIL()) != null) {
            string2 = ExtensionsKt.getString(mapLJIIL, "self_show_id", "");
        } else {
            string2 = null;
        }
        if (string != null && C03OQ.LIZ.contains(string) && listLIZIZ != null && !listLIZIZ.isEmpty()) {
            if (string2 != null && string2.length() != 0) {
                OrderFreqControlManager orderFreqControlManagerLJIILIIL = this.LIZ.LJIILIIL();
                if (orderFreqControlManagerLJIILIIL != null) {
                    orderFreqControlManagerLJIILIIL.LIZJ(new ProduceFreq(string2, string, listLIZIZ, iIntValue), z);
                }
                return C0E67.LIZJ(false, null, null, 7);
            }
            return C0E67.LIZ(false, false, "wrong value for self_show_id in selfControlFreq", null, null, 57);
        }
        OrderCommonErrorMonitorKt.LIZ(this.LIZ.LJI(), "SELF_FUN_ERROR", "wrong value for action or freq_limit_strategy in selfControlFreq", MapsKt__MapsKt.mapOf(TuplesKt.to("self_show_id", string2), TuplesKt.to("action", string), TuplesKt.to("freq_limit_strategy", String.valueOf(listLIZIZ))));
        return C0E67.LIZ(false, false, "wrong value for action or freq_limit_strategy in selfControlFreq", null, null, 57);
    }
}
