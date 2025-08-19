package com.ss.android.ugc.aweme.pizza_impl.setting;

import X.C8334037h;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS333S0000000_35;

@ABKey("pizza_strategy_verify_optimize_config")
/* loaded from: classes30.dex */
public final class PizzaStrategyVerifyOptimizeAB {

    @Group(isDefault = true, value = "不开启")
    public static final C8334037h LIZ = new C8334037h(false, null);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS333S0000000_35.get$arr$(205));

    public static boolean LIZ() {
        C8334037h c8334037h = (C8334037h) LIZIZ.getValue();
        if (c8334037h == null) {
            c8334037h = LIZ;
        }
        return c8334037h.LIZ();
    }

    public static boolean LIZIZ(String str) {
        List<String> listLIZIZ;
        if (str == null || str.length() == 0) {
            return false;
        }
        C8334037h c8334037h = (C8334037h) LIZIZ.getValue();
        if (c8334037h != null) {
            if (c8334037h.LIZ() && (listLIZIZ = c8334037h.LIZIZ()) != null && listLIZIZ.contains(str)) {
                return true;
            }
            return false;
        }
        return LIZ.LIZ();
    }
}
