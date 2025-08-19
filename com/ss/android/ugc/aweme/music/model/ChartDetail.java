package com.ss.android.ugc.aweme.music.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class ChartDetail {

    @SerializedName("aweme_list")
    public final List<ChartItemStruct> awemeList;

    @SerializedName("music")
    public final ChartMusicStruct music;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ChartDetail)) {
            return false;
        }
        ChartDetail chartDetail = (ChartDetail) obj;
        return Intrinsics.areEqual(this.music, chartDetail.music) && Intrinsics.areEqual(this.awemeList, chartDetail.awemeList);
    }

    public final int hashCode() {
        ChartMusicStruct chartMusicStruct = this.music;
        int iHashCode = (chartMusicStruct == null ? 0 : chartMusicStruct.hashCode()) * 31;
        List<ChartItemStruct> list = this.awemeList;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ChartDetail(music=");
        sb.append(this.music);
        sb.append(", awemeList=");
        sb.append(this.awemeList);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final ChartMusicStruct LIZ() {
        return this.music;
    }

    public ChartDetail(ChartMusicStruct chartMusicStruct, List<ChartItemStruct> list) {
        this.music = chartMusicStruct;
        this.awemeList = list;
    }
}
