package com.ss.android.ugc.aweme.tools.infini.redpacket;

import X.C0GGK;
import X.C1776250wDM;
import X.C1G59;
import X.C2268221DjV;
import X.C500380Jd3;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.redpacket.InfiniRedPacketUIComponent$updateDraftRpInfo$1", f = "InfiniRedPacketUIComponent.kt", i = {}, l = {274}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class InfiniRedPacketUIComponent$updateDraftRpInfo$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ InfiniRedPacketUIComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InfiniRedPacketUIComponent$updateDraftRpInfo$1(InfiniRedPacketUIComponent infiniRedPacketUIComponent, Continuation<? super InfiniRedPacketUIComponent$updateDraftRpInfo$1> continuation) {
        super(2, continuation);
        this.this$0 = infiniRedPacketUIComponent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new InfiniRedPacketUIComponent$updateDraftRpInfo$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objMo962updateDraft0E7RQCE;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
                objMo962updateDraft0E7RQCE = ((Result) obj).m1875unboximpl();
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            C2268221DjV.LIZ().LJJLIIIJL();
            DraftSaveService draftSaveService = C0GGK.LIZIZ;
            String creationId = this.this$0.getCreationData().getEditContextModel().getCreationId();
            if (creationId == null) {
                creationId = C500380Jd3.LIZ();
            }
            SaveRequest saveRequestSave = SaveRequestKt.save(DraftSaveFrom.REDPAKAGE, new ALambdaS893S0100000_9(this.this$0, 989));
            this.label = 1;
            objMo962updateDraft0E7RQCE = draftSaveService.mo962updateDraft0E7RQCE(creationId, saveRequestSave, this);
            if (objMo962updateDraft0E7RQCE == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        if (Result.m1873isSuccessimpl(objMo962updateDraft0E7RQCE)) {
            C1G59.LJIILJJIL(C1776250wDM.LIZIZ, "InfiniRedPacketUIComponent", "updateDraftRpInfo success");
        }
        if (Result.m1869exceptionOrNullimpl(objMo962updateDraft0E7RQCE) != null) {
            C1G59.LJII(C1776250wDM.LIZIZ, "InfiniRedPacketUIComponent", "updateDraftRpInfo error");
        }
        return Unit.INSTANCE;
    }
}
