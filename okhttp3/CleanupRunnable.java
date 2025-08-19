package okhttp3;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitScheduledThreadPoolExecutor;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThreadPoolExecutor;
import java.io.IOException;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* loaded from: classes21.dex */
public class CleanupRunnable implements Runnable {
    public static final ScheduledExecutorService executorService = new TransmitScheduledThreadPoolExecutor(1, Executors.defaultThreadFactory());
    public CallbackRunnable _d_p;
    public final ConnectionPool connectionPool;
    public final Executor executor = new TransmitThreadPoolExecutor(0, 1, 10, TimeUnit.SECONDS, new LinkedBlockingQueue());
    public final Runnable dispatchTask = new Runnable() { // from class: X.0iW5
        @Override // java.lang.Runnable
        public final void run() {
            this.a.lambda$new$0();
        }
    };
    public Future<?> pollTask = null;

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$0() {
        this.executor.execute(this);
    }

    public void commit() {
        this.executor.execute(this);
    }

    public void immediatelyRunPollTask() {
        Future<?> future;
        synchronized (this.connectionPool) {
            future = this.pollTask;
            this.pollTask = null;
        }
        if (future != null && future.cancel(false)) {
            commit();
        }
    }

    @Override // java.lang.Runnable
    public void run() throws IOException {
        long jCleanup;
        do {
            jCleanup = this.connectionPool.cleanup(System.nanoTime());
            if (jCleanup == -1) {
                return;
            }
        } while (jCleanup <= 0);
        synchronized (this.connectionPool) {
            this.pollTask = executorService.schedule(this.dispatchTask, jCleanup, TimeUnit.NANOSECONDS);
        }
    }

    public CleanupRunnable(ConnectionPool connectionPool) {
        this.connectionPool = connectionPool;
    }
}
