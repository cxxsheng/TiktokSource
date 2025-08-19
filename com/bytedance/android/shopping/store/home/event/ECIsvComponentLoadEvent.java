package com.bytedance.android.shopping.store.home.event;

import com.bytedance.android.ec.core.event.BaseMetricsEvent2;
import com.bytedance.android.ec.core.event.eventdumper.EventKey;

/* loaded from: classes48.dex */
public final class ECIsvComponentLoadEvent extends BaseMetricsEvent2 {

    @EventKey("cdnUrl")
    public String cdnUrl;

    @EventKey("expired")
    public Boolean expired;

    @EventKey("hitVersion")
    public String hitVersion;

    @EventKey("log_isv_extra")
    public String logIsvExtra;

    @EventKey("timeCost")
    public Long timeCost;

    public final String getCdnUrl() {
        return this.cdnUrl;
    }

    public final Boolean getExpired() {
        return this.expired;
    }

    public final String getHitVersion() {
        return this.hitVersion;
    }

    public final String getLogIsvExtra() {
        return this.logIsvExtra;
    }

    public final Long getTimeCost() {
        return this.timeCost;
    }

    public ECIsvComponentLoadEvent() {
        super("ec_isv_component_load");
    }

    public final void setCdnUrl(String str) {
        this.cdnUrl = str;
    }

    public final void setExpired(Boolean bool) {
        this.expired = bool;
    }

    public final void setHitVersion(String str) {
        this.hitVersion = str;
    }

    public final void setLogIsvExtra(String str) {
        this.logIsvExtra = str;
    }

    public final void setTimeCost(Long l) {
        this.timeCost = l;
    }
}
