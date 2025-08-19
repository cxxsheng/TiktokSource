package com.ss.android.ugc.aweme.aweme_luckydog_impl;

import O.O;
import X.C1147990fs2;
import X.C2250471Cvy;
import android.app.Activity;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.motion.IMotionDetector;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckydog.api.callback.IShakeListener;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.aweme_luckydog_api.ICampaignShakeService;
import kotlin.jvm.internal.ALambdaS550S0200000_25;

/* loaded from: classes19.dex */
public final class CampaignShakeServiceImpl implements ICampaignShakeService {
    public static volatile CampaignShakeServiceImpl LIZLLL;
    public final String LIZ = "AwemeDogShakeUtils";
    public IMotionDetector LIZIZ;
    public IShakeListener LIZJ;

    public static CampaignShakeServiceImpl LJFF() {
        if (LIZLLL == null) {
            synchronized (CampaignShakeServiceImpl.class) {
                if (LIZLLL == null) {
                    LIZLLL = new CampaignShakeServiceImpl();
                }
            }
        }
        return LIZLLL;
    }

    @Override // com.ss.android.ugc.aweme.aweme_luckydog_api.ICampaignShakeService
    public final void LIZJ() {
        LJI();
    }

    @Override // com.ss.android.ugc.aweme.aweme_luckydog_api.ICampaignShakeService
    public final void LIZLLL() {
        this.LIZJ = null;
        LJI();
    }

    @Override // com.ss.android.ugc.aweme.aweme_luckydog_api.ICampaignShakeService
    public final void LIZ() {
        IShakeListener iShakeListener = this.LIZJ;
        if (iShakeListener == null) {
            return;
        }
        LIZIZ(iShakeListener);
    }

    public static ICampaignShakeService LJ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ICampaignShakeService.class, false);
        if (serviceFromMap != null) {
            return (ICampaignShakeService) serviceFromMap;
        }
        return LJFF();
    }

    public final void LJI() {
        try {
            IMotionDetector iMotionDetector = this.LIZIZ;
            if (iMotionDetector != null) {
                iMotionDetector.stop();
            }
            this.LIZIZ = null;
            C1147990fs2.LIZ(this.LIZ, " destroyShakeListener.");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.awe1.cam23", "desshalis", "java/lang/Exception", ProfileManager.VERSION);
            C1147990fs2.LIZIZ(this.LIZ, O.C("destroyShakeListener. error = ", e.getMessage()));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.aweme_luckydog_api.ICampaignShakeService
    public final void LIZIZ(IShakeListener iShakeListener) {
        LIZLLL();
        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        if (iShakeListener != null && currentActivity != 0 && (currentActivity instanceof LifecycleOwner)) {
            this.LIZJ = iShakeListener;
            IMotionDetector iMotionDetectorLIZ = C2250471Cvy.LIZIZ.LIZ((LifecycleOwner) currentActivity, new ALambdaS550S0200000_25(this, iShakeListener, 25));
            this.LIZIZ = iMotionDetectorLIZ;
            if (iMotionDetectorLIZ != null) {
                iMotionDetectorLIZ.startWithLifeCycle(currentActivity);
            }
            C1147990fs2.LIZ(this.LIZ, "success add shake listener");
            return;
        }
        C1147990fs2.LIZ(this.LIZ, "context is null or not LifecycleOwner");
    }
}
