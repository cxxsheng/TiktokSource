package com.bytedance.android.shopping.store.home.event;

import com.bytedance.android.ec.core.event.BaseMetricsEvent2;
import com.bytedance.android.ec.core.event.eventdumper.EventKey;

/* loaded from: classes7.dex */
public final class ECShopApiEmptyParamsErrorEvent extends BaseMetricsEvent2 {

    @EventKey("api_path")
    public String apiPath;

    @EventKey("empty_params")
    public String emptyParams;

    public final String getApiPath() {
        return this.apiPath;
    }

    public final String getEmptyParams() {
        return this.emptyParams;
    }

    public ECShopApiEmptyParamsErrorEvent() {
        super("ec_isv_component_predownload");
    }

    public final void setApiPath(String str) {
        this.apiPath = str;
    }

    public final void setEmptyParams(String str) {
        this.emptyParams = str;
    }
}
