package com.bytedance.android.livesdk.revenue.service.sti;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.bytedance.android.livesdk.revenue.service.sti.RevStiServiceImpl", f = "RevStiServiceImpl.kt", i = {0, 1, 1}, l = {28, 30, 31}, m = "onStartAsync", n = {"this", "this", "roomContext"}, s = {"L$0", "L$0", "L$1"})
/* loaded from: classes27.dex */
public final class RevStiServiceImpl$onStartAsync$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ RevStiServiceImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RevStiServiceImpl$onStartAsync$1(RevStiServiceImpl revStiServiceImpl, Continuation<? super RevStiServiceImpl$onStartAsync$1> continuation) {
        super(continuation);
        this.this$0 = revStiServiceImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZJ(this);
    }
}
