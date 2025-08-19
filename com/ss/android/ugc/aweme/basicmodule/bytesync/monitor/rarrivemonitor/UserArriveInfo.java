package com.ss.android.ugc.aweme.basicmodule.bytesync.monitor.rarrivemonitor;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class UserArriveInfo implements Serializable {

    @SerializedName("arrive_times")
    public Integer arriveTimes;

    @SerializedName("expiration_ts")
    public Long expirationTS;

    @SerializedName("first_arrive_ts")
    public Long firstArriveTS;

    @SerializedName("first_arrive_ts_exp")
    public Long firstArriveTSWithExp;

    @SerializedName("natural_day_first_ts")
    public long naturalDayFirstTS;

    @SerializedName("poi_id")
    public String poiId;

    public final UserArriveInfo copy(String str, Long l, long j, Long l2, Long l3, Integer num) {
        return new UserArriveInfo(str, l, j, l2, l3, num);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UserArriveInfo)) {
            return false;
        }
        UserArriveInfo userArriveInfo = (UserArriveInfo) obj;
        return Intrinsics.areEqual(this.poiId, userArriveInfo.poiId) && Intrinsics.areEqual(this.firstArriveTS, userArriveInfo.firstArriveTS) && this.naturalDayFirstTS == userArriveInfo.naturalDayFirstTS && Intrinsics.areEqual(this.firstArriveTSWithExp, userArriveInfo.firstArriveTSWithExp) && Intrinsics.areEqual(this.expirationTS, userArriveInfo.expirationTS) && Intrinsics.areEqual(this.arriveTimes, userArriveInfo.arriveTimes);
    }

    public int hashCode() {
        String str = this.poiId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Long l = this.firstArriveTS;
        int iHashCode2 = l == null ? 0 : l.hashCode();
        long j = this.naturalDayFirstTS;
        int i = (((iHashCode + iHashCode2) * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        Long l2 = this.firstArriveTSWithExp;
        int iHashCode3 = (i + (l2 == null ? 0 : l2.hashCode())) * 31;
        Long l3 = this.expirationTS;
        int iHashCode4 = (iHashCode3 + (l3 == null ? 0 : l3.hashCode())) * 31;
        Integer num = this.arriveTimes;
        return iHashCode4 + (num != null ? num.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UserArriveInfo(poiId=");
        sb.append(this.poiId);
        sb.append(", firstArriveTS=");
        sb.append(this.firstArriveTS);
        sb.append(", naturalDayFirstTS=");
        sb.append(this.naturalDayFirstTS);
        sb.append(", firstArriveTSWithExp=");
        sb.append(this.firstArriveTSWithExp);
        sb.append(", expirationTS=");
        sb.append(this.expirationTS);
        sb.append(", arriveTimes=");
        sb.append(this.arriveTimes);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer getArriveTimes() {
        return this.arriveTimes;
    }

    public final Long getExpirationTS() {
        return this.expirationTS;
    }

    public final Long getFirstArriveTS() {
        return this.firstArriveTS;
    }

    public final Long getFirstArriveTSWithExp() {
        return this.firstArriveTSWithExp;
    }

    public final long getNaturalDayFirstTS() {
        return this.naturalDayFirstTS;
    }

    public final String getPoiId() {
        return this.poiId;
    }

    public UserArriveInfo() {
        this("", 0L, 0L, 0L, 0L, 0);
    }

    public final void setArriveTimes(Integer num) {
        this.arriveTimes = num;
    }

    public final void setExpirationTS(Long l) {
        this.expirationTS = l;
    }

    public final void setFirstArriveTS(Long l) {
        this.firstArriveTS = l;
    }

    public final void setFirstArriveTSWithExp(Long l) {
        this.firstArriveTSWithExp = l;
    }

    public final void setNaturalDayFirstTS(long j) {
        this.naturalDayFirstTS = j;
    }

    public final void setPoiId(String str) {
        this.poiId = str;
    }

    public UserArriveInfo(String str, Long l, long j, Long l2, Long l3, Integer num) {
        this.poiId = str;
        this.firstArriveTS = l;
        this.naturalDayFirstTS = j;
        this.firstArriveTSWithExp = l2;
        this.expirationTS = l3;
        this.arriveTimes = num;
    }
}
