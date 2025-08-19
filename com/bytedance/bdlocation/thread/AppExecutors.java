package com.bytedance.bdlocation.thread;

import android.os.Handler;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.concurrent.Executor;
import java.util.concurrent.ThreadPoolExecutor;

/* loaded from: classes41.dex */
public class AppExecutors {
    public static volatile AppExecutors instance;
    public final Executor DISK_IO;
    public final ThreadPoolExecutor LBS_LIGHT_LOCATION_EXECUTOR;
    public final Executor MAIN_THREAD;
    public final Executor NETWORK_IO;

    public Executor diskIO() {
        return this.DISK_IO;
    }

    public ThreadPoolExecutor lbsLightLocationExecutor() {
        return this.LBS_LIGHT_LOCATION_EXECUTOR;
    }

    public Executor mainThread() {
        return this.MAIN_THREAD;
    }

    public Executor networkIO() {
        return this.NETWORK_IO;
    }

    /* loaded from: classes45.dex */
    public static class MainThreadExecutor implements Executor {
        public Handler mMainThreadHandler;

        public MainThreadExecutor() {
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "AppExecutors$MainThreadExecutor_<init>_mMainThreadHandler");
            this.mMainThreadHandler = transmitHandler;
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            this.mMainThreadHandler.post(runnable);
        }
    }

    public boolean isMainThread() {
        if (ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) == ThreadMethodProxy.currentThread()) {
            return true;
        }
        return false;
    }

    public static AppExecutors getInstance() {
        if (instance == null) {
            synchronized (AppExecutors.class) {
                if (instance == null) {
                    instance = new AppExecutors(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor(), LocationFixedThreadPool.newFixedThreadPool(5), new MainThreadExecutor(), LocationFixedThreadPool.newFixedThreadPool(3));
                }
            }
        }
        return instance;
    }

    public AppExecutors(Executor executor, Executor executor2, Executor executor3, ThreadPoolExecutor threadPoolExecutor) {
        this.DISK_IO = executor;
        this.NETWORK_IO = executor2;
        this.MAIN_THREAD = executor3;
        this.LBS_LIGHT_LOCATION_EXECUTOR = threadPoolExecutor;
    }
}
