package com.ss.android.ugc.aweme.servicimpl.aicreation.queue;

import X.C0GGK;
import X.C2268221DjV;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.draft.model.DraftSaveFrom;
import com.ss.android.ugc.aweme.services.external.draft.model.SaveRequestKt;
import com.ss.android.ugc.aweme.services.external.draft.model.VisibleSaveRequest;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.tools.draft.service2.DraftSaveService;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS362S0000000_9;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.servicimpl.aicreation.queue.AICreationQueueInfoActivity$saveDraft$result$1", f = "AICreationQueueInfoActivity.kt", i = {}, l = {773}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class AICreationQueueInfoActivity$saveDraft$result$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Result<? extends AwemeDraft>>, Object> {
    public final /* synthetic */ CreationData $creationData;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AICreationQueueInfoActivity$saveDraft$result$1(CreationData creationData, Continuation<? super AICreationQueueInfoActivity$saveDraft$result$1> continuation) {
        super(2, continuation);
        this.$creationData = creationData;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AICreationQueueInfoActivity$saveDraft$result$1(this.$creationData, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Result<? extends AwemeDraft>> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objMo960saveDraft0E7RQCE;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
                objMo960saveDraft0E7RQCE = ((Result) obj).m1875unboximpl();
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            C2268221DjV.LIZ().LJJLIIIJL();
            DraftSaveService draftSaveService = C0GGK.LIZIZ;
            CreationData creationData = this.$creationData;
            VisibleSaveRequest visibleSaveRequestVisibleSave = SaveRequestKt.visibleSave(DraftSaveFrom.AI_CREATION_QUEUE, AFLambdaS362S0000000_9.get$arr$(242));
            this.label = 1;
            objMo960saveDraft0E7RQCE = draftSaveService.mo960saveDraft0E7RQCE(creationData, visibleSaveRequestVisibleSave, this);
            if (objMo960saveDraft0E7RQCE == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Result.m1865boximpl(objMo960saveDraft0E7RQCE);
    }
}
