package com.ss.android.ugc.aweme.discover.commodity.api.v3;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.discover.model.SearchClickLinkConfig;
import com.ss.android.ugc.aweme.discover.model.SearchNilInfo;
import com.ss.android.ugc.aweme.discover.model.SearchNilText;
import java.io.Serializable;

/* loaded from: classes15.dex */
public final class EmptyConfig implements Serializable {

    @SerializedName("feedback_config")
    public SearchClickLinkConfig feedbackConfig;

    @SerializedName("no_result_config")
    public SearchClickLinkConfig noResultConfig;

    @SerializedName("search_nil_info")
    public SearchNilInfo searchNilInfo;

    @SerializedName("search_nil_text")
    public SearchNilText searchNilText;

    public final SearchClickLinkConfig getFeedbackConfig() {
        return this.feedbackConfig;
    }

    public final SearchClickLinkConfig getNoResultConfig() {
        return this.noResultConfig;
    }

    public final SearchNilInfo getSearchNilInfo() {
        return this.searchNilInfo;
    }

    public final SearchNilText getSearchNilText() {
        return this.searchNilText;
    }

    public final void setFeedbackConfig(SearchClickLinkConfig searchClickLinkConfig) {
        this.feedbackConfig = searchClickLinkConfig;
    }

    public final void setNoResultConfig(SearchClickLinkConfig searchClickLinkConfig) {
        this.noResultConfig = searchClickLinkConfig;
    }

    public final void setSearchNilInfo(SearchNilInfo searchNilInfo) {
        this.searchNilInfo = searchNilInfo;
    }

    public final void setSearchNilText(SearchNilText searchNilText) {
        this.searchNilText = searchNilText;
    }
}
