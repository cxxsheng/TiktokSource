package com.ss.android.ugc.aweme.tools.infini.subtitle.ui.v2;

import X.AbstractC1371870lh8;
import X.C1371880lh9;
import X.C1374020lkb;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.subtitle.ui.v2.SubtitleRecognitionComponent$recognize$1$1$audioExtractDeferred$1", f = "SubtitleRecognitionComponent.kt", i = {0, 0, 0}, l = {353}, m = "invokeSuspend", n = {"stage$iv", "result$iv", "start$iv$iv"}, s = {"L$0", "L$1", "J$0"})
/* loaded from: classes24.dex */
public final class SubtitleRecognitionComponent$recognize$1$1$audioExtractDeferred$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super AbstractC1371870lh8<? extends String>>, Object> {
    public final /* synthetic */ SlotsType $recognizeType;
    public long J$0;
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public int label;
    public final /* synthetic */ SubtitleRecognitionComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SubtitleRecognitionComponent$recognize$1$1$audioExtractDeferred$1(SubtitleRecognitionComponent subtitleRecognitionComponent, SlotsType slotsType, Continuation<? super SubtitleRecognitionComponent$recognize$1$1$audioExtractDeferred$1> continuation) {
        super(2, continuation);
        this.this$0 = subtitleRecognitionComponent;
        this.$recognizeType = slotsType;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SubtitleRecognitionComponent$recognize$1$1$audioExtractDeferred$1(this.this$0, this.$recognizeType, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super AbstractC1371870lh8<? extends String>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super AbstractC1371870lh8<String>>) continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super AbstractC1371870lh8<String>> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        RecognitionStage recognitionStage;
        Ref.ObjectRef objectRef;
        long jCurrentTimeMillis;
        Ref.ObjectRef objectRef2;
        T t2;
        AbstractC1371870lh8 abstractC1371870lh8;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                jCurrentTimeMillis = this.J$0;
                objectRef2 = (Ref.ObjectRef) this.L$2;
                objectRef = (Ref.ObjectRef) this.L$1;
                recognitionStage = (RecognitionStage) this.L$0;
                ResultKt.throwOnFailure(obj);
                t2 = obj;
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            SubtitleRecognitionComponent subtitleRecognitionComponent = this.this$0;
            recognitionStage = RecognitionStage.AUDIO_EXTRACT;
            SlotsType slotsType = this.$recognizeType;
            objectRef = new Ref.ObjectRef();
            jCurrentTimeMillis = System.currentTimeMillis();
            this.L$0 = recognitionStage;
            this.L$1 = objectRef;
            this.L$2 = objectRef;
            this.J$0 = jCurrentTimeMillis;
            this.label = 1;
            Object objX0 = subtitleRecognitionComponent.x0(slotsType, this);
            if (objX0 == coroutine_suspended) {
                return coroutine_suspended;
            }
            objectRef2 = objectRef;
            t2 = objX0;
        }
        objectRef2.element = t2;
        C1374020lkb.LIZIZ(recognitionStage, System.currentTimeMillis() - jCurrentTimeMillis);
        Object obj2 = objectRef.element;
        if (obj2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("result");
            obj2 = null;
        }
        if (obj2 instanceof C1371880lh9) {
            T t3 = objectRef.element;
            if (t3 == 0) {
                Intrinsics.throwUninitializedPropertyAccessException("result");
                abstractC1371870lh8 = null;
            } else {
                abstractC1371870lh8 = (AbstractC1371870lh8) t3;
            }
            Intrinsics.checkNotNull(abstractC1371870lh8, "null cannot be cast to non-null type com.ss.android.ugc.aweme.tools.infini.subtitle.ui.v2.Result.Failure");
            C1374020lkb.LIZ(recognitionStage, ((C1371880lh9) abstractC1371870lh8).LIZ);
        }
        T t4 = objectRef.element;
        if (t4 == 0) {
            Intrinsics.throwUninitializedPropertyAccessException("result");
            return null;
        }
        return t4;
    }
}
