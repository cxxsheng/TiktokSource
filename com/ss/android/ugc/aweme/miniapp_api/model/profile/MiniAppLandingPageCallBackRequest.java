package com.ss.android.ugc.aweme.miniapp_api.model.profile;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/* loaded from: classes36.dex */
public final class MiniAppLandingPageCallBackRequest {

    @SerializedName("biz_extra")
    public String bizExtra;

    @SerializedName("deep_relation_report_list")
    public List<MiniAppLandingPageCallBackInfo> reportList;

    public final String getBizExtra() {
        return this.bizExtra;
    }

    public final List<MiniAppLandingPageCallBackInfo> getReportList() {
        return this.reportList;
    }

    public final void setBizExtra(String str) {
        this.bizExtra = str;
    }

    public final void setReportList(List<MiniAppLandingPageCallBackInfo> list) {
        this.reportList = list;
    }
}
