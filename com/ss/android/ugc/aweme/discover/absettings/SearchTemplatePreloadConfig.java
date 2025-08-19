package com.ss.android.ugc.aweme.discover.absettings;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* loaded from: classes15.dex */
public final class SearchTemplatePreloadConfig implements Serializable {

    @SerializedName("intermediate")
    public List<SearchTemplateConfig> intermediate = CollectionsKt__CollectionsKt.emptyList();

    @SerializedName("mix")
    public List<SearchTemplateConfig> generalSearch = CollectionsKt__CollectionsKt.emptyList();

    @SerializedName("user")
    public List<SearchTemplateConfig> userSearch = CollectionsKt__CollectionsKt.emptyList();

    @SerializedName("poi")
    public List<SearchTemplateConfig> poiSearch = CollectionsKt__CollectionsKt.emptyList();

    @SerializedName("music")
    public List<SearchTemplateConfig> musicSearch = CollectionsKt__CollectionsKt.emptyList();

    public final List<SearchTemplateConfig> getGeneralSearch() {
        return this.generalSearch;
    }

    public final List<SearchTemplateConfig> getIntermediate() {
        return this.intermediate;
    }

    public final List<SearchTemplateConfig> getMusicSearch() {
        return this.musicSearch;
    }

    public final List<SearchTemplateConfig> getPoiSearch() {
        return this.poiSearch;
    }

    public final List<SearchTemplateConfig> getUserSearch() {
        return this.userSearch;
    }

    public final void setGeneralSearch(List<SearchTemplateConfig> list) {
        this.generalSearch = list;
    }

    public final void setIntermediate(List<SearchTemplateConfig> list) {
        this.intermediate = list;
    }

    public final void setMusicSearch(List<SearchTemplateConfig> list) {
        this.musicSearch = list;
    }

    public final void setPoiSearch(List<SearchTemplateConfig> list) {
        this.poiSearch = list;
    }

    public final void setUserSearch(List<SearchTemplateConfig> list) {
        this.userSearch = list;
    }

    public final List<SearchTemplateConfig> getConfigByTabType(String str) {
        if (str == null) {
            return null;
        }
        switch (str.hashCode()) {
            case -80148248:
                if (!str.equals("general")) {
                    return null;
                }
                return this.generalSearch;
            case 111178:
                if (!str.equals("poi")) {
                    return null;
                }
                return this.poiSearch;
            case 3599307:
                if (!str.equals("user")) {
                    return null;
                }
                return this.userSearch;
            case 104263205:
                if (!str.equals("music")) {
                    return null;
                }
                return this.musicSearch;
            default:
                return null;
        }
    }
}
