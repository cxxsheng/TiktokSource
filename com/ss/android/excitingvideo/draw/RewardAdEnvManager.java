package com.ss.android.excitingvideo.draw;

import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS342S0000000_44;

/* loaded from: classes40.dex */
public final class RewardAdEnvManager {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS342S0000000_44.get$arr$(109));

    public static void LIZ() {
        IRewardAdEnvDepend iRewardAdEnvDepend = (IRewardAdEnvDepend) LIZ.getValue();
        if (iRewardAdEnvDepend != null) {
            iRewardAdEnvDepend.ensureInitialized();
        }
    }
}
