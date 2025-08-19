package com.bytedance.android.shopping.store.home.event;

import com.bytedance.android.ec.core.event.BaseMetricsEvent2;
import com.bytedance.android.ec.core.event.eventdumper.EventKey;

/* loaded from: classes48.dex */
public final class ECIsvComponentPredownloadEvent extends BaseMetricsEvent2 {

    @EventKey("cdnUrl")
    public String cdnUrl;

    @EventKey("errorMsg")
    public String errorMsg;

    @EventKey("hasCache")
    public Integer hasCache;

    @EventKey("success")
    public Boolean success;

    @EventKey("timeCost")
    public Long timeCost;

    @EventKey("version")
    public String version;

    public final String getCdnUrl() {
        return this.cdnUrl;
    }

    public final String getErrorMsg() {
        return this.errorMsg;
    }

    public final Integer getHasCache() {
        return this.hasCache;
    }

    public final Boolean getSuccess() {
        return this.success;
    }

    public final Long getTimeCost() {
        return this.timeCost;
    }

    public final String getVersion() {
        return this.version;
    }

    public ECIsvComponentPredownloadEvent() {
        super("ec_isv_component_predownload");
    }

    public final void setCdnUrl(String str) {
        this.cdnUrl = str;
    }

    public final void setErrorMsg(String str) {
        this.errorMsg = str;
    }

    public final void setHasCache(Integer num) {
        this.hasCache = num;
    }

    public final void setSuccess(Boolean bool) {
        this.success = bool;
    }

    public final void setTimeCost(Long l) {
        this.timeCost = l;
    }

    public final void setVersion(String str) {
        this.version = str;
    }
}
