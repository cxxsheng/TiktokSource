package com.ss.android.ugc.aweme.experiment;

import X.C532940KoT;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;

@ABKey("inherit_effect_ugc_config")
/* loaded from: classes5.dex */
public final class InheritEffectUGCConfig {

    @Group(isDefault = true, value = "default")
    public static final C532940KoT LIZ = new C532940KoT(false, 30000, 5000, ImSdkSlowDbOpCostLimitSettings.DEFAULT);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(119));

    @JvmStatic
    public static final boolean LIZ() {
        return ((C532940KoT) LIZIZ.getValue()).LIZIZ();
    }
}
