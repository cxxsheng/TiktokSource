package com.ss.android.ugc.aweme.music.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class ChartMusicStruct {

    @SerializedName("can_background_play")
    public final Boolean canBackGroundPlay;

    @SerializedName("chart_music_meta")
    public final ChartMusicMetaStruct chartMusicMeta;

    @SerializedName("has_copyright")
    public final Boolean hasCopyright;

    @SerializedName("heat")
    public final Integer heat;

    @SerializedName("music_info")
    public final Music musicInfo;

    @SerializedName("rank")
    public Integer rank;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ChartMusicStruct)) {
            return false;
        }
        ChartMusicStruct chartMusicStruct = (ChartMusicStruct) obj;
        return Intrinsics.areEqual(this.musicInfo, chartMusicStruct.musicInfo) && Intrinsics.areEqual(this.heat, chartMusicStruct.heat) && Intrinsics.areEqual(this.rank, chartMusicStruct.rank) && Intrinsics.areEqual(this.canBackGroundPlay, chartMusicStruct.canBackGroundPlay) && Intrinsics.areEqual(this.hasCopyright, chartMusicStruct.hasCopyright) && Intrinsics.areEqual(this.chartMusicMeta, chartMusicStruct.chartMusicMeta);
    }

    public final int hashCode() {
        Music music = this.musicInfo;
        int iHashCode = (music == null ? 0 : music.hashCode()) * 31;
        Integer num = this.heat;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.rank;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Boolean bool = this.canBackGroundPlay;
        int iHashCode4 = (iHashCode3 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.hasCopyright;
        int iHashCode5 = (iHashCode4 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        ChartMusicMetaStruct chartMusicMetaStruct = this.chartMusicMeta;
        return iHashCode5 + (chartMusicMetaStruct != null ? chartMusicMetaStruct.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ChartMusicStruct(musicInfo=");
        sb.append(this.musicInfo);
        sb.append(", heat=");
        sb.append(this.heat);
        sb.append(", rank=");
        sb.append(this.rank);
        sb.append(", canBackGroundPlay=");
        sb.append(this.canBackGroundPlay);
        sb.append(", hasCopyright=");
        sb.append(this.hasCopyright);
        sb.append(", chartMusicMeta=");
        sb.append(this.chartMusicMeta);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Music LIZ() {
        return this.musicInfo;
    }

    public ChartMusicStruct(Music music, Integer num, Integer num2, Boolean bool, Boolean bool2, ChartMusicMetaStruct chartMusicMetaStruct) {
        this.musicInfo = music;
        this.heat = num;
        this.rank = num2;
        this.canBackGroundPlay = bool;
        this.hasCopyright = bool2;
        this.chartMusicMeta = chartMusicMetaStruct;
    }
}
