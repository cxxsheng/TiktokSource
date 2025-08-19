package com.bytedance.android.shopping.store.tabkit.events;

import com.bytedance.android.ec.core.event.BaseMetricsEvent2;
import com.bytedance.android.ec.core.event.eventdumper.EventKey;

/* loaded from: classes7.dex */
public final class EcomStayTimeEvent extends BaseMetricsEvent2 {

    @EventKey("duration")
    public String duration;

    public final String getDuration() {
        return this.duration;
    }

    public EcomStayTimeEvent() {
        super("ecom_stay_time");
    }

    public final void setDuration(String str) {
        this.duration = str;
    }
}
