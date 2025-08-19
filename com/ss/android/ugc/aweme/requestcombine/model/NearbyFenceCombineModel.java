package com.ss.android.ugc.aweme.requestcombine.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.fence.NearbyFenceResponse;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class NearbyFenceCombineModel extends BaseCombineMode {

    @SerializedName("body")
    public NearbyFenceResponse nearbyFence;

    private Object[] getObjects() {
        return new Object[]{this.nearbyFence};
    }

    public final NearbyFenceCombineModel copy(NearbyFenceResponse nearbyFence) {
        Intrinsics.checkNotNullParameter(nearbyFence, "nearbyFence");
        return new NearbyFenceCombineModel(nearbyFence);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof NearbyFenceCombineModel) {
            return CheckNpe.checkEqual(((NearbyFenceCombineModel) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("NearbyFenceCombineModel:%s", getObjects());
    }

    public final NearbyFenceResponse getNearbyFence() {
        return this.nearbyFence;
    }

    public final void setNearbyFence(NearbyFenceResponse nearbyFenceResponse) {
        Intrinsics.checkNotNullParameter(nearbyFenceResponse, "<set-?>");
        this.nearbyFence = nearbyFenceResponse;
    }

    public NearbyFenceCombineModel(NearbyFenceResponse nearbyFence) {
        Intrinsics.checkNotNullParameter(nearbyFence, "nearbyFence");
        this.nearbyFence = nearbyFence;
    }
}
