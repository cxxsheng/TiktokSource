package com.ss.android.ugc.aweme.tools.infini.subtitle.ui.v2;

import X.AbstractC1371870lh8;
import X.C1371890lhA;
import X.InterfaceC1374030lkc;
import com.ss.android.ugc.aweme.shortvideo.subtitle.LanguageData;
import com.ss.android.ugc.aweme.shortvideo.subtitle.SubmitAudioBody;
import com.ss.android.ugc.aweme.shortvideo.subtitle.UtteranceWithWords;
import java.util.ArrayList;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.subtitle.ui.v2.SubtitleRecognitionComponent$requestAnotherSubtitle$2", f = "SubtitleRecognitionComponent.kt", i = {}, l = {1000}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class SubtitleRecognitionComponent$requestAnotherSubtitle$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $language;
    public final /* synthetic */ InterfaceC1374030lkc $listener;
    public final /* synthetic */ boolean $mandarinTranslation;
    public final /* synthetic */ SlotsType $recognizeType;
    public int label;
    public final /* synthetic */ SubtitleRecognitionComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SubtitleRecognitionComponent$requestAnotherSubtitle$2(SubtitleRecognitionComponent subtitleRecognitionComponent, SlotsType slotsType, boolean z, String str, InterfaceC1374030lkc interfaceC1374030lkc, Continuation<? super SubtitleRecognitionComponent$requestAnotherSubtitle$2> continuation) {
        super(2, continuation);
        this.this$0 = subtitleRecognitionComponent;
        this.$recognizeType = slotsType;
        this.$mandarinTranslation = z;
        this.$language = str;
        this.$listener = interfaceC1374030lkc;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SubtitleRecognitionComponent$requestAnotherSubtitle$2(this.this$0, this.$recognizeType, this.$mandarinTranslation, this.$language, this.$listener, continuation);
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
            Flow<AbstractC1371870lh8<SubmitAudioBody>> flowVa0 = this.this$0.Va0(this.$recognizeType, this.$mandarinTranslation);
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, this.$recognizeType, this.$mandarinTranslation, this.$language, this.$listener, null);
            this.label = 1;
            if (FlowKt.collectLatest(flowVa0, anonymousClass1, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.subtitle.ui.v2.SubtitleRecognitionComponent$requestAnotherSubtitle$2$1", f = "SubtitleRecognitionComponent.kt", i = {0}, l = {1012}, m = "invokeSuspend", n = {"subtitles"}, s = {"L$0"})
    /* renamed from: com.ss.android.ugc.aweme.tools.infini.subtitle.ui.v2.SubtitleRecognitionComponent$requestAnotherSubtitle$2$1, reason: invalid class name */
    /* loaded from: classes24.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<AbstractC1371870lh8<? extends SubmitAudioBody>, Continuation<? super Unit>, Object> {
        public final /* synthetic */ String $language;
        public final /* synthetic */ InterfaceC1374030lkc $listener;
        public final /* synthetic */ boolean $mandarinTranslation;
        public final /* synthetic */ SlotsType $recognizeType;
        public /* synthetic */ Object L$0;
        public int label;
        public final /* synthetic */ SubtitleRecognitionComponent this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(SubtitleRecognitionComponent subtitleRecognitionComponent, SlotsType slotsType, boolean z, String str, InterfaceC1374030lkc interfaceC1374030lkc, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = subtitleRecognitionComponent;
            this.$recognizeType = slotsType;
            this.$mandarinTranslation = z;
            this.$language = str;
            this.$listener = interfaceC1374030lkc;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, this.$recognizeType, this.$mandarinTranslation, this.$language, this.$listener, continuation);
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

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            ArrayList<UtteranceWithWords> arrayListS0;
            String language;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    arrayListS0 = (ArrayList) this.L$0;
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                AbstractC1371870lh8 abstractC1371870lh8 = (AbstractC1371870lh8) this.L$0;
                if (abstractC1371870lh8 instanceof C1371890lhA) {
                    SubtitleRecognitionComponent subtitleRecognitionComponent = this.this$0;
                    subtitleRecognitionComponent.C = false;
                    SlotsType slotsType = this.$recognizeType;
                    subtitleRecognitionComponent.f = slotsType;
                    LanguageData languageData = subtitleRecognitionComponent.g.get(slotsType);
                    if (languageData != null) {
                        if (this.$mandarinTranslation) {
                            language = "mandarin";
                        } else {
                            language = ((SubmitAudioBody) ((C1371890lhA) abstractC1371870lh8).LIZ).getLanguage();
                            if (language == null) {
                                language = this.$language;
                            }
                        }
                        languageData.setCurrentLanguage(language);
                    }
                    SubtitleRecognitionComponent subtitleRecognitionComponent2 = this.this$0;
                    C1371890lhA c1371890lhA = (C1371890lhA) abstractC1371870lh8;
                    subtitleRecognitionComponent2.h.put(subtitleRecognitionComponent2.u0(), c1371890lhA.LIZ);
                    arrayListS0 = this.this$0.s0(new ArrayList<>(((SubmitAudioBody) c1371890lhA.LIZ).getVideoCaption().getUtterances()));
                    SubtitleRecognitionComponent subtitleRecognitionComponent3 = this.this$0;
                    this.L$0 = arrayListS0;
                    this.label = 1;
                    if (subtitleRecognitionComponent3.E0(this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    this.$listener.onError("task.isFaulted");
                    return Unit.INSTANCE;
                }
            }
            this.$listener.LIZ(arrayListS0);
            return Unit.INSTANCE;
        }
    }
}
