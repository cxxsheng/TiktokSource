package com.bytedance.ies.ugc.aweme.commercialize.splash.service;

import X.C18U5;
import X.C18UT;
import com.bytedance.ies.ugc.aweme.commercialize.splash.util.SplashAdLogger;
import com.ss.android.ugc.MonsterSingleTon;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.internal.ALambdaS875S0100000_44;
import kotlin.jvm.internal.ALambdaS928S0100000_44;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class SplashAdCachePickServiceImpl implements ISplashAdCachePickService {
    public static volatile SplashAdCachePickServiceImpl LIZIZ;
    public final AtomicReference<SplashAdCachePickState> LIZ = new AtomicReference<>(SplashAdCachePickState.IDLE);

    public static SplashAdCachePickServiceImpl LJ() {
        if (LIZIZ == null) {
            synchronized (SplashAdCachePickServiceImpl.class) {
                if (LIZIZ == null) {
                    LIZIZ = new SplashAdCachePickServiceImpl();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.bytedance.ies.ugc.aweme.commercialize.splash.service.ISplashAdCachePickService
    public final SplashAdCachePickState LIZ() {
        SplashAdCachePickState splashAdCachePickState = this.LIZ.get();
        Intrinsics.checkNotNullExpressionValue(splashAdCachePickState, "get(...)");
        return splashAdCachePickState;
    }

    public static ISplashAdCachePickService LIZLLL() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ISplashAdCachePickService.class, false);
        if (serviceFromMap != null) {
            return (ISplashAdCachePickService) serviceFromMap;
        }
        return LJ();
    }

    @Override // com.bytedance.ies.ugc.aweme.commercialize.splash.service.ISplashAdCachePickService
    public final void LIZJ() {
        if (this.LIZ.get() != SplashAdCachePickState.IDLE) {
            return;
        }
        SplashAdLogger.PICK.i("SplashAdCachePicker", "start to pre-pick");
        C18UT c18utLIZ = C18U5.LIZ(new ALambdaS875S0100000_44(this, 34));
        c18utLIZ.LIZIZ = new ALambdaS875S0100000_44(this, 35);
        c18utLIZ.LIZJ = new ALambdaS928S0100000_44(this, 13);
        c18utLIZ.LIZ();
    }

    @Override // com.bytedance.ies.ugc.aweme.commercialize.splash.service.ISplashAdCachePickService
    public final void LIZIZ(SplashAdCachePickState state) {
        Intrinsics.checkNotNullParameter(state, "state");
        this.LIZ.set(state);
    }
}
