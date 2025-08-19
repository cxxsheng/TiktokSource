package com.ss.android.ugc.aweme.account.loginguide;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.account.loginguide.AwemeAccountStrategyServiceImpl", f = "AwemeAccountAccountStrategyServiceImpl.kt", i = {0, 0}, l = {19}, m = "shouldShowByAsync", n = {"this", "param"}, s = {"L$0", "L$1"})
/* loaded from: classes13.dex */
public final class AwemeAccountStrategyServiceImpl$shouldShowByAsync$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ AwemeAccountStrategyServiceImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AwemeAccountStrategyServiceImpl$shouldShowByAsync$1(AwemeAccountStrategyServiceImpl awemeAccountStrategyServiceImpl, Continuation<? super AwemeAccountStrategyServiceImpl$shouldShowByAsync$1> continuation) {
        super(continuation);
        this.this$0 = awemeAccountStrategyServiceImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LJFF(null, this);
    }
}
