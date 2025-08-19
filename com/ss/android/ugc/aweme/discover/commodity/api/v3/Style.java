package com.ss.android.ugc.aweme.discover.commodity.api.v3;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.SearchBackgroundConfig;
import java.io.Serializable;

/* loaded from: classes20.dex */
public final class Style implements Serializable {

    @SerializedName("ai_search_background_config")
    public AiSearchBackgroundConfig aiSearchBackgroundConfig;

    @SerializedName("search_background_config")
    public SearchBackgroundConfig searchBackgroundConfig;

    @SerializedName("search_background_config_override")
    public SearchBackgroundConfig searchBackgroundConfigOverride;

    public final AiSearchBackgroundConfig getAiSearchBackgroundConfig() {
        return this.aiSearchBackgroundConfig;
    }

    public final SearchBackgroundConfig getSearchBackgroundConfig() {
        return this.searchBackgroundConfig;
    }

    public final SearchBackgroundConfig getSearchBackgroundConfigOverride() {
        return this.searchBackgroundConfigOverride;
    }

    public final void setAiSearchBackgroundConfig(AiSearchBackgroundConfig aiSearchBackgroundConfig) {
        this.aiSearchBackgroundConfig = aiSearchBackgroundConfig;
    }

    public final void setSearchBackgroundConfig(SearchBackgroundConfig searchBackgroundConfig) {
        this.searchBackgroundConfig = searchBackgroundConfig;
    }

    public final void setSearchBackgroundConfigOverride(SearchBackgroundConfig searchBackgroundConfig) {
        this.searchBackgroundConfigOverride = searchBackgroundConfig;
    }
}
