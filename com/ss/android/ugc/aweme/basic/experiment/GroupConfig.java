package com.ss.android.ugc.aweme.basic.experiment;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class GroupConfig {

    @SerializedName("diamond_card_height")
    public final Integer cardHeight;

    @SerializedName("group_id")
    public final String groupID;

    @SerializedName("y_offset")
    public final Integer yOffset;

    public final GroupConfig copy(String str, Integer num, Integer num2) {
        return new GroupConfig(str, num, num2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GroupConfig)) {
            return false;
        }
        GroupConfig groupConfig = (GroupConfig) obj;
        return Intrinsics.areEqual(this.groupID, groupConfig.groupID) && Intrinsics.areEqual(this.yOffset, groupConfig.yOffset) && Intrinsics.areEqual(this.cardHeight, groupConfig.cardHeight);
    }

    public int hashCode() {
        String str = this.groupID;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.yOffset;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.cardHeight;
        return iHashCode2 + (num2 != null ? num2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GroupConfig(groupID=");
        sb.append(this.groupID);
        sb.append(", yOffset=");
        sb.append(this.yOffset);
        sb.append(", cardHeight=");
        sb.append(this.cardHeight);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer getCardHeight() {
        return this.cardHeight;
    }

    public final String getGroupID() {
        return this.groupID;
    }

    public final Integer getYOffset() {
        return this.yOffset;
    }

    public GroupConfig() {
        this(null, null, null);
    }

    public GroupConfig(String str, Integer num, Integer num2) {
        this.groupID = str;
        this.yOffset = num;
        this.cardHeight = num2;
    }
}
