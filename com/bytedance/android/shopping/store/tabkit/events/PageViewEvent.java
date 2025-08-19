package com.bytedance.android.shopping.store.tabkit.events;

import com.bytedance.android.ec.core.event.BaseMetricsEvent2;
import com.bytedance.android.ec.core.event.eventdumper.EventKey;

/* loaded from: classes7.dex */
public final class PageViewEvent extends BaseMetricsEvent2 {

    @EventKey("anchor_tab_id")
    public String anchorTabId;

    @EventKey("enter_type")
    public String enterType;

    @EventKey("main_tab")
    public String mainTab;

    @EventKey("page_type")
    public String pageType;

    public final String getAnchorTabId() {
        return this.anchorTabId;
    }

    public final String getEnterType() {
        return this.enterType;
    }

    public final String getMainTab() {
        return this.mainTab;
    }

    public final String getPageType() {
        return this.pageType;
    }

    public PageViewEvent() {
        super("page_view");
    }

    public final void setAnchorTabId(String str) {
        this.anchorTabId = str;
    }

    public final void setEnterType(String str) {
        this.enterType = str;
    }

    public final void setMainTab(String str) {
        this.mainTab = str;
    }

    public final void setPageType(String str) {
        this.pageType = str;
    }
}
