package com.ss.android.ugc.aweme.draft;

import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.ugc.aweme.AwemeDraftModel;
import com.ss.ugc.aweme.creative.AIGCStickerModel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

@DebugMetadata(c = "com.ss.android.ugc.aweme.draft.AIGCDraftServiceImpl$updateConsumed$1$1$1", f = "AIGCDraftServiceImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class AIGCDraftServiceImpl$updateConsumed$1$1$1 extends SuspendLambda implements Function2<AwemeDraft, Continuation<? super Unit>, Object> {
    public /* synthetic */ Object L$0;
    public int label;

    public AIGCDraftServiceImpl$updateConsumed$1$1$1(Continuation<? super AIGCDraftServiceImpl$updateConsumed$1$1$1> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        AIGCDraftServiceImpl$updateConsumed$1$1$1 aIGCDraftServiceImpl$updateConsumed$1$1$1 = new AIGCDraftServiceImpl$updateConsumed$1$1$1(continuation);
        aIGCDraftServiceImpl$updateConsumed$1$1$1.L$0 = obj;
        return aIGCDraftServiceImpl$updateConsumed$1$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(AwemeDraft awemeDraft, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(awemeDraft, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        AIGCStickerModel aigcStickerModel;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            AwemeDraftModel awemeDraftModelLJJIJ = ((AwemeDraft) this.L$0).LJJIJ();
            if (awemeDraftModelLJJIJ != null && (aigcStickerModel = awemeDraftModelLJJIJ.getAigcStickerModel()) != null) {
                aigcStickerModel.setTaskStatus(4);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
