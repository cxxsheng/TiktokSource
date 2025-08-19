package kotlinx.coroutines;

import kotlin.Result;
import kotlin.ResultKt;

/* loaded from: classes6.dex */
public final class ResumeAwaitOnCompletion<T> extends JobNode {
    public final CancellableContinuationImpl<T> continuation;

    /* JADX WARN: Multi-variable type inference failed */
    public ResumeAwaitOnCompletion(CancellableContinuationImpl<? super T> cancellableContinuationImpl) {
        this.continuation = cancellableContinuationImpl;
    }

    @Override // kotlinx.coroutines.InternalCompletionHandler
    public void invoke(Throwable th) {
        Object state$kotlinx_coroutines_core = getJob().getState$kotlinx_coroutines_core();
        if (state$kotlinx_coroutines_core instanceof CompletedExceptionally) {
            CancellableContinuationImpl<T> cancellableContinuationImpl = this.continuation;
            Object objCreateFailure = ResultKt.createFailure(((CompletedExceptionally) state$kotlinx_coroutines_core).cause);
            Result.m1866constructorimpl(objCreateFailure);
            cancellableContinuationImpl.resumeWith(objCreateFailure);
            return;
        }
        CancellableContinuationImpl<T> cancellableContinuationImpl2 = this.continuation;
        Object objUnboxState = JobSupportKt.unboxState(state$kotlinx_coroutines_core);
        Result.m1866constructorimpl(objUnboxState);
        cancellableContinuationImpl2.resumeWith(objUnboxState);
    }
}
