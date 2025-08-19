package com.ss.android.ugc.aweme.shortvideo.infini;

import com.bytedance.memoryx.StringBuilderCache;
import com.coremedia.iso.boxes.UserBox;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class SimpleNLETrackSlotData implements Serializable {

    @SerializedName("end_time")
    public final Long endTime;

    @SerializedName("start_time")
    public final Long startTime;

    @SerializedName(UserBox.TYPE)
    public final String uuid;

    public final SimpleNLETrackSlotData copy(String str, Long l, Long l2) {
        return new SimpleNLETrackSlotData(str, l, l2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SimpleNLETrackSlotData)) {
            return false;
        }
        SimpleNLETrackSlotData simpleNLETrackSlotData = (SimpleNLETrackSlotData) obj;
        return Intrinsics.areEqual(this.uuid, simpleNLETrackSlotData.uuid) && Intrinsics.areEqual(this.startTime, simpleNLETrackSlotData.startTime) && Intrinsics.areEqual(this.endTime, simpleNLETrackSlotData.endTime);
    }

    public int hashCode() {
        String str = this.uuid;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Long l = this.startTime;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.endTime;
        return iHashCode2 + (l2 != null ? l2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SimpleNLETrackSlotData(uuid=");
        sb.append(this.uuid);
        sb.append(", startTime=");
        sb.append(this.startTime);
        sb.append(", endTime=");
        sb.append(this.endTime);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Long getEndTime() {
        return this.endTime;
    }

    public final Long getStartTime() {
        return this.startTime;
    }

    public final String getUuid() {
        return this.uuid;
    }

    public SimpleNLETrackSlotData() {
        this(null, null, null);
    }

    public SimpleNLETrackSlotData(String str, Long l, Long l2) {
        this.uuid = str;
        this.startTime = l;
        this.endTime = l2;
    }
}
