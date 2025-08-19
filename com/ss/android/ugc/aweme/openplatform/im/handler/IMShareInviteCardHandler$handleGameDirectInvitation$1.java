package com.ss.android.ugc.aweme.openplatform.im.handler;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.openplatform.im.handler.IMShareInviteCardHandler", f = "IMShareInviteCardHandler.kt", i = {0, 0, 0, 0}, l = {83, 151}, m = "handleGameDirectInvitation", n = {"this", "activity", "request", "inviteCardObject"}, s = {"L$0", "L$1", "L$2", "L$3"})
/* loaded from: classes5.dex */
public final class IMShareInviteCardHandler$handleGameDirectInvitation$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ IMShareInviteCardHandler this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IMShareInviteCardHandler$handleGameDirectInvitation$1(IMShareInviteCardHandler iMShareInviteCardHandler, Continuation<? super IMShareInviteCardHandler$handleGameDirectInvitation$1> continuation) {
        super(continuation);
        this.this$0 = iMShareInviteCardHandler;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LJIILIIL(null, null, this);
    }
}
