package com.ss.android.ugc.aweme.tools.infini.subtitle.ui.v2;

import X.AbstractC1371870lh8;
import X.C1371850lh6;
import X.C1371880lh9;
import X.C1371890lhA;
import com.ss.android.ugc.aweme.shortvideo.subtitle.SubmitAudioBody;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS387S0000000_29;
import kotlin.jvm.internal.ALambdaS554S0200000_29;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.subtitle.ui.v2.NewInfiniSubtitleViewComponent$recognizeSubtitleWithSlots$2", f = "NewInfiniSubtitleViewComponent.kt", i = {}, l = {1547}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class NewInfiniSubtitleViewComponent$recognizeSubtitleWithSlots$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Function0<Unit> $recognizeEmpty;
    public int label;
    public final /* synthetic */ NewInfiniSubtitleViewComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NewInfiniSubtitleViewComponent$recognizeSubtitleWithSlots$2(NewInfiniSubtitleViewComponent newInfiniSubtitleViewComponent, Function0<Unit> function0, Continuation<? super NewInfiniSubtitleViewComponent$recognizeSubtitleWithSlots$2> continuation) {
        super(2, continuation);
        this.this$0 = newInfiniSubtitleViewComponent;
        this.$recognizeEmpty = function0;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new NewInfiniSubtitleViewComponent$recognizeSubtitleWithSlots$2(this.this$0, this.$recognizeEmpty, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.subtitle.ui.v2.NewInfiniSubtitleViewComponent$recognizeSubtitleWithSlots$2$1", f = "NewInfiniSubtitleViewComponent.kt", i = {}, l = {1548}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.tools.infini.subtitle.ui.v2.NewInfiniSubtitleViewComponent$recognizeSubtitleWithSlots$2$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<AbstractC1371870lh8<? extends SubmitAudioBody>, Continuation<? super Unit>, Object> {
        public final /* synthetic */ Function0<Unit> $recognizeEmpty;
        public /* synthetic */ Object L$0;
        public int label;
        public final /* synthetic */ NewInfiniSubtitleViewComponent this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(NewInfiniSubtitleViewComponent newInfiniSubtitleViewComponent, Function0<Unit> function0, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = newInfiniSubtitleViewComponent;
            this.$recognizeEmpty = function0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, this.$recognizeEmpty, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(AbstractC1371870lh8<SubmitAudioBody> abstractC1371870lh8, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(abstractC1371870lh8, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(AbstractC1371870lh8<? extends SubmitAudioBody> abstractC1371870lh8, Continuation<? super Unit> continuation) {
            return invoke2((AbstractC1371870lh8<SubmitAudioBody>) abstractC1371870lh8, continuation);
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
                AbstractC1371870lh8 abstractC1371870lh8 = (AbstractC1371870lh8) this.L$0;
                MainCoroutineDispatcher main = Dispatchers.getMain();
                C03891 c03891 = new C03891(abstractC1371870lh8, this.this$0, this.$recognizeEmpty, null);
                this.label = 1;
                if (BuildersKt.withContext(main, c03891, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }

        @DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.subtitle.ui.v2.NewInfiniSubtitleViewComponent$recognizeSubtitleWithSlots$2$1$1", f = "NewInfiniSubtitleViewComponent.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.ss.android.ugc.aweme.tools.infini.subtitle.ui.v2.NewInfiniSubtitleViewComponent$recognizeSubtitleWithSlots$2$1$1, reason: invalid class name and collision with other inner class name */
        /* loaded from: classes24.dex */
        public static final class C03891 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            public final /* synthetic */ Function0<Unit> $recognizeEmpty;
            public final /* synthetic */ AbstractC1371870lh8<SubmitAudioBody> $value;
            public int label;
            public final /* synthetic */ NewInfiniSubtitleViewComponent this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C03891(AbstractC1371870lh8<SubmitAudioBody> abstractC1371870lh8, NewInfiniSubtitleViewComponent newInfiniSubtitleViewComponent, Function0<Unit> function0, Continuation<? super C03891> continuation) {
                super(2, continuation);
                this.$value = abstractC1371870lh8;
                this.this$0 = newInfiniSubtitleViewComponent;
                this.$recognizeEmpty = function0;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C03891(this.$value, this.this$0, this.$recognizeEmpty, continuation);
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
                    AbstractC1371870lh8<SubmitAudioBody> abstractC1371870lh8 = this.$value;
                    if (abstractC1371870lh8 instanceof C1371890lhA) {
                        NewInfiniSubtitleViewComponent newInfiniSubtitleViewComponent = this.this$0;
                        newInfiniSubtitleViewComponent.g = true;
                        newInfiniSubtitleViewComponent.setState(AFLambdaS387S0000000_29.get$arr$(385));
                        NewInfiniSubtitleViewComponent newInfiniSubtitleViewComponent2 = this.this$0;
                        newInfiniSubtitleViewComponent2.s0(newInfiniSubtitleViewComponent2.E, new ALambdaS554S0200000_29(newInfiniSubtitleViewComponent2, (NewInfiniSubtitleViewComponent) this.$value, (AbstractC1371870lh8<SubmitAudioBody>) 123), new ALambdaS860S0100000_29(this.this$0, 1138));
                    } else if (abstractC1371870lh8 instanceof C1371880lh9) {
                        int i = C1371850lh6.LIZ[((C1371880lh9) abstractC1371870lh8).LIZIZ.ordinal()];
                        if (i != 1 && i != 2) {
                            this.this$0.setState(AFLambdaS387S0000000_29.get$arr$(387));
                        } else {
                            this.$recognizeEmpty.invoke();
                        }
                    }
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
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
            this.this$0.Q0().lF(null);
            Flow<AbstractC1371870lh8<SubmitAudioBody>> flowVa0 = this.this$0.Q0().Va0(this.this$0.getState().LJIJJ, false);
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, this.$recognizeEmpty, null);
            this.label = 1;
            if (FlowKt.collectLatest(flowVa0, anonymousClass1, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
