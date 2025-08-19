package com.ss.android.ugc.aweme.comment.audiocomment.keyboard;

import X.AbstractC1049740dJZ;
import X.C1049750dJa;
import X.C1049760dJb;
import X.C1063160dfD;
import X.C1063530dfo;
import android.view.View;
import com.ss.android.ugc.aweme.comment.input.InputContent;
import com.ss.android.ugc.aweme.comment.model.AudioModel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

@DebugMetadata(c = "com.ss.android.ugc.aweme.comment.audiocomment.keyboard.AudioCommentPreviewModule2$initView$3", f = "AudioCommentPreviewModule2.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes18.dex */
public final class AudioCommentPreviewModule2$initView$3 extends SuspendLambda implements Function2<C1063160dfD<AbstractC1049740dJZ>, Continuation<? super Unit>, Object> {
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ AudioCommentPreviewModule2 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AudioCommentPreviewModule2$initView$3(AudioCommentPreviewModule2 audioCommentPreviewModule2, Continuation<? super AudioCommentPreviewModule2$initView$3> continuation) {
        super(2, continuation);
        this.this$0 = audioCommentPreviewModule2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        AudioCommentPreviewModule2$initView$3 audioCommentPreviewModule2$initView$3 = new AudioCommentPreviewModule2$initView$3(this.this$0, continuation);
        audioCommentPreviewModule2$initView$3.L$0 = obj;
        return audioCommentPreviewModule2$initView$3;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(C1063160dfD<AbstractC1049740dJZ> c1063160dfD, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(c1063160dfD, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object obj2;
        AudioModel audioModel;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            C1063160dfD c1063160dfD = (C1063160dfD) this.L$0;
            if (c1063160dfD != null) {
                obj2 = c1063160dfD.LIZ;
            } else {
                obj2 = null;
            }
            if (Intrinsics.areEqual(obj2, C1049760dJb.LIZ)) {
                AudioCommentPreviewModule2 audioCommentPreviewModule2 = this.this$0;
                InputContent inputContentLJI = audioCommentPreviewModule2.e.LJI();
                if (inputContentLJI != null && (audioModel = inputContentLJI.LJII) != null) {
                    audioCommentPreviewModule2.gG0(audioModel.LIZIZ(), audioModel.LIZLLL(), audioModel.LIZ());
                }
            } else if (Intrinsics.areEqual(obj2, C1049750dJa.LIZ)) {
                AudioCommentPreviewModule2 audioCommentPreviewModule22 = this.this$0;
                if (audioCommentPreviewModule22.LJJIJIIJIL().LJII()) {
                    audioCommentPreviewModule22.LJJIJIIJIL().LJIIIIZZ(true);
                    audioCommentPreviewModule22.LJJIJIL();
                }
                C1063530dfo.LIZLLL("input_preview");
                View view = audioCommentPreviewModule22.r;
                if (view != null) {
                    view.setVisibility(8);
                }
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
