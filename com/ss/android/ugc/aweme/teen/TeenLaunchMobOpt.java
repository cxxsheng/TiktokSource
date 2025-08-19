package com.ss.android.ugc.aweme.teen;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;

@ABKey("teen_dev_launch_mob_opt")
/* loaded from: classes22.dex */
public final class TeenLaunchMobOpt {
    public static final TeenLaunchMobOpt INSTANCE = new TeenLaunchMobOpt();
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(536));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(535));

    public final boolean isDisable() {
        return ((Boolean) LIZIZ.getValue()).booleanValue();
    }

    public final boolean isEnable() {
        return ((Boolean) LIZ.getValue()).booleanValue();
    }
}
