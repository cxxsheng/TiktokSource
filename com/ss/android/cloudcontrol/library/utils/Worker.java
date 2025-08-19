package com.ss.android.cloudcontrol.library.utils;

import android.os.Handler;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;

/* loaded from: classes3.dex */
public class Worker {
    public static ExecutorService EXECUTOR;
    public static Handler handlerMain;

    public static void checkInit() {
        ExecutorService executorService = EXECUTOR;
        if (executorService == null || executorService.isTerminated() || handlerMain == null) {
            EXECUTOR = ThreadPoolHelper.getDefaultExecutor();
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "Worker_checkInit_handlerMain");
            handlerMain = transmitHandler;
        }
    }

    public static void destroy() {
        EXECUTOR.shutdown();
        try {
            if (!EXECUTOR.awaitTermination(1L, TimeUnit.SECONDS)) {
                EXECUTOR.shutdownNow();
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.clo13.library.ut.Worker", "des", "java/lang/Exception", ProfileManager.VERSION);
            EXECUTOR.shutdownNow();
            ThreadMethodProxy.currentThread().interrupt();
        }
    }

    public static void cancelMain(Runnable runnable) {
        checkInit();
        QmiHandler.removeCallbacks2(handlerMain, runnable);
    }

    public static void postMain(Runnable runnable) {
        checkInit();
        Handler handler = handlerMain;
        if (handler != null) {
            handler.post(runnable);
        }
    }

    public static void postWorker(Runnable runnable) {
        checkInit();
        try {
            EXECUTOR.execute(runnable);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.clo13.library.ut.Worker", "postWorker", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public static void postMain(Runnable runnable, int i) {
        checkInit();
        Handler handler = handlerMain;
        if (handler != null) {
            handler.postDelayed(runnable, i);
        }
    }
}
