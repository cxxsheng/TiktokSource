package com.facebook.common.executors;

import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.ab.ImageQueueOptAB;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.lancet.FrescoLancet;
import com.ss.android.ugc.aweme.lancet.miuiwidget.MiuiOptLancet;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.concurrent.ConcurrentLinkedQueue;

/* loaded from: classes32.dex */
public class UiThreadImmediateExecutorService extends HandlerExecutorServiceImpl {
    public static UiThreadImmediateExecutorService a;

    public static UiThreadImmediateExecutorService getInstance() {
        if (a == null) {
            a = new UiThreadImmediateExecutorService();
        }
        return a;
    }

    public UiThreadImmediateExecutorService() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "UiThreadImmediateExecutorService_<init>");
        super(transmitHandler);
    }

    @Override // com.facebook.common.executors.HandlerExecutorServiceImpl, java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        if (MiuiOptLancet.INSTANCE.isMiuiWidget()) {
            if (isHandlerThread()) {
                runnable.run();
                return;
            } else {
                super.execute(runnable);
                return;
            }
        }
        if (!((Boolean) ImageQueueOptAB.LIZ.getValue()).booleanValue()) {
            if (isHandlerThread()) {
                runnable.run();
                return;
            } else {
                super.execute(runnable);
                return;
            }
        }
        if (ThreadMethodProxy.currentThread() == FrescoLancet.sMainThread) {
            runnable.run();
            return;
        }
        ConcurrentLinkedQueue<Runnable> concurrentLinkedQueue = FrescoLancet.sMainQueue;
        concurrentLinkedQueue.add(runnable);
        if (FrescoLancet.sConsuming.get() || FrescoLancet.sHasAddRunnable.get()) {
            return;
        }
        if (FrescoLancet.sHasWatchDogMsg.get()) {
            if (concurrentLinkedQueue.size() < FrescoLancet.sQueueSizeThreshold) {
                return;
            }
            FrescoLancet.sHasAddRunnable.set(true);
            ThreadUtils.runOnUiThread(new FrescoLancet.ConsumeRunnable());
            return;
        }
        FrescoLancet.sHasWatchDogMsg.set(true);
        ThreadUtils.LIZJ(FrescoLancet.sWatchDogTimeGap, new FrescoLancet.ConsumeRunnable());
    }
}
