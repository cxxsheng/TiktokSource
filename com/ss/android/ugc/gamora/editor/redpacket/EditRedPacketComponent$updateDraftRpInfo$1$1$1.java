package com.ss.android.ugc.gamora.editor.redpacket;

import X.C1776250wDM;
import X.C1G59;
import com.bytedance.memoryx.StringBuilderCache;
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

@DebugMetadata(c = "com.ss.android.ugc.gamora.editor.redpacket.EditRedPacketComponent$updateDraftRpInfo$1$1$1", f = "EditRedPacketComponent.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class EditRedPacketComponent$updateDraftRpInfo$1$1$1 extends SuspendLambda implements Function2<AwemeDraft, Continuation<? super Unit>, Object> {
    public final /* synthetic */ RedPacketInfo $info;
    public /* synthetic */ Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EditRedPacketComponent$updateDraftRpInfo$1$1$1(RedPacketInfo redPacketInfo, Continuation<? super EditRedPacketComponent$updateDraftRpInfo$1$1$1> continuation) {
        super(2, continuation);
        this.$info = redPacketInfo;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        EditRedPacketComponent$updateDraftRpInfo$1$1$1 editRedPacketComponent$updateDraftRpInfo$1$1$1 = new EditRedPacketComponent$updateDraftRpInfo$1$1$1(this.$info, continuation);
        editRedPacketComponent$updateDraftRpInfo$1$1$1.L$0 = obj;
        return editRedPacketComponent$updateDraftRpInfo$1$1$1;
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
            AwemeDraft awemeDraft = (AwemeDraft) this.L$0;
            awemeDraft.LLLLLZIL(this.$info);
            C1776250wDM c1776250wDM = C1776250wDM.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("component updateDraft redPacketInfo=");
            sb.append(awemeDraft.LJLLILLLL());
            C1G59.LJIILJJIL(c1776250wDM, "EditRedPacketComponent", StringBuilderCache.release(sb));
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
