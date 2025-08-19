package com.ss.android.ugc.aweme.discover.commodity.api.v3;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import java.io.Serializable;

/* loaded from: classes20.dex */
public final class SectionConfig implements Serializable {

    @SerializedName("load_more_config")
    public LoadMoreConfig loadMoreConfig;

    @SerializedName("log_pb")
    public LogPbBean logPb;

    public final LoadMoreConfig getLoadMoreConfig() {
        return this.loadMoreConfig;
    }

    public final LogPbBean getLogPb() {
        return this.logPb;
    }

    public final void setLoadMoreConfig(LoadMoreConfig loadMoreConfig) {
        this.loadMoreConfig = loadMoreConfig;
    }

    public final void setLogPb(LogPbBean logPbBean) {
        this.logPb = logPbBean;
    }
}
