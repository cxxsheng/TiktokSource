package com.ttnet.org.chromium.base.task;

import android.os.Binder;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.hook.AsyncTaskHook;
import com.ttnet.org.chromium.base.Log;
import com.ttnet.org.chromium.base.ThreadUtils;
import com.ttnet.org.chromium.base.TraceEvent;
import com.ttnet.org.chromium.base.metrics.RecordHistogram;
import com.ttnet.org.chromium.base.task.AsyncTask;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.FutureTask;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes48.dex */
public abstract class AsyncTask<Result> {
    public final AsyncTask<Result>.NamedFutureTask mFuture;
    public volatile int mStatus;
    public final Callable<Result> mWorker;
    public static final Executor THREAD_POOL_EXECUTOR = new Executor() { // from class: X.1HCs
        @Override // java.util.concurrent.Executor
        public final void execute(Runnable runnable) {
            AsyncTask.lambda$static$0(runnable);
        }
    };
    public static final Executor SERIAL_EXECUTOR = new SerialExecutor();
    public static final StealRunnableHandler STEAL_RUNNABLE_HANDLER = new StealRunnableHandler();
    public final AtomicBoolean mCancelled = new AtomicBoolean();
    public final AtomicBoolean mTaskInvoked = new AtomicBoolean();

    public abstract Result doInBackground();

    public void onCancelled() {
    }

    public abstract void onPostExecute(Result result);

    public void onPreExecute() {
    }

    public final int getStatus() {
        return this.mStatus;
    }

    /* loaded from: classes3.dex */
    public class NamedFutureTask extends FutureTask<Result> {
        public CallbackRunnable _d_p;

        public Class getBlamedClass() {
            return AsyncTask.this.getClass();
        }

        @Override // java.util.concurrent.FutureTask
        public void done() {
            try {
                AsyncTask.this.postResultIfNotInvoked(get());
            } catch (InterruptedException e) {
                Log.w("AsyncTask", e.toString(), new Object[0]);
            } catch (CancellationException unused) {
                AsyncTask.this.postResultIfNotInvoked(null);
            } catch (ExecutionException e2) {
                throw new RuntimeException("An error occurred while executing doInBackground()", e2.getCause());
            }
        }

        @Override // java.util.concurrent.FutureTask, java.util.concurrent.RunnableFuture, java.lang.Runnable
        public void run() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("AsyncTask.run: ");
            sb.append(AsyncTask.this.mFuture.getBlamedClass().getName());
            TraceEvent traceEventScoped = TraceEvent.scoped(StringBuilderCache.release(sb));
            try {
                super.run();
                if (traceEventScoped != null) {
                    traceEventScoped.close();
                }
            } catch (Throwable th) {
                if (traceEventScoped != null) {
                    try {
                        traceEventScoped.close();
                        throw th;
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                        throw th;
                    }
                }
                throw th;
            }
        }

