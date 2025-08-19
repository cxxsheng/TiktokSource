package com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore;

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
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS362S0000000_9;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore.ImageTemplateRestoreHandler$clearImageTemplateForCoverData$saveRequestResult$1", f = "ImageTemplateRestoreHandler.kt", i = {}, l = {115}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class ImageTemplateRestoreHandler$clearImageTemplateForCoverData$saveRequestResult$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Result<? extends AwemeDraft>>, Object> {
    public final /* synthetic */ AwemeDraft $draft;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImageTemplateRestoreHandler$clearImageTemplateForCoverData$saveRequestResult$1(AwemeDraft awemeDraft, Continuation<? super ImageTemplateRestoreHandler$clearImageTemplateForCoverData$saveRequestResult$1> continuation) {
        super(2, continuation);
        this.$draft = awemeDraft;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ImageTemplateRestoreHandler$clearImageTemplateForCoverData$saveRequestResult$1(this.$draft, continuation);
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
            AwemeDraft awemeDraft = this.$draft;
            SaveRequest saveRequestSave = SaveRequestKt.save(DraftSaveFrom.IMAGE_TEMPLATE_RESTORE, AFLambdaS362S0000000_9.get$arr$(451));
            this.label = 1;
            objMo961updateDraft0E7RQCE = draftSaveService.mo961updateDraft0E7RQCE(awemeDraft, saveRequestSave, this);
            if (objMo961updateDraft0E7RQCE == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Result.m1865boximpl(objMo961updateDraft0E7RQCE);
    }
}
