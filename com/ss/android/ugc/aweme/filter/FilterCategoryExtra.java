package com.ss.android.ugc.aweme.filter;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class FilterCategoryExtra implements Serializable {

    @SerializedName("ab_group")
    public final String abGroup;

    @SerializedName("panel_camera_type")
    public final String cameraFacing;

    private Object[] getObjects() {
        return new Object[]{this.abGroup, this.cameraFacing};
    }

    public final FilterCategoryExtra copy(String abGroup, String cameraFacing) {
        Intrinsics.checkNotNullParameter(abGroup, "abGroup");
        Intrinsics.checkNotNullParameter(cameraFacing, "cameraFacing");
        return new FilterCategoryExtra(abGroup, cameraFacing);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof FilterCategoryExtra) {
            return CheckNpe.checkEqual(((FilterCategoryExtra) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("FilterCategoryExtra:%s,%s", getObjects());
    }

    public final String getAbGroup() {
        return this.abGroup;
    }

    public final String getCameraFacing() {
        return this.cameraFacing;
    }

    public FilterCategoryExtra() {
        this("0", "");
    }

    public FilterCategoryExtra(String abGroup, String cameraFacing) {
        Intrinsics.checkNotNullParameter(abGroup, "abGroup");
        Intrinsics.checkNotNullParameter(cameraFacing, "cameraFacing");
        this.abGroup = abGroup;
        this.cameraFacing = cameraFacing;
    }
}
