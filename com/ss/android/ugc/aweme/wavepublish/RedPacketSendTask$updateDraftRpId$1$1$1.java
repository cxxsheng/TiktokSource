package com.ss.android.ugc.aweme.wavepublish;

import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.shortvideo.tc21.RedPacketInfo;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

@DebugMetadata(c = "com.ss.android.ugc.aweme.wavepublish.RedPacketSendTask$updateDraftRpId$1$1$1", f = "RedPacketSendTask.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class RedPacketSendTask$updateDraftRpId$1$1$1 extends SuspendLambda implements Function2<AwemeDraft, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $redPacketId;
    public final /* synthetic */ String $redPacketOrderId;
    public /* synthetic */ Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RedPacketSendTask$updateDraftRpId$1$1$1(String str, String str2, Continuation<? super RedPacketSendTask$updateDraftRpId$1$1$1> continuation) {
        super(2, continuation);
        this.$redPacketId = str;
        this.$redPacketOrderId = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        RedPacketSendTask$updateDraftRpId$1$1$1 redPacketSendTask$updateDraftRpId$1$1$1 = new RedPacketSendTask$updateDraftRpId$1$1$1(this.$redPacketId, this.$redPacketOrderId, continuation);
        redPacketSendTask$updateDraftRpId$1$1$1.L$0 = obj;
        return redPacketSendTask$updateDraftRpId$1$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(AwemeDraft awemeDraft, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(awemeDraft, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        RedPacketInfo redPacketInfoLJLLILLLL;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            AwemeDraft awemeDraft = (AwemeDraft) this.L$0;
            RedPacketInfo redPacketInfoLJLLILLLL2 = awemeDraft.LJLLILLLL();
            if (redPacketInfoLJLLILLLL2 != null) {
                redPacketInfoLJLLILLLL2.setRedPacketId(this.$redPacketId);
            }
            String str = this.$redPacketOrderId;
            if (str != null && (redPacketInfoLJLLILLLL = awemeDraft.LJLLILLLL()) != null) {
                redPacketInfoLJLLILLLL.setRedPacketOrderId(str);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
