package com.ss.android.ugc.aweme.discover.commodity.api;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;

/* loaded from: classes20.dex */
public final class ActionReportConfig implements Serializable {

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public String extra = "";

    @SerializedName("need_report_doc_action")
    public boolean needReportDocAction;

    @SerializedName("report_action_wind_size")
    public int reportActionWindSize;

    @SerializedName("report_show_wind_size")
    public int reportShowWindSize;

    public final String getExtra() {
        return this.extra;
    }

    public final boolean getNeedReportDocAction() {
        return this.needReportDocAction;
    }

    public final int getReportActionWindSize() {
        return this.reportActionWindSize;
    }

    public final int getReportShowWindSize() {
        return this.reportShowWindSize;
    }

    public final void setExtra(String str) {
        this.extra = str;
    }

    public final void setNeedReportDocAction(boolean z) {
        this.needReportDocAction = z;
    }

    public final void setReportActionWindSize(int i) {
        this.reportActionWindSize = i;
    }

    public final void setReportShowWindSize(int i) {
        this.reportShowWindSize = i;
    }
}
