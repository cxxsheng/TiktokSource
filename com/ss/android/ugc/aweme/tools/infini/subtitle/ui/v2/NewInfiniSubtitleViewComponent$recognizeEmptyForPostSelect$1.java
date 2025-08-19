package com.ss.android.ugc.aweme.tools.infini.subtitle.ui.v2;

import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.subtitle.ui.v2.NewInfiniSubtitleViewComponent$recognizeEmptyForPostSelect$1", f = "NewInfiniSubtitleViewComponent.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes24.dex */
public final class NewInfiniSubtitleViewComponent$recognizeEmptyForPostSelect$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ SlotsType $recognizeType;
    public int label;
    public final /* synthetic */ NewInfiniSubtitleViewComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NewInfiniSubtitleViewComponent$recognizeEmptyForPostSelect$1(SlotsType slotsType, NewInfiniSubtitleViewComponent newInfiniSubtitleViewComponent, Continuation<? super NewInfiniSubtitleViewComponent$recognizeEmptyForPostSelect$1> continuation) {
        super(2, continuation);
        this.$recognizeType = slotsType;
        this.this$0 = newInfiniSubtitleViewComponent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new NewInfiniSubtitleViewComponent$recognizeEmptyForPostSelect$1(this.$recognizeType, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String str;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            if (this.$recognizeType == SlotsType.ORIGINAL) {
                str = "没有识别到原声字幕内容";
            } else {
                str = "没有识别到音乐字幕内容";
            }
            CreativeStyleToastFactory.LIZJ(this.this$0.P0().getActivity(), str);
            this.this$0.setState(new ALambdaS913S0100000_29(this.$recognizeType, 1069));
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
