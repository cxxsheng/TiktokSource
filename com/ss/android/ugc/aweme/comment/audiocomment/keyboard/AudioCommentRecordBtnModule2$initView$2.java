package com.ss.android.ugc.aweme.comment.audiocomment.keyboard;

import X.AbstractC1049740dJZ;
import X.C1049750dJa;
import X.C1053160dP5;
import X.C1055690dTA;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

@DebugMetadata(c = "com.ss.android.ugc.aweme.comment.audiocomment.keyboard.AudioCommentRecordBtnModule2$initView$2", f = "AudioCommentRecordBtnModule2.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes14.dex */
public final class AudioCommentRecordBtnModule2$initView$2 extends SuspendLambda implements Function2<AbstractC1049740dJZ, Continuation<? super Unit>, Object> {
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ AudioCommentRecordBtnModule2 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AudioCommentRecordBtnModule2$initView$2(AudioCommentRecordBtnModule2 audioCommentRecordBtnModule2, Continuation<? super AudioCommentRecordBtnModule2$initView$2> continuation) {
        super(2, continuation);
        this.this$0 = audioCommentRecordBtnModule2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        AudioCommentRecordBtnModule2$initView$2 audioCommentRecordBtnModule2$initView$2 = new AudioCommentRecordBtnModule2$initView$2(this.this$0, continuation);
        audioCommentRecordBtnModule2$initView$2.L$0 = obj;
        return audioCommentRecordBtnModule2$initView$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(AbstractC1049740dJZ abstractC1049740dJZ, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(abstractC1049740dJZ, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            if (Intrinsics.areEqual(this.L$0, C1049750dJa.LIZ)) {
                AudioCommentRecordBtnModule2 audioCommentRecordBtnModule2 = this.this$0;
                audioCommentRecordBtnModule2.getClass();
                C1055690dTA c1055690dTA = audioCommentRecordBtnModule2.e;
                C1053160dP5.LIZIZ(c1055690dTA.e, Boolean.valueOf(c1055690dTA.f2865t), false);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
