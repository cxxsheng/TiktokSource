package com.ss.android.ugc.aweme.homepage.touch;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.homepage.touch.MsgReachFetcher", f = "MsgReachFetcher.kt", i = {1, 1, 1}, l = {489, 493}, m = "checkStickEventTimeout", n = {"this", "mrContext", "group"}, s = {"L$0", "L$1", "L$2"})
/* loaded from: classes17.dex */
public final class MsgReachFetcher$checkStickEventTimeout$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ MsgReachFetcher this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MsgReachFetcher$checkStickEventTimeout$1(MsgReachFetcher msgReachFetcher, Continuation<? super MsgReachFetcher$checkStickEventTimeout$1> continuation) {
        super(continuation);
        this.this$0 = msgReachFetcher;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LJIILL(null, null, this);
    }
}
