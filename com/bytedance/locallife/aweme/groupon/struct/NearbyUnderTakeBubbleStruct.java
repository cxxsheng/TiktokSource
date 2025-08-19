package com.bytedance.locallife.aweme.groupon.struct;

import X.C998860bzV;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class NearbyUnderTakeBubbleStruct implements Serializable {
    public static final C998860bzV Companion = new Object() { // from class: X.0bzV
    };

    @SerializedName("bubble_struct")
    public final String bubbleStruct;

    @SerializedName("bubble_type")
    public final Integer bubbleType;

    @SerializedName("trigger_type")
    public final Integer triggerType;

    public final NearbyUnderTakeBubbleStruct copy(Integer num, Integer num2, String str) {
        return new NearbyUnderTakeBubbleStruct(num, num2, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NearbyUnderTakeBubbleStruct)) {
            return false;
        }
        NearbyUnderTakeBubbleStruct nearbyUnderTakeBubbleStruct = (NearbyUnderTakeBubbleStruct) obj;
        return Intrinsics.areEqual(this.bubbleType, nearbyUnderTakeBubbleStruct.bubbleType) && Intrinsics.areEqual(this.triggerType, nearbyUnderTakeBubbleStruct.triggerType) && Intrinsics.areEqual(this.bubbleStruct, nearbyUnderTakeBubbleStruct.bubbleStruct);
    }

    public int hashCode() {
        Integer num = this.bubbleType;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.triggerType;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str = this.bubbleStruct;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NearbyUnderTakeBubbleStruct(bubbleType=");
        sb.append(this.bubbleType);
        sb.append(", triggerType=");
        sb.append(this.triggerType);
        sb.append(", bubbleStruct=");
        sb.append(this.bubbleStruct);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getBubbleStruct() {
        return this.bubbleStruct;
    }

    public final Integer getBubbleType() {
        return this.bubbleType;
    }

    public final Integer getTriggerType() {
        return this.triggerType;
    }

    public NearbyUnderTakeBubbleStruct() {
        this(null, null, null);
    }

    public NearbyUnderTakeBubbleStruct(Integer num, Integer num2, String str) {
        this.bubbleType = num;
        this.triggerType = num2;
        this.bubbleStruct = str;
    }
}
