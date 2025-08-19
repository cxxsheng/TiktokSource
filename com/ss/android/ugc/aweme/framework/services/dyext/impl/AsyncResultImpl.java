package com.ss.android.ugc.aweme.framework.services.dyext.impl;

import com.ss.android.ugc.aweme.framework.services.dyext.AsyncResult;
import com.ss.android.ugc.aweme.framework.services.dyext.DeferredJob;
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
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;

/* loaded from: classes45.dex */
public final class AsyncResultImpl<R> extends AsyncResult<R> {
    public final CoroutineContext callCoroutineContext;
    public final CoroutineScope coroutineScope;
    public final DeferredJob<R> job;

    @DebugMetadata(c = "com.ss.android.ugc.aweme.framework.services.dyext.impl.AsyncResultImpl$onComplete$1", f = "AsyncServiceImpl.kt", i = {}, l = {155, 156}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.framework.services.dyext.impl.AsyncResultImpl$onComplete$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ Function1<Result<? extends R>, Unit> $action;
        public int label;
        public final /* synthetic */ AsyncResultImpl<R> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass1(AsyncResultImpl<R> asyncResultImpl, Function1<? super Result<? extends R>, Unit> function1, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = asyncResultImpl;
            this.$action = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, this.$action, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @DebugMetadata(c = "com.ss.android.ugc.aweme.framework.services.dyext.impl.AsyncResultImpl$onComplete$1$1", f = "AsyncServiceImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.ss.android.ugc.aweme.framework.services.dyext.impl.AsyncResultImpl$onComplete$1$1, reason: invalid class name and collision with other inner class name */
        public static final class C02561 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            public final /* synthetic */ Function1<Result<? extends R>, Unit> $action;
            public final /* synthetic */ Object $result;
            public int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C02561(Function1<? super Result<? extends R>, Unit> function1, Object obj, Continuation<? super C02561> continuation) {
                super(2, continuation);
                this.$action = function1;
                this.$result = obj;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C02561(this.$action, this.$result, continuation);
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
                    this.$action.invoke(Result.m1865boximpl(this.$result));
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i != 1) {
                    if (i == 2) {
                        ResultKt.throwOnFailure(obj);
                        return Unit.INSTANCE;
                    }
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            } else {
                ResultKt.throwOnFailure(obj);
                Deferred<Result<R>> deferred = this.this$0.job.getDeferred();
                this.label = 1;
                obj = deferred.await(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            Object objM1875unboximpl = ((Result) obj).m1875unboximpl();
            CoroutineContext coroutineContext = this.this$0.callCoroutineContext;
            C02561 c02561 = new C02561(this.$action, objM1875unboximpl, null);
            this.label = 2;
            if (BuildersKt.withContext(coroutineContext, c02561, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            return Unit.INSTANCE;
        }
    }

    @Override // com.ss.android.ugc.aweme.framework.services.dyext.AsyncResult
    public AsyncResult<R> onComplete(Function1<? super Result<? extends R>, Unit> action) {
        Intrinsics.checkNotNullParameter(action, "action");
        BuildersKt__Builders_commonKt.launch$default(this.coroutineScope, null, null, new AnonymousClass1(this, action, null), 3, null);
        return this;
    }

    @Override // com.ss.android.ugc.aweme.framework.services.dyext.AsyncResult
    public AsyncResult<R> onFailure(Function1<? super Throwable, Unit> action) {
        Intrinsics.checkNotNullParameter(action, "action");
        BuildersKt__Builders_commonKt.launch$default(this.coroutineScope, null, null, new C2431171(this, action, null), 3, null);
        return this;
    }

    @Override // com.ss.android.ugc.aweme.framework.services.dyext.AsyncResult
    public AsyncResult<R> onSuccess(Function1<? super R, Unit> action) {
        Intrinsics.checkNotNullParameter(action, "action");
        BuildersKt__Builders_commonKt.launch$default(this.coroutineScope, null, null, new C2431181(this, action, null), 3, null);
        return this;
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.framework.services.dyext.impl.AsyncResultImpl$onFailure$1", f = "AsyncServiceImpl.kt", i = {}, l = {145, 146}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.framework.services.dyext.impl.AsyncResultImpl$onFailure$1, reason: invalid class name and case insensitive filesystem */
    public static final class C2431171 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ Function1<Throwable, Unit> $action;
        public int label;
        public final /* synthetic */ AsyncResultImpl<R> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C2431171(AsyncResultImpl<R> asyncResultImpl, Function1<? super Throwable, Unit> function1, Continuation<? super C2431171> continuation) {
            super(2, continuation);
            this.this$0 = asyncResultImpl;
            this.$action = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C2431171(this.this$0, this.$action, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @DebugMetadata(c = "com.ss.android.ugc.aweme.framework.services.dyext.impl.AsyncResultImpl$onFailure$1$1", f = "AsyncServiceImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.ss.android.ugc.aweme.framework.services.dyext.impl.AsyncResultImpl$onFailure$1$1, reason: invalid class name and collision with other inner class name */
        public static final class C02571 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            public final /* synthetic */ Function1<Throwable, Unit> $action;
            public final /* synthetic */ Object $result;
            public int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C02571(Object obj, Function1<? super Throwable, Unit> function1, Continuation<? super C02571> continuation) {
                super(2, continuation);
                this.$result = obj;
                this.$action = function1;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C02571(this.$result, this.$action, continuation);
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
                    Object obj2 = this.$result;
                    Function1<Throwable, Unit> function1 = this.$action;
                    Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(obj2);
                    if (thM1869exceptionOrNullimpl != null) {
                        function1.invoke(thM1869exceptionOrNullimpl);
                    }
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i != 1) {
                    if (i == 2) {
                        ResultKt.throwOnFailure(obj);
                        return Unit.INSTANCE;
                    }
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            } else {
                ResultKt.throwOnFailure(obj);
                Deferred<Result<R>> deferred = this.this$0.job.getDeferred();
                this.label = 1;
                obj = deferred.await(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            Object objM1875unboximpl = ((Result) obj).m1875unboximpl();
            CoroutineContext coroutineContext = this.this$0.callCoroutineContext;
            C02571 c02571 = new C02571(objM1875unboximpl, this.$action, null);
            this.label = 2;
            if (BuildersKt.withContext(coroutineContext, c02571, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            return Unit.INSTANCE;
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.framework.services.dyext.impl.AsyncResultImpl$onSuccess$1", f = "AsyncServiceImpl.kt", i = {}, l = {135, 136}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.framework.services.dyext.impl.AsyncResultImpl$onSuccess$1, reason: invalid class name and case insensitive filesystem */
    public static final class C2431181 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ Function1<R, Unit> $action;
        public int label;
        public final /* synthetic */ AsyncResultImpl<R> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C2431181(AsyncResultImpl<R> asyncResultImpl, Function1<? super R, Unit> function1, Continuation<? super C2431181> continuation) {
            super(2, continuation);
            this.this$0 = asyncResultImpl;
            this.$action = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C2431181(this.this$0, this.$action, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @DebugMetadata(c = "com.ss.android.ugc.aweme.framework.services.dyext.impl.AsyncResultImpl$onSuccess$1$1", f = "AsyncServiceImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.ss.android.ugc.aweme.framework.services.dyext.impl.AsyncResultImpl$onSuccess$1$1, reason: invalid class name and collision with other inner class name */
        public static final class C02581 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            public final /* synthetic */ Function1<R, Unit> $action;
            public final /* synthetic */ Object $result;
            public int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C02581(Object obj, Function1<? super R, Unit> function1, Continuation<? super C02581> continuation) {
                super(2, continuation);
                this.$result = obj;
                this.$action = function1;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C02581(this.$result, this.$action, continuation);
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
                    Object obj2 = this.$result;
                    Function1<R, Unit> function1 = this.$action;
                    if (Result.m1873isSuccessimpl(obj2)) {
                        function1.invoke(obj2);
                    }
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i != 1) {
                    if (i == 2) {
                        ResultKt.throwOnFailure(obj);
                        return Unit.INSTANCE;
                    }
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            } else {
                ResultKt.throwOnFailure(obj);
                Deferred<Result<R>> deferred = this.this$0.job.getDeferred();
                this.label = 1;
                obj = deferred.await(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            Object objM1875unboximpl = ((Result) obj).m1875unboximpl();
            CoroutineContext coroutineContext = this.this$0.callCoroutineContext;
            C02581 c02581 = new C02581(objM1875unboximpl, this.$action, null);
            this.label = 2;
            if (BuildersKt.withContext(coroutineContext, c02581, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            return Unit.INSTANCE;
        }
    }

    public AsyncResultImpl(DeferredJob<R> job, CoroutineScope coroutineScope, CoroutineContext callCoroutineContext) {
        Intrinsics.checkNotNullParameter(job, "job");
        Intrinsics.checkNotNullParameter(coroutineScope, "coroutineScope");
        Intrinsics.checkNotNullParameter(callCoroutineContext, "callCoroutineContext");
        this.job = job;
        this.coroutineScope = coroutineScope;
        this.callCoroutineContext = callCoroutineContext;
    }
}
