package com.bytedance.apm.thread;

import X.C1284890jQq;
import X.C1284900jQr;
import X.C1285790jSI;
import X.C1286230jT0;
import X.C460230HuU;
import X.InterfaceC1286530jTU;
import X.InterfaceRunnableC1286260jT3;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.GlobalProxyLancet;
import com.bytedance.apm.constant.ReportConsts;
import com.bytedance.apm.thread.AsyncEventManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.monitor.util.thread.AsyncTaskType;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;

/* loaded from: classes21.dex */
public class AsyncEventManager {
    public static long WAIT_INTERVAL_MS = 30000;
    public static long sPollingIntervalMs = 30000;
    public InterfaceC1286530jTU mAsyncTaskManager;
    public final InterfaceRunnableC1286260jT3 mControlledTimerRunnable;
    public volatile ExecutorService mExecutors;
    public volatile boolean mTaskSwitchOn;
    public final InterfaceRunnableC1286260jT3 mTimerRunnable;
    public CopyOnWriteArraySet<IMonitorTimeTask> monitorControlledTimeTaskList;
    public CopyOnWriteArraySet<IMonitorTimeTask> monitorTimeTaskList;

    public interface IMonitorTimeTask {
        void onTimeEvent(long j);
    }

    private Handler getHandler() {
        return null;
    }

    public static AsyncEventManager getInstance() {
        return C1285790jSI.LIZ;
    }

    public void stopTimer() {
        this.mTaskSwitchOn = false;
        removeCallbacks(this.mTimerRunnable);
        removeCallbacks(this.mControlledTimerRunnable);
    }

    public Looper getLooper() {
        if (getHandler() != null) {
            return getHandler().getLooper();
        }
        return null;
    }

    public AsyncEventManager() {
        this.mTaskSwitchOn = true;
        this.mTimerRunnable = new InterfaceRunnableC1286260jT3() { // from class: X.0jQt
            public CallbackRunnable _d_p;

            @Override // X.InterfaceRunnableC1286260jT3
            public final AsyncTaskType getTaskType() {
                return AsyncTaskType.LIGHT_WEIGHT;
            }

            @Override // java.lang.Runnable
            public final void run() {
                Iterator<AsyncEventManager.IMonitorTimeTask> it = this.a.monitorTimeTaskList.iterator();
                while (it.hasNext()) {
                    it.next().onTimeEvent(System.currentTimeMillis());
                }
                if (this.a.mTaskSwitchOn) {
                    this.a.postDelay((InterfaceRunnableC1286260jT3) this, AsyncEventManager.WAIT_INTERVAL_MS);
                }
            }
        };
        this.mControlledTimerRunnable = new InterfaceRunnableC1286260jT3() { // from class: X.0jQu
            public CallbackRunnable _d_p;

            @Override // X.InterfaceRunnableC1286260jT3
            public final AsyncTaskType getTaskType() {
                return AsyncTaskType.LIGHT_WEIGHT;
            }

            @Override // java.lang.Runnable
            public final void run() {
                Iterator<AsyncEventManager.IMonitorTimeTask> it = this.a.monitorControlledTimeTaskList.iterator();
                while (it.hasNext()) {
                    it.next().onTimeEvent(System.currentTimeMillis());
                }
                if (this.a.mTaskSwitchOn) {
                    this.a.postDelay((InterfaceRunnableC1286260jT3) this, AsyncEventManager.sPollingIntervalMs);
                }
            }
        };
        this.monitorTimeTaskList = new CopyOnWriteArraySet<>();
        this.monitorControlledTimeTaskList = new CopyOnWriteArraySet<>();
        this.mAsyncTaskManager = C1286230jT0.LIZ;
    }

    public boolean inWorkThread() {
        long jLongValue;
        if (this.mAsyncTaskManager != null) {
            long id = ThreadMethodProxy.currentThread().getId();
            InterfaceC1286530jTU interfaceC1286530jTU = this.mAsyncTaskManager;
            Long l = (Long) ((ConcurrentHashMap) ((C1284900jQr) interfaceC1286530jTU).LIZLLL).get(AsyncTaskType.LIGHT_WEIGHT);
            if (l != null) {
                jLongValue = l.longValue();
            } else {
                jLongValue = -1;
            }
            if (id == jLongValue) {
                return true;
            }
            return false;
        }
        return false;
    }

    public void resumeTimer() {
        this.mTaskSwitchOn = true;
        if (!this.monitorTimeTaskList.isEmpty()) {
            removeCallbacks(this.mTimerRunnable);
            postDelay(this.mTimerRunnable, WAIT_INTERVAL_MS);
        }
        if (!this.monitorControlledTimeTaskList.isEmpty()) {
            removeCallbacks(this.mControlledTimerRunnable);
            postDelay(this.mControlledTimerRunnable, sPollingIntervalMs);
        }
    }

    public static void setPollingIntervalMs(long j) {
        sPollingIntervalMs = Math.max(j, ReportConsts.MIN_POLLING_INTERVAL_LIMIT_MS);
    }

    public void removeCallbacks(InterfaceRunnableC1286260jT3 interfaceRunnableC1286260jT3) {
        InterfaceC1286530jTU interfaceC1286530jTU = this.mAsyncTaskManager;
        if (interfaceC1286530jTU != null && interfaceRunnableC1286260jT3 != null) {
            ((C1284900jQr) interfaceC1286530jTU).LJIIIZ(interfaceRunnableC1286260jT3);
        }
    }

