package com.bytedance.ies.ugc.aweme.dito.data;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class ChildViewStick implements Serializable {

    @SerializedName("isStick")
    public final boolean isStick;

    @SerializedName("stickNodeContainerId")
    public final String stickNodeContainerId;

    @SerializedName("stickNodeId")
    public final String stickNodeId;

    @SerializedName("stickUntilComponentId")
    public final String stickUntilComponentId;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.isStick), this.stickNodeId, this.stickNodeContainerId, this.stickUntilComponentId};
    }

    public final ChildViewStick copy(boolean z, String stickNodeId, String stickNodeContainerId, String stickUntilComponentId) {
        Intrinsics.checkNotNullParameter(stickNodeId, "stickNodeId");
        Intrinsics.checkNotNullParameter(stickNodeContainerId, "stickNodeContainerId");
        Intrinsics.checkNotNullParameter(stickUntilComponentId, "stickUntilComponentId");
        return new ChildViewStick(z, stickNodeId, stickNodeContainerId, stickUntilComponentId);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ChildViewStick) {
            return CheckNpe.checkEqual(((ChildViewStick) obj).LIZ(), LIZ());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(LIZ());
    }

    public String toString() {
        return CheckNpe.toStringFormat("ChildViewStick:%s,%s,%s,%s", LIZ());
    }

    public final String getStickNodeContainerId() {
        return this.stickNodeContainerId;
    }

    public final String getStickNodeId() {
        return this.stickNodeId;
    }

    public final String getStickUntilComponentId() {
        return this.stickUntilComponentId;
    }

    public final boolean isStick() {
        return this.isStick;
    }

    public ChildViewStick(boolean z, String stickNodeId, String stickNodeContainerId, String stickUntilComponentId) {
        Intrinsics.checkNotNullParameter(stickNodeId, "stickNodeId");
        Intrinsics.checkNotNullParameter(stickNodeContainerId, "stickNodeContainerId");
        Intrinsics.checkNotNullParameter(stickUntilComponentId, "stickUntilComponentId");
        this.isStick = z;
        this.stickNodeId = stickNodeId;
        this.stickNodeContainerId = stickNodeContainerId;
        this.stickUntilComponentId = stickUntilComponentId;
    }
}
