package com.ss.android.ugc.campaign.api.coin.bean;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class LiveRoomAvoidItem {

    @SerializedName("end_time")
    public final long endTime;

    @SerializedName("item_id")
    public final String itemKey;

    @SerializedName("start_time")
    public final long startTime;

    public final LiveRoomAvoidItem copy(String str, long j, long j2) {
        return new LiveRoomAvoidItem(str, j, j2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LiveRoomAvoidItem)) {
            return false;
        }
        LiveRoomAvoidItem liveRoomAvoidItem = (LiveRoomAvoidItem) obj;
        return Intrinsics.areEqual(this.itemKey, liveRoomAvoidItem.itemKey) && this.startTime == liveRoomAvoidItem.startTime && this.endTime == liveRoomAvoidItem.endTime;
    }

    public int hashCode() {
        String str = this.itemKey;
        int iHashCode = str == null ? 0 : str.hashCode();
        long j = this.startTime;
        int i = ((iHashCode * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.endTime;
        return i + ((int) (j2 ^ (j2 >>> 32)));
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveRoomAvoidItem(itemKey=");
        sb.append(this.itemKey);
        sb.append(", startTime=");
        sb.append(this.startTime);
        sb.append(", endTime=");
        sb.append(this.endTime);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final long getEndTime() {
        return this.endTime;
    }

    public final String getItemKey() {
        return this.itemKey;
    }

    public final long getStartTime() {
        return this.startTime;
    }

    public LiveRoomAvoidItem() {
        this("", 0L, 0L);
    }

    public LiveRoomAvoidItem(String str, long j, long j2) {
        this.itemKey = str;
        this.startTime = j;
        this.endTime = j2;
    }
}
