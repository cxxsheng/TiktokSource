package kotlinx.coroutines;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Unit;

/* loaded from: classes54.dex */
public final class ResumeUndispatchedRunnable implements Runnable {
    public CallbackRunnable _d_p;
    public final CancellableContinuation<Unit> continuation;
    public final CoroutineDispatcher dispatcher;

    @Override // java.lang.Runnable
    public void run() {
        this.continuation.resumeUndispatched(this.dispatcher, Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ResumeUndispatchedRunnable(CoroutineDispatcher coroutineDispatcher, CancellableContinuation<? super Unit> cancellableContinuation) {
        this.dispatcher = coroutineDispatcher;
        this.continuation = cancellableContinuation;
    }
}
