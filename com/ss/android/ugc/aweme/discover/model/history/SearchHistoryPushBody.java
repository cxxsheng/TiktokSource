package com.ss.android.ugc.aweme.discover.model.history;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes20.dex */
public final class SearchHistoryPushBody implements Serializable {

    @SerializedName("search_history_scene")
    public String searchHistoryScene;

    @SerializedName("words")
    public List<SearchHistoryDTO> words;

    public final String getSearchHistoryScene() {
        return this.searchHistoryScene;
    }

    public final List<SearchHistoryDTO> getWords() {
        return this.words;
    }

    public final void setSearchHistoryScene(String str) {
        this.searchHistoryScene = str;
    }

    public final void setWords(List<SearchHistoryDTO> list) {
        this.words = list;
    }
}
