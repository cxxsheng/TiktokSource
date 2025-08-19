package com.ss.android.ugc.aweme.wavepublish.infini.tasks.common;

import X.C0GGK;
import X.C0MDO;
import X.C1776250wDM;
import X.C1G59;
import X.C2268221DjV;
import X.C500380Jd3;
import com.ss.android.ugc.aweme.draft.model.DraftSaveFrom;
import com.ss.android.ugc.aweme.services.external.draft.model.SaveRequest;
import com.ss.android.ugc.aweme.services.external.draft.model.SaveRequestKt;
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
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS21S2000000_9;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.wavepublish.infini.tasks.common.InfiniRedPacketSendTask$updateDraftRpId$2", f = "InfiniRedPacketSendTask.kt", i = {0}, l = {109}, m = "invokeSuspend", n = {"$this$launch"}, s = {"L$0"})
/* loaded from: classes2.dex */
public final class InfiniRedPacketSendTask$updateDraftRpId$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ CreationData $creationData;
    public final /* synthetic */ Function0<Unit> $onContinue;
    public final /* synthetic */ String $redPacketId;
    public final /* synthetic */ String $redPacketOrderId;
    public /* synthetic */ Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InfiniRedPacketSendTask$updateDraftRpId$2(CreationData creationData, String str, String str2, Function0<Unit> function0, Continuation<? super InfiniRedPacketSendTask$updateDraftRpId$2> continuation) {
        super(2, continuation);
        this.$creationData = creationData;
        this.$redPacketId = str;
        this.$redPacketOrderId = str2;
        this.$onContinue = function0;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        InfiniRedPacketSendTask$updateDraftRpId$2 infiniRedPacketSendTask$updateDraftRpId$2 = new InfiniRedPacketSendTask$updateDraftRpId$2(this.$creationData, this.$redPacketId, this.$redPacketOrderId, this.$onContinue, continuation);
        infiniRedPacketSendTask$updateDraftRpId$2.L$0 = obj;
        return infiniRedPacketSendTask$updateDraftRpId$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.wavepublish.infini.tasks.common.InfiniRedPacketSendTask$updateDraftRpId$2$4", f = "InfiniRedPacketSendTask.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.wavepublish.infini.tasks.common.InfiniRedPacketSendTask$updateDraftRpId$2$4, reason: invalid class name */
    /* loaded from: classes45.dex */
    public static final class AnonymousClass4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ Function0<Unit> $onContinue;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass4(Function0<Unit> function0, Continuation<? super AnonymousClass4> continuation) {
            super(2, continuation);
            this.$onContinue = function0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass4(this.$onContinue, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                this.$onContinue.invoke();
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineScope coroutineScope;
        Object objMo962updateDraft0E7RQCE;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                coroutineScope = (CoroutineScope) this.L$0;
                ResultKt.throwOnFailure(obj);
                objMo962updateDraft0E7RQCE = ((Result) obj).m1875unboximpl();
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            coroutineScope = (CoroutineScope) this.L$0;
            C2268221DjV.LIZ().LJJLIIIJL();
            DraftSaveService draftSaveService = C0GGK.LIZIZ;
            String creationId = this.$creationData.getEditContextModel().getCreationId();
            if (creationId == null) {
                creationId = C500380Jd3.LIZ();
            }
            SaveRequest saveRequestSave = SaveRequestKt.save(DraftSaveFrom.REDPAKAGE, new ALambdaS21S2000000_9(this.$redPacketId, this.$redPacketOrderId, 18));
            this.L$0 = coroutineScope;
            this.label = 1;
            objMo962updateDraft0E7RQCE = draftSaveService.mo962updateDraft0E7RQCE(creationId, saveRequestSave, this);
            if (objMo962updateDraft0E7RQCE == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        if (Result.m1873isSuccessimpl(objMo962updateDraft0E7RQCE)) {
            C1G59.LJII(C1776250wDM.LIZIZ, "InfiniRedPacketSendTask", "updateDraftRpInfo success");
        }
        if (Result.m1869exceptionOrNullimpl(objMo962updateDraft0E7RQCE) != null) {
            C1G59.LJII(C1776250wDM.LIZIZ, "InfiniRedPacketSendTask", "updateDraftRpInfo error");
        }
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, C0MDO.LIZ, null, new AnonymousClass4(this.$onContinue, null), 2, null);
        return Unit.INSTANCE;
    }
}
