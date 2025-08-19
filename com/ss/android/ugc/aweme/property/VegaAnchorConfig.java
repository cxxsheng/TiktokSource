package com.ss.android.ugc.aweme.property;

import X.C0TXN;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS316S0000000_18;

@ABKey("vega_anchor_config")
/* loaded from: classes11.dex */
public final class VegaAnchorConfig {

    @Group(isDefault = true, value = "默认")
    public static final C0TXN LIZ = new C0TXN(true, true, false, true, true);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(288));

    public static final C0TXN LIZ() {
        return (C0TXN) LIZIZ.getValue();
    }

    public static boolean LIZIZ() {
        return LIZ().LIZIZ();
    }
}
