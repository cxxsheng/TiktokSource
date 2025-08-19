package com.ss.android.ugc.aweme.homepage.touch;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.homepage.touch.MsgReachHandler", f = "MsgReachHandler.kt", i = {0, 0, 0, 0, 0, 1, 1}, l = {1311, 403}, m = "restore", n = {"this", "entity", "$this$withLock_u24default$iv", "id", "coldLaunchResumeStartMillis", "id", "coldLaunchResumeStartMillis"}, s = {"L$0", "L$1", "L$2", "I$0", "J$0", "I$0", "J$0"})
/* loaded from: classes17.dex */
public final class MsgReachHandler$restore$1 extends ContinuationImpl {
    public int I$0;
    public long J$0;
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ MsgReachHandler this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MsgReachHandler$restore$1(MsgReachHandler msgReachHandler, Continuation<? super MsgReachHandler$restore$1> continuation) {
        super(continuation);
        this.this$0 = msgReachHandler;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LJIILLIIL(null, 0, 0L, this);
    }
}
