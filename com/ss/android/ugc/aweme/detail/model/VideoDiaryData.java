package com.ss.android.ugc.aweme.detail.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class VideoDiaryData {

    @SerializedName("aweme_list")
    public final List<Aweme> awemeList;

    @SerializedName("has_next_page")
    public Boolean hasNextPage;

    @SerializedName("has_pre_page")
    public Boolean hasPrePage;

    @SerializedName("max_cursor")
    public String maxCursor;

    @SerializedName("min_cursor")
    public String minCursor;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VideoDiaryData)) {
            return false;
        }
        VideoDiaryData videoDiaryData = (VideoDiaryData) obj;
        return Intrinsics.areEqual(this.awemeList, videoDiaryData.awemeList) && Intrinsics.areEqual(this.minCursor, videoDiaryData.minCursor) && Intrinsics.areEqual(this.maxCursor, videoDiaryData.maxCursor) && Intrinsics.areEqual(this.hasNextPage, videoDiaryData.hasNextPage) && Intrinsics.areEqual(this.hasPrePage, videoDiaryData.hasPrePage);
    }

    public final int hashCode() {
        List<Aweme> list = this.awemeList;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        String str = this.minCursor;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.maxCursor;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Boolean bool = this.hasNextPage;
        int iHashCode4 = (iHashCode3 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.hasPrePage;
        return iHashCode4 + (bool2 != null ? bool2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VideoDiaryData(awemeList=");
        sb.append(this.awemeList);
        sb.append(", minCursor=");
        sb.append(this.minCursor);
        sb.append(", maxCursor=");
        sb.append(this.maxCursor);
        sb.append(", hasNextPage=");
        sb.append(this.hasNextPage);
        sb.append(", hasPrePage=");
        sb.append(this.hasPrePage);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<Aweme> LIZ() {
        return this.awemeList;
    }

    public final Boolean LIZIZ() {
        return this.hasNextPage;
    }

    public final Boolean LIZJ() {
        return this.hasPrePage;
    }

    public final String LIZLLL() {
        return this.maxCursor;
    }

    public final String LJ() {
        return this.minCursor;
    }

    public VideoDiaryData() {
        this(null, null, null, null, null);
    }

    public VideoDiaryData(List<Aweme> list, String str, String str2, Boolean bool, Boolean bool2) {
        this.awemeList = list;
        this.minCursor = str;
        this.maxCursor = str2;
        this.hasNextPage = bool;
        this.hasPrePage = bool2;
    }
}
