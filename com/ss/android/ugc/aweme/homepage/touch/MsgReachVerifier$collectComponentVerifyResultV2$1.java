package com.ss.android.ugc.aweme.homepage.touch;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.homepage.touch.MsgReachVerifier", f = "MsgReachVerifier.kt", i = {0, 0, 0, 0, 0, 0}, l = {107}, m = "collectComponentVerifyResultV2", n = {"trigger", "tabId", "componentsToVerify", "results", "latestVisitIdx", "timeout"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "J$0"})
/* loaded from: classes17.dex */
public final class MsgReachVerifier$collectComponentVerifyResultV2$1 extends ContinuationImpl {
    public long J$0;
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public Object L$4;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ MsgReachVerifier this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MsgReachVerifier$collectComponentVerifyResultV2$1(MsgReachVerifier msgReachVerifier, Continuation<? super MsgReachVerifier$collectComponentVerifyResultV2$1> continuation) {
        super(continuation);
        this.this$0 = msgReachVerifier;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZJ(null, null, null, this);
    }
}
