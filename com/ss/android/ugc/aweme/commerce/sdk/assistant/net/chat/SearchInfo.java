package com.ss.android.ugc.aweme.commerce.sdk.assistant.net.chat;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class SearchInfo {

    @SerializedName("go_search")
    public final String goSearch;

    @SerializedName("search_word")
    public final String searchWord;

    public final SearchInfo copy(String str, String str2) {
        return new SearchInfo(str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SearchInfo)) {
            return false;
        }
        SearchInfo searchInfo = (SearchInfo) obj;
        return Intrinsics.areEqual(this.goSearch, searchInfo.goSearch) && Intrinsics.areEqual(this.searchWord, searchInfo.searchWord);
    }

    public int hashCode() {
        String str = this.goSearch;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.searchWord;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SearchInfo(goSearch=");
        sb.append(this.goSearch);
        sb.append(", searchWord=");
        sb.append(this.searchWord);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getGoSearch() {
        return this.goSearch;
    }

    public final String getSearchWord() {
        return this.searchWord;
    }

    public SearchInfo() {
        this(null, null);
    }

    public SearchInfo(String str, String str2) {
        this.goSearch = str;
        this.searchWord = str2;
    }
}
