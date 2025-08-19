package com.ss.android.ugc.aweme.discover.commodity.api.v3;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.discover.commodity.api.ActionReportConfig;
import java.io.Serializable;

/* loaded from: classes20.dex */
public final class ClientAiConfig implements Serializable {

    @SerializedName("action_report_cfg")
    public ActionReportConfig actionReportConfig;

    public final ActionReportConfig getActionReportConfig() {
        return this.actionReportConfig;
    }

    public final void setActionReportConfig(ActionReportConfig actionReportConfig) {
        this.actionReportConfig = actionReportConfig;
    }
}
