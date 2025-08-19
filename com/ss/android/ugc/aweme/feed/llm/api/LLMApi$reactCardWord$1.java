package com.ss.android.ugc.aweme.feed.llm.api;

import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;

@DebugMetadata(c = "com.ss.android.ugc.aweme.feed.llm.api.LLMApi$reactCardWord$1", f = "LLMApi.kt", i = {}, l = {210}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class LLMApi$reactCardWord$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Aweme $aweme;
    public final /* synthetic */ int $index;
    public final /* synthetic */ boolean $isDelete;
    public final /* synthetic */ Function0<Unit> $onComplete;
    public final /* synthetic */ Function1<Throwable, Unit> $onError;
    public final /* synthetic */ Function1<BaseResponse, Unit> $onResponse;
    public final /* synthetic */ Function0<Unit> $onStart;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public LLMApi$reactCardWord$1(Aweme aweme, boolean z, int i, Function0<Unit> function0, Function1<? super Throwable, Unit> function1, Function0<Unit> function02, Function1<? super BaseResponse, Unit> function12, Continuation<? super LLMApi$reactCardWord$1> continuation) {
        super(2, continuation);
        this.$aweme = aweme;
        this.$isDelete = z;
        this.$index = i;
        this.$onStart = function0;
        this.$onError = function1;
        this.$onComplete = function02;
        this.$onResponse = function12;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LLMApi$reactCardWord$1(this.$aweme, this.$isDelete, this.$index, this.$onStart, this.$onError, this.$onComplete, this.$onResponse, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.feed.llm.api.LLMApi$reactCardWord$1$2", f = "LLMApi.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.feed.llm.api.LLMApi$reactCardWord$1$2, reason: invalid class name */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<FlowCollector<? super BaseResponse>, Continuation<? super Unit>, Object> {
        public final /* synthetic */ Function0<Unit> $onStart;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(Function0<Unit> function0, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$onStart = function0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$onStart, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(FlowCollector<? super BaseResponse> flowCollector, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                Function0<Unit> function0 = this.$onStart;
                if (function0 != null) {
                    function0.invoke();
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.feed.llm.api.LLMApi$reactCardWord$1$4", f = "LLMApi.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.feed.llm.api.LLMApi$reactCardWord$1$4, reason: invalid class name */
    public static final class AnonymousClass4 extends SuspendLambda implements Function3<FlowCollector<? super BaseResponse>, Throwable, Continuation<? super Unit>, Object> {
        public final /* synthetic */ Function0<Unit> $onComplete;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass4(Function0<Unit> function0, Continuation<? super AnonymousClass4> continuation) {
            super(3, continuation);
            this.$onComplete = function0;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(FlowCollector<? super BaseResponse> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
            return new AnonymousClass4(this.$onComplete, continuation).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                Function0<Unit> function0 = this.$onComplete;
                if (function0 != null) {
                    function0.invoke();
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.feed.llm.api.LLMApi$reactCardWord$1$3", f = "LLMApi.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.feed.llm.api.LLMApi$reactCardWord$1$3, reason: invalid class name */
    public static final class AnonymousClass3 extends SuspendLambda implements Function3<FlowCollector<? super BaseResponse>, Throwable, Continuation<? super Unit>, Object> {
        public final /* synthetic */ Function1<Throwable, Unit> $onError;
        public /* synthetic */ Object L$0;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass3(Function1<? super Throwable, Unit> function1, Continuation<? super AnonymousClass3> continuation) {
            super(3, continuation);
            this.$onError = function1;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(FlowCollector<? super BaseResponse> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
            AnonymousClass3 anonymousClass3 = new AnonymousClass3(this.$onError, continuation);
            anonymousClass3.L$0 = th;
            return anonymousClass3.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                Throwable th = (Throwable) this.L$0;
                CrashlyticsWrapper.logException(th);
                Function1<Throwable, Unit> function1 = this.$onError;
                if (function1 != null) {
                    function1.invoke(th);
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.feed.llm.api.LLMApi$reactCardWord$1$1", f = "LLMApi.kt", i = {}, l = {192, 191}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.feed.llm.api.LLMApi$reactCardWord$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<FlowCollector<? super BaseResponse>, Continuation<? super Unit>, Object> {
        public final /* synthetic */ Aweme $aweme;
        public final /* synthetic */ int $index;
        public final /* synthetic */ boolean $isDelete;
        public /* synthetic */ Object L$0;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Aweme aweme, boolean z, int i, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$aweme = aweme;
            this.$isDelete = z;
            this.$index = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$aweme, this.$isDelete, this.$index, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(FlowCollector<? super BaseResponse> flowCollector, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Removed duplicated region for block: B:16:0x0059 A[RETURN] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r15) {
            /*
                r14 = this;
                java.lang.Object r5 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r0 = r14.label
                r6 = 2
                r4 = 1
                r3 = 0
                if (r0 == 0) goto L15
                if (r0 == r4) goto L5d
                if (r0 != r6) goto L6f
                kotlin.ResultKt.throwOnFailure(r15)
            L12:
                kotlin.Unit r0 = kotlin.Unit.INSTANCE
                return r0
            L15:
                kotlin.ResultKt.throwOnFailure(r15)
                java.lang.Object r2 = r14.L$0
                kotlinx.coroutines.flow.FlowCollector r2 = (kotlinx.coroutines.flow.FlowCollector) r2
                kotlin.Lazy r0 = com.ss.android.ugc.aweme.feed.llm.api.LLMApi.LIZ
                com.ss.android.ugc.aweme.feed.llm.api.LLMRecommendWordApi r8 = com.ss.android.ugc.aweme.feed.llm.api.LLMApi.LIZIZ()
                com.ss.android.ugc.aweme.feed.model.Aweme r0 = r14.$aweme
                java.lang.String r9 = r0.getRequestId()
                com.ss.android.ugc.aweme.feed.model.Aweme r0 = r14.$aweme
                java.lang.String r10 = r0.getAid()
                com.ss.android.ugc.aweme.feed.model.Aweme r0 = r14.$aweme
                java.lang.String r11 = r0.getGroupId()
                boolean r12 = r14.$isDelete
                X.08w4 r13 = new X.08w4
                com.ss.android.ugc.aweme.feed.model.Aweme r0 = r14.$aweme
                com.ss.ugc.aweme.InteractCardStruct r0 = r0.interactCard
                if (r0 == 0) goto L5a
                java.lang.String r7 = r0.bizInfo
                java.util.List<com.ss.ugc.aweme.InteractCardWord> r1 = r0.words
                if (r1 == 0) goto L5b
                int r0 = r14.$index
                java.lang.Object r0 = kotlin.collections.CollectionsKt.getOrNull(r1, r0)
                com.ss.ugc.aweme.InteractCardWord r0 = (com.ss.ugc.aweme.InteractCardWord) r0
            L4c:
                r13.<init>(r7, r0)
                r14.L$0 = r2
                r14.label = r4
                java.lang.Object r15 = r8.reactCardWord(r9, r10, r11, r12, r13, r14)
                if (r15 != r5) goto L64
                return r5
            L5a:
                r7 = r3
            L5b:
                r0 = r3
                goto L4c
            L5d:
                java.lang.Object r2 = r14.L$0
                kotlinx.coroutines.flow.FlowCollector r2 = (kotlinx.coroutines.flow.FlowCollector) r2
                kotlin.ResultKt.throwOnFailure(r15)
            L64:
                r14.L$0 = r3
                r14.label = r6
                java.lang.Object r0 = r2.emit(r15, r14)
                if (r0 != r5) goto L12
                return r5
            L6f:
                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r1.<init>(r0)
                throw r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.llm.api.LLMApi$reactCardWord$1.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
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
            Flow flowOnCompletion = FlowKt.onCompletion(FlowKt.m3542catch(FlowKt.onStart(FlowKt.flowOn(FlowKt.flow(new AnonymousClass1(this.$aweme, this.$isDelete, this.$index, null)), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), new AnonymousClass2(this.$onStart, null)), new AnonymousClass3(this.$onError, null)), new AnonymousClass4(this.$onComplete, null));
            final Function1<BaseResponse, Unit> function1 = this.$onResponse;
            FlowCollector flowCollector = new FlowCollector() { // from class: X.05QI
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj2, Continuation continuation) {
                    Function1<BaseResponse, Unit> function12 = function1;
                    if (function12 != null) {
                        function12.invoke(obj2);
                    }
                    return Unit.INSTANCE;
                }
            };
            this.label = 1;
            if (flowOnCompletion.collect(flowCollector, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
