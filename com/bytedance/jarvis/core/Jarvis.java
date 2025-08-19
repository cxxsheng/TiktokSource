package com.bytedance.jarvis.core;

import X.AbstractC1259290ilY;
import X.C1258210ijo;
import X.C1258350ik2;
import X.C1258740ikf;
import X.C1258750ikg;
import X.C1258760ikh;
import X.C1259250ilU;
import X.C1259260ilV;
import X.C1260320inD;
import X.C1260330inE;
import X.C1260360inH;
import X.C1260390inK;
import X.C1260510inW;
import X.C1260520inX;
import X.C1260530inY;
import X.C1260540inZ;
import X.C1260560inb;
import X.C1260990ioI;
import X.C1261240ioh;
import X.C1261420ioz;
import X.C440470H8w;
import X.C440490H8y;
import X.InterfaceC1252310iaI;
import X.RunnableC1259240ilT;
import X.RunnableC1260500inV;
import Y.ARunnableS155S0000000_27;
import Y.ARunnableS160S0200000_27;
import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.jarvis.common.JarvisClock;
import com.bytedance.jarvis.core.config.PackedMonitorConfig;
import com.bytedance.jarvis.core.scene.monitor.MainThreadSlowGCMonitor;
import com.bytedance.jarvis.core.scene.monitor.ScreenRecordMonitorConfig;
import com.bytedance.jarvis.core.scene.monitor.SpikeAllocationMonitor;
import com.bytedance.jarvis.core.scene.monitor.SpikeCPUTimeMonitor;
import com.bytedance.jarvis.core.util.JavaAllocationListener;
import com.bytedance.jarvis.trace.binder.BinderMonitor;
import com.bytedance.jarvis.trace.fps.JankFrameCollector;
import com.bytedance.jarvis.trace.fps.JankFrameMonitorConfig;
import com.bytedance.jarvis.trace.fps.JankMessageMonitorConfig;
import com.bytedance.jarvis.trace.lock.LockMonitor;
import com.bytedance.jarvis.trace.message.MessageMonitor;
import com.bytedance.jarvis.trace.metrics.MetricsMonitorConfig;
import com.bytedance.jarvis.trace.stack.SamplingMonitor;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.HashSet;
import java.util.Random;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes21.dex */
public class Jarvis {
    public static long LIZJ;
    public static PackedMonitorConfig LIZLLL;
    public static final AtomicBoolean LIZ = new AtomicBoolean();
    public static final AtomicBoolean LIZIZ = new AtomicBoolean();
    public static boolean sEnabled = false;

    public static native boolean nativeCheckShadowAndroid15();

    public static native boolean nativeInitOnMain(Thread thread);

    public static native void nativePause();

    public static native void nativeResume();

    public static boolean LIZIZ() {
        return LIZ.get();
    }

    public static void LIZLLL() {
        if (LIZIZ.compareAndSet(true, false)) {
            nativePause();
            JavaAllocationListener.pause();
        }
    }

    public static void LJ() {
        if (LIZIZ.compareAndSet(false, true)) {
            LIZJ = System.nanoTime();
            nativeResume();
            JavaAllocationListener.resume();
        }
    }

