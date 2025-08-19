package com.ss.android.ugc.aweme.inspire.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class SearchSugDetail implements Serializable {

    @SerializedName("group_id")
    public final String groupId;

    @SerializedName("word")
    public final String word;

    public final SearchSugDetail copy(String str, String str2) {
        return new SearchSugDetail(str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SearchSugDetail)) {
            return false;
        }
        SearchSugDetail searchSugDetail = (SearchSugDetail) obj;
        return Intrinsics.areEqual(this.word, searchSugDetail.word) && Intrinsics.areEqual(this.groupId, searchSugDetail.groupId);
    }

    public int hashCode() {
        String str = this.word;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.groupId;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SearchSugDetail(word=");
        sb.append(this.word);
        sb.append(", groupId=");
        sb.append(this.groupId);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getGroupId() {
        return this.groupId;
    }

    public final String getWord() {
        return this.word;
    }

    public SearchSugDetail() {
        this(null, null);
    }

    public SearchSugDetail(String str, String str2) {
        this.word = str;
        this.groupId = str2;
    }
}
