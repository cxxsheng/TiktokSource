package com.ss.android.ugc.aweme.experiment;

import X.RunnableC1256220igb;
import android.os.Looper;
import com.GlobalProxyLancet;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS203S1100000_27;
import kotlin.jvm.internal.Intrinsics;

@ABKey("animation_delay_start_ab")
/* loaded from: classes21.dex */
public final class FYPAnimationDelayExperiment {
    public static final Map<Object, Runnable> LIZ = new LinkedHashMap();
    public static final TransmitHandler LIZIZ;
    public static boolean LIZJ;
    public static boolean LIZLLL;

    static {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "FYPAnimationDelayExperiment_<clinit>_mainHandler");
        LIZIZ = transmitHandler;
    }

    @JvmStatic
    public static final boolean LIZIZ() {
        if (ABManager.getInstance().getIntValue(true, "animation_delay_start_ab", 31744, 0) != 0) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final void LIZJ() {
        if (!LIZJ && LIZIZ()) {
            LIZLLL((FYPAnimationDelayExperiment$onStopSystemLaunch$1) new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.experiment.FYPAnimationDelayExperiment$onStopSystemLaunch$1
                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    Map<Object, Runnable> map = FYPAnimationDelayExperiment.LIZ;
                    if (!FYPAnimationDelayExperiment.LIZJ) {
                        FYPAnimationDelayExperiment.LIZJ = true;
                        Iterator it = ((LinkedHashMap) FYPAnimationDelayExperiment.LIZ).entrySet().iterator();
                        while (it.hasNext()) {
                            ((Runnable) ((Map.Entry) it.next()).getValue()).run();
                        }
                        ((LinkedHashMap) FYPAnimationDelayExperiment.LIZ).clear();
                    }
                    return Unit.INSTANCE;
                }
            });
        }
    }

    public static void LIZLLL(Function0 function0) {
        if (Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
            function0.invoke();
        } else {
            LIZIZ.post(new RunnableC1256220igb(function0));
        }
    }

    @JvmStatic
    public static final void LIZ(Runnable start, String str) {
        Intrinsics.checkNotNullParameter(start, "start");
        if (str != null && LIZIZ()) {
            LIZLLL(new ALambdaS203S1100000_27(start, str, 9));
        } else {
            start.run();
        }
    }
}
