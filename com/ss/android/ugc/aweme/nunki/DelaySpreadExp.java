package com.ss.android.ugc.aweme.nunki;

import X.C1CYL;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS346S0000000_48;

@ABKey("delay_spread_exp")
/* loaded from: classes44.dex */
public final class DelaySpreadExp {

    @Group(isDefault = true)
    public static final C1CYL LIZ = new C1CYL(1000, 30, 50, 100, 30, 1000, 1, false);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS346S0000000_48.get$arr$(426));

    public static final C1CYL LIZ() {
        return (C1CYL) LIZIZ.getValue();
    }
}
