package com.ss.android.ugc.aweme.search.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchCardUiInfo;
import com.ss.android.ugc.aweme.search.FoldableData;
import java.io.Serializable;

/* loaded from: classes20.dex */
public final class FusionCardData implements Serializable {

    @SerializedName("ala_src")
    public String alaSrc;

    @SerializedName("card_info")
    public AISearchFusionCardInfo cardInfo;

    @SerializedName("card_type_name")
    public String cardTypeName;

    @SerializedName("foldable_data")
    public FoldableData foldableData;

    @SerializedName("raw_data")
    public String rawData;

    @SerializedName("ai_data")
    public SearchAIData searchAIData;

    @SerializedName("ui_info")
    public SearchCardUiInfo uiInfo;

    public final String getAlaSrc() {
        return this.alaSrc;
    }

    public final AISearchFusionCardInfo getCardInfo() {
        return this.cardInfo;
    }

    public final String getCardTypeName() {
        return this.cardTypeName;
    }

    public final FoldableData getFoldableData() {
        return this.foldableData;
    }

    public final String getRawData() {
        return this.rawData;
    }

    public final SearchAIData getSearchAIData() {
        return this.searchAIData;
    }

    public final SearchCardUiInfo getUiInfo() {
        return this.uiInfo;
    }

    public final void setAlaSrc(String str) {
        this.alaSrc = str;
    }

    public final void setCardInfo(AISearchFusionCardInfo aISearchFusionCardInfo) {
        this.cardInfo = aISearchFusionCardInfo;
    }

    public final void setCardTypeName(String str) {
        this.cardTypeName = str;
    }

    public final void setFoldableData(FoldableData foldableData) {
        this.foldableData = foldableData;
    }

    public final void setRawData(String str) {
        this.rawData = str;
    }

    public final void setSearchAIData(SearchAIData searchAIData) {
        this.searchAIData = searchAIData;
    }

    public final void setUiInfo(SearchCardUiInfo searchCardUiInfo) {
        this.uiInfo = searchCardUiInfo;
    }
}
