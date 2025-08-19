package com.ss.android.ugc.aweme.legoImp.task.backgroundstate;

import X.C0IV5;
import X.C332401Ap;
import X.C440180H7t;
import Y.AConsumerS114S0100000_27;
import android.app.Activity;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.appcontext.AppMonitorProcessHelper;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.timonbase.scene.ScenesDetector;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.legoImp.task.backgroundstate.BackgroundStateDetectUtil;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Observable;
import java.util.HashSet;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS385S0000000_27;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class BackgroundStateDetectUtil {
    public static final BackgroundStateDetectUtil INSTANCE = new BackgroundStateDetectUtil();
    public static final HashSet<Activity> LIZ = new HashSet<>();
    public static long LIZIZ = -1;
    public static final TransmitHandler LIZJ;
    public static boolean LIZLLL;

    public final boolean isInit() {
        return LIZLLL;
    }

    static {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "BackgroundStateDetectUtil_<clinit>_handler");
        LIZJ = transmitHandler;
    }

    public static void LIZ() {
        Observable<Boolean> observableLJ;
        AppMonitor appMonitor = AppMonitor.INSTANCE;
        if (appMonitor.getProcessHelper() == null) {
            return;
        }
        C0IV5 c0iv5 = C0IV5.e;
        C0IV5.c = true;
        appMonitor.getActivityCreatedOb().subscribe(new AConsumerS114S0100000_27((Function1) AFLambdaS385S0000000_27.get$arr$(79), 57));
        appMonitor.getActivityDestoryedOb().subscribe(new AConsumerS114S0100000_27((Function1) AFLambdaS385S0000000_27.get$arr$(80), 57));
        AppMonitorProcessHelper processHelper = appMonitor.getProcessHelper();
        if (processHelper != null && (observableLJ = processHelper.LJ()) != null) {
            observableLJ.subscribe(new AConsumerS114S0100000_27((Function1) AFLambdaS385S0000000_27.get$arr$(81), 57));
        }
        Observable<Boolean> appEnterBackgroundOb = appMonitor.getAppEnterBackgroundOb();
        if (appEnterBackgroundOb != null) {
            appEnterBackgroundOb.subscribe(new AConsumerS114S0100000_27((Function1) AFLambdaS385S0000000_27.get$arr$(82), 57));
        }
        if (C332401Ap.LIZ) {
            ScenesDetector.LJI = c0iv5;
        }
        LIZLLL = true;
    }

    public static void LIZIZ(boolean z) {
        String str;
        if (z) {
            str = "background";
        } else {
            str = "forground";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("process ");
        sb.append(C440180H7t.LIZIZ());
        sb.append(" enter ");
        sb.append(str);
        ALog.i("background_state_util", StringBuilderCache.release(sb));
    }

    @JvmStatic
    public static final void callOnActivityResult(String className) {
        Intrinsics.checkNotNullParameter(className, "className");
        boolean z = C0IV5.b;
        if (C0IV5.b) {
            C0IV5.LIZJ(false);
            INSTANCE.getClass();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(className);
            sb.append(" onActivityResult Called");
            ALog.i("background_state_util", StringBuilderCache.release(sb));
            LIZIZ(false);
            final long j = LIZIZ;
            LIZJ.postDelayed(new Runnable() { // from class: X.0jLf
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    if (j == BackgroundStateDetectUtil.LIZIZ) {
                        boolean z2 = C0IV5.b;
                        if (!C0IV5.b) {
                            C0IV5.LIZJ(true);
                            BackgroundStateDetectUtil.INSTANCE.getClass();
                            BackgroundStateDetectUtil.LIZIZ(true);
                        }
                    }
                }
            }, 5000L);
        }
    }
}
