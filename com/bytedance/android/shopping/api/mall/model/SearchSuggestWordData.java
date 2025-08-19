package com.bytedance.android.shopping.api.mall.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class SearchSuggestWordData {

    @SerializedName("id")
    public final String id;

    @SerializedName("params")
    public final SearchSuggestWordDataParams params;

    @SerializedName("word")
    public final String word;

    @SerializedName("words_type")
    public final String wordType;

    public final SearchSuggestWordData copy(String str, String str2, String str3, SearchSuggestWordDataParams searchSuggestWordDataParams) {
        return new SearchSuggestWordData(str, str2, str3, searchSuggestWordDataParams);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SearchSuggestWordData)) {
            return false;
        }
        SearchSuggestWordData searchSuggestWordData = (SearchSuggestWordData) obj;
        return Intrinsics.areEqual(this.word, searchSuggestWordData.word) && Intrinsics.areEqual(this.wordType, searchSuggestWordData.wordType) && Intrinsics.areEqual(this.id, searchSuggestWordData.id) && Intrinsics.areEqual(this.params, searchSuggestWordData.params);
    }

    public int hashCode() {
        String str = this.word;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.wordType;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.id;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        SearchSuggestWordDataParams searchSuggestWordDataParams = this.params;
        return iHashCode3 + (searchSuggestWordDataParams != null ? searchSuggestWordDataParams.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SearchSuggestWordData(word=");
        sb.append(this.word);
        sb.append(", wordType=");
        sb.append(this.wordType);
        sb.append(", id=");
        sb.append(this.id);
        sb.append(", params=");
        sb.append(this.params);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getId() {
        return this.id;
    }

    public final SearchSuggestWordDataParams getParams() {
        return this.params;
    }

    public final String getWord() {
        return this.word;
    }

    public final String getWordType() {
        return this.wordType;
    }

    public SearchSuggestWordData() {
        this(null, null, null, null);
    }

    public SearchSuggestWordData(String str, String str2, String str3, SearchSuggestWordDataParams searchSuggestWordDataParams) {
        this.word = str;
        this.wordType = str2;
        this.id = str3;
        this.params = searchSuggestWordDataParams;
    }
}
