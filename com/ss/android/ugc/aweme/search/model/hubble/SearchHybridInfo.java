package com.ss.android.ugc.aweme.search.model.hubble;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.search.input.model.SearchInputContent;
import java.io.Serializable;

/* loaded from: classes20.dex */
public final class SearchHybridInfo implements Serializable {

    @SerializedName("conversation_id")
    public String conversationId;

    @SerializedName("disable_gaokao_entry")
    public int disableGaokaoEntry;

    @SerializedName("image_info")
    public SearchQueryImageInfo imageInfo;

    @SerializedName("is_deep_think")
    public boolean isDeepThink;

    @SerializedName("is_new_search")
    public boolean isNewSearch;

    @SerializedName("is_super_agent")
    public boolean isSuperAgent;

    @SerializedName("query_content_type")
    public String queryContentTypeString;

    @SerializedName("search_id")
    public String searchId;

    @SerializedName("search_input_content")
    public SearchInputContent searchInputContent;

    public final String getConversationId() {
        return this.conversationId;
    }

    public final int getDisableGaokaoEntry() {
        return this.disableGaokaoEntry;
    }

    public final SearchQueryImageInfo getImageInfo() {
        return this.imageInfo;
    }

    public final String getQueryContentTypeString() {
        return this.queryContentTypeString;
    }

    public final String getSearchId() {
        return this.searchId;
    }

    public final SearchInputContent getSearchInputContent() {
        return this.searchInputContent;
    }

    public final boolean isDeepThink() {
        return this.isDeepThink;
    }

    public final boolean isNewSearch() {
        return this.isNewSearch;
    }

    public final boolean isSuperAgent() {
        return this.isSuperAgent;
    }

    public final void setConversationId(String str) {
        this.conversationId = str;
    }

    public final void setDeepThink(boolean z) {
        this.isDeepThink = z;
    }

    public final void setDisableGaokaoEntry(int i) {
        this.disableGaokaoEntry = i;
    }

    public final void setImageInfo(SearchQueryImageInfo searchQueryImageInfo) {
        this.imageInfo = searchQueryImageInfo;
    }

    public final void setNewSearch(boolean z) {
        this.isNewSearch = z;
    }

    public final void setQueryContentTypeString(String str) {
        this.queryContentTypeString = str;
    }

    public final void setSearchId(String str) {
        this.searchId = str;
    }

    public final void setSearchInputContent(SearchInputContent searchInputContent) {
        this.searchInputContent = searchInputContent;
    }

    public final void setSuperAgent(boolean z) {
        this.isSuperAgent = z;
    }
}
