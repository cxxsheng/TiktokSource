package com.bytedance.vmsdk.jsbridge.utils;

import android.os.Looper;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;

/* loaded from: classes21.dex */
public class SystemThread {
    public Thread mAndroidThread;
    public long mNativeThread;

    public static native void nativeRun(long j);

    public void join() {
        try {
            ThreadMethodProxy.join(this.mAndroidThread);
        } catch (InterruptedException e) {
            CatcherTrace.reportThrowable(e, "c.b.vms.j.ut.SystemThread", "join", "java/lang/InterruptedException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public void stop() {
        Looper looperMyLooper = Looper.myLooper();
        if (ThreadMethodProxy.currentThread() == this.mAndroidThread && looperMyLooper != null) {
            ThreadMethodProxy.quit(looperMyLooper);
        }
    }

    public static void attachMainThread(final long j) {
        if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper() == Looper.myLooper()) {
            nativeRun(j);
            return;
        }
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "SystemThread_attachMainThread");
        transmitHandler.post(new Runnable() { // from class: com.bytedance.vmsdk.jsbridge.utils.SystemThread.2
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                SystemThread.nativeRun(j);
            }
        });
    }

    private void createAndroidThread(String str, int i) {
        TransmitThread transmitThread = new TransmitThread(new Runnable() { // from class: com.bytedance.vmsdk.jsbridge.utils.SystemThread.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_prepare();
                SystemThread.nativeRun(SystemThread.this.mNativeThread);
                Looper.loop();
            }
        }, str);
        this.mAndroidThread = transmitThread;
        ThreadMethodProxy.setPriority(transmitThread, i);
        ThreadMethodProxy.start(this.mAndroidThread);
    }

    public static SystemThread create(long j, String str, int i) {
        return new SystemThread(j, str, i);
    }

    public SystemThread(long j, String str, int i) {
        this.mNativeThread = j;
        createAndroidThread(str, i);
    }
}
