package com.bytedance.vmsdk.utils;

import android.os.Handler;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.vmsdk.jsbridge.utils.Assertions;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.io.FileInputStream;
import java.io.IOException;

/* loaded from: classes3.dex */
public class ThreadUtils {
    public static Handler sMainHandler;
    public static String sProcessName;
    public static boolean sProcessNameRead;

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

    public static synchronized String getProcessName() {
        if (!sProcessNameRead) {
            sProcessNameRead = true;
            try {
                sProcessName = readProcessName();
            } catch (IOException e) {
                CatcherTrace.reportThrowable(e, "c.b.vms.ut.ThreadUtils", "getProcessName", "java/io/IOException", ProfileManager.VERSION);
            }
        }
        return sProcessName;
    }

    public static String readProcessName() throws IOException {
        byte[] bArr = new byte[64];
        FileInputStream fileInputStream = new FileInputStream("/proc/self/cmdline");
        try {
            int i = fileInputStream.read(bArr);
            int iIndexOf = indexOf(bArr, 0, i, (byte) 0);
            if (iIndexOf > 0) {
                i = iIndexOf;
            }
            return new String(bArr, 0, i);
        } finally {
            fileInputStream.close();
        }
    }

    public static void runOnUiThreadImmediately(Runnable runnable) {
        if (isOnUiThread()) {
            runnable.run();
        } else {
            runOnUiThread(runnable);
        }
    }

    public static void runOnUiThread(Runnable runnable) {
        synchronized (ThreadUtils.class) {
            if (sMainHandler == null) {
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "ThreadUtils_runOnUiThread_sMainHandler");
                sMainHandler = transmitHandler;
            }
        }
        sMainHandler.post(runnable);
    }

    public static void removeCallbacks(Runnable runnable, Object obj) {
        synchronized (ThreadUtils.class) {
            if (sMainHandler == null) {
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "ThreadUtils_removeCallbacks_sMainHandler");
                sMainHandler = transmitHandler;
            }
        }
        QmiHandler.removeCallbacks2(sMainHandler, runnable, obj);
    }

    public static void runOnUiThread(Runnable runnable, long j) {
        synchronized (ThreadUtils.class) {
            if (sMainHandler == null) {
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "ThreadUtils_runOnUiThread_sMainHandler");
                sMainHandler = transmitHandler;
            }
        }
        sMainHandler.postDelayed(runnable, j);
    }

    public static void runOnUiThreadAtTime(Runnable runnable, Object obj, long j) {
        synchronized (ThreadUtils.class) {
            if (sMainHandler == null) {
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "ThreadUtils_runOnUiThreadAtTime_sMainHandler");
                sMainHandler = transmitHandler;
            }
        }
        sMainHandler.postAtTime(runnable, obj, j);
    }

    public static int indexOf(byte[] bArr, int i, int i2, byte b) {
        for (int i3 = 0; i3 < bArr.length; i3++) {
            if (bArr[i3] == b) {
                return i3;
            }
        }
        return -1;
    }
}
