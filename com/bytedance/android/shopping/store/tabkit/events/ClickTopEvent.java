package com.bytedance.android.shopping.store.tabkit.events;

import com.bytedance.android.ec.core.event.BaseMetricsEvent2;
import com.bytedance.android.ec.core.event.eventdumper.EventKey;

/* loaded from: classes7.dex */
public final class ClickTopEvent extends BaseMetricsEvent2 {

    @EventKey("main_tab")
    public String mainTab;

    public final String getMainTab() {
        return this.mainTab;
    }

    public ClickTopEvent() {
        super("click_top_tab");
    }

    public final void setMainTab(String str) {
        this.mainTab = str;
    }
}
