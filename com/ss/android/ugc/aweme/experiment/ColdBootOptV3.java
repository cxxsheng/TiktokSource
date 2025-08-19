package com.ss.android.ugc.aweme.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;

@ABKey("cold_boot_opt_v3")
/* loaded from: classes21.dex */
public final class ColdBootOptV3 {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(626));

    public static boolean LIZ(int i) {
        if ((((Number) LIZ.getValue()).intValue() & i) == i) {
            return true;
        }
        return false;
    }
}
