package com.ss.android.ugc.aweme.payment.repurchase;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.payment.repurchase.RePurchaseVM", f = "RePurchaseVM.kt", i = {1, 1, 1, 1, 1, 1, 1}, l = {280, 293, 295}, m = "onOrderPanelResult", n = {"this", "aweme", "flow", "onFailed", "requestHash", "requestCount", "requestStartTime"}, s = {"L$0", "L$1", "L$2", "L$3", "I$0", "I$1", "J$0"})
/* loaded from: classes45.dex */
public final class RePurchaseVM$onOrderPanelResult$1 extends ContinuationImpl {
    public int I$0;
    public int I$1;
    public long J$0;
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ RePurchaseVM this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RePurchaseVM$onOrderPanelResult$1(RePurchaseVM rePurchaseVM, Continuation<? super RePurchaseVM$onOrderPanelResult$1> continuation) {
        super(continuation);
        this.this$0 = rePurchaseVM;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.al1(null, null, null, 0, 0, 0L, null, this);
    }
}
