package com.ss.android.ugc.nimbleworker.core;

import android.os.Handler;
import android.os.Looper;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.concurrent.Executor;

/* loaded from: classes13.dex */
public final class DefaultExecutors {
    public static Executor mainExecutor;

    public static class MainExecutor implements Executor {
        public final Handler handler;

        public MainExecutor() {
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "DefaultExecutors$MainExecutor_<init>_handler");
            this.handler = transmitHandler;
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            if (Looper.myLooper() == GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) {
                runnable.run();
            } else {
                this.handler.post(runnable);
            }
        }
    }

    public static Executor getMainExecutor() {
        if (mainExecutor == null) {
            synchronized (DefaultExecutors.class) {
                if (mainExecutor == null) {
                    mainExecutor = new MainExecutor();
                }
            }
        }
        return mainExecutor;
    }
}
