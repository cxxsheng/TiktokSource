package com.ss.android.ugc.aweme.payment.autounlock;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.payment.autounlock.IAPAutoUnlockViewModel", f = "IAPAutoUnlockViewModel.kt", i = {0, 0, 0, 0, 0, 0, 0, 0}, l = {273, 275}, m = "onOrderBuyResult", n = {"this", "aweme", "videoItemParams", "result", "flow", "containerId", "retryCount", "requestStartTime"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "I$0", "J$0"})
/* loaded from: classes28.dex */
public final class IAPAutoUnlockViewModel$onOrderBuyResult$1 extends ContinuationImpl {
    public int I$0;
    public long J$0;
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public Object L$4;
    public Object L$5;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ IAPAutoUnlockViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IAPAutoUnlockViewModel$onOrderBuyResult$1(IAPAutoUnlockViewModel iAPAutoUnlockViewModel, Continuation<? super IAPAutoUnlockViewModel$onOrderBuyResult$1> continuation) {
        super(continuation);
        this.this$0 = iAPAutoUnlockViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.al1(null, null, null, null, null, 0, 0L, this);
    }
}
