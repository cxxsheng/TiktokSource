package com.ss.android.ugc.aweme.feed.detail_page_panel.quick.presenter.aiparse;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.feed.model.search.SearchExtraStruct;

/* loaded from: classes20.dex */
public final class AIParseDetailResponse {

    @SerializedName("data")
    public final SearchExtraStruct data;

    @SerializedName("log_pb")
    public final LogPbBean logPb;

    @SerializedName("status_code")
    public final int statusCode;

    @SerializedName("status_message")
    public final String statusMessage;

    public final SearchExtraStruct getData() {
        return this.data;
    }

    public final LogPbBean getLogPb() {
        return this.logPb;
    }

    public final int getStatusCode() {
        return this.statusCode;
    }

    public final String getStatusMessage() {
        return this.statusMessage;
    }
}
