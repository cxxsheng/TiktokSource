package kotlinx.coroutines;

import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.concurrent.locks.LockSupport;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class BlockingCoroutine<T> extends AbstractCoroutine<T> {
    public final Thread blockedThread;
    public final EventLoop eventLoop;

    @Override // kotlinx.coroutines.JobSupport
    public boolean isScopedCoroutine() {
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final T joinBlocking() throws Throwable {
        long jProcessNextEvent;
        EventLoop eventLoop = this.eventLoop;
        CompletedExceptionally completedExceptionally = null;
        if (eventLoop != null) {
            EventLoop.incrementUseCount$default(eventLoop, false, 1, null);
        }
        while (!Thread.interrupted()) {
            try {
                EventLoop eventLoop2 = this.eventLoop;
                if (eventLoop2 != null) {
                    jProcessNextEvent = eventLoop2.processNextEvent();
                } else {
                    jProcessNextEvent = Long.MAX_VALUE;
                }
                if (!isCompleted()) {
                    LockSupport.parkNanos(this, jProcessNextEvent);
                } else {
                    T t2 = (T) JobSupportKt.unboxState(getState$kotlinx_coroutines_core());
                    if (t2 instanceof CompletedExceptionally) {
                        completedExceptionally = (CompletedExceptionally) t2;
                    }
                    if (completedExceptionally == null) {
                        return t2;
                    }
                    throw completedExceptionally.cause;
                }
            } finally {
                EventLoop eventLoop3 = this.eventLoop;
                if (eventLoop3 != null) {
                    EventLoop.decrementUseCount$default(eventLoop3, false, 1, null);
                }
            }
        }
        InterruptedException interruptedException = new InterruptedException();
        cancelCoroutine(interruptedException);
        throw interruptedException;
    }

    @Override // kotlinx.coroutines.JobSupport
    public void afterCompletion(Object obj) {
        if (!Intrinsics.areEqual(ThreadMethodProxy.currentThread(), this.blockedThread)) {
            LockSupport.unpark(ThreadMethodProxy.getAttachThread(this.blockedThread));
        }
    }

    public BlockingCoroutine(CoroutineContext coroutineContext, Thread thread, EventLoop eventLoop) {
        super(coroutineContext, true, true);
        this.blockedThread = thread;
        this.eventLoop = eventLoop;
    }
}
