package com.bytedance.android.shopping.store.tabkit.events;

import com.bytedance.android.ec.core.event.BaseMetricsEvent2;
import com.bytedance.android.ec.core.event.eventdumper.EventKey;

/* loaded from: classes7.dex */
public final class RouterParamErrorEvent extends BaseMetricsEvent2 {

    @EventKey("anchor_tab_id")
    public String anchorTabId;

    @EventKey("router_param")
    public String routerParam;

    public final String getAnchorTabId() {
        return this.anchorTabId;
    }

    public final String getRouterParam() {
        return this.routerParam;
    }

    public RouterParamErrorEvent() {
        super("router_param_error");
    }

    public final void setAnchorTabId(String str) {
        this.anchorTabId = str;
    }

    public final void setRouterParam(String str) {
        this.routerParam = str;
    }
}
