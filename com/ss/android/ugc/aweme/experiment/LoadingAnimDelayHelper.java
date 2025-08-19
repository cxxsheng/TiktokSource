package com.ss.android.ugc.aweme.experiment;

import X.RunnableC1256220igb;
import X.RunnableC1669690tRU;
import android.os.Looper;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS123S1000000_28;
import kotlin.jvm.internal.ALambdaS156S1200000_28;
import kotlin.jvm.internal.ALambdaS553S0200000_28;
import kotlin.jvm.internal.ALambdaS95S1300000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class LoadingAnimDelayHelper {
    public final TransmitHandler LIZ;
    public final Map<Object, Runnable> LIZIZ;

    public LoadingAnimDelayHelper() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "LoadingAnimDelayHelper_<init>_mainHandler");
        this.LIZ = transmitHandler;
        this.LIZIZ = new LinkedHashMap();
    }

    public final void LIZIZ(Aweme aweme) {
        LIZLLL(new ALambdaS553S0200000_28(this, aweme, 37));
    }

    public final void LIZLLL(Function0<Unit> function0) {
        if (Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
            function0.invoke();
        } else {
            this.LIZ.post(new RunnableC1256220igb(function0));
        }
    }

    public final void LIZJ(Aweme aweme) {
        if (FYPAnimationDelayExperiment.LIZIZ() && FYPAnimationDelayExperiment.LIZIZ()) {
            FYPAnimationDelayExperiment.LIZLLL(new ALambdaS123S1000000_28("LoadingProgressBarAnimation", 2));
        }
        LIZLLL(new ALambdaS156S1200000_28(this, "LoadingProgressBarAnimation", aweme, 6));
    }

    public final void LIZ(Aweme aweme, RunnableC1669690tRU start) {
        Intrinsics.checkNotNullParameter(start, "start");
        if (!FYPAnimationDelayExperiment.LIZIZ() && LoadingAnimationDelayTime.LIZ() == 0) {
            start.run();
        } else {
            LIZLLL(new ALambdaS95S1300000_28("LoadingProgressBarAnimation", start, this, aweme, 1));
        }
    }
}
