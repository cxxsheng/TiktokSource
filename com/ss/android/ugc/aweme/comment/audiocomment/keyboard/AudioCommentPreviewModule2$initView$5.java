package com.ss.android.ugc.aweme.comment.audiocomment.keyboard;

import X.AbstractC1058070dX0;
import X.C1057440dVz;
import X.C1057450dW0;
import X.C1063530dfo;
import X.C1063660dg1;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.model.AudioCommentPlayStateModel;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

@DebugMetadata(c = "com.ss.android.ugc.aweme.comment.audiocomment.keyboard.AudioCommentPreviewModule2$initView$5", f = "AudioCommentPreviewModule2.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes18.dex */
public final class AudioCommentPreviewModule2$initView$5 extends SuspendLambda implements Function2<AbstractC1058070dX0, Continuation<? super Unit>, Object> {
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ AudioCommentPreviewModule2 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AudioCommentPreviewModule2$initView$5(AudioCommentPreviewModule2 audioCommentPreviewModule2, Continuation<? super AudioCommentPreviewModule2$initView$5> continuation) {
        super(2, continuation);
        this.this$0 = audioCommentPreviewModule2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        AudioCommentPreviewModule2$initView$5 audioCommentPreviewModule2$initView$5 = new AudioCommentPreviewModule2$initView$5(this.this$0, continuation);
        audioCommentPreviewModule2$initView$5.L$0 = obj;
        return audioCommentPreviewModule2$initView$5;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(AbstractC1058070dX0 abstractC1058070dX0, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(abstractC1058070dX0, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            Object obj2 = this.L$0;
            if (Intrinsics.areEqual(obj2, C1057450dW0.LIZ)) {
                C1063530dfo.LJ(this.this$0.e.b, new C1063660dg1("input_preview", "jump_other_page"));
            } else if (Intrinsics.areEqual(obj2, C1057440dVz.LIZ)) {
                AudioCommentPreviewModule2 audioCommentPreviewModule2 = this.this$0;
                audioCommentPreviewModule2.getClass();
                CommentService.LIZ.getClass();
                CommentService commentServiceLLLL = CommentServiceImpl.LLLL();
                FragmentActivity fragmentActivity = audioCommentPreviewModule2.e.b;
                AudioCommentPlayStateModel audioCommentPlayStateModel = new AudioCommentPlayStateModel(1, null, null);
                audioCommentPlayStateModel.LJIIJJI();
                audioCommentPlayStateModel.LJIIIZ("jump_other_page");
                commentServiceLLLL.LLJJIJIL(fragmentActivity, audioCommentPlayStateModel);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
