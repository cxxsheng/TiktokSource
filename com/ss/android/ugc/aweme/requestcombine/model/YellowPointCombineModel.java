package com.ss.android.ugc.aweme.requestcombine.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.profile.model.YellowPointResponse;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class YellowPointCombineModel extends BaseCombineMode {

    @SerializedName("body")
    public YellowPointResponse yellowPoint;

    private Object[] getObjects() {
        return new Object[]{this.yellowPoint};
    }

    public final YellowPointCombineModel copy(YellowPointResponse yellowPoint) {
        Intrinsics.checkNotNullParameter(yellowPoint, "yellowPoint");
        return new YellowPointCombineModel(yellowPoint);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof YellowPointCombineModel) {
            return CheckNpe.checkEqual(((YellowPointCombineModel) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("YellowPointCombineModel:%s", getObjects());
    }

    public final YellowPointResponse getYellowPoint() {
        return this.yellowPoint;
    }

    public final void setYellowPoint(YellowPointResponse yellowPointResponse) {
        Intrinsics.checkNotNullParameter(yellowPointResponse, "<set-?>");
        this.yellowPoint = yellowPointResponse;
    }

    public YellowPointCombineModel(YellowPointResponse yellowPoint) {
        Intrinsics.checkNotNullParameter(yellowPoint, "yellowPoint");
        this.yellowPoint = yellowPoint;
    }
}
