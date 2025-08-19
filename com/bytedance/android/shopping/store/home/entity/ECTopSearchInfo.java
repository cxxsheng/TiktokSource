package com.bytedance.android.shopping.store.home.entity;

import com.bytedance.android.shopping.store.repository.vo.SearchSuggestWord;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes53.dex */
public final class ECTopSearchInfo implements Serializable {

    @SerializedName("carousel_num")
    public final Integer carouselNum;

    @SerializedName("words")
    public List<SearchSuggestWord> words;

    public final Integer getCarouselNum() {
        return this.carouselNum;
    }

    public final List<SearchSuggestWord> getWords() {
        return this.words;
    }

    public final void setWords(List<SearchSuggestWord> list) {
        this.words = list;
    }
}
