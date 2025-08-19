package com.ss.android.ugc.aweme.tools.infini.redpacket;

import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.redpacket.InfiniRedPacketUIComponent$updateDraftRpInfo$1$1$1", f = "InfiniRedPacketUIComponent.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class InfiniRedPacketUIComponent$updateDraftRpInfo$1$1$1 extends SuspendLambda implements Function2<AwemeDraft, Continuation<? super Unit>, Object> {
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ InfiniRedPacketUIComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InfiniRedPacketUIComponent$updateDraftRpInfo$1$1$1(InfiniRedPacketUIComponent infiniRedPacketUIComponent, Continuation<? super InfiniRedPacketUIComponent$updateDraftRpInfo$1$1$1> continuation) {
        super(2, continuation);
        this.this$0 = infiniRedPacketUIComponent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        InfiniRedPacketUIComponent$updateDraftRpInfo$1$1$1 infiniRedPacketUIComponent$updateDraftRpInfo$1$1$1 = new InfiniRedPacketUIComponent$updateDraftRpInfo$1$1$1(this.this$0, continuation);
        infiniRedPacketUIComponent$updateDraftRpInfo$1$1$1.L$0 = obj;
        return infiniRedPacketUIComponent$updateDraftRpInfo$1$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(AwemeDraft awemeDraft, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(awemeDraft, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            ((AwemeDraft) this.L$0).LJJIJ().setRedPacket(this.this$0.getCreationData().getRedPacketModel());
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
