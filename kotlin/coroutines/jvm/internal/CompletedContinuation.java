package kotlin.coroutines.jvm.internal;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;

/* loaded from: classes54.dex */
public final class CompletedContinuation implements Continuation<Object> {
    public static final CompletedContinuation INSTANCE = new CompletedContinuation();

    public String toString() {
        return "This continuation is already complete";
    }

    @Override // kotlin.coroutines.Continuation
    public CoroutineContext getContext() {
        "This continuation is already complete".toString();
        throw new IllegalStateException("This continuation is already complete");
    }

    @Override // kotlin.coroutines.Continuation
    public void resumeWith(Object obj) {
        "This continuation is already complete".toString();
        throw new IllegalStateException("This continuation is already complete");
    }
}