    public static void LJFF(PackedMonitorConfig packedMonitorConfig) {
        if (!LIZIZ()) {
            return;
        }
        new C1260530inY();
        LIZLLL = packedMonitorConfig;
        if (packedMonitorConfig != null) {
            JarvisClock.init();
            SystemClock.uptimeMillis();
            BinderMonitor.INSTANCE.updateMonitorConfig(packedMonitorConfig.getBinderMonitorConfig());
            SystemClock.uptimeMillis();
            LockMonitor.INSTANCE.updateMonitorConfig(packedMonitorConfig.getLockMonitorConfig());
            SystemClock.uptimeMillis();
            SamplingMonitor.INSTANCE.updateMonitorConfig(packedMonitorConfig.getSamplingMonitorConfig());
            SystemClock.uptimeMillis();
            MessageMonitor.INSTANCE.updateMonitorConfig(packedMonitorConfig.getMessageMonitorConfig());
            SystemClock.uptimeMillis();
            C1260540inZ c1260540inZ = C1260540inZ.LIZIZ;
            JankFrameMonitorConfig jankFrameMonitorConfig = packedMonitorConfig.getJankFrameMonitorConfig();
            c1260540inZ.LIZ = jankFrameMonitorConfig;
            JankFrameCollector.INSTANCE.updateConfig(jankFrameMonitorConfig);
            SystemClock.uptimeMillis();
            C1260560inb c1260560inb = C1260560inb.LJIIIZ;
            JankMessageMonitorConfig jankMessageMonitorConfig = packedMonitorConfig.getJankMessageMonitorConfig();
            if (jankMessageMonitorConfig != null && jankMessageMonitorConfig.isOpen() && !c1260560inb.LIZ) {
                if (C1260560inb.LJIIJ.nextDouble() < jankMessageMonitorConfig.getUserSampleRate()) {
                    c1260560inb.LIZ = true;
                    c1260560inb.LIZIZ = jankMessageMonitorConfig.getThreshold();
                    c1260560inb.LIZJ = jankMessageMonitorConfig.getInterval();
                    c1260560inb.LIZLLL = jankMessageMonitorConfig.getMessageSampleRate();
                    if (!C1260990ioI.LIZ.contains(c1260560inb)) {
                        HashSet<InterfaceC1252310iaI> hashSet = new HashSet<>(C1260990ioI.LIZ);
                        hashSet.add(c1260560inb);
                        C1260990ioI.LIZ = hashSet;
                    }
                }
            }
            SystemClock.uptimeMillis();
            C1258740ikf.j.e = packedMonitorConfig.getAnrMonitorConfig();
            SystemClock.uptimeMillis();
            C1258760ikh.k.e = packedMonitorConfig.getAppStartMonitorConfig();
            SystemClock.uptimeMillis();
            AbstractC1259290ilY.l = packedMonitorConfig.getVideoPlayMonitorConfig();
            SystemClock.uptimeMillis();
            C1260510inW c1260510inW = C1260520inX.LIZ;
            MetricsMonitorConfig metricsMonitorConfig = packedMonitorConfig.getMetricsMonitorConfig();
            if (metricsMonitorConfig != null) {
                synchronized (c1260510inW) {
                    if (metricsMonitorConfig.isOpen() && metricsMonitorConfig.getSamplingRate() > 0.0d) {
                        if (new Random().nextDouble() <= metricsMonitorConfig.getSamplingRate()) {
                            Handler handlerLIZIZ = C440490H8y.LIZIZ();
                            handlerLIZIZ.post(new ARunnableS160S0200000_27(c1260510inW, metricsMonitorConfig, 25));
                            RunnableC1260500inV runnableC1260500inV = c1260510inW.LIZ;
                            if (runnableC1260500inV == null) {
                                RunnableC1260500inV runnableC1260500inV2 = new RunnableC1260500inV(metricsMonitorConfig.getCheckIntervalSeconds() * 1000, handlerLIZIZ);
                                c1260510inW.LIZ = runnableC1260500inV2;
                                handlerLIZIZ.postDelayed(runnableC1260500inV2, metricsMonitorConfig.getCheckIntervalSeconds() * 1000);
                            } else {
                                runnableC1260500inV.b = metricsMonitorConfig.getCheckIntervalSeconds() * 1000;
                            }
                        }
                    } else {
                        RunnableC1260500inV runnableC1260500inV3 = c1260510inW.LIZ;
                        if (runnableC1260500inV3 != null) {
                            runnableC1260500inV3.c = true;
                        }
                    }
                }
            }
            SystemClock.uptimeMillis();
            C1258750ikg.h.e = packedMonitorConfig.getFeedbackMonitorConfig();
            SystemClock.uptimeMillis();
            SpikeAllocationMonitor.INSTANCE.updateMonitorConfig(packedMonitorConfig.getSpikeAllocationMonitorConfig());
            SystemClock.uptimeMillis();
            MainThreadSlowGCMonitor.INSTANCE.updateMonitorConfig(packedMonitorConfig.getMainThreadSlowGCMonitorConfig());
            SystemClock.uptimeMillis();
            SpikeCPUTimeMonitor.INSTANCE.updateMonitorConfig(packedMonitorConfig.getSpikeCPUTimeMonitorConfig());
            SystemClock.uptimeMillis();
            C1259250ilU.i.e = packedMonitorConfig.getContinuousDropMonitorConfig();
            SystemClock.uptimeMillis();
            ScreenRecordMonitorConfig screenRecordMonitorConfig = packedMonitorConfig.getScreenRecordMonitorConfig();
            C1259260ilV.i.e = screenRecordMonitorConfig;
            C1259260ilV.j.e = screenRecordMonitorConfig;
            SystemClock.uptimeMillis();
            RunnableC1259240ilT.i.e = packedMonitorConfig.getAnrRiskMonitorConfig();
            SystemClock.uptimeMillis();
            return;
        }
        JarvisClock.init();
        SystemClock.uptimeMillis();
        BinderMonitor.INSTANCE.updateMonitorConfig(null);
        SystemClock.uptimeMillis();
        LockMonitor.INSTANCE.updateMonitorConfig(null);
        SystemClock.uptimeMillis();
        SamplingMonitor.INSTANCE.updateMonitorConfig(null);
        SystemClock.uptimeMillis();
        MessageMonitor.INSTANCE.updateMonitorConfig(null);
        SystemClock.uptimeMillis();
        C1260540inZ.LIZIZ.LIZ = null;
        JankFrameCollector.INSTANCE.updateConfig(null);
        SystemClock.uptimeMillis();
        SystemClock.uptimeMillis();
        C1258740ikf.j.e = null;
        SystemClock.uptimeMillis();
        C1258760ikh.k.e = null;
        SystemClock.uptimeMillis();
        AbstractC1259290ilY.l = null;
        SystemClock.uptimeMillis();
        SystemClock.uptimeMillis();
        C1258750ikg.h.e = null;
        SystemClock.uptimeMillis();
        SpikeAllocationMonitor.INSTANCE.updateMonitorConfig(null);
        SystemClock.uptimeMillis();
        MainThreadSlowGCMonitor.INSTANCE.updateMonitorConfig(null);
        SystemClock.uptimeMillis();
        SpikeCPUTimeMonitor.INSTANCE.updateMonitorConfig(null);
        SystemClock.uptimeMillis();
        C1259250ilU.i.e = null;
        SystemClock.uptimeMillis();
        C1259260ilV.i.e = null;
        C1259260ilV.j.e = null;
        SystemClock.uptimeMillis();
        RunnableC1259240ilT.i.e = null;
        SystemClock.uptimeMillis();
    }

