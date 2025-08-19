package com.ss.android.ugc.aweme.experiment;

import X.C0TRM;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;

@ABKey("insert_prop_rely_on_personalized_recommend_switch")
/* loaded from: classes2.dex */
public final class InsertPropRelyOnPersonalizedRecommendSwitch {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(218));

    @JvmStatic
    public static final boolean LIZ() {
        if (((Boolean) LIZ.getValue()).booleanValue()) {
            return C0TRM.LJIJI();
        }
        return true;
    }
}
