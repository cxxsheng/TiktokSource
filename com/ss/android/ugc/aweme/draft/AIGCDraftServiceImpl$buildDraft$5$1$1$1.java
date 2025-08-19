package com.ss.android.ugc.aweme.draft;

import X.C2313071FZe;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.draft.AIGCDraftServiceImpl$buildDraft$5$1$1$1", f = "AIGCDraftServiceImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class AIGCDraftServiceImpl$buildDraft$5$1$1$1 extends SuspendLambda implements Function2<AwemeDraft, Continuation<? super Unit>, Object> {
    public final /* synthetic */ AIGCStickerModel $params;
    public /* synthetic */ Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AIGCDraftServiceImpl$buildDraft$5$1$1$1(AIGCStickerModel aIGCStickerModel, Continuation<? super AIGCDraftServiceImpl$buildDraft$5$1$1$1> continuation) {
        super(2, continuation);
        this.$params = aIGCStickerModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        AIGCDraftServiceImpl$buildDraft$5$1$1$1 aIGCDraftServiceImpl$buildDraft$5$1$1$1 = new AIGCDraftServiceImpl$buildDraft$5$1$1$1(this.$params, continuation);
        aIGCDraftServiceImpl$buildDraft$5$1$1$1.L$0 = obj;
        return aIGCDraftServiceImpl$buildDraft$5$1$1$1;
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
            AwemeDraft awemeDraft = (AwemeDraft) this.L$0;
            C2313071FZe.LIZIZ(this.$params, awemeDraft.LJJIJ().getAigcStickerModel());
            AwemeDraftModel awemeDraftModelLJJIJ = awemeDraft.LJJIJ();
            if (awemeDraftModelLJJIJ != null && (aigcStickerModel = awemeDraftModelLJJIJ.getAigcStickerModel()) != null) {
                C2313071FZe.LIZJ(aigcStickerModel, this.$params);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
