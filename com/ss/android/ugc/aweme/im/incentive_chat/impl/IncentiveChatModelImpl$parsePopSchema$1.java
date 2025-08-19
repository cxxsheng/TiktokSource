package com.ss.android.ugc.aweme.im.incentive_chat.impl;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.incentive_chat.impl.IncentiveChatModelImpl", f = "IncentiveChatModelImpl.kt", i = {0, 0, 0, 1, 1, 1, 1}, l = {2082, 2083}, m = "parsePopSchema", n = {"this", "enterFrom", "popUpInfo", "this", "enterFrom", "popUpInfo", "conversation"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3"})
/* loaded from: classes31.dex */
public final class IncentiveChatModelImpl$parsePopSchema$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ IncentiveChatModelImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IncentiveChatModelImpl$parsePopSchema$1(IncentiveChatModelImpl incentiveChatModelImpl, Continuation<? super IncentiveChatModelImpl$parsePopSchema$1> continuation) {
        super(continuation);
        this.this$0 = incentiveChatModelImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LJJJLL(null, null, this);
    }
}
