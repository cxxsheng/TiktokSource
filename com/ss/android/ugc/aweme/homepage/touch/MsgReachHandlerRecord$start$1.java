package com.ss.android.ugc.aweme.homepage.touch;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.homepage.touch.MsgReachHandlerRecord", f = "MFMsgReachComponent.kt", i = {0}, l = {444}, m = "start", n = {"this"}, s = {"L$0"})
/* loaded from: classes6.dex */
public final class MsgReachHandlerRecord$start$1 extends ContinuationImpl {
    public Object L$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ MsgReachHandlerRecord this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MsgReachHandlerRecord$start$1(MsgReachHandlerRecord msgReachHandlerRecord, Continuation<? super MsgReachHandlerRecord$start$1> continuation) {
        super(continuation);
        this.this$0 = msgReachHandlerRecord;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZ(this);
    }
}
