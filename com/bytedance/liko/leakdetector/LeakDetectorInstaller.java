package com.bytedance.liko.leakdetector;

import X.C1269110j1O;
import X.C1269190j1W;
import X.C1269200j1X;
import X.C1269290j1g;
import X.C1269310j1i;
import X.C1269510j22;
import X.C1269530j24;
import X.C1269540j25;
import X.C1269590j2A;
import X.HandlerC1269520j23;
import Y.ACallableS414S0100000_27;
import Y.ACallableS56S0101000_27;
import Y.AConsumerS73S0101000_27;
import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.liko.leakdetector.LeakDetectorInstaller;
import com.bytedance.liko.memoryexplorer.AnalyzerEngine;
import com.bytedance.liko.memoryexplorer.MemoryConfig;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import com.xiaomi.camera.sdk.BuildConfig;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public final class LeakDetectorInstaller {
    public static final LeakDetectorInstaller INSTANCE = new LeakDetectorInstaller();
    public static Handler handler;
    public static boolean hasExcuteBackgroud;
    public static int retryCount;
    public static long trySumTime;

    public final Handler getHandler() {
        return handler;
    }

    public final boolean getHasExcuteBackgroud() {
        return hasExcuteBackgroud;
    }

    public final int getRetryCount() {
        return retryCount;
    }

    public final long getTrySumTime() {
        return trySumTime;
    }

    public final void setHandler(Handler handler2) {
        handler = handler2;
    }

    public final void setHasExcuteBackgroud(boolean z) {
        hasExcuteBackgroud = z;
    }

    public final void setRetryCount(int i) {
        retryCount = i;
    }

    public final void setTrySumTime(long j) {
        trySumTime = j;
    }

    public final void initConfig(Context context) {
        Task.callInBackground(new ACallableS414S0100000_27(context, 2));
    }

    public final MemoryConfig getMemoryConfig(String str) {
        if (!TextUtils.isEmpty(str)) {
            MemoryConfig memoryConfigWithUpdateVersionCode = MemoryConfig.getMemoryConfigWithUpdateVersionCode(str);
            Intrinsics.checkExpressionValueIsNotNull(memoryConfigWithUpdateVersionCode, "MemoryConfig.getMemoryCo…onCode(updateVersionCode)");
            return memoryConfigWithUpdateVersionCode;
        }
        MemoryConfig memoryConfig = MemoryConfig.getMemoryConfig();
        Intrinsics.checkExpressionValueIsNotNull(memoryConfig, "MemoryConfig.getMemoryConfig()");
        return memoryConfig;
    }

    public final synchronized void runAnalysis(String str) {
        boolean z = C1269540j25.LIZ;
        C1269540j25.LJFF = true;
        try {
            File file = new File(str);
            String updateVersionCode = C1269510j22.LIZIZ(file);
            Intrinsics.checkExpressionValueIsNotNull(updateVersionCode, "updateVersionCode");
            new AnalyzerEngine().runAnalysis(file, getMemoryConfig(updateVersionCode));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lik1.leakdetector.LeakDetectorInstaller", "runAnalysis", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(new File(str));
            th.toString();
        }
        boolean z2 = C1269540j25.LIZ;
        C1269540j25.LJFF = false;
    }

    public final void tryInstall(final Context context) {
        SharedPreferences sharedPreferences;
        if ("local_test".equals(AppContextManager.INSTANCE.getChannel())) {
            try {
                JSONObject jSONObject = C1269590j2A.LIZ;
                if (context != null && (sharedPreferences = KevaSpAopHook.getSharedPreferences(context, "LeakDetectorSp", 0)) != null) {
                    if (!sharedPreferences.getBoolean("open_leak_detector_on_local_test", true)) {
                        return;
                    }
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.lik1.leakdetector.LeakDetectorInstaller", "tryInstall", "java/lang/Throwable", ProfileManager.VERSION);
                th.toString();
                int i = retryCount;
                retryCount = i + 1;
                if (i < 1) {
                    final Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
                    TransmitHandler transmitHandler = new TransmitHandler(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper) { // from class: X.0j28
                        @Override // android.os.Handler
                        public final void handleMessage(Message message) {
                            try {
                                StackCarrier.replay(message);
                                LeakDetectorInstaller.INSTANCE.tryInstall(context);
                            } finally {
                                StackCarrier.restore();
                            }
                        }
                    };
                    QmiHandler.setName2(transmitHandler, "LeakDetectorInstaller_tryInstall_handler");
                    transmitHandler.sendEmptyMessageDelayed(0, ImSdkSlowDbOpCostLimitSettings.DEFAULT);
                    return;
                }
                return;
            }
        }
        final Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
        TransmitHandler transmitHandler2 = new TransmitHandler(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper2) { // from class: X.0j26
            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                try {
                    StackCarrier.replay(message);
                    LeakDetectorInstaller leakDetectorInstaller = LeakDetectorInstaller.INSTANCE;
                    if (leakDetectorInstaller.getTrySumTime() > 100000) {
                        leakDetectorInstaller.setTrySumTime(0L);
                    } else {
                        leakDetectorInstaller.initConfig(context);
                    }
                } finally {
                    StackCarrier.restore();
                }
            }
        };
        QmiHandler.setName2(transmitHandler2, "LeakDetectorInstaller_tryInstall");
        handler = transmitHandler2;
        transmitHandler2.sendEmptyMessageDelayed(0, ImSdkSlowDbOpCostLimitSettings.DEFAULT);
    }

    public final void excuteStrategy(Context context, int i) {
        Task.callInBackground(new ACallableS56S0101000_27(i, context, 0));
    }

    public final void setLeakCanaryConfig(boolean z, int i) {
        C1269310j1i c1269310j1i = C1269290j1g.LIZ;
        C1269290j1g.LIZ = C1269310j1i.LIZ(C1269290j1g.LIZ, z, i, BuildConfig.VERSION_CODE);
    }

    public final void runInbackground(Context context, int i) {
        if (AppContextManager.INSTANCE.getAppId() > 0) {
            AppMonitor.INSTANCE.getAppEnterBackgroundOb().subscribe(new AConsumerS73S0101000_27(context, i, 0));
        } else {
            excuteStrategy(context, i);
        }
    }

    public final void install(Context context, int i) {
        Context applicationContext = null;
        if (context != null) {
            applicationContext = context.getApplicationContext();
        }
        if ((applicationContext instanceof Application) && applicationContext != null) {
            if ((i & 1) != 0) {
                try {
                    C1269110j1O.LIZ(applicationContext);
                    LeakDetectorInstaller leakDetectorInstaller = INSTANCE;
                    JSONObject jSONObject = C1269590j2A.LIZ;
                    leakDetectorInstaller.setLeakCanaryConfig(true, 20);
                    C1269190j1W c1269190j1W = C1269200j1X.LIZ;
                    C1269200j1X.LIZ(C1269190j1W.LIZ(C1269200j1X.LIZ, false, 23));
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.lik1.leakdetector.LeakDetectorInstaller", "ins2", "java/lang/Throwable", ProfileManager.VERSION);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Leak detector install failed\n");
                    sb.append(Log.getStackTraceString(th));
                    StringBuilderCache.release(sb);
                    return;
                }
            }
            if ((i & 2) != 0) {
                C1269530j24.LIZIZ = Thread.getDefaultUncaughtExceptionHandler();
                Thread.setDefaultUncaughtExceptionHandler(new C1269530j24(context));
            }
            if ((i & 8) != 0) {
                C1269540j25.LIZLLL = context;
                if (!C1269540j25.LJ) {
                    PthreadHandlerThreadV2 pthreadHandlerThreadV2 = C1269540j25.LIZIZ;
                    ThreadMethodProxy.start(pthreadHandlerThreadV2);
                    final Looper looper = pthreadHandlerThreadV2.getLooper();
                    TransmitHandler transmitHandler = new TransmitHandler(looper) { // from class: X.0j23
                        @Override // android.os.Handler
                        public final void handleMessage(Message message) {
                            try {
                                StackCarrier.replay(message);
                                LJI();
                            } finally {
                                StackCarrier.restore();
                            }
                        }

                        /* JADX WARN: Removed duplicated region for block: B:52:0x014d  */
                        /* JADX WARN: Removed duplicated region for block: B:61:0x016f  */
                        /* JADX WARN: Removed duplicated region for block: B:62:0x0174  */
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                            To view partially-correct add '--show-bad-code' argument
                        */
                        public static void LJI() {
                            /*
                                Method dump skipped, instructions count: 498
                                To view this dump add '--comments-level debug' option
                            */
                            throw new UnsupportedOperationException("Method not decompiled: X.HandlerC1269520j23.LJI():void");
                        }
                    };
                    QmiHandler.setName2(transmitHandler, "MemoryPeakDetector_install");
                    HandlerC1269520j23 handlerC1269520j23 = (HandlerC1269520j23) transmitHandler;
                    C1269540j25.LIZJ = handlerC1269520j23;
                    if (handlerC1269520j23 != null) {
                        JSONObject jSONObject2 = C1269590j2A.LIZ;
                        handlerC1269520j23.sendEmptyMessageDelayed(0, 180000L);
                    }
                    C1269540j25.LJ = true;
                }
            }
            INSTANCE.runInbackground(context, i);
        }
    }
}
