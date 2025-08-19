package com.ss.android.ugc.aweme.share.improve.action;

import X.AbstractC20793016Ib;
import X.InterfaceC1992507kW;
import com.ss.android.ugc.aweme.metrics.DislikeEvent;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes18.dex */
public /* synthetic */ class DislikeAction$uploadDislikeMob$1$3 extends FunctionReferenceImpl implements Function2<String, String, AbstractC20793016Ib> {
    public DislikeAction$uploadDislikeMob$1$3(Object obj) {
        super(2, obj, DislikeEvent.class, "appendParam", "appendParam(Ljava/lang/String;Ljava/lang/String;)Lcom/ss/android/ugc/aweme/metrics/BaseMetricsEvent;", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public final AbstractC20793016Ib invoke(String str, String str2) {
        AbstractC20793016Ib abstractC20793016Ib = (AbstractC20793016Ib) this.receiver;
        abstractC20793016Ib.getClass();
        abstractC20793016Ib.LJ(str, str2, InterfaceC1992507kW.LIZ);
        return abstractC20793016Ib;
    }
}
