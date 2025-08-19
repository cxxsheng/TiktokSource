package com.ss.android.ugc.aweme.feed.llm.api;

import X.C409270FuU;
import com.GlobalProxyLancet;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.feed.llm.api.LLMApi$chat$1", f = "LLMApi.kt", i = {}, l = {276}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class LLMApi$chat$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $input;
    public final /* synthetic */ Function0<Unit> $onComplete;
    public final /* synthetic */ Function1<Throwable, Unit> $onError;
    public final /* synthetic */ Function1<C409270FuU, Unit> $onResponse;
    public final /* synthetic */ Function0<Unit> $onStart;
    public final /* synthetic */ String $sessionId;
    public final /* synthetic */ int $type;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public LLMApi$chat$1(int i, String str, String str2, Function0<Unit> function0, Function1<? super Throwable, Unit> function1, Function0<Unit> function02, Function1<? super C409270FuU, Unit> function12, Continuation<? super LLMApi$chat$1> continuation) {
        super(2, continuation);
        this.$type = i;
        this.$input = str;
        this.$sessionId = str2;
        this.$onStart = function0;
        this.$onError = function1;
        this.$onComplete = function02;
        this.$onResponse = function12;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LLMApi$chat$1(this.$type, this.$input, this.$sessionId, this.$onStart, this.$onError, this.$onComplete, this.$onResponse, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.feed.llm.api.LLMApi$chat$1$2", f = "LLMApi.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.feed.llm.api.LLMApi$chat$1$2, reason: invalid class name */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<FlowCollector<? super C409270FuU>, Continuation<? super Unit>, Object> {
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
        public final Object invoke(FlowCollector<? super C409270FuU> flowCollector, Continuation<? super Unit> continuation) {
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

    @DebugMetadata(c = "com.ss.android.ugc.aweme.feed.llm.api.LLMApi$chat$1$4", f = "LLMApi.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.feed.llm.api.LLMApi$chat$1$4, reason: invalid class name */
    public static final class AnonymousClass4 extends SuspendLambda implements Function3<FlowCollector<? super C409270FuU>, Throwable, Continuation<? super Unit>, Object> {
        public final /* synthetic */ Function0<Unit> $onComplete;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass4(Function0<Unit> function0, Continuation<? super AnonymousClass4> continuation) {
            super(3, continuation);
            this.$onComplete = function0;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(FlowCollector<? super C409270FuU> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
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

    @DebugMetadata(c = "com.ss.android.ugc.aweme.feed.llm.api.LLMApi$chat$1$3", f = "LLMApi.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.feed.llm.api.LLMApi$chat$1$3, reason: invalid class name */
    public static final class AnonymousClass3 extends SuspendLambda implements Function3<FlowCollector<? super C409270FuU>, Throwable, Continuation<? super Unit>, Object> {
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
        public final Object invoke(FlowCollector<? super C409270FuU> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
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
            Flow flowOnCompletion = FlowKt.onCompletion(FlowKt.m3542catch(FlowKt.onStart(FlowKt.flowOn(FlowKt.flow(new AnonymousClass1(this.$type, this.$input, this.$sessionId, null)), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), new AnonymousClass2(this.$onStart, null)), new AnonymousClass3(this.$onError, null)), new AnonymousClass4(this.$onComplete, null));
            final Function1<C409270FuU, Unit> function1 = this.$onResponse;
            FlowCollector flowCollector = new FlowCollector() { // from class: X.08w3
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj2, Continuation continuation) {
                    Function1<C409270FuU, Unit> function12 = function1;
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

    @DebugMetadata(c = "com.ss.android.ugc.aweme.feed.llm.api.LLMApi$chat$1$1", f = "LLMApi.kt", i = {0, 0, 1, 1}, l = {259, 262, 264, 266, 266}, m = "invokeSuspend", n = {"$this$flow", "startTime", "$this$flow", "response"}, s = {"L$0", "J$0", "L$0", "L$1"})
    /* renamed from: com.ss.android.ugc.aweme.feed.llm.api.LLMApi$chat$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<FlowCollector<? super C409270FuU>, Continuation<? super Unit>, Object> {
        public final /* synthetic */ String $input;
        public final /* synthetic */ String $sessionId;
        public final /* synthetic */ int $type;
        public long J$0;
        public /* synthetic */ Object L$0;
        public Object L$1;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(int i, String str, String str2, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$type = i;
            this.$input = str;
            this.$sessionId = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$type, this.$input, this.$sessionId, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(FlowCollector<? super C409270FuU> flowCollector, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Removed duplicated region for block: B:26:0x0072  */
        /* JADX WARN: Removed duplicated region for block: B:33:0x0091 A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:46:0x00c0 A[RETURN] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r14) {
            /*
                r13 = this;
                java.lang.Object r5 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r0 = r13.label
                r8 = 5
                r7 = 4
                r2 = 3
                r3 = 2
                r6 = 0
                r12 = 1
                if (r0 == 0) goto L2a
                if (r0 == r12) goto L5a
                if (r0 == r3) goto L20
                if (r0 == r2) goto Lc1
                if (r0 == r7) goto Laf
                if (r0 == r8) goto Lc1
                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r1.<init>(r0)
                throw r1
            L20:
                java.lang.Object r0 = r13.L$1
                java.lang.Object r4 = r13.L$0
                kotlinx.coroutines.flow.FlowCollector r4 = (kotlinx.coroutines.flow.FlowCollector) r4
                kotlin.ResultKt.throwOnFailure(r14)
                goto L84
            L2a:
                kotlin.ResultKt.throwOnFailure(r14)
                java.lang.Object r4 = r13.L$0
                kotlinx.coroutines.flow.FlowCollector r4 = (kotlinx.coroutines.flow.FlowCollector) r4
                int r0 = r13.$type
                java.lang.String r9 = ""
                if (r0 != r12) goto L92
                long r0 = android.os.SystemClock.elapsedRealtime()
                kotlin.Lazy r7 = com.ss.android.ugc.aweme.feed.llm.api.LLMApi.LIZ
                com.ss.android.ugc.aweme.feed.llm.api.LLMRecommendWordApi r11 = com.ss.android.ugc.aweme.feed.llm.api.LLMApi.LIZIZ()
                java.lang.String r10 = r13.$input
                if (r10 != 0) goto L46
                r10 = r9
            L46:
                int r8 = r13.$type
                java.lang.String r7 = r13.$sessionId
                if (r7 == 0) goto L4d
                r9 = r7
            L4d:
                r13.L$0 = r4
                r13.J$0 = r0
                r13.label = r12
                java.lang.Object r14 = r11.chat(r10, r8, r9, r13)
                if (r14 != r5) goto L63
                return r5
            L5a:
                long r0 = r13.J$0
                java.lang.Object r4 = r13.L$0
                kotlinx.coroutines.flow.FlowCollector r4 = (kotlinx.coroutines.flow.FlowCollector) r4
                kotlin.ResultKt.throwOnFailure(r14)
            L63:
                long r9 = android.os.SystemClock.elapsedRealtime()
                long r9 = r9 - r0
                r0 = 1000(0x3e8, float:1.401E-42)
                long r0 = (long) r0
                long r9 = r9 - r0
                r7 = 0
                int r0 = (r9 > r7 ? 1 : (r9 == r7 ? 0 : -1))
                if (r0 > 0) goto L85
                long r0 = java.lang.Math.abs(r9)
                r13.L$0 = r4
                r13.L$1 = r14
                r13.label = r3
                java.lang.Object r0 = kotlinx.coroutines.DelayKt.delay(r0, r13)
                if (r0 != r5) goto L83
                return r5
            L83:
                r0 = r14
            L84:
                r14 = r0
            L85:
                r13.L$0 = r6
                r13.L$1 = r6
                r13.label = r2
                java.lang.Object r0 = r4.emit(r14, r13)
                if (r0 != r5) goto Lc4
                return r5
            L92:
                kotlin.Lazy r0 = com.ss.android.ugc.aweme.feed.llm.api.LLMApi.LIZ
                com.ss.android.ugc.aweme.feed.llm.api.LLMRecommendWordApi r3 = com.ss.android.ugc.aweme.feed.llm.api.LLMApi.LIZIZ()
                java.lang.String r2 = r13.$input
                if (r2 != 0) goto L9d
                r2 = r9
            L9d:
                int r1 = r13.$type
                java.lang.String r0 = r13.$sessionId
                if (r0 == 0) goto La4
                r9 = r0
            La4:
                r13.L$0 = r4
                r13.label = r7
                java.lang.Object r14 = r3.chat(r2, r1, r9, r13)
                if (r14 != r5) goto Lb6
                return r5
            Laf:
                java.lang.Object r4 = r13.L$0
                kotlinx.coroutines.flow.FlowCollector r4 = (kotlinx.coroutines.flow.FlowCollector) r4
                kotlin.ResultKt.throwOnFailure(r14)
            Lb6:
                r13.L$0 = r6
                r13.label = r8
                java.lang.Object r0 = r4.emit(r14, r13)
                if (r0 != r5) goto Lc4
                return r5
            Lc1:
                kotlin.ResultKt.throwOnFailure(r14)
            Lc4:
                kotlin.Unit r0 = kotlin.Unit.INSTANCE
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.llm.api.LLMApi$chat$1.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }
}
