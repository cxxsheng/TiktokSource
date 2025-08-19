package com.ss.android.ugc.aweme.discover.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.discover.alading.SearchSpotInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.search.Props;
import java.io.Serializable;

/* loaded from: classes15.dex */
public final class SearchHorizontalData implements Serializable {
    public Aweme aweme;

    @SerializedName("aweme_index")
    public int awemeIndex;

    @SerializedName("aweme_tag")
    public String awemeTag;

    @SerializedName("city_collection")
    public SearchCityCollection cityCollection;

    @SerializedName("info")
    public Props effectInfo;

    @SerializedName("hide_title")
    public Boolean hideTitle;

    @SerializedName("hotspot")
    public SearchSpotInfo hotspot;

    public final Aweme getAweme() {
        return this.aweme;
    }

    public final int getAwemeIndex() {
        return this.awemeIndex;
    }

    public final String getAwemeTag() {
        return this.awemeTag;
    }

    public final SearchCityCollection getCityCollection() {
        return this.cityCollection;
    }

    public final Props getEffectInfo() {
        return this.effectInfo;
    }

    public final Boolean getHideTitle() {
        return this.hideTitle;
    }

    public final SearchSpotInfo getHotspot() {
        return this.hotspot;
    }

    public final void setAweme(Aweme aweme) {
        this.aweme = aweme;
    }

    public final void setAwemeIndex(int i) {
        this.awemeIndex = i;
    }

    public final void setAwemeTag(String str) {
        this.awemeTag = str;
    }

    public final void setCityCollection(SearchCityCollection searchCityCollection) {
        this.cityCollection = searchCityCollection;
    }

    public final void setEffectInfo(Props props) {
        this.effectInfo = props;
    }

    public final void setHideTitle(Boolean bool) {
        this.hideTitle = bool;
    }

    public final void setHotspot(SearchSpotInfo searchSpotInfo) {
        this.hotspot = searchSpotInfo;
    }
}
