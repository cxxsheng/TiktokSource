package com.ss.android.ugc.aweme.discover.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class RegionInfo implements Serializable {

    @SerializedName("query_word")
    public final String queryWord;

    @SerializedName("show_content")
    public final String showContent;

    public final RegionInfo copy(String str, String str2) {
        return new RegionInfo(str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RegionInfo)) {
            return false;
        }
        RegionInfo regionInfo = (RegionInfo) obj;
        return Intrinsics.areEqual(this.queryWord, regionInfo.queryWord) && Intrinsics.areEqual(this.showContent, regionInfo.showContent);
    }

    public int hashCode() {
        String str = this.queryWord;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.showContent;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RegionInfo(queryWord=");
        sb.append(this.queryWord);
        sb.append(", showContent=");
        sb.append(this.showContent);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getQueryWord() {
        return this.queryWord;
    }

    public final String getShowContent() {
        return this.showContent;
    }

    public RegionInfo() {
        this(null, null);
    }

    public RegionInfo(String str, String str2) {
        this.queryWord = str;
        this.showContent = str2;
    }
}
