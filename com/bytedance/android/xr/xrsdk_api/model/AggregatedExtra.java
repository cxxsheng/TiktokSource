package com.bytedance.android.xr.xrsdk_api.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class AggregatedExtra {

    @SerializedName("err_info")
    public AggregatedError errorInfo;

    private Object[] getObjects() {
        return new Object[]{this.errorInfo};
    }

    public final AggregatedExtra copy(AggregatedError errorInfo) {
        Intrinsics.checkNotNullParameter(errorInfo, "errorInfo");
        return new AggregatedExtra(errorInfo);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof AggregatedExtra) {
            return CheckNpe.checkEqual(((AggregatedExtra) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("AggregatedExtra:%s", getObjects());
    }

    public final AggregatedError getErrorInfo() {
        return this.errorInfo;
    }

    public AggregatedExtra() {
        this(new AggregatedError());
    }

    public final void setErrorInfo(AggregatedError aggregatedError) {
        Intrinsics.checkNotNullParameter(aggregatedError, "<set-?>");
        this.errorInfo = aggregatedError;
    }

    public AggregatedExtra(AggregatedError errorInfo) {
        Intrinsics.checkNotNullParameter(errorInfo, "errorInfo");
        this.errorInfo = errorInfo;
    }
}
