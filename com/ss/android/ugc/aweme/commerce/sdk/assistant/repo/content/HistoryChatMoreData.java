package com.ss.android.ugc.aweme.commerce.sdk.assistant.repo.content;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class HistoryChatMoreData {

    @SerializedName("go_search")
    public final String goSearch;

    @SerializedName("search_word")
    public final String searchWord;

    public final HistoryChatMoreData copy(String str, String str2) {
        return new HistoryChatMoreData(str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HistoryChatMoreData)) {
            return false;
        }
        HistoryChatMoreData historyChatMoreData = (HistoryChatMoreData) obj;
        return Intrinsics.areEqual(this.goSearch, historyChatMoreData.goSearch) && Intrinsics.areEqual(this.searchWord, historyChatMoreData.searchWord);
    }

    public int hashCode() {
        String str = this.goSearch;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.searchWord;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HistoryChatMoreData(goSearch=");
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

    public HistoryChatMoreData() {
        this(null, null);
    }

    public HistoryChatMoreData(String str, String str2) {
        this.goSearch = str;
        this.searchWord = str2;
    }
}
