package com.ss.android.ugc.aweme.servicimpl.aicreation.queue.serviceimpl.template;

import X.C0GGK;
import X.C0GQE;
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
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.servicimpl.aicreation.queue.serviceimpl.template.AsyncTemplateUtilKt$downloadAigcTemplateResource$1$1", f = "AsyncTemplateUtil.kt", i = {}, l = {308}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class AsyncTemplateUtilKt$downloadAigcTemplateResource$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Result<? extends AwemeDraft>>, Object> {
    public final /* synthetic */ AwemeDraft $tempDraft;
    public final /* synthetic */ C0GQE $templateAigcRequestModel;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AsyncTemplateUtilKt$downloadAigcTemplateResource$1$1(AwemeDraft awemeDraft, C0GQE c0gqe, Continuation<? super AsyncTemplateUtilKt$downloadAigcTemplateResource$1$1> continuation) {
        super(2, continuation);
        this.$tempDraft = awemeDraft;
        this.$templateAigcRequestModel = c0gqe;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AsyncTemplateUtilKt$downloadAigcTemplateResource$1$1(this.$tempDraft, this.$templateAigcRequestModel, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Result<? extends AwemeDraft>> continuation) {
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
            AwemeDraft awemeDraft = this.$tempDraft;
            SaveRequest saveRequestSave = SaveRequestKt.save(DraftSaveFrom.AI_CREATION_QUEUE, new ALambdaS893S0100000_9(this.$templateAigcRequestModel, 461));
            this.label = 1;
            objMo961updateDraft0E7RQCE = draftSaveService.mo961updateDraft0E7RQCE(awemeDraft, saveRequestSave, this);
            if (objMo961updateDraft0E7RQCE == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Result.m1865boximpl(objMo961updateDraft0E7RQCE);
    }
}
