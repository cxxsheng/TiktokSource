package com.ss.android.ugc.aweme.experiment;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.keva.Keva;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;

@ABKey("keva_obtain_opt_ab")
/* loaded from: classes21.dex */
public final class OptKevaObtainAB {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(765));

    public static void LIZ() {
        Keva.getRepo("preload_obtain_repo").storeInt("keva_obtain_opt_ab", ABManager.getInstance().getIntValue(true, "keva_obtain_opt_ab", 31744, 0));
    }
}
