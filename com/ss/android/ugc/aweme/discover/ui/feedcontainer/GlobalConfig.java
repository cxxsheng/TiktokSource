package com.ss.android.ugc.aweme.discover.ui.feedcontainer;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.discover.model.GuideSearchWord;
import com.ss.android.ugc.aweme.discover.model.SearchPopInfo;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes15.dex */
public class GlobalConfig implements Serializable {

    @SerializedName("guide_search_words")
    public List<GuideSearchWord> guideSearchWordList;

    @SerializedName("hidden_filter")
    public Boolean hiddenFilter = Boolean.FALSE;

    @SerializedName("hide_guide_search_words")
    public String hideGuideSearchWords;

    @SerializedName("search_pop_info")
    public List<SearchPopInfo> searchPopInfoList;

    public final List<GuideSearchWord> getGuideSearchWordList() {
        return this.guideSearchWordList;
    }

    public final Boolean getHiddenFilter() {
        return this.hiddenFilter;
    }

    public final String getHideGuideSearchWords() {
        return this.hideGuideSearchWords;
    }

    public final List<SearchPopInfo> getSearchPopInfoList() {
        return this.searchPopInfoList;
    }

    public final void setGuideSearchWordList(List<GuideSearchWord> list) {
        this.guideSearchWordList = list;
    }

    public final void setHiddenFilter(Boolean bool) {
        this.hiddenFilter = bool;
    }

    public final void setHideGuideSearchWords(String str) {
        this.hideGuideSearchWords = str;
    }

    public final void setSearchPopInfoList(List<SearchPopInfo> list) {
        this.searchPopInfoList = list;
    }
}
