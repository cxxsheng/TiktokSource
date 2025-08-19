package com.ss.android.ugc.aweme.tools.infini.subtitle.ui.v2;

import X.AbstractC1371870lh8;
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
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS387S0000000_29;
import kotlin.jvm.internal.ALambdaS502S0200000_29;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.subtitle.ui.v2.NewInfiniSubtitleViewComponent$recognizeSubtitle$2", f = "NewInfiniSubtitleViewComponent.kt", i = {}, l = {1440}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class NewInfiniSubtitleViewComponent$recognizeSubtitle$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ NewInfiniSubtitleViewComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NewInfiniSubtitleViewComponent$recognizeSubtitle$2(NewInfiniSubtitleViewComponent newInfiniSubtitleViewComponent, Continuation<? super NewInfiniSubtitleViewComponent$recognizeSubtitle$2> continuation) {
        super(2, continuation);
        this.this$0 = newInfiniSubtitleViewComponent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new NewInfiniSubtitleViewComponent$recognizeSubtitle$2(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.subtitle.ui.v2.NewInfiniSubtitleViewComponent$recognizeSubtitle$2$2", f = "NewInfiniSubtitleViewComponent.kt", i = {}, l = {1441}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.tools.infini.subtitle.ui.v2.NewInfiniSubtitleViewComponent$recognizeSubtitle$2$2, reason: invalid class name */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<AbstractC1371870lh8<? extends SubmitAudioBody>, Continuation<? super Unit>, Object> {
        public /* synthetic */ Object L$0;
        public int label;
        public final /* synthetic */ NewInfiniSubtitleViewComponent this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(NewInfiniSubtitleViewComponent newInfiniSubtitleViewComponent, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.this$0 = newInfiniSubtitleViewComponent;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.this$0, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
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
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(abstractC1371870lh8, this.this$0, null);
                this.label = 1;
                if (BuildersKt.withContext(main, anonymousClass1, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }

        @DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.subtitle.ui.v2.NewInfiniSubtitleViewComponent$recognizeSubtitle$2$2$1", f = "NewInfiniSubtitleViewComponent.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.ss.android.ugc.aweme.tools.infini.subtitle.ui.v2.NewInfiniSubtitleViewComponent$recognizeSubtitle$2$2$1, reason: invalid class name */
        /* loaded from: classes24.dex */
        public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            public final /* synthetic */ AbstractC1371870lh8<SubmitAudioBody> $value;
            public int label;
            public final /* synthetic */ NewInfiniSubtitleViewComponent this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(AbstractC1371870lh8<SubmitAudioBody> abstractC1371870lh8, NewInfiniSubtitleViewComponent newInfiniSubtitleViewComponent, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.$value = abstractC1371870lh8;
                this.this$0 = newInfiniSubtitleViewComponent;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass1(this.$value, this.this$0, continuation);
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
                        newInfiniSubtitleViewComponent.setState(new ALambdaS502S0200000_29(newInfiniSubtitleViewComponent, (NewInfiniSubtitleViewComponent) abstractC1371870lh8, (AbstractC1371870lh8<SubmitAudioBody>) 172));
                        this.this$0.d1();
                    } else if (abstractC1371870lh8 instanceof C1371880lh9) {
                        if (((C1371880lh9) abstractC1371870lh8).LIZIZ == RecognitionStage.SUBTITLE_RECOGNITION) {
                            this.this$0.setState(AFLambdaS387S0000000_29.get$arr$(383));
                        } else {
                            this.this$0.setState(AFLambdaS387S0000000_29.get$arr$(384));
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
            this.this$0.setState(AFLambdaS387S0000000_29.get$arr$(382));
            Flow<AbstractC1371870lh8<SubmitAudioBody>> flowVa0 = this.this$0.Q0().Va0(SlotsType.ORIGINAL, false);
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.this$0, null);
            this.label = 1;
            if (FlowKt.collectLatest(flowVa0, anonymousClass2, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
