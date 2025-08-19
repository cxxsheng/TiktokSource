package com.ss.android.ugc.aweme.homepage.tab.monitor.stat;

import X.C0UWA;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;

@ABKey("hp_state_series_stat")
/* loaded from: classes13.dex */
public final class HomeStateSeriesExp {

    @Group(isDefault = true, value = "disable")
    public static final C0UWA LIZ = new C0UWA(false, 60000);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS317S0000000_19.get$arr$(658));

    public static boolean LIZ() {
        return ((C0UWA) LIZIZ.getValue()).LIZIZ();
    }
}
