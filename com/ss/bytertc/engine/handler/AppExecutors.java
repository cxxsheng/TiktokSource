package com.ss.bytertc.engine.handler;

import android.os.Handler;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.concurrent.Executor;

/* loaded from: classes45.dex */
public class AppExecutors {
    public static final AppExecutors INSTANCE = new AppExecutors(new MainThreadExecutor());
    public final Executor mMainThread;

    public static AppExecutors getInstance() {
        return INSTANCE;
    }

    public Executor mainThread() {
        return this.mMainThread;
    }

    public static class MainThreadExecutor implements Executor {
        public Handler mainThreadHandler;

        public MainThreadExecutor() {
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "AppExecutors$MainThreadExecutor_<init>_mainThreadHandler");
            this.mainThreadHandler = transmitHandler;
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            this.mainThreadHandler.post(runnable);
        }
    }

    public AppExecutors(Executor executor) {
        this.mMainThread = executor;
    }
}
