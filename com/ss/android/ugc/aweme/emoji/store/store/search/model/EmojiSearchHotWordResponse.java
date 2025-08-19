package com.ss.android.ugc.aweme.emoji.store.store.search.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes54.dex */
public final class EmojiSearchHotWordResponse implements Serializable {

    @SerializedName("hot_words")
    public List<String> hotWords;

    public final List<String> getHotWords() {
        return this.hotWords;
    }

    public final void setHotWords(List<String> list) {
        this.hotWords = list;
    }
}
