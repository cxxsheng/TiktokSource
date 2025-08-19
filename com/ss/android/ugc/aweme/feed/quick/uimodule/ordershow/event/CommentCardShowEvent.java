package com.ss.android.ugc.aweme.feed.quick.uimodule.ordershow.event;

import com.ss.android.ugc.aweme.metrics.CommonMetricsEvent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class CommentCardShowEvent extends CommonMetricsEvent<CommentCardShowEvent> {
    public String LJJJJZ;
    public String LJJJJZI;
    public String LJJJLIIL;

    @Override // X.AbstractC20793016Ib
    public final void LJIIJJI() {
        LIZLLL("enter_from", "homepage_familiar");
        LIZLLL("order_id", this.LJJJJZ);
        LIZLLL("product_id", this.LJJJJZI);
        LIZLLL("module_name", this.LJJJLIIL);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommentCardShowEvent(String eventName) {
        super(eventName);
        Intrinsics.checkNotNullParameter(eventName, "eventName");
    }
}
