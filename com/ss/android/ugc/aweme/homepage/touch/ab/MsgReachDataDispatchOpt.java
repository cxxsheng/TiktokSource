package com.ss.android.ugc.aweme.homepage.touch.ab;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;

@ABKey("message_reach_data_dispatch_opt")
/* loaded from: classes17.dex */
public final class MsgReachDataDispatchOpt {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) AFLambdaS321S0000000_23.get$arr$(597));

    public static boolean LIZ() {
        if (!((Boolean) LIZ.getValue()).booleanValue() && !((Boolean) MsgReachGrouponOptAB.LIZ.getValue()).booleanValue()) {
            return false;
        }
        return true;
    }
}
