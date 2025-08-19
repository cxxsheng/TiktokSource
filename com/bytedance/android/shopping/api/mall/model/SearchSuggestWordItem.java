package com.bytedance.android.shopping.api.mall.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class SearchSuggestWordItem {

    @SerializedName("params")
    public final SearchSuggestWordParams params;

    @SerializedName("words")
    public final List<SearchSuggestWordData> words;

    public final SearchSuggestWordItem copy(SearchSuggestWordParams searchSuggestWordParams, List<SearchSuggestWordData> list) {
        return new SearchSuggestWordItem(searchSuggestWordParams, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SearchSuggestWordItem)) {
            return false;
        }
        SearchSuggestWordItem searchSuggestWordItem = (SearchSuggestWordItem) obj;
        return Intrinsics.areEqual(this.params, searchSuggestWordItem.params) && Intrinsics.areEqual(this.words, searchSuggestWordItem.words);
    }

    public int hashCode() {
        SearchSuggestWordParams searchSuggestWordParams = this.params;
        int iHashCode = (searchSuggestWordParams == null ? 0 : searchSuggestWordParams.hashCode()) * 31;
        List<SearchSuggestWordData> list = this.words;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SearchSuggestWordItem(params=");
        sb.append(this.params);
        sb.append(", words=");
        sb.append(this.words);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final SearchSuggestWordParams getParams() {
        return this.params;
    }

    public final List<SearchSuggestWordData> getWords() {
        return this.words;
    }

    public SearchSuggestWordItem() {
        this(null, null);
    }

    public SearchSuggestWordItem(SearchSuggestWordParams searchSuggestWordParams, List<SearchSuggestWordData> list) {
        this.params = searchSuggestWordParams;
        this.words = list;
    }
}
