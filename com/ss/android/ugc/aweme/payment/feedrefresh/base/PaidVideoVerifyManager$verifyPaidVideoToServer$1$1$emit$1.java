package com.ss.android.ugc.aweme.payment.feedrefresh.base;

import com.ss.android.ugc.aweme.payment.feedrefresh.base.PaidVideoVerifyManager$verifyPaidVideoToServer$1;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.payment.feedrefresh.base.PaidVideoVerifyManager$verifyPaidVideoToServer$1$1", f = "PaidVideoVerifyManager.kt", i = {0}, l = {136, 137}, m = "emit", n = {"this"}, s = {"L$0"})
/* loaded from: classes45.dex */
public final class PaidVideoVerifyManager$verifyPaidVideoToServer$1$1$emit$1 extends ContinuationImpl {
    public Object L$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ PaidVideoVerifyManager$verifyPaidVideoToServer$1.AnonymousClass1<T> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public PaidVideoVerifyManager$verifyPaidVideoToServer$1$1$emit$1(PaidVideoVerifyManager$verifyPaidVideoToServer$1.AnonymousClass1<? super T> anonymousClass1, Continuation<? super PaidVideoVerifyManager$verifyPaidVideoToServer$1$1$emit$1> continuation) {
        super(continuation);
        this.this$0 = anonymousClass1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.emit(Result.m1865boximpl(null), this);
    }
}
