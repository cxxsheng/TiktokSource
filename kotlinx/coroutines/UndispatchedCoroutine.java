package kotlinx.coroutines;

import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.ContinuationInterceptor;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.internal.ScopeCoroutine;
import kotlinx.coroutines.internal.ThreadContextKt;

/* loaded from: classes6.dex */
public final class UndispatchedCoroutine<T> extends ScopeCoroutine<T> {
    public volatile boolean threadLocalIsSet;
    public final ThreadLocal<Pair<CoroutineContext, Object>> threadStateToRecover;

    public final boolean clearThreadContext() {
        boolean z;
        if (this.threadLocalIsSet && this.threadStateToRecover.get() == null) {
            z = true;
        } else {
            z = false;
        }
        this.threadStateToRecover.remove();
        return !z;
    }

    @Override // kotlinx.coroutines.internal.ScopeCoroutine, kotlinx.coroutines.AbstractCoroutine
    public void afterResume(Object obj) {
        if (this.threadLocalIsSet) {
            Pair<CoroutineContext, Object> pair = this.threadStateToRecover.get();
            if (pair != null) {
                ThreadContextKt.restoreThreadContext(pair.getFirst(), pair.getSecond());
            }
            this.threadStateToRecover.remove();
        }
        Object objRecoverResult = CompletionStateKt.recoverResult(obj, this.uCont);
        Continuation<T> continuation = this.uCont;
        CoroutineContext context = continuation.getContext();
        UndispatchedCoroutine<?> undispatchedCoroutineUpdateUndispatchedCompletion = null;
        Object objUpdateThreadContext = ThreadContextKt.updateThreadContext(context, null);
        if (objUpdateThreadContext != ThreadContextKt.NO_THREAD_ELEMENTS) {
            undispatchedCoroutineUpdateUndispatchedCompletion = CoroutineContextKt.updateUndispatchedCompletion(continuation, context, objUpdateThreadContext);
        }
        try {
            this.uCont.resumeWith(objRecoverResult);
        } finally {
            if (undispatchedCoroutineUpdateUndispatchedCompletion == null || undispatchedCoroutineUpdateUndispatchedCompletion.clearThreadContext()) {
                ThreadContextKt.restoreThreadContext(context, objUpdateThreadContext);
            }
        }
    }

    public final void saveThreadContext(CoroutineContext coroutineContext, Object obj) {
        this.threadLocalIsSet = true;
        this.threadStateToRecover.set(TuplesKt.to(coroutineContext, obj));
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public UndispatchedCoroutine(CoroutineContext coroutineContext, Continuation<? super T> continuation) {
        CoroutineContext coroutineContextPlus;
        UndispatchedMarker undispatchedMarker = UndispatchedMarker.INSTANCE;
        if (coroutineContext.get(undispatchedMarker) == null) {
            coroutineContextPlus = coroutineContext.plus(undispatchedMarker);
        } else {
            coroutineContextPlus = coroutineContext;
        }
        super(coroutineContextPlus, continuation);
        this.threadStateToRecover = new ThreadLocal<>();
        if (!(continuation.getContext().get(ContinuationInterceptor.Key) instanceof CoroutineDispatcher)) {
            Object objUpdateThreadContext = ThreadContextKt.updateThreadContext(coroutineContext, null);
            ThreadContextKt.restoreThreadContext(coroutineContext, objUpdateThreadContext);
            saveThreadContext(coroutineContext, objUpdateThreadContext);
        }
    }
}
