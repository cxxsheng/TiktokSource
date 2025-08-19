package com.ss.android.ugc.aweme.im.abtest;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ttnet.TTNetInit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.AFLambdaS339S0000000_41;

@ABKey("im_weak_network_opt_exp")
/* loaded from: classes37.dex */
public final class IMWeakNetWorkOptExp {

    @Group(isDefault = true, value = "线上")
    public static final int[] LIZ = new int[0];
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS339S0000000_41.get$arr$(341));

    public static boolean LIZ(int i) {
        if (!ArraysKt___ArraysKt.contains((int[]) LIZIZ.getValue(), i)) {
            return false;
        }
        if (i != 4 && i != 5) {
            return true;
        }
        int effectiveConnectionType = TTNetInit.getEffectiveConnectionType();
        if (effectiveConnectionType < 0 || effectiveConnectionType >= 5) {
            return false;
        }
        return true;
    }
}
