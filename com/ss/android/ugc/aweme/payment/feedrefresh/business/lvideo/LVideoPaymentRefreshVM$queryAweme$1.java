package com.ss.android.ugc.aweme.payment.feedrefresh.business.lvideo;

import X.C1689030twg;
import androidx.core.view.MotionEventCompat;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.payment.feedrefresh.business.lvideo.LVideoPaymentRefreshVM", f = "LVideoPaymentRefreshVM.kt", i = {}, l = {MotionEventCompat.AXIS_GENERIC_8}, m = "queryAweme", n = {}, s = {})
/* loaded from: classes28.dex */
public final class LVideoPaymentRefreshVM$queryAweme$1 extends ContinuationImpl {
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ C1689030twg this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LVideoPaymentRefreshVM$queryAweme$1(C1689030twg c1689030twg, Continuation<? super LVideoPaymentRefreshVM$queryAweme$1> continuation) {
        super(continuation);
        this.this$0 = c1689030twg;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.cl1(null, null, this);
    }
}
