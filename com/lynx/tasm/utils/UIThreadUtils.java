package com.lynx.tasm.utils;

import android.os.Handler;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.lynx.tasm.base.Assertions;
import com.ss.android.ugc.bytex.async.stack.AsyncStackHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;

/* loaded from: classes32.dex */
public class UIThreadUtils {
    public static volatile Handler sMainHandler;

    public static void assertNotOnUiThread() {
        Assertions.assertCondition(!isOnUiThread(), "Expected not to run on UI thread!");
    }

    public static void assertOnUiThread() {
        Assertions.assertCondition(isOnUiThread(), "Expected to run on UI thread!");
    }

    public static boolean isOnUiThread() {
        if (ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) == ThreadMethodProxy.currentThread()) {
            return true;
        }
        return false;
    }

    public static Handler getUiThreadHandler() {
        if (sMainHandler == null) {
            synchronized (UIThreadUtils.class) {
                if (sMainHandler == null) {
                    TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                    QmiHandler.setName2(transmitHandler, "UIThreadUtils_getUiThreadHandler_sMainHandler");
                    sMainHandler = transmitHandler;
                }
            }
        }
        return sMainHandler;
    }

    public static void postAtFrontOfQueueOnUiThread(Runnable runnable) {
        AsyncStackHandler.postAtFrontOfQueue(getUiThreadHandler(), runnable);
    }

    public static void runOnUiThread(Runnable runnable) {
        getUiThreadHandler().post(runnable);
    }

    public static void runOnUiThreadImmediately(Runnable runnable) {
        if (isOnUiThread()) {
            runnable.run();
        } else {
            runOnUiThread(runnable);
        }
    }

    public static void runOnUiThreadImmediatelyWithPostAtFront(Runnable runnable) {
        if (isOnUiThread()) {
            runnable.run();
        } else {
            postAtFrontOfQueueOnUiThread(runnable);
        }
    }

    public static void removeCallbacks(Runnable runnable, Object obj) {
        QmiHandler.removeCallbacks2(getUiThreadHandler(), runnable, obj);
    }

    public static void runOnUiThread(Runnable runnable, long j) {
        getUiThreadHandler().postDelayed(runnable, j);
    }

    public static void runOnUiThreadAtTime(Runnable runnable, Object obj, long j) {
        getUiThreadHandler().postAtTime(runnable, obj, j);
    }
}
