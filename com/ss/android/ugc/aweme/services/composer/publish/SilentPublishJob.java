package com.ss.android.ugc.aweme.services.composer.publish;

import android.content.Intent;
import java.util.concurrent.CancellationException;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;
import kotlinx.coroutines.ChildHandle;
import kotlinx.coroutines.ChildJob;
import kotlinx.coroutines.DisposableHandle;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.selects.SelectClause0;

/* loaded from: classes6.dex */
public final class SilentPublishJob implements Job, ISilentPublishJob {
    public final /* synthetic */ Job $$delegate_0;
    public final ActionHandler actionHandler;

    @Override // kotlinx.coroutines.Job
    public ChildHandle attachChild(ChildJob child) {
        Intrinsics.checkNotNullParameter(child, "child");
        return this.$$delegate_0.attachChild(child);
    }

    @Override // kotlinx.coroutines.Job
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Since 1.2.0, binary compatibility with versions <= 1.1.x")
    public /* synthetic */ void cancel() {
        this.$$delegate_0.cancel();
    }

    @Override // kotlinx.coroutines.Job
    public void cancel(CancellationException cancellationException) {
        this.$$delegate_0.cancel(cancellationException);
    }

    @Override // kotlinx.coroutines.Job
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Since 1.2.0, binary compatibility with versions <= 1.1.x")
    public /* synthetic */ boolean cancel(Throwable th) {
        return this.$$delegate_0.cancel(th);
    }

    @Override // kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
    public <R> R fold(R r, Function2<? super R, ? super CoroutineContext.Element, ? extends R> operation) {
        Intrinsics.checkNotNullParameter(operation, "operation");
        return (R) this.$$delegate_0.fold(r, operation);
    }

    @Override // kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
    public <E extends CoroutineContext.Element> E get(CoroutineContext.Key<E> key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return (E) this.$$delegate_0.get(key);
    }

    @Override // kotlinx.coroutines.Job
    public CancellationException getCancellationException() {
        return this.$$delegate_0.getCancellationException();
    }

    @Override // kotlinx.coroutines.Job
    public Sequence<Job> getChildren() {
        return this.$$delegate_0.getChildren();
    }

    @Override // kotlin.coroutines.CoroutineContext.Element
    public CoroutineContext.Key<?> getKey() {
        return this.$$delegate_0.getKey();
    }

    @Override // kotlinx.coroutines.Job
    public SelectClause0 getOnJoin() {
        return this.$$delegate_0.getOnJoin();
    }

    @Override // kotlinx.coroutines.Job
    public Job getParent() {
        return this.$$delegate_0.getParent();
    }

    @Override // kotlinx.coroutines.Job
    public DisposableHandle invokeOnCompletion(Function1<? super Throwable, Unit> handler) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        return this.$$delegate_0.invokeOnCompletion(handler);
    }

    @Override // kotlinx.coroutines.Job
    public DisposableHandle invokeOnCompletion(boolean z, boolean z2, Function1<? super Throwable, Unit> handler) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        return this.$$delegate_0.invokeOnCompletion(z, z2, handler);
    }

    @Override // kotlinx.coroutines.Job
    public boolean isActive() {
        return this.$$delegate_0.isActive();
    }

    @Override // kotlinx.coroutines.Job
    public boolean isCancelled() {
        return this.$$delegate_0.isCancelled();
    }

    @Override // kotlinx.coroutines.Job
    public boolean isCompleted() {
        return this.$$delegate_0.isCompleted();
    }

    @Override // kotlinx.coroutines.Job
    public Object join(Continuation<? super Unit> continuation) {
        return this.$$delegate_0.join(continuation);
    }

    @Override // kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
    public CoroutineContext minusKey(CoroutineContext.Key<?> key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.$$delegate_0.minusKey(key);
    }

    @Override // kotlin.coroutines.CoroutineContext
    public CoroutineContext plus(CoroutineContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.$$delegate_0.plus(context);
    }

    @Override // kotlinx.coroutines.Job
    @Deprecated(level = DeprecationLevel.ERROR, message = "Operator '+' on two Job objects is meaningless. Job is a coroutine context element and `+` is a set-sum operator for coroutine contexts. The job to the right of `+` just replaces the job the left of `+`.")
    public Job plus(Job other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return this.$$delegate_0.plus(other);
    }

    @Override // kotlinx.coroutines.Job
    public boolean start() {
        return this.$$delegate_0.start();
    }

    /* loaded from: classes5.dex */
    public static final class ActionHandler {
        public boolean directGoNext;
        public boolean hasResumed;
        public Intent intent;
        public Function1<? super Intent, Unit> intentAction;
        public Continuation<? super Unit> publishContinuation;

        public final boolean getDirectGoNext() {
            return this.directGoNext;
        }

        public final Intent getIntent() {
            return this.intent;
        }

        public final Function1<Intent, Unit> getIntentAction() {
            return this.intentAction;
        }

        public final Continuation<Unit> getPublishContinuation() {
            return this.publishContinuation;
        }

        private final Unit toggleIntentAction() {
            Function1<? super Intent, Unit> function1;
            Intent intent = this.intent;
            if (intent == null || (function1 = this.intentAction) == null) {
                return null;
            }
            function1.invoke(intent);
            return Unit.INSTANCE;
        }

        public final void doPublish() {
            Continuation<? super Unit> continuation = this.publishContinuation;
            if (continuation != null && (!this.hasResumed)) {
                Unit unit = Unit.INSTANCE;
                Result.m1866constructorimpl(unit);
                continuation.resumeWith(unit);
                this.hasResumed = true;
                return;
            }
            this.directGoNext = true;
        }

        public final void setDirectGoNext(boolean z) {
            this.directGoNext = z;
        }

        public final void setPublishContinuation(Continuation<? super Unit> continuation) {
            this.publishContinuation = continuation;
        }

        public final void setIntent(Intent intent) {
            this.intent = intent;
            toggleIntentAction();
        }

        public final void setIntentAction(Function1<? super Intent, Unit> function1) {
            this.intentAction = function1;
            toggleIntentAction();
        }
    }

    public final ActionHandler getActionHandler() {
        return this.actionHandler;
    }

    @Override // com.ss.android.ugc.aweme.services.composer.publish.ISilentPublishJob
    public void doPublish() {
        this.actionHandler.doPublish();
    }

    @Override // com.ss.android.ugc.aweme.services.composer.publish.ISilentPublishJob
    public void modifyIntent(Function1<? super Intent, Unit> action) {
        Intrinsics.checkNotNullParameter(action, "action");
        this.actionHandler.setIntentAction(action);
    }

    public SilentPublishJob(Job _job, ActionHandler actionHandler) {
        Intrinsics.checkNotNullParameter(_job, "_job");
        Intrinsics.checkNotNullParameter(actionHandler, "actionHandler");
        this.$$delegate_0 = _job;
        this.actionHandler = actionHandler;
    }
}
