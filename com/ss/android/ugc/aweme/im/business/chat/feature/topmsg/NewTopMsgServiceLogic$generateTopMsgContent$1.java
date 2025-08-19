package com.ss.android.ugc.aweme.im.business.chat.feature.topmsg;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.chat.feature.topmsg.NewTopMsgServiceLogic", f = "NewTopMsgServiceLogic.kt", i = {0, 0}, l = {315}, m = "generateTopMsgContent", n = {"topMessage", "cid"}, s = {"L$0", "L$1"})
/* loaded from: classes54.dex */
public final class NewTopMsgServiceLogic$generateTopMsgContent$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ NewTopMsgServiceLogic this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NewTopMsgServiceLogic$generateTopMsgContent$1(NewTopMsgServiceLogic newTopMsgServiceLogic, Continuation<? super NewTopMsgServiceLogic$generateTopMsgContent$1> continuation) {
        super(continuation);
        this.this$0 = newTopMsgServiceLogic;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LJIILLIIL(null, this);
    }
}
