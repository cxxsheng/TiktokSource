package com.ss.android.ugc.bytex.pthread.base.proxy;

import android.os.AsyncTask;
import com.ss.android.ugc.bytex.thread_rename.base.DefaultThreadFactory;
import java.util.ArrayDeque;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* loaded from: classes48.dex */
public abstract class PthreadAsyncTask<Params, Progress, Result> extends AsyncTask<Params, Progress, Result> {
    public static ThreadPoolExecutor THREAD_POOL_EXECUTOR = new PThreadPoolExecutor(15, 15, 3, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(), new DefaultThreadFactory("PthreadAsyncTask"));
    public static final Executor SERIAL_EXECUTOR = new SerialExecutor();

    public static class SerialExecutor implements Executor {
        public Runnable mActive;
        public final ArrayDeque<Runnable> mTasks;

        public SerialExecutor() {
            this.mTasks = new ArrayDeque<>();
        }

        @Override // java.util.concurrent.Executor
        public synchronized void execute(final Runnable runnable) {
            this.mTasks.offer(new Runnable() { // from class: com.ss.android.ugc.bytex.pthread.base.proxy.PthreadAsyncTask.SerialExecutor.1
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        runnable.run();
                    } finally {
                        SerialExecutor.this.scheduleNext();
                    }
                }
            });
            if (this.mActive == null) {
                scheduleNext();
            }
        }

        public synchronized void scheduleNext() {
            Runnable runnablePoll = this.mTasks.poll();
            this.mActive = runnablePoll;
            if (runnablePoll != null) {
                PthreadAsyncTask.THREAD_POOL_EXECUTOR.execute(runnablePoll);
            }
        }
    }

    public static void execute(Runnable runnable) {
        THREAD_POOL_EXECUTOR.execute(runnable);
    }

    public static void setMaxAsyncTaskThreadCount(int i) {
        THREAD_POOL_EXECUTOR.setCorePoolSize(i);
        THREAD_POOL_EXECUTOR.setMaximumPoolSize(i);
    }

    public final AsyncTask<Params, Progress, Result> execute1(Params... paramsArr) {
        return executeOnExecutor(THREAD_POOL_EXECUTOR, paramsArr);
    }
}
