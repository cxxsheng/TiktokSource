package com.ss.android.ugc.gamora.editor.redpacket;

import X.C0GGK;
import X.C1776250wDM;
import X.C1G59;
import X.C2268221DjV;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.draft.model.DraftSaveFrom;
import com.ss.android.ugc.aweme.services.external.draft.model.SaveRequest;
import com.ss.android.ugc.aweme.services.external.draft.model.SaveRequestKt;
import com.ss.android.ugc.aweme.shortvideo.tc21.RedPacketInfo;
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

@DebugMetadata(c = "com.ss.android.ugc.gamora.editor.redpacket.EditRedPacketComponent$updateDraftRpInfo$1", f = "EditRedPacketComponent.kt", i = {}, l = {148}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class EditRedPacketComponent$updateDraftRpInfo$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $draftKey;
    public final /* synthetic */ RedPacketInfo $info;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EditRedPacketComponent$updateDraftRpInfo$1(String str, RedPacketInfo redPacketInfo, Continuation<? super EditRedPacketComponent$updateDraftRpInfo$1> continuation) {
        super(2, continuation);
        this.$draftKey = str;
        this.$info = redPacketInfo;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new EditRedPacketComponent$updateDraftRpInfo$1(this.$draftKey, this.$info, continuation);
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
            String str = this.$draftKey;
            SaveRequest saveRequestSave = SaveRequestKt.save(DraftSaveFrom.REDPAKAGE, new ALambdaS893S0100000_9(this.$info, 1052));
            this.label = 1;
            objMo962updateDraft0E7RQCE = draftSaveService.mo962updateDraft0E7RQCE(str, saveRequestSave, this);
            if (objMo962updateDraft0E7RQCE == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        if (Result.m1873isSuccessimpl(objMo962updateDraft0E7RQCE)) {
            C1G59.LJIILJJIL(C1776250wDM.LIZIZ, "EditRedPacketComponent", "updateDraftRpInfo success");
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objMo962updateDraft0E7RQCE);
        if (thM1869exceptionOrNullimpl != null) {
            C1776250wDM c1776250wDM = C1776250wDM.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("updateDraftRpInfo error=");
            sb.append(thM1869exceptionOrNullimpl.getMessage());
            C1G59.LJII(c1776250wDM, "EditRedPacketComponent", StringBuilderCache.release(sb));
        }
        return Unit.INSTANCE;
    }
}
