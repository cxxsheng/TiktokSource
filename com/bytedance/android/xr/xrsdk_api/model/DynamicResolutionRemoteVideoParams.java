package com.bytedance.android.xr.xrsdk_api.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes45.dex */
public final class DynamicResolutionRemoteVideoParams {

    @SerializedName("height")
    public final int height;

    @SerializedName("width")
    public final int width;

    private Object[] getObjects() {
        return new Object[]{Integer.valueOf(this.width), Integer.valueOf(this.height)};
    }

    public final DynamicResolutionRemoteVideoParams copy(int i, int i2) {
        return new DynamicResolutionRemoteVideoParams(i, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof DynamicResolutionRemoteVideoParams) {
            return CheckNpe.checkEqual(((DynamicResolutionRemoteVideoParams) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("DynamicResolutionRemoteVideoParams:%s,%s", getObjects());
    }

    public final int getHeight() {
        return this.height;
    }

    public final int getWidth() {
        return this.width;
    }

    public DynamicResolutionRemoteVideoParams() {
        this(-1, -1);
    }

    public DynamicResolutionRemoteVideoParams(int i, int i2) {
        this.width = i;
        this.height = i2;
    }
}
