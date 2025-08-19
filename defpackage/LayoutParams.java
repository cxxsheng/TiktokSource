package defpackage;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class LayoutParams implements Serializable {

    @SerializedName("bottom_toBottomOf")
    public final String bottomToBottomOf;

    @SerializedName("fix_dimensionRatio")
    public final boolean fixDimensionRatio;

    @SerializedName("fix_height")
    public final boolean fixHeight;

    @SerializedName("fix_width")
    public final boolean fixWidth;

    @SerializedName("hCenter_toHCenterOf")
    public final String hCenterToHCenterOf;

    @SerializedName("left_toLeftOf")
    public final String leftToLeftOf;

    @SerializedName("right_toRightOf")
    public final String rightToRightOf;

    @SerializedName("top_toTopOf")
    public final String topToTopOf;

    @SerializedName("vCenter_toVCenterOf")
    public final String vCenterToVCenterOf;

    private Object[] getObjects() {
        return new Object[]{this.bottomToBottomOf, Boolean.valueOf(this.fixDimensionRatio), Boolean.valueOf(this.fixHeight), Boolean.valueOf(this.fixWidth), this.hCenterToHCenterOf, this.leftToLeftOf, this.rightToRightOf, this.topToTopOf, this.vCenterToVCenterOf};
    }

    public final LayoutParams copy(String bottomToBottomOf, boolean z, boolean z2, boolean z3, String hCenterToHCenterOf, String leftToLeftOf, String rightToRightOf, String topToTopOf, String vCenterToVCenterOf) {
        Intrinsics.checkNotNullParameter(bottomToBottomOf, "bottomToBottomOf");
        Intrinsics.checkNotNullParameter(hCenterToHCenterOf, "hCenterToHCenterOf");
        Intrinsics.checkNotNullParameter(leftToLeftOf, "leftToLeftOf");
        Intrinsics.checkNotNullParameter(rightToRightOf, "rightToRightOf");
        Intrinsics.checkNotNullParameter(topToTopOf, "topToTopOf");
        Intrinsics.checkNotNullParameter(vCenterToVCenterOf, "vCenterToVCenterOf");
        return new LayoutParams(bottomToBottomOf, z, z2, z3, hCenterToHCenterOf, leftToLeftOf, rightToRightOf, topToTopOf, vCenterToVCenterOf);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof LayoutParams) {
            return CheckNpe.checkEqual(((LayoutParams) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("LayoutParams:%s,%s,%s,%s,%s,%s,%s,%s,%s", getObjects());
    }

    public final String getBottomToBottomOf() {
        return this.bottomToBottomOf;
    }

    public final boolean getFixDimensionRatio() {
        return this.fixDimensionRatio;
    }

    public final boolean getFixHeight() {
        return this.fixHeight;
    }

    public final boolean getFixWidth() {
        return this.fixWidth;
    }

    public final String getHCenterToHCenterOf() {
        return this.hCenterToHCenterOf;
    }

    public final String getLeftToLeftOf() {
        return this.leftToLeftOf;
    }

    public final String getRightToRightOf() {
        return this.rightToRightOf;
    }

    public final String getTopToTopOf() {
        return this.topToTopOf;
    }

    public final String getVCenterToVCenterOf() {
        return this.vCenterToVCenterOf;
    }

    public LayoutParams() {
        this("", false, true, true, "", "", "", "", "");
    }

    public LayoutParams(String bottomToBottomOf, boolean z, boolean z2, boolean z3, String hCenterToHCenterOf, String leftToLeftOf, String rightToRightOf, String topToTopOf, String vCenterToVCenterOf) {
        Intrinsics.checkNotNullParameter(bottomToBottomOf, "bottomToBottomOf");
        Intrinsics.checkNotNullParameter(hCenterToHCenterOf, "hCenterToHCenterOf");
        Intrinsics.checkNotNullParameter(leftToLeftOf, "leftToLeftOf");
        Intrinsics.checkNotNullParameter(rightToRightOf, "rightToRightOf");
        Intrinsics.checkNotNullParameter(topToTopOf, "topToTopOf");
        Intrinsics.checkNotNullParameter(vCenterToVCenterOf, "vCenterToVCenterOf");
        this.bottomToBottomOf = bottomToBottomOf;
        this.fixDimensionRatio = z;
        this.fixHeight = z2;
        this.fixWidth = z3;
        this.hCenterToHCenterOf = hCenterToHCenterOf;
        this.leftToLeftOf = leftToLeftOf;
        this.rightToRightOf = rightToRightOf;
        this.topToTopOf = topToTopOf;
        this.vCenterToVCenterOf = vCenterToVCenterOf;
    }
}
