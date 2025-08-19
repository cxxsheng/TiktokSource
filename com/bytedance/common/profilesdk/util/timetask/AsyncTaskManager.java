package com.bytedance.common.profilesdk.util.timetask;

import O.O;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.profilesdk.util.Logger;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitScheduledThreadPoolExecutor;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* loaded from: classes21.dex */
public class AsyncTaskManager {
    public static Map<AsyncTaskManagerType, AsyncTaskManager> map = new HashMap();
    public ConcurrentHashMap<AsyncTask, ScheduledFuture> futureTasks = new ConcurrentHashMap<>();
    public ConcurrentHashMap<AsyncTask, Runnable> runnableTasks = new ConcurrentHashMap<>();
    public ScheduledThreadPoolExecutor taskExecutor;

    public class InnerRunnable implements Runnable {
        public CallbackRunnable _d_p;
        public AsyncTask task;

        @Override // java.lang.Runnable
        public void run() {
            try {
                Logger.d("async task [START]");
                this.task.run();
                Logger.d("async task [FINISH]");
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.com.pro41.uti.timetask.AsyncTaskManager$InnerRunnable", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                Logger.e(O.C("thread ", ThreadMethodProxy.currentThread().getName(), " exception"), th);
            }
        }

        public InnerRunnable(AsyncTask asyncTask) {
            this.task = asyncTask;
        }
    }

    public AsyncTaskManager(String str) {
        this.taskExecutor = new TransmitScheduledThreadPoolExecutor(1, new SingleThreadFactory(str));
    }

    public static synchronized AsyncTaskManager getInstance(AsyncTaskManagerType asyncTaskManagerType) {
        AsyncTaskManager asyncTaskManager;
        if (asyncTaskManagerType != null) {
            asyncTaskManager = map.get(asyncTaskManagerType);
            if (asyncTaskManager == null) {
                asyncTaskManager = new AsyncTaskManager(asyncTaskManagerType.name());
                map.put(asyncTaskManagerType, asyncTaskManager);
            }
        } else {
            throw new IllegalArgumentException("AsyncTaskManagerType must be not null!");
        }
        return asyncTaskManager;
    }

    public void removeTask(AsyncTask asyncTask) {
        try {
            this.taskExecutor.remove(this.runnableTasks.remove(asyncTask));
            ScheduledFuture scheduledFutureRemove = this.futureTasks.remove(asyncTask);
            if (scheduledFutureRemove != null) {
                scheduledFutureRemove.cancel(true);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.com.pro41.uti.timetask.AsyncTaskManager", "remta", "java/lang/Throwable", ProfileManager.VERSION);
            Logger.e("removeTask failed", th);
        }
    }

    public void sendTask(AsyncTask asyncTask) {
        ScheduledFuture<?> scheduledFutureSchedule;
        if (asyncTask == null) {
            return;
        }
        try {
            InnerRunnable innerRunnable = new InnerRunnable(asyncTask);
            if (asyncTask.isLoop()) {
                scheduledFutureSchedule = this.taskExecutor.scheduleWithFixedDelay(innerRunnable, asyncTask.getInitialDelay(), asyncTask.getLoopInterval(), TimeUnit.MILLISECONDS);
            } else {
                scheduledFutureSchedule = this.taskExecutor.schedule(innerRunnable, asyncTask.getInitialDelay(), TimeUnit.MILLISECONDS);
            }
            this.runnableTasks.put(asyncTask, innerRunnable);
            this.futureTasks.put(asyncTask, scheduledFutureSchedule);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.com.pro41.uti.timetask.AsyncTaskManager", "sendTask", "java/lang/Throwable", ProfileManager.VERSION);
            Logger.e("sendTask failed.", th);
        }
    }
}
