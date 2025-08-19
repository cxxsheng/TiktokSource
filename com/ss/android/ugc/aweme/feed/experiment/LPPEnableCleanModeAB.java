package com.ss.android.ugc.aweme.feed.experiment;

import X.C23592096d;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;

@ABKey("lpp_enable_clean_mode")
/* loaded from: classes45.dex */
public final class LPPEnableCleanModeAB {

    @Group(isDefault = true, value = "线上对照")
    public static final C23592096d LIZ = new C23592096d(1, 1);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) AFLambdaS300S0000000_4.get$arr$(368));

    public static boolean LIZ() {
        if (((C23592096d) LIZIZ.getValue()).LIZIZ() != 0) {
            return true;
        }
        return false;
    }
}
