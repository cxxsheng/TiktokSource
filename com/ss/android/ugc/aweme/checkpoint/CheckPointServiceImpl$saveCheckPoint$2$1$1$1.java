package com.ss.android.ugc.aweme.checkpoint;

import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

@DebugMetadata(c = "com.ss.android.ugc.aweme.checkpoint.CheckPointServiceImpl$saveCheckPoint$2$1$1$1", f = "CheckPointServiceImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class CheckPointServiceImpl$saveCheckPoint$2$1$1$1 extends SuspendLambda implements Function2<AwemeDraft, Continuation<? super Unit>, Object> {
    public final /* synthetic */ VideoPublishEditModel $model;
    public /* synthetic */ Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CheckPointServiceImpl$saveCheckPoint$2$1$1$1(VideoPublishEditModel videoPublishEditModel, Continuation<? super CheckPointServiceImpl$saveCheckPoint$2$1$1$1> continuation) {
        super(2, continuation);
        this.$model = videoPublishEditModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        CheckPointServiceImpl$saveCheckPoint$2$1$1$1 checkPointServiceImpl$saveCheckPoint$2$1$1$1 = new CheckPointServiceImpl$saveCheckPoint$2$1$1$1(this.$model, continuation);
        checkPointServiceImpl$saveCheckPoint$2$1$1$1.L$0 = obj;
        return checkPointServiceImpl$saveCheckPoint$2$1$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(AwemeDraft awemeDraft, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(awemeDraft, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            AwemeDraft awemeDraft = (AwemeDraft) this.L$0;
            awemeDraft.LLLLLLZ(50);
            awemeDraft.LJIIIIZZ("check_point");
            if (awemeDraft.LJJZ() == null && !this.$model.isNormalMvThemeVideoType()) {
                awemeDraft.LLLLL(null);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
