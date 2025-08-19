package com.bytedance.android.window.shop.home.tab.event;

import com.bytedance.android.ec.core.event.BaseMetricsEvent2;
import com.bytedance.android.ec.core.event.eventdumper.EventKey;

/* loaded from: classes7.dex */
public final class WindowCardTimeCostEvent extends BaseMetricsEvent2 {

    @EventKey("card_type")
    public final int cardType;

    @EventKey("time_cost")
    public final long timeCost;

    public WindowCardTimeCostEvent(int i, long j) {
        super("window_perf_card_render");
        this.cardType = i;
        this.timeCost = j;
    }
}