        public NamedFutureTask(Callable<Result> callable) {
            super(callable);
        }
    }

    public static class StealRunnableHandler implements RejectedExecutionHandler {
        public StealRunnableHandler() {
        }

        @Override // java.util.concurrent.RejectedExecutionHandler
        public void rejectedExecution(Runnable runnable, ThreadPoolExecutor threadPoolExecutor) {
            AsyncTask.THREAD_POOL_EXECUTOR.execute(runnable);
        }
    }

    public final boolean isCancelled() {
        return this.mCancelled.get();
    }

    public AsyncTask() {
        Callable<Result> callable = new Callable<Result>() { // from class: com.ttnet.org.chromium.base.task.AsyncTask.1
            @Override // java.util.concurrent.Callable
            public Result call() {
                AsyncTask.this.mTaskInvoked.set(true);
                Result result = null;
                try {
                    result = (Result) AsyncTask.this.doInBackground();
                    Binder.flushPendingCommands();
                    return result;
                } finally {
                }
            }
        };
        this.mWorker = callable;
        this.mFuture = new NamedFutureTask(callable);
    }

    public static void takeOverAndroidThreadPool() {
        ThreadPoolExecutor threadPoolExecutor = (ThreadPoolExecutor) AsyncTaskHook.delegateExecutor(android.os.AsyncTask.THREAD_POOL_EXECUTOR);
        threadPoolExecutor.setRejectedExecutionHandler(STEAL_RUNNABLE_HANDLER);
        threadPoolExecutor.shutdown();
    }

    public final int getUmaStatus() {
        if (this.mStatus == 1 && !this.mTaskInvoked.get()) {
            return 0;
        }
        return this.mStatus;
    }

    private void executionPreamble() {
        if (this.mStatus != 0) {
            int i = this.mStatus;
            if (i != 1) {
                if (i == 2) {
                    throw new IllegalStateException("Cannot execute task: the task has already been executed (a task can be executed only once)");
                }
            } else {
                throw new IllegalStateException("Cannot execute task: the task is already running.");
            }
        }
        this.mStatus = 1;
        onPreExecute();
    }

    public final Result get() {
        String strRelease;
        int umaStatus = getUmaStatus();
        if (umaStatus != 2 && ThreadUtils.runningOnUiThread()) {
            RecordHistogram.recordEnumeratedHistogram("Android.Jank.AsyncTaskGetOnUiThreadStatus", umaStatus, 3);
            StackTraceElement[] stackTrace = new Exception().getStackTrace();
            if (stackTrace.length > 1) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(stackTrace[1].getClassName());
                sb.append('.');
                sb.append(stackTrace[1].getMethodName());
                sb.append('.');
                strRelease = StringBuilderCache.release(sb);
            } else {
                strRelease = "";
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(strRelease);
            sb2.append("AsyncTask.get");
            TraceEvent traceEventScoped = TraceEvent.scoped(StringBuilderCache.release(sb2));
            try {
                Result result = this.mFuture.get();
                if (traceEventScoped != null) {
                    traceEventScoped.close();
                }
                return result;
            } catch (Throwable th) {
                if (traceEventScoped != null) {
                    try {
                        traceEventScoped.close();
                        throw th;
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                        throw th;
                    }
                }
                throw th;
            }
        }
        return this.mFuture.get();
    }

    public void onCancelled(Result result) {
        onCancelled();
    }

    public static /* synthetic */ void lambda$static$0(Runnable runnable) {
        PostTask.postTask(TaskTraits.BEST_EFFORT_MAY_BLOCK, runnable);
    }

    public final boolean cancel(boolean z) {
        this.mCancelled.set(true);
        return this.mFuture.cancel(z);
    }

    public final AsyncTask<Result> executeOnExecutor(Executor executor) {
        executionPreamble();
        executor.execute(this.mFuture);
        return this;
    }

    public final AsyncTask<Result> executeOnTaskRunner(TaskRunner taskRunner) {
        executionPreamble();
        taskRunner.postTask(this.mFuture);
        return this;
    }

    public final AsyncTask<Result> executeWithTaskTraits(TaskTraits taskTraits) {
        executionPreamble();
        PostTask.postTask(taskTraits, this.mFuture);
        return this;
    }

    public void postResultIfNotInvoked(Result result) {
        if (!this.mTaskInvoked.get()) {
            postResult(result);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: finish, reason: merged with bridge method [inline-methods] */
    public void lambda$postResult$1(Result result) {
        if (isCancelled()) {
            onCancelled(result);
        } else {
            onPostExecute(result);
        }
        this.mStatus = 2;
    }

    public void postResult(final Result result) {
        if (this instanceof BackgroundOnlyAsyncTask) {
            this.mStatus = 2;
        } else {
            ThreadUtils.postOnUiThread(new Runnable() { // from class: X.1HCt
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$postResult$1(result);
                }
            });
        }
    }

    public final Result get(long j, TimeUnit timeUnit) {
        String strRelease;
        int umaStatus = getUmaStatus();
        if (umaStatus != 2 && ThreadUtils.runningOnUiThread()) {
            RecordHistogram.recordEnumeratedHistogram("Android.Jank.AsyncTaskGetOnUiThreadStatus", umaStatus, 3);
            StackTraceElement[] stackTrace = new Exception().getStackTrace();
            if (stackTrace.length > 1) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(stackTrace[1].getClassName());
                sb.append('.');
                sb.append(stackTrace[1].getMethodName());
                sb.append('.');
                strRelease = StringBuilderCache.release(sb);
            } else {
                strRelease = "";
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(strRelease);
            sb2.append("AsyncTask.get");
            TraceEvent traceEventScoped = TraceEvent.scoped(StringBuilderCache.release(sb2));
            try {
                Result result = this.mFuture.get(j, timeUnit);
                if (traceEventScoped != null) {
                    traceEventScoped.close();
                }
                return result;
            } catch (Throwable th) {
                if (traceEventScoped != null) {
                    try {
                        traceEventScoped.close();
                        throw th;
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                        throw th;
                    }
                }
                throw th;
            }
        }
        return this.mFuture.get(j, timeUnit);
    }
}
