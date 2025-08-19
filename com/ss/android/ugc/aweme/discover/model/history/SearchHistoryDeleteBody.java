package com.ss.android.ugc.aweme.discover.model.history;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes20.dex */
public final class SearchHistoryDeleteBody implements Serializable {

    @SerializedName("delete_all")
    public boolean deleteAll;

    @SerializedName("frequent_word")
    public String frequentWord;

    @SerializedName("search_history_scene")
    public String searchHistoryScene;

    @SerializedName("words")
    public List<String> words;

    public final boolean getDeleteAll() {
        return this.deleteAll;
    }

    public final String getFrequentWord() {
        return this.frequentWord;
    }

    public final String getSearchHistoryScene() {
        return this.searchHistoryScene;
    }

    public final List<String> getWords() {
        return this.words;
    }

    public final void setDeleteAll(boolean z) {
        this.deleteAll = z;
    }

    public final void setFrequentWord(String str) {
        this.frequentWord = str;
    }

    public final void setSearchHistoryScene(String str) {
        this.searchHistoryScene = str;
    }

    public final void setWords(List<String> list) {
        this.words = list;
    }
}
