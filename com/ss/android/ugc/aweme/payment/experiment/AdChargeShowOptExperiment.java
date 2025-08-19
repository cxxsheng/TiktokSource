package com.ss.android.ugc.aweme.payment.experiment;

import X.C2237461Caz;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS346S0000000_48;

@ABKey("ad_charge_show_opt")
/* loaded from: classes44.dex */
public final class AdChargeShowOptExperiment {

    @Group(isDefault = true, value = "默认值")
    public static final C2237461Caz LIZ = new C2237461Caz();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS346S0000000_48.get$arr$(455));

    public static C2237461Caz LIZ() {
        return (C2237461Caz) LIZIZ.getValue();
    }
}