    public void sendMessage(Message message) {
        if (getHandler() != null) {
            getHandler().sendMessage(message);
        }
    }

    public void post(Runnable runnable) {
        if (this.mAsyncTaskManager != null && runnable != null && this.mTaskSwitchOn) {
            ((C1284900jQr) this.mAsyncTaskManager).LJII(wrapLightWeightTaskRunnable(runnable, "post"));
        }
    }

    public void removeTimeTask(IMonitorTimeTask iMonitorTimeTask) {
        if (iMonitorTimeTask != null) {
            try {
                this.monitorTimeTaskList.remove(iMonitorTimeTask);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.apm.thr2.AsyncEventManager", "removeTimeTask", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    }

    public void addControlledTimeTask(IMonitorTimeTask iMonitorTimeTask) {
        if (iMonitorTimeTask != null) {
            try {
                if (this.mTaskSwitchOn) {
                    this.monitorControlledTimeTaskList.add(iMonitorTimeTask);
                    removeCallbacks(this.mControlledTimerRunnable);
                    postDelay(this.mControlledTimerRunnable, sPollingIntervalMs);
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.apm.thr2.AsyncEventManager", "addControlledTimeTask", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    }

    public void addTimeTask(IMonitorTimeTask iMonitorTimeTask) {
        if (iMonitorTimeTask != null) {
            try {
                if (this.mTaskSwitchOn && !this.monitorTimeTaskList.contains(iMonitorTimeTask)) {
                    this.monitorTimeTaskList.add(iMonitorTimeTask);
                    removeCallbacks(this.mTimerRunnable);
                    postDelay(this.mTimerRunnable, WAIT_INTERVAL_MS);
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.apm.thr2.AsyncEventManager", "addTimeTask", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    }

    public void injectExecutor(final ExecutorService executorService) {
        this.mExecutors = executorService;
        InterfaceC1286530jTU interfaceC1286530jTU = this.mAsyncTaskManager;
        if (interfaceC1286530jTU != null) {
            final C460230HuU c460230HuULIZJ = ((C1284900jQr) interfaceC1286530jTU).LIZJ();
            if (executorService == null) {
                c460230HuULIZJ.c = null;
                c460230HuULIZJ.d = null;
            } else {
                c460230HuULIZJ.getClass();
                if (executorService instanceof ThreadPoolExecutor) {
                    c460230HuULIZJ.d = (ThreadPoolExecutor) executorService;
                }
                c460230HuULIZJ.c = (ExecutorService) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance(executorService.getClass().getClassLoader(), new Class[]{ExecutorService.class}, new InvocationHandler() { // from class: X.0HuV
                    @Override // java.lang.reflect.InvocationHandler
                    public final Object invoke(Object obj, Method method, Object[] objArr) {
                        Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, executorService, objArr);
                        c460230HuULIZJ.getClass();
                        return objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke;
                    }
                });
            }
        }
    }

    public void removeControlledTimeTask(IMonitorTimeTask iMonitorTimeTask) {
        if (iMonitorTimeTask != null) {
            try {
                this.monitorControlledTimeTaskList.remove(iMonitorTimeTask);
                if (this.monitorControlledTimeTaskList.isEmpty()) {
                    removeCallbacks(this.mControlledTimerRunnable);
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.apm.thr2.AsyncEventManager", "removeControlledTimeTask", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    }

    public void submitTask(Runnable runnable) {
        if (this.mExecutors == null) {
            synchronized (this) {
                if (this.mExecutors == null) {
                    InterfaceC1286530jTU interfaceC1286530jTU = this.mAsyncTaskManager;
                    if (interfaceC1286530jTU != null) {
                        this.mExecutors = ((C1284900jQr) interfaceC1286530jTU).LIZJ();
                    } else {
                        this.mExecutors = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newFixedThreadPool(1, new ThreadFactory() { // from class: X.0iEs
                            @Override // java.util.concurrent.ThreadFactory
                            public final Thread newThread(Runnable runnable2) {
                                return new TransmitThread(runnable2, "Apm_Normal");
                            }
                        });
                    }
                }
            }
        }
        if (this.mExecutors != null) {
            this.mExecutors.submit(runnable);
        }
    }

    private InterfaceRunnableC1286260jT3 wrapLightWeightTaskRunnable(Runnable runnable, String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AsyncEventManager-");
        sb.append(str);
        return new C1284890jQq(AsyncTaskType.LIGHT_WEIGHT, runnable, StringBuilderCache.release(sb));
    }

    public void postDelay(InterfaceRunnableC1286260jT3 interfaceRunnableC1286260jT3, long j) {
        if (this.mAsyncTaskManager != null && interfaceRunnableC1286260jT3 != null && this.mTaskSwitchOn) {
            ((C1284900jQr) this.mAsyncTaskManager).LJIIIIZZ(interfaceRunnableC1286260jT3, j);
        }
    }

    public void postDelay(Runnable runnable, long j) {
        if (this.mAsyncTaskManager != null && runnable != null && this.mTaskSwitchOn) {
            ((C1284900jQr) this.mAsyncTaskManager).LJIIIIZZ(wrapLightWeightTaskRunnable(runnable, "postDelayed"), j);
        }
    }
}
