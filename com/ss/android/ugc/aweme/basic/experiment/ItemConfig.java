package com.ss.android.ugc.aweme.basic.experiment;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class ItemConfig {

    @SerializedName("group_id")
    public final String grouponId;

    @SerializedName("x_radius")
    public final Integer xRadius;

    @SerializedName("y_offset")
    public final Integer yOffset;

    @SerializedName("y_radius")
    public final Integer yRadius;

    public final ItemConfig copy(String str, Integer num, Integer num2, Integer num3) {
        return new ItemConfig(str, num, num2, num3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ItemConfig)) {
            return false;
        }
        ItemConfig itemConfig = (ItemConfig) obj;
        return Intrinsics.areEqual(this.grouponId, itemConfig.grouponId) && Intrinsics.areEqual(this.yOffset, itemConfig.yOffset) && Intrinsics.areEqual(this.xRadius, itemConfig.xRadius) && Intrinsics.areEqual(this.yRadius, itemConfig.yRadius);
    }

    public int hashCode() {
        String str = this.grouponId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.yOffset;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.xRadius;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.yRadius;
        return iHashCode3 + (num3 != null ? num3.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ItemConfig(grouponId=");
        sb.append(this.grouponId);
        sb.append(", yOffset=");
        sb.append(this.yOffset);
        sb.append(", xRadius=");
        sb.append(this.xRadius);
        sb.append(", yRadius=");
        sb.append(this.yRadius);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getGrouponId() {
        return this.grouponId;
    }

    public final Integer getXRadius() {
        return this.xRadius;
    }

    public final Integer getYOffset() {
        return this.yOffset;
    }

    public final Integer getYRadius() {
        return this.yRadius;
    }

    public ItemConfig() {
        this("", 15, 8, 8);
    }

    public ItemConfig(String str, Integer num, Integer num2, Integer num3) {
        this.grouponId = str;
        this.yOffset = num;
        this.xRadius = num2;
        this.yRadius = num3;
    }
}
