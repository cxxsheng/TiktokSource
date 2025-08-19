package com.ss.android.ugc.aweme.gateway;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes17.dex */
public final class ColdLaunchLandingTabMonitorData {

    @SerializedName("hp_enter_from")
    public final String enterFrom;

    @SerializedName("hp_enter_method")
    public final String enterMethod;

    @SerializedName("record_time")
    public final long recordTimeS;

    @SerializedName("hp_route_cid")
    public final String routeCid;

    @SerializedName("hp_extra_info")
    public final String schema;

    @SerializedName("hp_tab_id")
    public final String tabId;

    public final String getEnterFrom() {
        return this.enterFrom;
    }

    public final String getEnterMethod() {
        return this.enterMethod;
    }

    public final long getRecordTimeS() {
        return this.recordTimeS;
    }

    public final String getRouteCid() {
        return this.routeCid;
    }

    public final String getSchema() {
        return this.schema;
    }

    public final String getTabId() {
        return this.tabId;
    }

    public ColdLaunchLandingTabMonitorData(long j, String str, String str2, String str3, String str4, String str5) {
        this.recordTimeS = j;
        this.tabId = str;
        this.enterFrom = str2;
        this.enterMethod = str3;
        this.routeCid = str4;
        this.schema = str5;
    }
}
