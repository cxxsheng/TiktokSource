package com.bytedance.android.shopping.anchorv4.tracker;

import com.bytedance.android.ec.core.event.BaseMetricsEvent2;
import com.bytedance.android.ec.core.event.eventdumper.EventKey;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public final class DetailEndGULPreloadEvent extends BaseMetricsEvent2 {

    @EventKey("detail")
    public final JSONObject detail;

    @EventKey("page_name")
    public final String pageName;

    @EventKey("gyl_prefetch_type")
    public final String prefetchType;

    @EventKey("status")
    public final int status;

    @EventKey("type")
    public final String type;

    public final JSONObject getDetail() {
        return this.detail;
    }

    public final String getPageName() {
        return this.pageName;
    }

    public final String getPrefetchType() {
        return this.prefetchType;
    }

    public final int getStatus() {
        return this.status;
    }

    public final String getType() {
        return this.type;
    }

    public DetailEndGULPreloadEvent() throws JSONException {
        super("ies_ecommerce_client_custom_log");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("t_net_start", System.currentTimeMillis());
        this.detail = jSONObject;
        this.type = "PERFORMANCE_LOG";
        this.prefetchType = "mall_feed_in_detail";
        this.status = 1;
        this.pageName = "product_detail";
    }
}
