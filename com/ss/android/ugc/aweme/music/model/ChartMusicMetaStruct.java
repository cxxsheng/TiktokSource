package com.ss.android.ugc.aweme.music.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class ChartMusicMetaStruct {

    @SerializedName("clip_author")
    public final String clipAuthor;

    @SerializedName("clip_cover_url")
    public final List<String> clipCoverUrl;

    @SerializedName("clip_name")
    public final String clipName;

    @SerializedName("raw_rank")
    public final Integer rawRank;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ChartMusicMetaStruct)) {
            return false;
        }
        ChartMusicMetaStruct chartMusicMetaStruct = (ChartMusicMetaStruct) obj;
        return Intrinsics.areEqual(this.rawRank, chartMusicMetaStruct.rawRank) && Intrinsics.areEqual(this.clipName, chartMusicMetaStruct.clipName) && Intrinsics.areEqual(this.clipAuthor, chartMusicMetaStruct.clipAuthor) && Intrinsics.areEqual(this.clipCoverUrl, chartMusicMetaStruct.clipCoverUrl);
    }

    public final int hashCode() {
        Integer num = this.rawRank;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.clipName;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.clipAuthor;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<String> list = this.clipCoverUrl;
        return iHashCode3 + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ChartMusicMetaStruct(rawRank=");
        sb.append(this.rawRank);
        sb.append(", clipName=");
        sb.append(this.clipName);
        sb.append(", clipAuthor=");
        sb.append(this.clipAuthor);
        sb.append(", clipCoverUrl=");
        sb.append(this.clipCoverUrl);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public ChartMusicMetaStruct(Integer num, String str, String str2, List<String> list) {
        this.rawRank = num;
        this.clipName = str;
        this.clipAuthor = str2;
        this.clipCoverUrl = list;
    }
}
