package com.bytedance.android.shopping.api.mall.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class SearchSuggestWord {

    @SerializedName("data")
    public final List<SearchSuggestWordItem> data;

    @SerializedName("errno")
    public final String errno;

    @SerializedName("log_id")
    public final String logId;

    public final SearchSuggestWord copy(String str, String str2, List<SearchSuggestWordItem> list) {
        return new SearchSuggestWord(str, str2, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SearchSuggestWord)) {
            return false;
        }
        SearchSuggestWord searchSuggestWord = (SearchSuggestWord) obj;
        return Intrinsics.areEqual(this.logId, searchSuggestWord.logId) && Intrinsics.areEqual(this.errno, searchSuggestWord.errno) && Intrinsics.areEqual(this.data, searchSuggestWord.data);
    }

    public int hashCode() {
        String str = this.logId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.errno;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<SearchSuggestWordItem> list = this.data;
        return iHashCode2 + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SearchSuggestWord(logId=");
        sb.append(this.logId);
        sb.append(", errno=");
        sb.append(this.errno);
        sb.append(", data=");
        sb.append(this.data);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<SearchSuggestWordItem> getData() {
        return this.data;
    }

    public final String getErrno() {
        return this.errno;
    }

    public final String getLogId() {
        return this.logId;
    }

    public SearchSuggestWord() {
        this("", null, null);
    }

    public SearchSuggestWord(String str, String str2, List<SearchSuggestWordItem> list) {
        this.logId = str;
        this.errno = str2;
        this.data = list;
    }
}
