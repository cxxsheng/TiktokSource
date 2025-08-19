package com.bytedance.common.wschannel.utils;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Logger;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitScheduledThreadPoolExecutor;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* loaded from: classes47.dex */
public class WsAsyncIOTaskManager {
    public static final String TAG = "WsAsyncIOTaskManager";
    public static WsAsyncIOTaskManager sInstance;
    public ConcurrentHashMap<WsAsyncTask, ScheduledFuture> mFutureTasks = new ConcurrentHashMap<>();
    public ConcurrentHashMap<WsAsyncTask, Runnable> mRunnableTasks = new ConcurrentHashMap<>();
    public ScheduledThreadPoolExecutor mTaskExecutor = new TransmitScheduledThreadPoolExecutor(1, new WsThreadFactory("frontier"));

    public static WsAsyncIOTaskManager getInstance() {
        if (sInstance == null) {
            synchronized (WsAsyncIOTaskManager.class) {
                if (sInstance == null) {
                    sInstance = new WsAsyncIOTaskManager();
                }
            }
        }
        return sInstance;
    }

    public class InnerRunnable implements Runnable {
        public CallbackRunnable _d_p;
        public WsAsyncTask task;

        @Override // java.lang.Runnable
        public void run() {
            try {
                System.currentTimeMillis();
                this.task.run();
                Logger.debug();
            } catch (Throwable th) {
                try {
                    CatcherTrace.reportThrowable(th, "c.b.com.wsc4.ut.WsAsyncIOTaskManager$InnerRunnable", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                    if (this.task.isLoop()) {
                    }
                } finally {
                    if (!this.task.isLoop()) {
                        WsAsyncIOTaskManager.this.mFutureTasks.remove(this.task);
                        WsAsyncIOTaskManager.this.mRunnableTasks.remove(this.task);
                    }
                }
            }
        }

        public InnerRunnable(WsAsyncTask wsAsyncTask) {
            this.task = wsAsyncTask;
        }
    }

    public void removeTask(WsAsyncTask wsAsyncTask) {
        try {
            this.mTaskExecutor.remove(this.mRunnableTasks.remove(wsAsyncTask));
            ScheduledFuture scheduledFutureRemove = this.mFutureTasks.remove(wsAsyncTask);
            if (scheduledFutureRemove != null) {
                scheduledFutureRemove.cancel(true);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.com.wsc4.ut.WsAsyncIOTaskManager", "remta", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public void postTask(WsAsyncTask wsAsyncTask) {
        ScheduledFuture<?> scheduledFutureSchedule;
        if (wsAsyncTask == null) {
            return;
        }
        try {
            InnerRunnable innerRunnable = new InnerRunnable(wsAsyncTask);
            if (wsAsyncTask.isLoop()) {
                scheduledFutureSchedule = this.mTaskExecutor.scheduleWithFixedDelay(innerRunnable, wsAsyncTask.getInitialDelay(), wsAsyncTask.getLoopInterval(), TimeUnit.MILLISECONDS);
            } else {
                scheduledFutureSchedule = this.mTaskExecutor.schedule(innerRunnable, wsAsyncTask.getInitialDelay(), TimeUnit.MILLISECONDS);
            }
            this.mRunnableTasks.put(wsAsyncTask, innerRunnable);
            this.mFutureTasks.put(wsAsyncTask, scheduledFutureSchedule);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.com.wsc4.ut.WsAsyncIOTaskManager", "postTask", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }
}
