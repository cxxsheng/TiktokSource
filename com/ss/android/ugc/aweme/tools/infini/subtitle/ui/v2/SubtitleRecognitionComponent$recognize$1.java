package com.ss.android.ugc.aweme.tools.infini.subtitle.ui.v2;

import X.AbstractC1371870lh8;
import X.C1371880lh9;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.shortvideo.subtitle.SubmitAudioBody;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.flow.FlowCollector;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.subtitle.ui.v2.SubtitleRecognitionComponent$recognize$1", f = "SubtitleRecognitionComponent.kt", i = {0}, l = {347, 391}, m = "invokeSuspend", n = {"$this$flow"}, s = {"L$0"})
/* loaded from: classes24.dex */
public final class SubtitleRecognitionComponent$recognize$1 extends SuspendLambda implements Function2<FlowCollector<? super AbstractC1371870lh8<? extends SubmitAudioBody>>, Continuation<? super Unit>, Object> {
    public final /* synthetic */ boolean $mandarinTranslation;
    public final /* synthetic */ SlotsType $recognizeType;
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ SubtitleRecognitionComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SubtitleRecognitionComponent$recognize$1(SubtitleRecognitionComponent subtitleRecognitionComponent, SlotsType slotsType, boolean z, Continuation<? super SubtitleRecognitionComponent$recognize$1> continuation) {
        super(2, continuation);
        this.this$0 = subtitleRecognitionComponent;
        this.$recognizeType = slotsType;
        this.$mandarinTranslation = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        SubtitleRecognitionComponent$recognize$1 subtitleRecognitionComponent$recognize$1 = new SubtitleRecognitionComponent$recognize$1(this.this$0, this.$recognizeType, this.$mandarinTranslation, continuation);
        subtitleRecognitionComponent$recognize$1.L$0 = obj;
        return subtitleRecognitionComponent$recognize$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(FlowCollector<? super AbstractC1371870lh8<? extends SubmitAudioBody>> flowCollector, Continuation<? super Unit> continuation) {
        return invoke2((FlowCollector<? super AbstractC1371870lh8<SubmitAudioBody>>) flowCollector, continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(FlowCollector<? super AbstractC1371870lh8<SubmitAudioBody>> flowCollector, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        FlowCollector flowCollector;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.sub9.ui.v2.SubtitleRecognitionComponent$recognize$1", "invokeSuspend", "java/lang/Exception", ProfileManager.VERSION);
            C1371880lh9 c1371880lh9 = new C1371880lh9(RecognitionStage.SUBTITLE_RECOGNITION, e);
            this.L$0 = null;
            this.label = 2;
            if (flowCollector.emit(c1371880lh9, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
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
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, flowCollector, this.$recognizeType, this.$mandarinTranslation, null);
            this.L$0 = flowCollector;
            this.label = 1;
            if (CoroutineScopeKt.coroutineScope(anonymousClass1, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.subtitle.ui.v2.SubtitleRecognitionComponent$recognize$1$1", f = "SubtitleRecognitionComponent.kt", i = {0, 1, 2, 2, 2, 3, 3, 3}, l = {357, 358, 369, 376, 388}, m = "invokeSuspend", n = {"audioExtractDeferred", "authKeyResult", "stage$iv", "result$iv", "start$iv$iv", "stage$iv", "result$iv", "start$iv$iv"}, s = {"L$0", "L$0", "L$0", "L$1", "J$0", "L$0", "L$1", "J$0"})
    /* renamed from: com.ss.android.ugc.aweme.tools.infini.subtitle.ui.v2.SubtitleRecognitionComponent$recognize$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ FlowCollector<AbstractC1371870lh8<SubmitAudioBody>> $$this$flow;
        public final /* synthetic */ boolean $mandarinTranslation;
        public final /* synthetic */ SlotsType $recognizeType;
        public long J$0;
        public /* synthetic */ Object L$0;
        public Object L$1;
        public Object L$2;
        public int label;
        public final /* synthetic */ SubtitleRecognitionComponent this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass1(SubtitleRecognitionComponent subtitleRecognitionComponent, FlowCollector<? super AbstractC1371870lh8<SubmitAudioBody>> flowCollector, SlotsType slotsType, boolean z, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = subtitleRecognitionComponent;
            this.$$this$flow = flowCollector;
            this.$recognizeType = slotsType;
            this.$mandarinTranslation = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, this.$$this$flow, this.$recognizeType, this.$mandarinTranslation, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:24:0x00aa  */
        /* JADX WARN: Removed duplicated region for block: B:29:0x00bf A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:40:0x00fb  */
        /* JADX WARN: Removed duplicated region for block: B:43:0x0103  */
        /* JADX WARN: Removed duplicated region for block: B:49:0x0119  */
        /* JADX WARN: Removed duplicated region for block: B:52:0x0121  */
        /* JADX WARN: Removed duplicated region for block: B:55:0x0149  */
        /* JADX WARN: Removed duplicated region for block: B:60:0x015e  */
        /* JADX WARN: Removed duplicated region for block: B:63:0x0166  */
        /* JADX WARN: Removed duplicated region for block: B:69:0x017c  */
        /* JADX WARN: Removed duplicated region for block: B:71:0x0185  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r23) {
            /*
                Method dump skipped, instructions count: 423
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.subtitle.ui.v2.SubtitleRecognitionComponent$recognize$1.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }
}
