package com.ss.android.ugc.aweme.discover.ui.feedcontainer.goods;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.discover.commodity.api.ActionReportConfig;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.SearchBackgroundConfig;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.BusinessConfig;
import com.xiaomi.mipush.sdk.MiPushMessage;

/* loaded from: classes15.dex */
public class GoodsBusinessConfig extends BusinessConfig {

    @SerializedName("action_report_cfg")
    public ActionReportConfig actionReportConfig;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public final BusinessExtra extra;

    @SerializedName("search_background_config")
    public SearchBackgroundConfig searchBackgroundConfig;

    public final ActionReportConfig getActionReportConfig() {
        return this.actionReportConfig;
    }

    public final BusinessExtra getExtra() {
        return this.extra;
    }

    public final SearchBackgroundConfig getSearchBackgroundConfig() {
        return this.searchBackgroundConfig;
    }

    public final void setActionReportConfig(ActionReportConfig actionReportConfig) {
        this.actionReportConfig = actionReportConfig;
    }

    public final void setSearchBackgroundConfig(SearchBackgroundConfig searchBackgroundConfig) {
        this.searchBackgroundConfig = searchBackgroundConfig;
    }
}
