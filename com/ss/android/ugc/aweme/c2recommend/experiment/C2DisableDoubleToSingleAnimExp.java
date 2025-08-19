package com.ss.android.ugc.aweme.c2recommend.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS342S0000000_44;

@ABKey("c2_disable_switch_directly_double_to_single_anim")
/* loaded from: classes40.dex */
public final class C2DisableDoubleToSingleAnimExp {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS342S0000000_44.get$arr$(262));

    public static boolean LIZ() {
        if (((Boolean) LIZ.getValue()).booleanValue() && !((Boolean) C2FeedAnimationForceEnable.LIZ.getValue()).booleanValue()) {
            return true;
        }
        return false;
    }
}
