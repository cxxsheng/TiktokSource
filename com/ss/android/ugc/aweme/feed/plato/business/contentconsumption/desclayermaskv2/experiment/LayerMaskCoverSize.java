package com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.desclayermaskv2.experiment;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes17.dex */
public final class LayerMaskCoverSize {

    @SerializedName("height")
    public final int height;

    @SerializedName("width")
    public final int width;

    private Object[] getObjects() {
        return new Object[]{Integer.valueOf(this.width), Integer.valueOf(this.height)};
    }

    public final LayerMaskCoverSize copy(int i, int i2) {
        return new LayerMaskCoverSize(i, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof LayerMaskCoverSize) {
            return CheckNpe.checkEqual(((LayerMaskCoverSize) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("LayerMaskCoverSize:%s,%s", getObjects());
    }

    public final int getHeight() {
        return this.height;
    }

    public final int getWidth() {
        return this.width;
    }

    public LayerMaskCoverSize() {
        this(1, 1);
    }

    public LayerMaskCoverSize(int i, int i2) {
        this.width = i;
        this.height = i2;
    }
}
