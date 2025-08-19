package com.ss.android.ugc.aweme.shortvideo.publish;

import X.C0GGK;
import X.C1776250wDM;
import X.C1G59;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.shortvideo.publish.PublishedEditHelper$publishedDraftEdit$1$1$1", f = "PublishedEditHelper.kt", i = {}, l = {77}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class PublishedEditHelper$publishedDraftEdit$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ AwemeDraft $draft;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PublishedEditHelper$publishedDraftEdit$1$1$1(AwemeDraft awemeDraft, Continuation<? super PublishedEditHelper$publishedDraftEdit$1$1$1> continuation) {
        super(2, continuation);
        this.$draft = awemeDraft;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PublishedEditHelper$publishedDraftEdit$1$1$1(this.$draft, continuation);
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
            C2268221DjV.LIZ().LJJLIIIJL();
            DraftSaveService draftSaveService = C0GGK.LIZIZ;
            AwemeDraft awemeDraft = this.$draft;
            SaveRequest saveRequestSave = SaveRequestKt.save(DraftSaveFrom.REDPACKET_DELETE_REEDIT, AFLambdaS362S0000000_9.get$arr$(367));
            this.label = 1;
            if (draftSaveService.mo961updateDraft0E7RQCE(awemeDraft, saveRequestSave, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        C1G59.LJIILJJIL(C1776250wDM.LIZIZ, "redpacket", "updateDraft in publishedDraftEdit");
        return Unit.INSTANCE;
    }
}
