package com.ss.android.ugc.aweme.openplatform.im.handler;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.openplatform.im.handler.IMShareInviteCardHandler", f = "IMShareInviteCardHandler.kt", i = {0, 0, 0, 0, 0}, l = {167}, m = "shareInviteCardFromThirdPart", n = {"this", "activity", "inviteeUid", "request", "inviteCardObject"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4"})
/* loaded from: classes5.dex */
public final class IMShareInviteCardHandler$shareInviteCardFromThirdPart$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public Object L$4;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ IMShareInviteCardHandler this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IMShareInviteCardHandler$shareInviteCardFromThirdPart$1(IMShareInviteCardHandler iMShareInviteCardHandler, Continuation<? super IMShareInviteCardHandler$shareInviteCardFromThirdPart$1> continuation) {
        super(continuation);
        this.this$0 = iMShareInviteCardHandler;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LJIILL(null, null, null, this);
    }
}
