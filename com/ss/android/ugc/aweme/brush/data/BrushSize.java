package com.ss.android.ugc.aweme.brush.data;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes24.dex */
public final class BrushSize {

    @SerializedName("disable_color_panel")
    public final boolean disableColorPanel;

    @SerializedName("is_circle_test")
    public final boolean isCircle;

    @SerializedName("max_brush_size")
    public final int maxBrushSize;

    @SerializedName("min_brush_size")
    public final int minBrushSize;

    @SerializedName("only_available_in_pictures")
    public final boolean onlyUseInPicture;

    private Object[] getObjects() {
        return new Object[]{Integer.valueOf(this.maxBrushSize), Integer.valueOf(this.minBrushSize), Boolean.valueOf(this.onlyUseInPicture), Boolean.valueOf(this.disableColorPanel), Boolean.valueOf(this.isCircle)};
    }

    public final BrushSize copy(int i, int i2, boolean z, boolean z2, boolean z3) {
        return new BrushSize(i, i2, z, z2, z3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof BrushSize) {
            return CheckNpe.checkEqual(((BrushSize) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("BrushSize:%s,%s,%s,%s,%s", getObjects());
    }

    public final boolean getDisableColorPanel() {
        return this.disableColorPanel;
    }

    public final int getMaxBrushSize() {
        return this.maxBrushSize;
    }

    public final int getMinBrushSize() {
        return this.minBrushSize;
    }

    public final boolean getOnlyUseInPicture() {
        return this.onlyUseInPicture;
    }

    public final boolean isCircle() {
        return this.isCircle;
    }

    public BrushSize(int i, int i2, boolean z, boolean z2, boolean z3) {
        this.maxBrushSize = i;
        this.minBrushSize = i2;
        this.onlyUseInPicture = z;
        this.disableColorPanel = z2;
        this.isCircle = z3;
    }
}
