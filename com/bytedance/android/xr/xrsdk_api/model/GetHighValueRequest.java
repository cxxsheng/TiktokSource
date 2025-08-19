package com.bytedance.android.xr.xrsdk_api.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class GetHighValueRequest {

    @SerializedName("effect_sdk_version")
    public final String effectSdkVersion;

    private final String component1() {
        return this.effectSdkVersion;
    }

    private Object[] getObjects() {
        return new Object[]{this.effectSdkVersion};
    }

    public final GetHighValueRequest copy(String effectSdkVersion) {
        Intrinsics.checkNotNullParameter(effectSdkVersion, "effectSdkVersion");
        return new GetHighValueRequest(effectSdkVersion);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof GetHighValueRequest) {
            return CheckNpe.checkEqual(((GetHighValueRequest) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("GetHighValueRequest:%s", getObjects());
    }

    public GetHighValueRequest(String effectSdkVersion) {
        Intrinsics.checkNotNullParameter(effectSdkVersion, "effectSdkVersion");
        this.effectSdkVersion = effectSdkVersion;
    }
}
