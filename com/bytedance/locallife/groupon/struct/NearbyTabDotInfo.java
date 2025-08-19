package com.bytedance.locallife.groupon.struct;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class NearbyTabDotInfo {

    @SerializedName("dot_attribute")
    public int dotAttribute;

    @SerializedName("dot_scene")
    public int dotScene;

    @SerializedName("dot_text")
    public String dotText;

    @SerializedName("dot_type")
    public int dotType;

    @SerializedName("frequence_duration")
    public final long freDuration;

    @SerializedName("frequence_key")
    public final String freKey;

    @SerializedName("log_extra")
    public final String logExtra;

    @SerializedName("nearby_general_bubble")
    public GrouponGeneralBubbleStruct nearbyGeneralBubble;

    @SerializedName("need_clear_when_user_change")
    public boolean needClearWhenUserChange;

    public final NearbyTabDotInfo copy(int i, String str, int i2, String str2, long j, String str3, int i3, boolean z, GrouponGeneralBubbleStruct grouponGeneralBubbleStruct) {
        return new NearbyTabDotInfo(i, str, i2, str2, j, str3, i3, z, grouponGeneralBubbleStruct);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NearbyTabDotInfo)) {
            return false;
        }
        NearbyTabDotInfo nearbyTabDotInfo = (NearbyTabDotInfo) obj;
        return this.dotType == nearbyTabDotInfo.dotType && Intrinsics.areEqual(this.dotText, nearbyTabDotInfo.dotText) && this.dotScene == nearbyTabDotInfo.dotScene && Intrinsics.areEqual(this.freKey, nearbyTabDotInfo.freKey) && this.freDuration == nearbyTabDotInfo.freDuration && Intrinsics.areEqual(this.logExtra, nearbyTabDotInfo.logExtra) && this.dotAttribute == nearbyTabDotInfo.dotAttribute && this.needClearWhenUserChange == nearbyTabDotInfo.needClearWhenUserChange && Intrinsics.areEqual(this.nearbyGeneralBubble, nearbyTabDotInfo.nearbyGeneralBubble);
    }

    public int hashCode() {
        int i = this.dotType * 31;
        String str = this.dotText;
        int iHashCode = (((i + (str == null ? 0 : str.hashCode())) * 31) + this.dotScene) * 31;
        String str2 = this.freKey;
        int iHashCode2 = str2 == null ? 0 : str2.hashCode();
        long j = this.freDuration;
        int i2 = (((iHashCode + iHashCode2) * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        String str3 = this.logExtra;
        int iHashCode3 = (((((i2 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.dotAttribute) * 31) + (this.needClearWhenUserChange ? 1231 : 1237)) * 31;
        GrouponGeneralBubbleStruct grouponGeneralBubbleStruct = this.nearbyGeneralBubble;
        return iHashCode3 + (grouponGeneralBubbleStruct != null ? grouponGeneralBubbleStruct.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NearbyTabDotInfo(dotType=");
        sb.append(this.dotType);
        sb.append(", dotText=");
        sb.append(this.dotText);
        sb.append(", dotScene=");
        sb.append(this.dotScene);
        sb.append(", freKey=");
        sb.append(this.freKey);
        sb.append(", freDuration=");
        sb.append(this.freDuration);
        sb.append(", logExtra=");
        sb.append(this.logExtra);
        sb.append(", dotAttribute=");
        sb.append(this.dotAttribute);
        sb.append(", needClearWhenUserChange=");
        sb.append(this.needClearWhenUserChange);
        sb.append(", nearbyGeneralBubble=");
        sb.append(this.nearbyGeneralBubble);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int getDotAttribute() {
        return this.dotAttribute;
    }

    public final int getDotScene() {
        return this.dotScene;
    }

    public final String getDotText() {
        return this.dotText;
    }

    public final int getDotType() {
        return this.dotType;
    }

    public final long getFreDuration() {
        return this.freDuration;
    }

    public final String getFreKey() {
        return this.freKey;
    }

    public final String getLogExtra() {
        return this.logExtra;
    }

    public final GrouponGeneralBubbleStruct getNearbyGeneralBubble() {
        return this.nearbyGeneralBubble;
    }

    public final boolean getNeedClearWhenUserChange() {
        return this.needClearWhenUserChange;
    }

    public NearbyTabDotInfo() {
        this(0, null, 0, "", Long.MAX_VALUE, null, 0, false, null);
    }

    public final void setDotAttribute(int i) {
        this.dotAttribute = i;
    }

    public final void setDotScene(int i) {
        this.dotScene = i;
    }

    public final void setDotText(String str) {
        this.dotText = str;
    }

    public final void setDotType(int i) {
        this.dotType = i;
    }

    public final void setNearbyGeneralBubble(GrouponGeneralBubbleStruct grouponGeneralBubbleStruct) {
        this.nearbyGeneralBubble = grouponGeneralBubbleStruct;
    }

    public final void setNeedClearWhenUserChange(boolean z) {
        this.needClearWhenUserChange = z;
    }

    public NearbyTabDotInfo(int i, String str, int i2, String str2, long j, String str3, int i3, boolean z, GrouponGeneralBubbleStruct grouponGeneralBubbleStruct) {
        this.dotType = i;
        this.dotText = str;
        this.dotScene = i2;
        this.freKey = str2;
        this.freDuration = j;
        this.logExtra = str3;
        this.dotAttribute = i3;
        this.needClearWhenUserChange = z;
        this.nearbyGeneralBubble = grouponGeneralBubbleStruct;
    }
}