    public static void LIZJ(Application application, PackedMonitorConfig packedMonitorConfig, C1260360inH c1260360inH, ExecutorService executorService, C1258350ik2 c1258350ik2, C1258210ijo c1258210ijo) {
        C1260320inD.LIZ = c1258350ik2;
        JavaAllocationListener.setImplementation(c1258210ijo);
        new C1260530inY();
        Context applicationContext = application.getApplicationContext();
        if (applicationContext == null) {
            applicationContext = application;
        }
        C1260390inK.LIZ = applicationContext;
        C1261420ioz c1261420iozLIZ = C1261420ioz.LIZ();
        c1261420iozLIZ.getClass();
        application.registerActivityLifecycleCallbacks(c1261420iozLIZ);
        if (C1260330inE.LIZ == null) {
            C1260330inE.LIZ = c1260360inH;
        }
        C440470H8w.LIZIZ(executorService);
        if (Build.VERSION.SDK_INT == 34) {
            String str = Build.MANUFACTURER;
            if (str.contains("samsung") || str.contains("motorola")) {
                return;
            }
        }
        new C1260530inY();
        try {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary("jarvis-trace");
                SystemClock.uptimeMillis();
                if (nativeCheckShadowAndroid15()) {
                    C1261240ioh.LIZIZ("jarvis do not support shadow android 15", new Object[0]);
                    return;
                }
                if (!LIZ.compareAndSet(false, true)) {
                    C1261240ioh.LIZIZ("initialized already, just skip!", new Object[0]);
                    return;
                }
                Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
                if (looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper == Looper.myLooper()) {
                    nativeInitOnMain(ThreadMethodProxy.currentThread());
                } else {
                    new QmiHandler(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper, "Jarvis_init").post(new ARunnableS155S0000000_27(72));
                }
                LJFF(packedMonitorConfig);
                LIZIZ.set(true);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ja.com.JarvisSo", "lo", "java/lang/Exception", ProfileManager.VERSION);
                C1261240ioh.LIZIZ("initialized already, just skip!", new Object[0]);
                SystemClock.uptimeMillis();
                C1261240ioh.LIZIZ("jarvis so load failed", new Object[0]);
            }
        } finally {
            SystemClock.uptimeMillis();
        }
    }
}
