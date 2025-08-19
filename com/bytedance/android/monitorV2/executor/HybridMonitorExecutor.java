package com.bytedance.android.monitorV2.executor;

import android.os.Handler;
import android.os.Looper;
import com.GlobalProxyLancet;
import com.bytedance.android.monitorV2.util.ExceptionUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThreadPoolExecutor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class HybridMonitorExecutor {
    public static final Handler handler;
    public static ExecutorService sExecutor;
    public static final HybridMonitorExecutor INSTANCE = new HybridMonitorExecutor();
    public static final int corePoolSize = 4;
    public static final int maximumPoolSize = 8;
    public static final long keepAliveTime = 15;

    static {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "HybridMonitorExecutor_<clinit>_handler");
        handler = transmitHandler;
    }

    public final ExecutorService getExecutor() {
        if (sExecutor == null) {
            sExecutor = new TransmitThreadPoolExecutor(corePoolSize, maximumPoolSize, keepAliveTime, TimeUnit.SECONDS, new LinkedBlockingQueue(), new ThreadPoolExecutor.DiscardPolicy());
        }
        ExecutorService executorService = sExecutor;
        Intrinsics.checkNotNull(executorService);
        return executorService;
    }

    public final void setExecutor(ExecutorService value) {
        Intrinsics.checkNotNullParameter(value, "value");
        sExecutor = value;
    }

    public final void post(final Function0<Unit> runnable) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        getExecutor().execute(new Runnable() { // from class: X.02P9
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                try {
                    runnable.invoke();
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.mon1.exe.HybridMonitorExecutor$post$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                    ExceptionUtil.handleException(e);
                }
            }
        });
    }

    public final void runOnMain(Runnable runnable) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        if (!Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), Looper.myLooper())) {
            handler.post(runnable);
        } else {
            runnable.run();
        }
    }

    public final void submit(final Runnable runnable) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        getExecutor().execute(new Runnable(runnable) { // from class: X.02Pg
            public CallbackRunnable _d_p;
            public final Runnable a;

            @Override // java.lang.Runnable
            public final void run() {
                try {
                    this.a.run();
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.mon1.exc8.mon38", "ru", "java/lang/Exception", ProfileManager.VERSION);
                    ExceptionUtil.handleException(e);
                }
            }

            {
                Intrinsics.checkNotNullParameter(runnable, "realRunnable");
                this.a = runnable;
            }
        });
    }

    public final void runOnUiThread(final Function0<Unit> runnable) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        handler.post(new Runnable() { // from class: X.02Oz
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                try {
                    runnable.invoke();
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.mon1.exe.HybridMonitorExecutor$runOnUiThread$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                    ExceptionUtil.handleException(e);
                }
            }
        });
    }

    public final void runOnUiThread(final Function0<Unit> runnable, long j) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        handler.postDelayed(new Runnable() { // from class: X.02P0
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                try {
                    runnable.invoke();
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.mon1.exe.HybridMonitorExecutor$runOnUiThread$2", "ru", "java/lang/Exception", ProfileManager.VERSION);
                    ExceptionUtil.handleException(e);
                }
            }
        }, j);
    }
}
