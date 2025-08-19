package com.ss.android.ugc.aweme.homepage.api.data;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class YellowPointDemotionStatusSettings {

    @SerializedName("familiar_yellow_point_demotion_threshold")
    public final Integer familiarYellowDotDemotionThreshold;

    @SerializedName("follow_yellow_point_demotion_threshold")
    public final Integer followYellowDotDemotionThreshold;

    @SerializedName("yellow_point_demotion_max_time")
    public final Integer yellowDotDemotionMaxTime;

    @SerializedName("yellow_point_demotion_switch")
    public final Integer yellowDotDemotionSwitch;

    public final YellowPointDemotionStatusSettings copy(Integer num, Integer num2, Integer num3, Integer num4) {
        return new YellowPointDemotionStatusSettings(num, num2, num3, num4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof YellowPointDemotionStatusSettings)) {
            return false;
        }
        YellowPointDemotionStatusSettings yellowPointDemotionStatusSettings = (YellowPointDemotionStatusSettings) obj;
        return Intrinsics.areEqual(this.yellowDotDemotionSwitch, yellowPointDemotionStatusSettings.yellowDotDemotionSwitch) && Intrinsics.areEqual(this.followYellowDotDemotionThreshold, yellowPointDemotionStatusSettings.followYellowDotDemotionThreshold) && Intrinsics.areEqual(this.familiarYellowDotDemotionThreshold, yellowPointDemotionStatusSettings.familiarYellowDotDemotionThreshold) && Intrinsics.areEqual(this.yellowDotDemotionMaxTime, yellowPointDemotionStatusSettings.yellowDotDemotionMaxTime);
    }

    public int hashCode() {
        Integer num = this.yellowDotDemotionSwitch;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.followYellowDotDemotionThreshold;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.familiarYellowDotDemotionThreshold;
        int iHashCode3 = (iHashCode2 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.yellowDotDemotionMaxTime;
        return iHashCode3 + (num4 != null ? num4.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("YellowPointDemotionStatusSettings(yellowDotDemotionSwitch=");
        sb.append(this.yellowDotDemotionSwitch);
        sb.append(", followYellowDotDemotionThreshold=");
        sb.append(this.followYellowDotDemotionThreshold);
        sb.append(", familiarYellowDotDemotionThreshold=");
        sb.append(this.familiarYellowDotDemotionThreshold);
        sb.append(", yellowDotDemotionMaxTime=");
        sb.append(this.yellowDotDemotionMaxTime);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer getFamiliarYellowDotDemotionThreshold() {
        return this.familiarYellowDotDemotionThreshold;
    }

    public final Integer getFollowYellowDotDemotionThreshold() {
        return this.followYellowDotDemotionThreshold;
    }

    public final Integer getYellowDotDemotionMaxTime() {
        return this.yellowDotDemotionMaxTime;
    }

    public final Integer getYellowDotDemotionSwitch() {
        return this.yellowDotDemotionSwitch;
    }

    public YellowPointDemotionStatusSettings() {
        this(null, null, null, null);
    }

    public YellowPointDemotionStatusSettings(Integer num, Integer num2, Integer num3, Integer num4) {
        this.yellowDotDemotionSwitch = num;
        this.followYellowDotDemotionThreshold = num2;
        this.familiarYellowDotDemotionThreshold = num3;
        this.yellowDotDemotionMaxTime = num4;
    }
}
