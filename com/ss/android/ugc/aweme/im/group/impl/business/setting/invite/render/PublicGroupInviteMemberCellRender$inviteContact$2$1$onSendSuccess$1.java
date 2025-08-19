package com.ss.android.ugc.aweme.im.group.impl.business.setting.invite.render;

import com.ss.android.ugc.aweme.im.contactpicker.ActionButtonState;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableStateFlow;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.group.impl.business.setting.invite.render.PublicGroupInviteMemberCellRender$inviteContact$2$1$onSendSuccess$1", f = "PublicGroupInviteMemberCellRender.kt", i = {}, l = {238}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class PublicGroupInviteMemberCellRender$inviteContact$2$1$onSendSuccess$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ IMContact $contact;
    public int label;
    public final /* synthetic */ PublicGroupInviteMemberCellRender this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PublicGroupInviteMemberCellRender$inviteContact$2$1$onSendSuccess$1(PublicGroupInviteMemberCellRender publicGroupInviteMemberCellRender, IMContact iMContact, Continuation<? super PublicGroupInviteMemberCellRender$inviteContact$2$1$onSendSuccess$1> continuation) {
        super(2, continuation);
        this.this$0 = publicGroupInviteMemberCellRender;
        this.$contact = iMContact;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PublicGroupInviteMemberCellRender$inviteContact$2$1$onSendSuccess$1(this.this$0, this.$contact, continuation);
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
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            MutableStateFlow<Pair<String, ActionButtonState>> mutableStateFlow = this.this$0.LIZJ;
            Pair<String, ActionButtonState> pair = TuplesKt.to(this.$contact.getSingleId(), ActionButtonState.DISABLE);
            this.label = 1;
            if (mutableStateFlow.emit(pair, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
