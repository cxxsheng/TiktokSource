package com.ss.android.ugc.aweme.im.thread;

import X.C559630LqQ;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import kotlin.NotImplementedError;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CompletableJob;
import kotlinx.coroutines.CoroutineName;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.SupervisorKt;

/* loaded from: classes54.dex */
public final class CoroutineExecutor implements ExecutorService {
    public final CompletableJob a;
    public final CoroutineContext b;
    public final CoroutineScope c;

    @Override // java.util.concurrent.ExecutorService
    public final boolean isShutdown() {
        return this.a.isCancelled();
    }

    @Override // java.util.concurrent.ExecutorService
    public final void shutdown() {
        JobKt.cancelChildren((Job) this.a, (CancellationException) null);
    }

    @Override // java.util.concurrent.ExecutorService
    public final List<Runnable> shutdownNow() {
        JobKt.cancelChildren((Job) this.a, (CancellationException) null);
        return null;
    }

    @Override // java.util.concurrent.ExecutorService
    public final boolean isTerminated() {
        if (this.a.isCancelled() && this.a.isCompleted()) {
            return true;
        }
        return false;
    }

    public CoroutineExecutor() {
        CompletableJob completableJobSupervisorJob$default = SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null);
        this.a = completableJobSupervisorJob$default;
        CoroutineContext coroutineContextPlus = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO().plus(completableJobSupervisorJob$default);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("im-coroutine-");
        sb.append(hashCode());
        CoroutineContext coroutineContextPlus2 = coroutineContextPlus.plus(new CoroutineName(StringBuilderCache.release(sb)));
        this.b = coroutineContextPlus2;
        this.c = CoroutineScopeKt.CoroutineScope(coroutineContextPlus2);
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        BuildersKt__Builders_commonKt.launch$default(this.c, this.b, null, new AnonymousClass1(runnable, null), 2, null);
    }

    @Override // java.util.concurrent.ExecutorService
    public final <T> List<Future<T>> invokeAll(Collection<? extends Callable<T>> collection) {
        C559630LqQ.LJI(new NotImplementedError("This operation is not implemented"), false, false, 14);
        return null;
    }

    @Override // java.util.concurrent.ExecutorService
    public final <T> T invokeAny(Collection<? extends Callable<T>> collection) {
        C559630LqQ.LJI(new NotImplementedError("This operation is not implemented"), false, false, 14);
        return null;
    }

    @Override // java.util.concurrent.ExecutorService
    public final Future<?> submit(Runnable runnable) {
        C559630LqQ.LJI(new NotImplementedError("This operation is not implemented"), false, false, 14);
        return null;
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.im.thread.CoroutineExecutor$execute$1", f = "CoroutineExecutor.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.im.thread.CoroutineExecutor$execute$1, reason: invalid class name */
    /* loaded from: classes45.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ Runnable $command;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Runnable runnable, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$command = runnable;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$command, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                Runnable runnable = this.$command;
                if (runnable != null) {
                    runnable.run();
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // java.util.concurrent.ExecutorService
    public final <T> Future<T> submit(Callable<T> callable) {
        C559630LqQ.LJI(new NotImplementedError("This operation is not implemented"), false, false, 14);
        return null;
    }

    @Override // java.util.concurrent.ExecutorService
    public final boolean awaitTermination(long j, TimeUnit timeUnit) {
        C559630LqQ.LJI(new NotImplementedError("This operation is not implemented"), false, false, 14);
        return false;
    }

    @Override // java.util.concurrent.ExecutorService
    public final <T> Future<T> submit(Runnable runnable, T t2) {
        C559630LqQ.LJI(new NotImplementedError("This operation is not implemented"), false, false, 14);
        return null;
    }

    @Override // java.util.concurrent.ExecutorService
    public final <T> List<Future<T>> invokeAll(Collection<? extends Callable<T>> collection, long j, TimeUnit timeUnit) {
        C559630LqQ.LJI(new NotImplementedError("This operation is not implemented"), false, false, 14);
        return null;
    }

    @Override // java.util.concurrent.ExecutorService
    public final <T> T invokeAny(Collection<? extends Callable<T>> collection, long j, TimeUnit timeUnit) {
        C559630LqQ.LJI(new NotImplementedError("This operation is not implemented"), false, false, 14);
        return null;
    }
}
