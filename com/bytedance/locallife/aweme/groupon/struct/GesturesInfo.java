package com.bytedance.locallife.aweme.groupon.struct;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class GesturesInfo {

    @SerializedName("frequency_day")
    public final int frequency_day;

    @SerializedName("frequency_times")
    public final int frequency_times;

    @SerializedName("show_seconds")
    public final Integer show_seconds;

    @SerializedName("scene_type")
    public final int type;

    public final GesturesInfo copy(int i, int i2, Integer num, int i3) {
        return new GesturesInfo(i, i2, num, i3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GesturesInfo)) {
            return false;
        }
        GesturesInfo gesturesInfo = (GesturesInfo) obj;
        return this.frequency_day == gesturesInfo.frequency_day && this.frequency_times == gesturesInfo.frequency_times && Intrinsics.areEqual(this.show_seconds, gesturesInfo.show_seconds) && this.type == gesturesInfo.type;
    }

    public int hashCode() {
        int i = ((this.frequency_day * 31) + this.frequency_times) * 31;
        Integer num = this.show_seconds;
        return ((i + (num == null ? 0 : num.hashCode())) * 31) + this.type;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GesturesInfo(frequency_day=");
        sb.append(this.frequency_day);
        sb.append(", frequency_times=");
        sb.append(this.frequency_times);
        sb.append(", show_seconds=");
        sb.append(this.show_seconds);
        sb.append(", type=");
        sb.append(this.type);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int getFrequency_day() {
        return this.frequency_day;
    }

    public final int getFrequency_times() {
        return this.frequency_times;
    }

    public final Integer getShow_seconds() {
        return this.show_seconds;
    }

    public final int getType() {
        return this.type;
    }

    public GesturesInfo(int i, int i2, Integer num, int i3) {
        this.frequency_day = i;
        this.frequency_times = i2;
        this.show_seconds = num;
        this.type = i3;
    }
}
