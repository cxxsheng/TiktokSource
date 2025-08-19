package com.ss.android.ugc.aweme.music.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class PerformanceInfoList {

    @SerializedName("cursor")
    public String cursor;

    @SerializedName("has_more")
    public Integer hasMore;

    @SerializedName("performance_info_list")
    public List<MusicPerformanceStruct> list;

    public final PerformanceInfoList copy(List<MusicPerformanceStruct> list, String str, Integer num) {
        return new PerformanceInfoList(list, str, num);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PerformanceInfoList)) {
            return false;
        }
        PerformanceInfoList performanceInfoList = (PerformanceInfoList) obj;
        return Intrinsics.areEqual(this.list, performanceInfoList.list) && Intrinsics.areEqual(this.cursor, performanceInfoList.cursor) && Intrinsics.areEqual(this.hasMore, performanceInfoList.hasMore);
    }

    public int hashCode() {
        List<MusicPerformanceStruct> list = this.list;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        String str = this.cursor;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.hasMore;
        return iHashCode2 + (num != null ? num.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PerformanceInfoList(list=");
        sb.append(this.list);
        sb.append(", cursor=");
        sb.append(this.cursor);
        sb.append(", hasMore=");
        sb.append(this.hasMore);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getCursor() {
        return this.cursor;
    }

    public final Integer getHasMore() {
        return this.hasMore;
    }

    public final List<MusicPerformanceStruct> getList() {
        return this.list;
    }

    public PerformanceInfoList() {
        this(null, null, null);
    }

    public final boolean hasMore() {
        Integer num = this.hasMore;
        if (num != null && num.intValue() == 1) {
            return true;
        }
        return false;
    }

    public final boolean isValid() {
        boolean z;
        List<MusicPerformanceStruct> list = this.list;
        if (list != null && !list.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        return !z;
    }

    public final void setCursor(String str) {
        this.cursor = str;
    }

    public final void setHasMore(Integer num) {
        this.hasMore = num;
    }

    public final void setList(List<MusicPerformanceStruct> list) {
        this.list = list;
    }

    public PerformanceInfoList(List<MusicPerformanceStruct> list, String str, Integer num) {
        this.list = list;
        this.cursor = str;
        this.hasMore = num;
    }
}
