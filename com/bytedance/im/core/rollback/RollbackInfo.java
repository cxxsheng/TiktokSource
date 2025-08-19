package com.bytedance.im.core.rollback;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class RollbackInfo {

    @SerializedName("conv_short_id_list")
    public List<Long> LIZ;

    @SerializedName("earliest_timestamp_ms")
    public Long LIZIZ;

    @SerializedName("latest_timestamp_ms")
    public Long LIZJ;

    @SerializedName("page_size")
    public Integer LIZLLL;

    @SerializedName("min_version")
    public String LJ;

    @SerializedName("max_version")
    public String LJFF;

    @SerializedName("platform_list")
    public List<String> LJI;

    @SerializedName("app_id_list")
    public List<Integer> LJII;

    @SerializedName("roll_version")
    public Long LJIIIIZZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RollbackInfo)) {
            return false;
        }
        RollbackInfo rollbackInfo = (RollbackInfo) obj;
        return Intrinsics.areEqual(this.LIZ, rollbackInfo.LIZ) && Intrinsics.areEqual(this.LIZIZ, rollbackInfo.LIZIZ) && Intrinsics.areEqual(this.LIZJ, rollbackInfo.LIZJ) && Intrinsics.areEqual(this.LIZLLL, rollbackInfo.LIZLLL) && Intrinsics.areEqual(this.LJ, rollbackInfo.LJ) && Intrinsics.areEqual(this.LJFF, rollbackInfo.LJFF) && Intrinsics.areEqual(this.LJI, rollbackInfo.LJI) && Intrinsics.areEqual(this.LJII, rollbackInfo.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, rollbackInfo.LJIIIIZZ);
    }

    public final int hashCode() {
        List<Long> list = this.LIZ;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        Long l = this.LIZIZ;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (l2 == null ? 0 : l2.hashCode())) * 31;
        Integer num = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.LJ;
        int iHashCode5 = (iHashCode4 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<String> list2 = this.LJI;
        int iHashCode7 = (iHashCode6 + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<Integer> list3 = this.LJII;
        int iHashCode8 = (iHashCode7 + (list3 == null ? 0 : list3.hashCode())) * 31;
        Long l3 = this.LJIIIIZZ;
        return iHashCode8 + (l3 != null ? l3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RollbackInfo(convShortIdList=");
        sb.append(this.LIZ);
        sb.append(", earliestTimestamp=");
        sb.append(this.LIZIZ);
        sb.append(", latestTimestamp=");
        sb.append(this.LIZJ);
        sb.append(", pageSize=");
        sb.append(this.LIZLLL);
        sb.append(", minVersion=");
        sb.append(this.LJ);
        sb.append(", maxVersion=");
        sb.append(this.LJFF);
        sb.append(", platformList=");
        sb.append(this.LJI);
        sb.append(", appIdList=");
        sb.append(this.LJII);
        sb.append(", rollVersion=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<Integer> LIZ() {
        return this.LJII;
    }

    public final List<Long> LIZIZ() {
        return this.LIZ;
    }

    public final Long LIZJ() {
        return this.LIZIZ;
    }

    public final Long LIZLLL() {
        return this.LIZJ;
    }

    public final String LJ() {
        return this.LJFF;
    }

    public final String LJFF() {
        return this.LJ;
    }

    public final Integer LJI() {
        return this.LIZLLL;
    }

    public final List<String> LJII() {
        return this.LJI;
    }

    public final Long LJIIIIZZ() {
        return this.LJIIIIZZ;
    }

    public RollbackInfo() {
        this(null, null, null, null, null, null, null, null, null);
    }

    public RollbackInfo(List<Long> list, Long l, Long l2, Integer num, String str, String str2, List<String> list2, List<Integer> list3, Long l3) {
        this.LIZ = list;
        this.LIZIZ = l;
        this.LIZJ = l2;
        this.LIZLLL = num;
        this.LJ = str;
        this.LJFF = str2;
        this.LJI = list2;
        this.LJII = list3;
        this.LJIIIIZZ = l3;
    }
}
