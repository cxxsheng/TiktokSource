package com.ss.android.ugc.aweme.notice.repo.list.bean;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class Search {

    @SerializedName("display_keyword")
    public String displayKeyword;

    @SerializedName("keyword")
    public String keyword;

    public final Search copy(String str, String str2) {
        return new Search(str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Search)) {
            return false;
        }
        Search search = (Search) obj;
        return Intrinsics.areEqual(this.keyword, search.keyword) && Intrinsics.areEqual(this.displayKeyword, search.displayKeyword);
    }

    public int hashCode() {
        String str = this.keyword;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.displayKeyword;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Search(keyword=");
        sb.append(this.keyword);
        sb.append(", displayKeyword=");
        sb.append(this.displayKeyword);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getDisplayKeyword() {
        return this.displayKeyword;
    }

    public final String getKeyword() {
        return this.keyword;
    }

    public Search() {
        this("", "");
    }

    public final void setDisplayKeyword(String str) {
        this.displayKeyword = str;
    }

    public final void setKeyword(String str) {
        this.keyword = str;
    }

    public Search(String str, String str2) {
        this.keyword = str;
        this.displayKeyword = str2;
    }
}
