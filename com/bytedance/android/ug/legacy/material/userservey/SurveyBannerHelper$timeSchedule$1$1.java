package com.bytedance.android.ug.legacy.material.userservey;

import X.C1920030zxG;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitTimerTask;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadTimer;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.internal.ALambdaS878S0100000_47;

/* loaded from: classes43.dex */
public final class SurveyBannerHelper$timeSchedule$1$1 extends TransmitTimerTask {
    public CallbackRunnable _d_p;
    public final /* synthetic */ C1920030zxG b;

    @Override // java.util.TimerTask, java.lang.Runnable
    public final void run() {
        try {
            StackCarrier.replay(this);
            LIZ();
        } finally {
            StackCarrier.restore(this);
        }
    }

    public final void LIZ() {
        PthreadTimer pthreadTimer = SurveyBannerHelper.LJ;
        if (pthreadTimer != null) {
            pthreadTimer.cancel();
        }
        Disposable disposable = SurveyBannerHelper.LIZJ;
        if (disposable != null) {
            disposable.dispose();
        }
        SurveyBannerHelper.LIZJ = null;
        SurveyBannerHelper.LIZLLL = null;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "SurveyBannerHelper$timeSchedule$1$1_com_bytedance_android_ug_legacy_material_userservey_SurveyBannerHelper$timeSchedule$1$1_fork_by_async_run");
        final C1920030zxG c1920030zxG = this.b;
        transmitHandler.post(new Runnable() { // from class: com.bytedance.android.ug.legacy.material.userservey.SurveyBannerHelper$timeSchedule$1$1$run$1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                SurveyBannerHandler surveyBannerHandler = new SurveyBannerHandler();
                C1920030zxG c1920030zxG2 = c1920030zxG;
                surveyBannerHandler.LJIIIIZZ(c1920030zxG2, new ALambdaS878S0100000_47(c1920030zxG2, 19));
            }
        });
    }

    public SurveyBannerHelper$timeSchedule$1$1(long j, C1920030zxG c1920030zxG) {
        this.b = c1920030zxG;
    }
}
