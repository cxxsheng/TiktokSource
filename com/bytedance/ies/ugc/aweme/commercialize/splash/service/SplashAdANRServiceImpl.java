package com.bytedance.ies.ugc.aweme.commercialize.splash.service;

import android.os.Build;
import com.bytedance.ies.ugc.aweme.commercialize.splash.ab.SplashAdANRDetectOpt;
import com.bytedance.sysoptimizer.anr.AnrListener;
import com.bytedance.sysoptimizer.anr.AnrManager;
import com.ss.android.ugc.aweme.legoImp.dex2oat.Dex2oatUtils;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS858S0100000_27;

/* loaded from: classes21.dex */
public final class SplashAdANRServiceImpl implements ISplashAdANRService {
    public static volatile SplashAdANRServiceImpl LIZLLL;
    public final AtomicBoolean LIZ = new AtomicBoolean(false);
    public final AtomicBoolean LIZIZ = new AtomicBoolean(false);
    public final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS858S0100000_27(this, 25));

    public static SplashAdANRServiceImpl LIZJ() {
        if (LIZLLL == null) {
            synchronized (SplashAdANRServiceImpl.class) {
                if (LIZLLL == null) {
                    LIZLLL = new SplashAdANRServiceImpl();
                }
            }
        }
        return LIZLLL;
    }

    @Override // com.bytedance.ies.ugc.aweme.commercialize.splash.service.ISplashAdANRService
    public final void LIZ() {
        if (SplashAdANRDetectOpt.LIZ() == 1 && this.LIZ.compareAndSet(true, false)) {
            this.LIZIZ.set(false);
            AnrManager.getInstance().unRegisterListener((AnrListener) this.LIZJ.getValue());
        }
    }

    @Override // com.bytedance.ies.ugc.aweme.commercialize.splash.service.ISplashAdANRService
    public final boolean LIZIZ() {
        if (SplashAdANRDetectOpt.LIZ() == 1) {
            return this.LIZIZ.get();
        }
        if (SplashAdANRDetectOpt.LIZ() != 2 || Build.VERSION.SDK_INT < 24 || Dex2oatUtils.LIZ != 2) {
            return false;
        }
        return true;
    }
}
