package com.bytedance.android.window.shop.home.tab.event;

import com.bytedance.android.ec.core.event.BaseMetricsEvent2;
import com.bytedance.android.ec.core.event.eventdumper.EventKey;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public class WindowTabCommonEvent extends BaseMetricsEvent2 {

    @EventKey("author_id")
    public String authorId;

    @EventKey("window_item_type")
    public int itemType;

    @EventKey("store_type")
    public final String storeType;

    @EventKey("classification_sub_tab_id")
    public String subTabId;

    @EventKey("classification_tab_id")
    public String tabId;

    @EventKey("classification_tab")
    public String tabName;

    public final String getAuthorId() {
        return this.authorId;
    }

    public final int getItemType() {
        return this.itemType;
    }

    public final String getStoreType() {
        return this.storeType;
    }

    public final String getSubTabId() {
        return this.subTabId;
    }

    public final String getTabId() {
        return this.tabId;
    }

    public final String getTabName() {
        return this.tabName;
    }

    public final void setAuthorId(String str) {
        this.authorId = str;
    }

    public final void setItemType(int i) {
        this.itemType = i;
    }

    public final void setSubTabId(String str) {
        this.subTabId = str;
    }

    public final void setTabId(String str) {
        this.tabId = str;
    }

    public final void setTabName(String str) {
        this.tabName = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WindowTabCommonEvent(String eventName, int i) {
        super(eventName);
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        this.itemType = i;
        this.storeType = "window";
    }
}
