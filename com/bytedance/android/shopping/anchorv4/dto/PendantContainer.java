package com.bytedance.android.shopping.anchorv4.dto;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class PendantContainer implements Serializable {

    @SerializedName("left_bottom")
    public final List<LynxElement> leftBottom;

    @SerializedName("right_bottom")
    public final List<LynxElement> rightBottom;

    @SerializedName("top_left")
    public final List<LynxElement> topLeft;

    @SerializedName("top_right")
    public final List<LynxElement> topRight;

    public final PendantContainer copy(List<LynxElement> list, List<LynxElement> list2, List<LynxElement> list3, List<LynxElement> list4) {
        return new PendantContainer(list, list2, list3, list4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PendantContainer)) {
            return false;
        }
        PendantContainer pendantContainer = (PendantContainer) obj;
        return Intrinsics.areEqual(this.leftBottom, pendantContainer.leftBottom) && Intrinsics.areEqual(this.rightBottom, pendantContainer.rightBottom) && Intrinsics.areEqual(this.topRight, pendantContainer.topRight) && Intrinsics.areEqual(this.topLeft, pendantContainer.topLeft);
    }

    public int hashCode() {
        List<LynxElement> list = this.leftBottom;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<LynxElement> list2 = this.rightBottom;
        int iHashCode2 = (iHashCode + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<LynxElement> list3 = this.topRight;
        int iHashCode3 = (iHashCode2 + (list3 == null ? 0 : list3.hashCode())) * 31;
        List<LynxElement> list4 = this.topLeft;
        return iHashCode3 + (list4 != null ? list4.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PendantContainer(leftBottom=");
        sb.append(this.leftBottom);
        sb.append(", rightBottom=");
        sb.append(this.rightBottom);
        sb.append(", topRight=");
        sb.append(this.topRight);
        sb.append(", topLeft=");
        sb.append(this.topLeft);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<LynxElement> getLeftBottom() {
        return this.leftBottom;
    }

    public final List<LynxElement> getRightBottom() {
        return this.rightBottom;
    }

    public final List<LynxElement> getTopLeft() {
        return this.topLeft;
    }

    public final List<LynxElement> getTopRight() {
        return this.topRight;
    }

    public PendantContainer() {
        this(null, null, null, null);
    }

    public PendantContainer(List<LynxElement> list, List<LynxElement> list2, List<LynxElement> list3, List<LynxElement> list4) {
        this.leftBottom = list;
        this.rightBottom = list2;
        this.topRight = list3;
        this.topLeft = list4;
    }
}
