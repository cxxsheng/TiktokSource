package com.ss.android.ugc.aweme.homepage.touch;

import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.homepage.touch.MsgReachHandler", f = "MsgReachHandler.kt", i = {0, 0, 0, 0, 0, 1, 1, 1}, l = {1311, 419}, m = "reset", n = {"this", MiPushCommandMessage.KEY_REASON, "$this$withLock_u24default$iv", "id", "blockType", MiPushCommandMessage.KEY_REASON, "$this$withLock_u24default$iv", "id"}, s = {"L$0", "L$1", "L$2", "I$0", "I$1", "L$0", "L$1", "I$0"})
/* loaded from: classes17.dex */
public final class MsgReachHandler$reset$1 extends ContinuationImpl {
    public int I$0;
    public int I$1;
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ MsgReachHandler this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MsgReachHandler$reset$1(MsgReachHandler msgReachHandler, Continuation<? super MsgReachHandler$reset$1> continuation) {
        super(continuation);
        this.this$0 = msgReachHandler;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LJIILL(0, 0, null, this);
    }
}
