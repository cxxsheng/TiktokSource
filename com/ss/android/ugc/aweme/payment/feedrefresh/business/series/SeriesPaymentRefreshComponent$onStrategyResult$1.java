package com.ss.android.ugc.aweme.payment.feedrefresh.business.series;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.payment.feedrefresh.business.series.SeriesPaymentRefreshComponent", f = "SeriesPaymentRefreshComponent.kt", i = {0}, l = {491, 499}, m = "onStrategyResult", n = {"aweme"}, s = {"L$0"})
/* loaded from: classes45.dex */
public final class SeriesPaymentRefreshComponent$onStrategyResult$1 extends ContinuationImpl {
    public Object L$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ SeriesPaymentRefreshComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SeriesPaymentRefreshComponent$onStrategyResult$1(SeriesPaymentRefreshComponent seriesPaymentRefreshComponent, Continuation<? super SeriesPaymentRefreshComponent$onStrategyResult$1> continuation) {
        super(continuation);
        this.this$0 = seriesPaymentRefreshComponent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LLJIJIL(null, null, null, 0, this);
    }
}
