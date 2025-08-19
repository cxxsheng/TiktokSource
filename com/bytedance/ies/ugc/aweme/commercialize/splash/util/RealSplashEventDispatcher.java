package com.bytedance.ies.ugc.aweme.commercialize.splash.util;

import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;

/* loaded from: classes45.dex */
public final class RealSplashEventDispatcher implements IRealSplashListener {
    public static final RealSplashEventDispatcher LIZ = new RealSplashEventDispatcher();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(112));

    @Override // com.bytedance.ies.ugc.aweme.commercialize.splash.util.IRealSplashListener
    public final void onStatusChange(int i) {
        IRealSplashListener iRealSplashListener = (IRealSplashListener) LIZIZ.getValue();
        if (iRealSplashListener != null) {
            iRealSplashListener.onStatusChange(i);
        }
    }
}
