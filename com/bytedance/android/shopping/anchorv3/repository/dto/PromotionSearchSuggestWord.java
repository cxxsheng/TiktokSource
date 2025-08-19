package com.bytedance.android.shopping.anchorv3.repository.dto;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes53.dex */
public final class PromotionSearchSuggestWord implements Serializable {

    @SerializedName("params")
    public final SearchSuggestWordParams params;

    @SerializedName("source")
    public final String source;

    @SerializedName("type")
    public final String type;

    @SerializedName("words")
    public final List<SearchSuggestWord> words;

    public final SearchSuggestWordParams getParams() {
        return this.params;
    }

    public final String getSource() {
        return this.source;
    }

    public final String getType() {
        return this.type;
    }

    public final List<SearchSuggestWord> getWords() {
        return this.words;
    }
}
