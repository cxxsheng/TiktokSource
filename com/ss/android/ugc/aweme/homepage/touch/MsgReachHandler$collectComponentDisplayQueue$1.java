package com.ss.android.ugc.aweme.homepage.touch;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.homepage.touch.MsgReachHandler", f = "MsgReachHandler.kt", i = {0, 0, 1}, l = {1311, 447}, m = "collectComponentDisplayQueue", n = {"this", "$this$withLock_u24default$iv", "$this$withLock_u24default$iv"}, s = {"L$0", "L$1", "L$0"})
/* loaded from: classes17.dex */
public final class MsgReachHandler$collectComponentDisplayQueue$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ MsgReachHandler this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MsgReachHandler$collectComponentDisplayQueue$1(MsgReachHandler msgReachHandler, Continuation<? super MsgReachHandler$collectComponentDisplayQueue$1> continuation) {
        super(continuation);
        this.this$0 = msgReachHandler;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZJ(this);
    }
}
