package kotlinx.coroutines;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.ExceptionsKt__ExceptionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.scheduling.Task;

/* loaded from: classes6.dex */
public abstract class DispatchedTask<T> extends Task {
    public CallbackRunnable _d_p;
    public int resumeMode;

    public void cancelCompletedResult$kotlinx_coroutines_core(Object obj, Throwable th) {
    }

    public abstract Continuation<T> getDelegate$kotlinx_coroutines_core();

    /* JADX WARN: Multi-variable type inference failed */
    public <T> T getSuccessfulResult$kotlinx_coroutines_core(Object obj) {
        return obj;
    }

    public abstract Object takeState$kotlinx_coroutines_core();

    /* JADX WARN: Removed duplicated region for block: B:23:0x007c A[Catch: all -> 0x00a5, DONT_GENERATE, TRY_LEAVE, TryCatch #0 {all -> 0x00a5, blocks: (B:3:0x0002, B:5:0x001e, B:21:0x0076, B:23:0x007c, B:31:0x009b, B:34:0x00a4, B:33:0x00a1, B:7:0x0024, B:9:0x0032, B:11:0x003a, B:13:0x0044, B:15:0x004a, B:18:0x005f, B:19:0x006a), top: B:41:0x0002, inners: #2 }] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void run() {
        /*
            r10 = this;
            kotlinx.coroutines.scheduling.TaskContext r4 = r10.taskContext
            kotlin.coroutines.Continuation r1 = r10.getDelegate$kotlinx_coroutines_core()     // Catch: java.lang.Throwable -> La5
            java.lang.String r0 = "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<T of kotlinx.coroutines.DispatchedTask>"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r0)     // Catch: java.lang.Throwable -> La5
            kotlinx.coroutines.internal.DispatchedContinuation r1 = (kotlinx.coroutines.internal.DispatchedContinuation) r1     // Catch: java.lang.Throwable -> La5
            kotlin.coroutines.Continuation<T> r7 = r1.continuation     // Catch: java.lang.Throwable -> La5
            java.lang.Object r0 = r1.countOrElement     // Catch: java.lang.Throwable -> La5
            kotlin.coroutines.CoroutineContext r5 = r7.getContext()     // Catch: java.lang.Throwable -> La5
            java.lang.Object r3 = kotlinx.coroutines.internal.ThreadContextKt.updateThreadContext(r5, r0)     // Catch: java.lang.Throwable -> La5
            kotlinx.coroutines.internal.Symbol r0 = kotlinx.coroutines.internal.ThreadContextKt.NO_THREAD_ELEMENTS     // Catch: java.lang.Throwable -> La5
            r2 = 0
            if (r3 == r0) goto L23
            kotlinx.coroutines.UndispatchedCoroutine r9 = kotlinx.coroutines.CoroutineContextKt.updateUndispatchedCompletion(r7, r5, r3)     // Catch: java.lang.Throwable -> La5
            goto L24
        L23:
            r9 = r2
        L24:
            kotlin.coroutines.CoroutineContext r1 = r7.getContext()     // Catch: java.lang.Throwable -> L98
            java.lang.Object r8 = r10.takeState$kotlinx_coroutines_core()     // Catch: java.lang.Throwable -> L98
            java.lang.Throwable r6 = r10.getExceptionalResult$kotlinx_coroutines_core(r8)     // Catch: java.lang.Throwable -> L98
            if (r6 != 0) goto L6a
            int r0 = r10.resumeMode     // Catch: java.lang.Throwable -> L98
            boolean r0 = kotlinx.coroutines.DispatchedTaskKt.isCancellableMode(r0)     // Catch: java.lang.Throwable -> L98
            if (r0 == 0) goto L5f
            kotlinx.coroutines.Job$Key r0 = kotlinx.coroutines.Job.Key     // Catch: java.lang.Throwable -> L98
            kotlin.coroutines.CoroutineContext$Element r1 = r1.get(r0)     // Catch: java.lang.Throwable -> L98
            kotlinx.coroutines.Job r1 = (kotlinx.coroutines.Job) r1     // Catch: java.lang.Throwable -> L98
            if (r1 == 0) goto L5c
            boolean r0 = r1.isActive()     // Catch: java.lang.Throwable -> L98
            if (r0 != 0) goto L5c
            java.util.concurrent.CancellationException r0 = r1.getCancellationException()     // Catch: java.lang.Throwable -> L98
            r10.cancelCompletedResult$kotlinx_coroutines_core(r8, r0)     // Catch: java.lang.Throwable -> L98
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r0)     // Catch: java.lang.Throwable -> L98
            kotlin.Result.m1866constructorimpl(r0)     // Catch: java.lang.Throwable -> L98
            r7.resumeWith(r0)     // Catch: java.lang.Throwable -> L98
            goto L74
        L5c:
            if (r6 == 0) goto L5f
            goto L6a
        L5f:
            java.lang.Object r0 = r10.getSuccessfulResult$kotlinx_coroutines_core(r8)     // Catch: java.lang.Throwable -> L98
            kotlin.Result.m1866constructorimpl(r0)     // Catch: java.lang.Throwable -> L98
            r7.resumeWith(r0)     // Catch: java.lang.Throwable -> L98
            goto L74
        L6a:
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r6)     // Catch: java.lang.Throwable -> L98
            kotlin.Result.m1866constructorimpl(r0)     // Catch: java.lang.Throwable -> L98
            r7.resumeWith(r0)     // Catch: java.lang.Throwable -> L98
        L74:
            if (r9 == 0) goto L7c
            boolean r0 = r9.clearThreadContext()     // Catch: java.lang.Throwable -> La5
            if (r0 == 0) goto L7f
        L7c:
            kotlinx.coroutines.internal.ThreadContextKt.restoreThreadContext(r5, r3)     // Catch: java.lang.Throwable -> La5
        L7f:
            r4.afterTask()     // Catch: java.lang.Throwable -> L88
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L88
            kotlin.Result.m1866constructorimpl(r0)     // Catch: java.lang.Throwable -> L88
            goto L90
        L88:
            r0 = move-exception
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r0)
            kotlin.Result.m1866constructorimpl(r0)
        L90:
            java.lang.Throwable r0 = kotlin.Result.m1869exceptionOrNullimpl(r0)
            r10.handleFatalException$kotlinx_coroutines_core(r2, r0)
            return
        L98:
            r1 = move-exception
            if (r9 == 0) goto La1
            boolean r0 = r9.clearThreadContext()     // Catch: java.lang.Throwable -> La5
            if (r0 == 0) goto La4
        La1:
            kotlinx.coroutines.internal.ThreadContextKt.restoreThreadContext(r5, r3)     // Catch: java.lang.Throwable -> La5
        La4:
            throw r1     // Catch: java.lang.Throwable -> La5
        La5:
            r1 = move-exception
            r4.afterTask()     // Catch: java.lang.Throwable -> Laf
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> Laf
            kotlin.Result.m1866constructorimpl(r0)     // Catch: java.lang.Throwable -> Laf
            goto Lb7
        Laf:
            r0 = move-exception
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r0)
            kotlin.Result.m1866constructorimpl(r0)
        Lb7:
            java.lang.Throwable r0 = kotlin.Result.m1869exceptionOrNullimpl(r0)
            r10.handleFatalException$kotlinx_coroutines_core(r1, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.DispatchedTask.run():void");
    }

    public DispatchedTask(int i) {
        this.resumeMode = i;
    }

    public Throwable getExceptionalResult$kotlinx_coroutines_core(Object obj) {
        CompletedExceptionally completedExceptionally;
        if (!(obj instanceof CompletedExceptionally) || (completedExceptionally = (CompletedExceptionally) obj) == null) {
            return null;
        }
        return completedExceptionally.cause;
    }

    public final void handleFatalException$kotlinx_coroutines_core(Throwable th, Throwable th2) {
        if (th == null) {
            if (th2 == null) {
                return;
            } else {
                th = th2;
            }
        } else if (th2 != null) {
            ExceptionsKt__ExceptionsKt.addSuppressed(th, th2);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Fatal exception in coroutines machinery for ");
        sb.append(this);
        sb.append(". Please read KDoc to 'handleFatalException' method and report this incident to maintainers");
        String strRelease = StringBuilderCache.release(sb);
        Intrinsics.checkNotNull(th);
        CoroutineExceptionHandlerKt.handleCoroutineException(getDelegate$kotlinx_coroutines_core().getContext(), new CoroutinesInternalError(strRelease, th));
    }
}
