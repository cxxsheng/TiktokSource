package com.ss.android.ugc.aweme.draft;

import com.ss.android.ugc.aweme.draft.model.DraftSaveFrom;
import com.ss.android.ugc.aweme.services.external.draft.IDraftSaveService;
import com.ss.android.ugc.aweme.services.external.draft.IDraftService;
import com.ss.android.ugc.aweme.services.external.draft.model.SaveRequestKt;
import com.ss.android.ugc.aweme.services.external.draft.model.VisibleSaveRequest;
import com.ss.ugc.aweme.creative.AIGCStickerModel;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.draft.AIGCDraftServiceImpl$buildDraft$5$1", f = "AIGCDraftServiceImpl.kt", i = {}, l = {271}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class AIGCDraftServiceImpl$buildDraft$5$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ AIGCStickerModel $params;
    public final /* synthetic */ IDraftService $this_apply;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AIGCDraftServiceImpl$buildDraft$5$1(IDraftService iDraftService, AIGCStickerModel aIGCStickerModel, Continuation<? super AIGCDraftServiceImpl$buildDraft$5$1> continuation) {
        super(2, continuation);
        this.$this_apply = iDraftService;
        this.$params = aIGCStickerModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AIGCDraftServiceImpl$buildDraft$5$1(this.$this_apply, this.$params, continuation);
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
                ((Result) obj).m1875unboximpl();
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            IDraftSaveService saveService = this.$this_apply.getSaveService();
            String draftId = this.$params.getDraftId();
            VisibleSaveRequest visibleSaveRequestVisibleSave = SaveRequestKt.visibleSave(DraftSaveFrom.AIGC, new ALambdaS893S0100000_9(this.$params, 146));
            this.label = 1;
            if (saveService.mo962updateDraft0E7RQCE(draftId, visibleSaveRequestVisibleSave, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
