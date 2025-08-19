package com.ss.android.ugc.aweme.discover.commodity.api.v3;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.discover.commodity.api.InstantInfo;
import com.ss.android.ugc.aweme.discover.commodity.api.JumpToPageConfig;
import java.io.Serializable;
import java.util.Map;

/* loaded from: classes15.dex */
public final class BizData implements Serializable {

    @SerializedName("basic_info")
    public BasicInfo basicInfo;

    @SerializedName("card_config")
    public CardConfig cardConfig;

    @SerializedName("client_ai_config")
    public ClientAiConfig clientAiConfig;

    @SerializedName("empty_config")
    public EmptyConfig emptyConfig;

    @SerializedName("extra_info")
    public ExtraInfo extraInfo;

    @SerializedName("instant_info")
    public InstantInfo instantInfo;

    @SerializedName("jump_to_page_config")
    public JumpToPageConfig jumpToPageConfig;

    @SerializedName("load_more_config")
    public LoadMoreConfig loadMoreConfig;

    @SerializedName("search_marketing_info")
    public SearchMarketingInfo searchMarketingInfo;

    @SerializedName("section_config")
    public Map<String, SectionConfig> sectionConfig;

    public final BasicInfo getBasicInfo() {
        return this.basicInfo;
    }

    public final CardConfig getCardConfig() {
        return this.cardConfig;
    }

    public final ClientAiConfig getClientAiConfig() {
        return this.clientAiConfig;
    }

    public final EmptyConfig getEmptyConfig() {
        return this.emptyConfig;
    }

    public final ExtraInfo getExtraInfo() {
        return this.extraInfo;
    }

    public final InstantInfo getInstantInfo() {
        return this.instantInfo;
    }

    public final JumpToPageConfig getJumpToPageConfig() {
        return this.jumpToPageConfig;
    }

    public final LoadMoreConfig getLoadMoreConfig() {
        return this.loadMoreConfig;
    }

    public final SearchMarketingInfo getSearchMarketingInfo() {
        return this.searchMarketingInfo;
    }

    public final Map<String, SectionConfig> getSectionConfig() {
        return this.sectionConfig;
    }

    public final void setBasicInfo(BasicInfo basicInfo) {
        this.basicInfo = basicInfo;
    }

    public final void setCardConfig(CardConfig cardConfig) {
        this.cardConfig = cardConfig;
    }

    public final void setClientAiConfig(ClientAiConfig clientAiConfig) {
        this.clientAiConfig = clientAiConfig;
    }

    public final void setEmptyConfig(EmptyConfig emptyConfig) {
        this.emptyConfig = emptyConfig;
    }

    public final void setExtraInfo(ExtraInfo extraInfo) {
        this.extraInfo = extraInfo;
    }

    public final void setInstantInfo(InstantInfo instantInfo) {
        this.instantInfo = instantInfo;
    }

    public final void setJumpToPageConfig(JumpToPageConfig jumpToPageConfig) {
        this.jumpToPageConfig = jumpToPageConfig;
    }

    public final void setLoadMoreConfig(LoadMoreConfig loadMoreConfig) {
        this.loadMoreConfig = loadMoreConfig;
    }

    public final void setSearchMarketingInfo(SearchMarketingInfo searchMarketingInfo) {
        this.searchMarketingInfo = searchMarketingInfo;
    }

    public final void setSectionConfig(Map<String, SectionConfig> map) {
        this.sectionConfig = map;
    }
}
