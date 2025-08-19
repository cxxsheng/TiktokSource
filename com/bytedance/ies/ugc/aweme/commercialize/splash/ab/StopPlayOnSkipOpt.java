package com.bytedance.ies.ugc.aweme.commercialize.splash.ab;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.keva.Keva;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;

@ABKey("stop_play_on_skip_opt")
/* loaded from: classes21.dex */
public final class StopPlayOnSkipOpt {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(92));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(91));

    @JvmStatic
    public static final void LIZ() {
        ((Keva) LIZ.getValue()).storeBoolean("stop_play_on_skip_opt", ABManager.getInstance().getBooleanValue(true, "stop_play_on_skip_opt", 31744, false));
    }
}
