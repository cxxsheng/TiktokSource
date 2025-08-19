package com.ss.android.ugc.aweme.payment.feedrefresh.preload;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.payment.feedrefresh.preload.IAPEntBillOpenWithDataComponent", f = "IAPEntBillOpenWithDataComponent.kt", i = {0, 0, 0, 0, 1, 1, 1, 1}, l = {281, 283}, m = "processUrl", n = {"this", "aweme", "sourceTag", "uri", "this", "aweme", "sourceTag", "uri"}, s = {"L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3"})
/* loaded from: classes6.dex */
public final class IAPEntBillOpenWithDataComponent$processUrl$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ IAPEntBillOpenWithDataComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IAPEntBillOpenWithDataComponent$processUrl$1(IAPEntBillOpenWithDataComponent iAPEntBillOpenWithDataComponent, Continuation<? super IAPEntBillOpenWithDataComponent$processUrl$1> continuation) {
        super(continuation);
        this.this$0 = iAPEntBillOpenWithDataComponent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LJLJI(null, null, null, this);
    }
}
