package com.ss.android.ugc.aweme.feed.llm.api;

import X.C1918920zvT;
import X.C1918940zvV;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.ugc.aweme.InteractBarStruct;
import kotlin.Lazy;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.feed.llm.api.LLMApi$reactWordV2$1", f = "LLMApi.kt", i = {}, l = {174}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class LLMApi$reactWordV2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Aweme $aweme;
    public final /* synthetic */ int $btnIndex;
    public final /* synthetic */ int $index;
    public final /* synthetic */ Function0<Unit> $onComplete;
    public final /* synthetic */ Function1<Throwable, Unit> $onError;
    public final /* synthetic */ Function1<BaseResponse, Unit> $onResponse;
    public final /* synthetic */ Function0<Unit> $onStart;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public LLMApi$reactWordV2$1(Aweme aweme, int i, int i2, Function0<Unit> function0, Function1<? super Throwable, Unit> function1, Function0<Unit> function02, Function1<? super BaseResponse, Unit> function12, Continuation<? super LLMApi$reactWordV2$1> continuation) {
        super(2, continuation);
        this.$aweme = aweme;
        this.$index = i;
        this.$btnIndex = i2;
        this.$onStart = function0;
        this.$onError = function1;
        this.$onComplete = function02;
        this.$onResponse = function12;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LLMApi$reactWordV2$1(this.$aweme, this.$index, this.$btnIndex, this.$onStart, this.$onError, this.$onComplete, this.$onResponse, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.feed.llm.api.LLMApi$reactWordV2$1$2", f = "LLMApi.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.feed.llm.api.LLMApi$reactWordV2$1$2, reason: invalid class name */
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

    @DebugMetadata(c = "com.ss.android.ugc.aweme.feed.llm.api.LLMApi$reactWordV2$1$4", f = "LLMApi.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.feed.llm.api.LLMApi$reactWordV2$1$4, reason: invalid class name */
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

    @DebugMetadata(c = "com.ss.android.ugc.aweme.feed.llm.api.LLMApi$reactWordV2$1$3", f = "LLMApi.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.feed.llm.api.LLMApi$reactWordV2$1$3, reason: invalid class name */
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

    @DebugMetadata(c = "com.ss.android.ugc.aweme.feed.llm.api.LLMApi$reactWordV2$1$1", f = "LLMApi.kt", i = {}, l = {166, 166}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.feed.llm.api.LLMApi$reactWordV2$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<FlowCollector<? super BaseResponse>, Continuation<? super Unit>, Object> {
        public final /* synthetic */ Aweme $aweme;
        public final /* synthetic */ int $btnIndex;
        public final /* synthetic */ int $index;
        public /* synthetic */ Object L$0;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Aweme aweme, int i, int i2, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$aweme = aweme;
            this.$index = i;
            this.$btnIndex = i2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$aweme, this.$index, this.$btnIndex, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(FlowCollector<? super BaseResponse> flowCollector, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            FlowCollector flowCollector;
            C1918920zvT c1918920zvTLIZ;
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
                flowCollector = (FlowCollector) this.L$0;
                ResultKt.throwOnFailure(obj);
            } else {
                ResultKt.throwOnFailure(obj);
                flowCollector = (FlowCollector) this.L$0;
                Lazy lazy = LLMApi.LIZ;
                LLMRecommendWordApi lLMRecommendWordApiLIZIZ = LLMApi.LIZIZ();
                String requestId = this.$aweme.getRequestId();
                String aid = this.$aweme.getAid();
                String groupId = this.$aweme.getGroupId();
                InteractBarStruct interactBarStruct = this.$aweme.interactBar;
                if (interactBarStruct != null) {
                    c1918920zvTLIZ = C1918940zvV.LIZ(interactBarStruct, this.$index, this.$btnIndex);
                } else {
                    c1918920zvTLIZ = null;
                }
                this.L$0 = flowCollector;
                this.label = 1;
                obj = lLMRecommendWordApiLIZIZ.reactWordV2(requestId, aid, groupId, c1918920zvTLIZ, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            this.L$0 = null;
            this.label = 2;
            if (flowCollector.emit(obj, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            return Unit.INSTANCE;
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
            Flow flowOnCompletion = FlowKt.onCompletion(FlowKt.m3542catch(FlowKt.onStart(FlowKt.flowOn(FlowKt.flow(new AnonymousClass1(this.$aweme, this.$index, this.$btnIndex, null)), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), new AnonymousClass2(this.$onStart, null)), new AnonymousClass3(this.$onError, null)), new AnonymousClass4(this.$onComplete, null));
            final Function1<BaseResponse, Unit> function1 = this.$onResponse;
            FlowCollector flowCollector = new FlowCollector() { // from class: X.05QJ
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
