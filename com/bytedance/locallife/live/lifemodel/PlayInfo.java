package com.bytedance.locallife.live.lifemodel;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes48.dex */
public final class PlayInfo {

    @SerializedName("play_id")
    public final String LIZ;

    @SerializedName("play_start_time")
    public final Long LIZIZ;

    @SerializedName("play_end_time")
    public final Long LIZJ;

    @SerializedName("share_need_count")
    public final Long LIZLLL;

    @SerializedName("city_info")
    public final List<Object> LJ;

    @SerializedName("merchant_id")
    public final Long LJFF;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PlayInfo)) {
            return false;
        }
        PlayInfo playInfo = (PlayInfo) obj;
        return Intrinsics.areEqual(this.LIZ, playInfo.LIZ) && Intrinsics.areEqual(this.LIZIZ, playInfo.LIZIZ) && Intrinsics.areEqual(this.LIZJ, playInfo.LIZJ) && Intrinsics.areEqual(this.LIZLLL, playInfo.LIZLLL) && Intrinsics.areEqual(this.LJ, playInfo.LJ) && Intrinsics.areEqual(this.LJFF, playInfo.LJFF);
    }

    public int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Long l = this.LIZIZ;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (l2 == null ? 0 : l2.hashCode())) * 31;
        Long l3 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (l3 == null ? 0 : l3.hashCode())) * 31;
        List<Object> list = this.LJ;
        int iHashCode5 = (iHashCode4 + (list == null ? 0 : list.hashCode())) * 31;
        Long l4 = this.LJFF;
        return iHashCode5 + (l4 != null ? l4.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PlayInfo(playId=");
        sb.append(this.LIZ);
        sb.append(", playStartTime=");
        sb.append(this.LIZIZ);
        sb.append(", playEndTime=");
        sb.append(this.LIZJ);
        sb.append(", shareNeedCount=");
        sb.append(this.LIZLLL);
        sb.append(", cityInfo=");
        sb.append(this.LJ);
        sb.append(", lifeAccountId=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Long getLifeAccountId() {
        return this.LJFF;
    }

    public final String getPlayId() {
        return this.LIZ;
    }

    public PlayInfo() {
        this(null, 0L, 0L, 0L, null, 0L);
    }

    public PlayInfo(String str, Long l, Long l2, Long l3, List<Object> list, Long l4) {
        this.LIZ = str;
        this.LIZIZ = l;
        this.LIZJ = l2;
        this.LIZLLL = l3;
        this.LJ = list;
        this.LJFF = l4;
    }
}
