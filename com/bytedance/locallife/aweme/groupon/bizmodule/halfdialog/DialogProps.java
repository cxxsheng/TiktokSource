package com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class DialogProps {

    @SerializedName("x_radius")
    public final Integer xRadius;

    @SerializedName("y_offset")
    public final Integer yOffset;

    @SerializedName("y_radius")
    public final Integer yRadius;

    public final DialogProps copy(Integer num, Integer num2, Integer num3) {
        return new DialogProps(num, num2, num3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DialogProps)) {
            return false;
        }
        DialogProps dialogProps = (DialogProps) obj;
        return Intrinsics.areEqual(this.yOffset, dialogProps.yOffset) && Intrinsics.areEqual(this.xRadius, dialogProps.xRadius) && Intrinsics.areEqual(this.yRadius, dialogProps.yRadius);
    }

    public int hashCode() {
        Integer num = this.yOffset;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.xRadius;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.yRadius;
        return iHashCode2 + (num3 != null ? num3.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DialogProps(yOffset=");
        sb.append(this.yOffset);
        sb.append(", xRadius=");
        sb.append(this.xRadius);
        sb.append(", yRadius=");
        sb.append(this.yRadius);
        sb.append(')');
        return StringBuilderCache.release(sb);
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

    public DialogProps() {
        this(null, null, null);
    }

    public DialogProps(Integer num, Integer num2, Integer num3) {
        this.yOffset = num;
        this.xRadius = num2;
        this.yRadius = num3;
    }
}
