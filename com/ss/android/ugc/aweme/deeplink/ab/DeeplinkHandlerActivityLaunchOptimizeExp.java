package com.ss.android.ugc.aweme.deeplink.ab;

import X.C1CYJ;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS346S0000000_48;

@ABKey("deeplinkhandleractivity_launch_opt_ab")
/* loaded from: classes44.dex */
public final class DeeplinkHandlerActivityLaunchOptimizeExp {

    @Group(isDefault = true, value = "默认配置")
    public static final C1CYJ LIZ = new C1CYJ(0);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS346S0000000_48.get$arr$(84));

    @JvmStatic
    public static final boolean LIZ() {
        if (((C1CYJ) LIZIZ.getValue()).LIZ() >= 1) {
            return true;
        }
        return false;
    }
}
