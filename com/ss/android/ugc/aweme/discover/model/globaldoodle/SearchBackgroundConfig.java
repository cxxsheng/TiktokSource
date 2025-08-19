package com.ss.android.ugc.aweme.discover.model.globaldoodle;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes20.dex */
public final class SearchBackgroundConfig implements Serializable {

    @SerializedName("is_always_display_when_scroll")
    public int isAlwaysDisplayWhenScroll;
    public boolean isECSearch;
    public SearchBackgroundConfig regressionConfig;

    @SerializedName("search_header_background_config")
    public SearchHeaderBackgroundConfig searchHeaderBackgroundConfig;

    @SerializedName("search_result_animation_background_config")
    public SearchResultAnimationBackgroundConfig searchResultAnimationBackgroundConfig;

    @SerializedName("search_result_background_config")
    public SearchResultBackgroundConfig searchResultBackgroundConfig;

    @SerializedName("search_result_header_background_config")
    public SearchResultHeaderBackgroundConfig searchResultHeaderBackgroundConfig;

    public final SearchBackgroundConfig getRegressionConfig() {
        return this.regressionConfig;
    }

    public final SearchHeaderBackgroundConfig getSearchHeaderBackgroundConfig() {
        return this.searchHeaderBackgroundConfig;
    }

    public final SearchResultAnimationBackgroundConfig getSearchResultAnimationBackgroundConfig() {
        return this.searchResultAnimationBackgroundConfig;
    }

    public final SearchResultBackgroundConfig getSearchResultBackgroundConfig() {
        return this.searchResultBackgroundConfig;
    }

    public final SearchResultHeaderBackgroundConfig getSearchResultHeaderBackgroundConfig() {
        return this.searchResultHeaderBackgroundConfig;
    }

    public final int isAlwaysDisplayWhenScroll() {
        return this.isAlwaysDisplayWhenScroll;
    }

    public final boolean isECSearch() {
        return this.isECSearch;
    }

    public final void setAlwaysDisplayWhenScroll(int i) {
        this.isAlwaysDisplayWhenScroll = i;
    }

    public final void setECSearch(boolean z) {
        this.isECSearch = z;
    }

    public final void setRegressionConfig(SearchBackgroundConfig searchBackgroundConfig) {
        this.regressionConfig = searchBackgroundConfig;
    }

    public final void setSearchHeaderBackgroundConfig(SearchHeaderBackgroundConfig searchHeaderBackgroundConfig) {
        this.searchHeaderBackgroundConfig = searchHeaderBackgroundConfig;
    }

    public final void setSearchResultAnimationBackgroundConfig(SearchResultAnimationBackgroundConfig searchResultAnimationBackgroundConfig) {
        this.searchResultAnimationBackgroundConfig = searchResultAnimationBackgroundConfig;
    }

    public final void setSearchResultBackgroundConfig(SearchResultBackgroundConfig searchResultBackgroundConfig) {
        this.searchResultBackgroundConfig = searchResultBackgroundConfig;
    }

    public final void setSearchResultHeaderBackgroundConfig(SearchResultHeaderBackgroundConfig searchResultHeaderBackgroundConfig) {
        this.searchResultHeaderBackgroundConfig = searchResultHeaderBackgroundConfig;
    }
}
