package com.bytedance.common.graphics;

import X.C1283360jON;
import X.C1284350jPy;
import X.InterfaceC1282620jNB;
import X.InterfaceC1283390jOQ;
import android.app.Activity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.monitor.collector.PerfMonitorManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* loaded from: classes21.dex */
public class GraphicsMonitor {
    public static ScheduledFuture<?> gpuFuture;
    public static ScheduledExecutorService gpuScheduleService;
    public static InterfaceC1282620jNB lifecycleService;
    public static long sCollectInterval;
    public static long sCollectWindow;
    public static CopyOnWriteArrayList<GraphicsUpdateListener> graphicsUpdateListeners = new CopyOnWriteArrayList<>();
    public static int startTime = 0;
    public static boolean isInit = false;
    public static volatile boolean isPause = false;
    public static boolean isInitGraphicsLoad = false;
    public static double gpuLoadDataOnce = -1.0d;

    public static native void closeStatistical();

    public static native double getStatisticOnceData();

    public static native void openStatistical(boolean z);

    public static native boolean startHook();

    public static synchronized double getByteGpu() {
        return gpuLoadDataOnce;
    }

    public static synchronized boolean isStart() {
        boolean z;
        if (startTime <= 0) {
            z = false;
        } else {
            z = true;
        }
        return z;
    }

    public static synchronized void start() {
        start(false);
    }

    public static synchronized void init() {
        if (isInit) {
            return;
        }
        sCollectInterval = 15000L;
        sCollectWindow = 100L;
        InterfaceC1282620jNB interfaceC1282620jNB = (InterfaceC1282620jNB) C1283360jON.LIZ(InterfaceC1282620jNB.class);
        lifecycleService = interfaceC1282620jNB;
        if (interfaceC1282620jNB == null) {
            return;
        }
        interfaceC1282620jNB.LIZ(new InterfaceC1283390jOQ() { // from class: com.bytedance.common.graphics.GraphicsMonitor.1
            @Override // X.InterfaceC1283390jOQ
            public void onActivityCreated(Activity activity) {
            }

            @Override // X.InterfaceC1283390jOQ
            public void onActivityPause(Activity activity) {
            }

            @Override // X.InterfaceC1283390jOQ
            public void onActivityResume(Activity activity) {
            }

            @Override // X.InterfaceC1283390jOQ
            public void onActivityStarted(Activity activity) {
            }

            @Override // X.InterfaceC1283390jOQ
            public void onBackground(Activity activity) {
                GraphicsMonitor.isPause = true;
            }

            @Override // X.InterfaceC1283390jOQ
            public void onFront(Activity activity) {
                GraphicsMonitor.isPause = false;
            }
        });
        if (lifecycleService.isForeground()) {
            isPause = false;
        }
        isInit = true;
    }

    public static void initGraphicsLoad() {
        isInitGraphicsLoad = true;
        try {
            PerfMonitorManager.loadLibrary(C1284350jPy.LIZIZ);
            startHook();
            gpuScheduleService = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newScheduledThreadPool(0);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.com.gra3.GraphicsMonitor", "initGraphicsLoad", "java/lang/Throwable", ProfileManager.VERSION);
            isInitGraphicsLoad = false;
        }
    }

    public static synchronized void stop() {
        if (isInit && isStart()) {
            int i = startTime - 1;
            startTime = i;
            if (i > 0) {
                return;
            }
            ScheduledFuture<?> scheduledFuture = gpuFuture;
            if (scheduledFuture != null) {
                scheduledFuture.cancel(true);
            }
            gpuLoadDataOnce = -1.0d;
        }
    }

    public static void unRegisterGraphicsUpdateListener(GraphicsUpdateListener graphicsUpdateListener) {
        graphicsUpdateListeners.remove(graphicsUpdateListener);
    }

    public static void registerGraphicsUpdateListener(GraphicsUpdateListener graphicsUpdateListener) {
        if (graphicsUpdateListener != null && !graphicsUpdateListeners.contains(graphicsUpdateListener)) {
            graphicsUpdateListeners.add(graphicsUpdateListener);
        }
    }

    public static synchronized void start(final boolean z) {
        if (!isInit) {
            return;
        }
        if (!isInitGraphicsLoad) {
            initGraphicsLoad();
        }
        ScheduledExecutorService scheduledExecutorService = gpuScheduleService;
        if (scheduledExecutorService == null) {
            return;
        }
        int i = startTime + 1;
        startTime = i;
        if (i > 1) {
            return;
        }
        Runnable runnable = new Runnable() { // from class: com.bytedance.common.graphics.GraphicsMonitor.2
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                try {
                    if (!GraphicsMonitor.isPause) {
                        GraphicsMonitor.openStatistical(z);
                        Thread.sleep(GraphicsMonitor.sCollectWindow);
                        GraphicsMonitor.closeStatistical();
                        GraphicsMonitor.gpuLoadDataOnce = GraphicsMonitor.getStatisticOnceData();
                        Iterator<GraphicsUpdateListener> it = GraphicsMonitor.graphicsUpdateListeners.iterator();
                        while (it.hasNext()) {
                            it.next().onGraphicsUpdate(GraphicsMonitor.gpuLoadDataOnce);
                        }
                        return;
                    }
                    GraphicsMonitor.gpuLoadDataOnce = -1.0d;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.com.gra3.GraphicsMonitor$2", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                }
            }
        };
        long j = sCollectInterval;
        gpuFuture = scheduledExecutorService.scheduleWithFixedDelay(runnable, j, j, TimeUnit.MILLISECONDS);
    }
}
