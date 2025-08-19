package com.bytedance.android.shopping.anchorv3.repository.dto;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes53.dex */
public final class SearchSuggestWord implements Serializable {

    @SerializedName("id")
    public final String id;
    public int index;

    @SerializedName("params")
    public final SuggestWordParams params;

    @SerializedName("word")
    public final String word;

    @SerializedName("words_type")
    public final String wordsType;

    public final String getId() {
        return this.id;
    }

    public final int getIndex() {
        return this.index;
    }

    public final SuggestWordParams getParams() {
        return this.params;
    }

    public final String getWord() {
        return this.word;
    }

    public final String getWordsType() {
        return this.wordsType;
    }

    public final void setIndex(int i) {
        this.index = i;
    }
}
