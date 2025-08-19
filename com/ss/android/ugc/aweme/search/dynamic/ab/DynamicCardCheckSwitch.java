package com.ss.android.ugc.aweme.search.dynamic.ab;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS319S0000000_21;

@ABKey("search_dynamic_card_check_switch")
/* loaded from: classes15.dex */
public final class DynamicCardCheckSwitch {
    public static final int LIZ = ABManager.getInstance().getIntValue(true, "search_dynamic_card_check_switch", 31744, 15);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(505));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(506));

    public static boolean LIZ() {
        return ((Boolean) LIZJ.getValue()).booleanValue();
    }
}
