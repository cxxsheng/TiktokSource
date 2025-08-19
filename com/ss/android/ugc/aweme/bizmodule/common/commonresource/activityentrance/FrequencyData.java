package com.ss.android.ugc.aweme.bizmodule.common.commonresource.activityentrance;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class FrequencyData {

    @SerializedName("action")
    public final String action;

    @SerializedName("base_key")
    public final String baseKey;

    @SerializedName("freq_rule_x")
    public final Integer frequencyX;

    @SerializedName("freq_rule_y")
    public final Integer frequencyY;

    public final FrequencyData copy(Integer num, Integer num2, String str, String str2) {
        return new FrequencyData(num, num2, str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FrequencyData)) {
            return false;
        }
        FrequencyData frequencyData = (FrequencyData) obj;
        return Intrinsics.areEqual(this.frequencyX, frequencyData.frequencyX) && Intrinsics.areEqual(this.frequencyY, frequencyData.frequencyY) && Intrinsics.areEqual(this.baseKey, frequencyData.baseKey) && Intrinsics.areEqual(this.action, frequencyData.action);
    }

    public int hashCode() {
        Integer num = this.frequencyX;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.frequencyY;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str = this.baseKey;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.action;
        return iHashCode3 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FrequencyData(frequencyX=");
        sb.append(this.frequencyX);
        sb.append(", frequencyY=");
        sb.append(this.frequencyY);
        sb.append(", baseKey=");
        sb.append(this.baseKey);
        sb.append(", action=");
        sb.append(this.action);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getAction() {
        return this.action;
    }

    public final String getBaseKey() {
        return this.baseKey;
    }

    public final Integer getFrequencyX() {
        return this.frequencyX;
    }

    public final Integer getFrequencyY() {
        return this.frequencyY;
    }

    public FrequencyData() {
        this(null, null, null, null);
    }

    public FrequencyData(Integer num, Integer num2, String str, String str2) {
        this.frequencyX = num;
        this.frequencyY = num2;
        this.baseKey = str;
        this.action = str2;
    }
}
