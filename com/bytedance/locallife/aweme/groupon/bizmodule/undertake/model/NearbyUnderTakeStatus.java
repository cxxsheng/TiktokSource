package com.bytedance.locallife.aweme.groupon.bizmodule.undertake.model;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class NearbyUnderTakeStatus {
    public NearbyUndertakeState state;
    public NearbyUnderTakeType type;

    private Object[] getObjects() {
        return new Object[]{this.state, this.type};
    }

    public final NearbyUnderTakeStatus copy(NearbyUndertakeState state, NearbyUnderTakeType type) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(type, "type");
        return new NearbyUnderTakeStatus(state, type);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof NearbyUnderTakeStatus) {
            return CheckNpe.checkEqual(((NearbyUnderTakeStatus) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("NearbyUnderTakeStatus:%s,%s", getObjects());
    }

    public final NearbyUndertakeState getState() {
        return this.state;
    }

    public final NearbyUnderTakeType getType() {
        return this.type;
    }

    public final void setState(NearbyUndertakeState nearbyUndertakeState) {
        Intrinsics.checkNotNullParameter(nearbyUndertakeState, "<set-?>");
        this.state = nearbyUndertakeState;
    }

    public final void setType(NearbyUnderTakeType nearbyUnderTakeType) {
        Intrinsics.checkNotNullParameter(nearbyUnderTakeType, "<set-?>");
        this.type = nearbyUnderTakeType;
    }

    public NearbyUnderTakeStatus(NearbyUndertakeState state, NearbyUnderTakeType type) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(type, "type");
        this.state = state;
        this.type = type;
    }
}
