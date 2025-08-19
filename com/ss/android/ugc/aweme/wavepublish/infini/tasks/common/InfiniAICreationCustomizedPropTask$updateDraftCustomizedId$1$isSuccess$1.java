package com.ss.android.ugc.aweme.wavepublish.infini.tasks.common;

import X.C0GGK;
import X.C2268221DjV;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.draft.model.DraftSaveFrom;
import com.ss.android.ugc.aweme.services.external.draft.model.SaveRequest;
import com.ss.android.ugc.aweme.services.external.draft.model.SaveRequestKt;
import com.ss.android.ugc.aweme.tools.draft.service2.DraftSaveService;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS362S0000000_9;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.wavepublish.infini.tasks.common.InfiniAICreationCustomizedPropTask$updateDraftCustomizedId$1$isSuccess$1", f = "InfiniAICreationCustomizedPropTask.kt", i = {}, l = {143}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class InfiniAICreationCustomizedPropTask$updateDraftCustomizedId$1$isSuccess$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
    public final /* synthetic */ AwemeDraft $oldDraft;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InfiniAICreationCustomizedPropTask$updateDraftCustomizedId$1$isSuccess$1(AwemeDraft awemeDraft, Continuation<? super InfiniAICreationCustomizedPropTask$updateDraftCustomizedId$1$isSuccess$1> continuation) {
        super(2, continuation);
        this.$oldDraft = awemeDraft;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new InfiniAICreationCustomizedPropTask$updateDraftCustomizedId$1$isSuccess$1(this.$oldDraft, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objMo961updateDraft0E7RQCE;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
                objMo961updateDraft0E7RQCE = ((Result) obj).m1875unboximpl();
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            C2268221DjV.LIZ().LJJLIIIJL();
            DraftSaveService draftSaveService = C0GGK.LIZIZ;
            AwemeDraft awemeDraft = this.$oldDraft;
            SaveRequest saveRequestSave = SaveRequestKt.save(DraftSaveFrom.AI_CREATION, AFLambdaS362S0000000_9.get$arr$(574));
            this.label = 1;
            objMo961updateDraft0E7RQCE = draftSaveService.mo961updateDraft0E7RQCE(awemeDraft, saveRequestSave, this);
            if (objMo961updateDraft0E7RQCE == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Boxing.boxBoolean(Result.m1873isSuccessimpl(objMo961updateDraft0E7RQCE));
    }
}
