package com.ss.android.ugc.aweme.framework.services.dyext.impl;

import com.ss.android.ugc.aweme.framework.services.dyext.DeferredJob;
import com.ss.android.ugc.aweme.framework.services.dyext.LoadPluginFuture;
import com.ss.android.ugc.aweme.framework.services.dyext.LoadPluginScope;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;

/* loaded from: classes45.dex */
public final class LoadPluginFutureImpl extends LoadPluginFuture {
    public final CoroutineContext callCoroutineContext;
    public final CoroutineScope coroutineScope;
    public final boolean isResolved;
    public final DeferredJob<Boolean> job;
    public final String pluginPackageName;
    public final Lazy scope$delegate;

    public final LoadPluginScope getScope() {
        return (LoadPluginScope) this.scope$delegate.getValue();
    }

    @Override // com.ss.android.ugc.aweme.framework.services.dyext.LoadPluginFuture
    public LoadPluginFuture onFailure(Function1<? super Throwable, Unit> action) {
        Intrinsics.checkNotNullParameter(action, "action");
        BuildersKt__Builders_commonKt.launch$default(this.coroutineScope, this.callCoroutineContext, null, new AnonymousClass1(action, null), 2, null);
        return new LoadPluginFutureImpl(this.pluginPackageName, this.job, this.coroutineScope, this.callCoroutineContext, true);
    }

    @Override // com.ss.android.ugc.aweme.framework.services.dyext.LoadPluginFuture
    public LoadPluginFuture then(Function1<? super LoadPluginScope, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        if (!this.isResolved) {
            DeferredJob deferredJob = new DeferredJob();
            deferredJob.setDeferred(BuildersKt__Builders_commonKt.async$default(this.coroutineScope, this.callCoroutineContext, null, new AnonymousClass2(block, null), 2, null));
            return new LoadPluginFutureImpl(this.pluginPackageName, deferredJob, this.coroutineScope, this.callCoroutineContext, false);
        }
        "don't call then() after onFailure()".toString();
        throw new IllegalArgumentException("don't call then() after onFailure()");
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.framework.services.dyext.impl.LoadPluginFutureImpl$onFailure$1", f = "LoadPluginImpl.kt", i = {}, l = {140}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.framework.services.dyext.impl.LoadPluginFutureImpl$onFailure$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ Function1<Throwable, Unit> $action;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass1(Function1<? super Throwable, Unit> function1, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$action = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return LoadPluginFutureImpl.this.new AnonymousClass1(this.$action, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                Deferred<Result<Boolean>> deferred = LoadPluginFutureImpl.this.job.getDeferred();
                this.label = 1;
                obj = deferred.await(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            Object objM1875unboximpl = ((Result) obj).m1875unboximpl();
            if (Result.m1872isFailureimpl(objM1875unboximpl)) {
                Function1<Throwable, Unit> function1 = this.$action;
                Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objM1875unboximpl);
                if (thM1869exceptionOrNullimpl == null) {
                    thM1869exceptionOrNullimpl = new Exception(LoadPluginFutureImpl.this.pluginPackageName);
                }
                function1.invoke(thM1869exceptionOrNullimpl);
            }
            return Unit.INSTANCE;
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.framework.services.dyext.impl.LoadPluginFutureImpl$then$2", f = "LoadPluginImpl.kt", i = {}, l = {129}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.framework.services.dyext.impl.LoadPluginFutureImpl$then$2, reason: invalid class name */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Result<? extends Boolean>>, Object> {
        public final /* synthetic */ Function1<LoadPluginScope, Unit> $block;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass2(Function1<? super LoadPluginScope, Unit> function1, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$block = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return LoadPluginFutureImpl.this.new AnonymousClass2(this.$block, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Result<? extends Boolean>> continuation) {
            return invoke2(coroutineScope, (Continuation<? super Result<Boolean>>) continuation);
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super Result<Boolean>> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                Deferred<Result<Boolean>> deferred = LoadPluginFutureImpl.this.job.getDeferred();
                this.label = 1;
                obj = deferred.await(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            Object objM1875unboximpl = ((Result) obj).m1875unboximpl();
            if (Result.m1873isSuccessimpl(objM1875unboximpl)) {
                this.$block.invoke(LoadPluginFutureImpl.this.getScope());
            }
            return Result.m1865boximpl(objM1875unboximpl);
        }
    }

    public LoadPluginFutureImpl(String pluginPackageName, DeferredJob<Boolean> job, CoroutineScope coroutineScope, CoroutineContext callCoroutineContext, boolean z) {
        Intrinsics.checkNotNullParameter(pluginPackageName, "pluginPackageName");
        Intrinsics.checkNotNullParameter(job, "job");
        Intrinsics.checkNotNullParameter(coroutineScope, "coroutineScope");
        Intrinsics.checkNotNullParameter(callCoroutineContext, "callCoroutineContext");
        this.pluginPackageName = pluginPackageName;
        this.job = job;
        this.coroutineScope = coroutineScope;
        this.callCoroutineContext = callCoroutineContext;
        this.isResolved = z;
        this.scope$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(435));
    }
}
