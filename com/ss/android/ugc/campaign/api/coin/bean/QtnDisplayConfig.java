package com.ss.android.ugc.campaign.api.coin.bean;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class QtnDisplayConfig {

    @SerializedName("days_without_qtn_display")
    public final Integer daysWithoutQtnDisplay;

    @SerializedName("seconds_without_video_ops")
    public final Integer secondsWithoutVideoOps;

    public final QtnDisplayConfig copy(Integer num, Integer num2) {
        return new QtnDisplayConfig(num, num2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof QtnDisplayConfig)) {
            return false;
        }
        QtnDisplayConfig qtnDisplayConfig = (QtnDisplayConfig) obj;
        return Intrinsics.areEqual(this.secondsWithoutVideoOps, qtnDisplayConfig.secondsWithoutVideoOps) && Intrinsics.areEqual(this.daysWithoutQtnDisplay, qtnDisplayConfig.daysWithoutQtnDisplay);
    }

    public int hashCode() {
        Integer num = this.secondsWithoutVideoOps;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.daysWithoutQtnDisplay;
        return iHashCode + (num2 != null ? num2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("QtnDisplayConfig(secondsWithoutVideoOps=");
        sb.append(this.secondsWithoutVideoOps);
        sb.append(", daysWithoutQtnDisplay=");
        sb.append(this.daysWithoutQtnDisplay);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer getDaysWithoutQtnDisplay() {
        return this.daysWithoutQtnDisplay;
    }

    public final Integer getSecondsWithoutVideoOps() {
        return this.secondsWithoutVideoOps;
    }

    public QtnDisplayConfig() {
        this(null, null);
    }

    public QtnDisplayConfig(Integer num, Integer num2) {
        this.secondsWithoutVideoOps = num;
        this.daysWithoutQtnDisplay = num2;
    }
}
