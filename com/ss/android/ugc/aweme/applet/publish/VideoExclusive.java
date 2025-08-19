package com.ss.android.ugc.aweme.applet.publish;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class VideoExclusive implements Serializable {

    @SerializedName("can_cancel_video_exclusive")
    public final boolean canCancelVideoExclusive;

    @SerializedName("cannot_cancel_video_exclusive_reason")
    public final String canCancelVideoExclusiveReason;

    @SerializedName("type")
    public final int type;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.type), Boolean.valueOf(this.canCancelVideoExclusive), this.canCancelVideoExclusiveReason};
    }

    public final VideoExclusive copy(int i, boolean z, String canCancelVideoExclusiveReason) {
        Intrinsics.checkNotNullParameter(canCancelVideoExclusiveReason, "canCancelVideoExclusiveReason");
        return new VideoExclusive(i, z, canCancelVideoExclusiveReason);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof VideoExclusive) {
            return CheckNpe.checkEqual(((VideoExclusive) obj).LIZ(), LIZ());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(LIZ());
    }

    public String toString() {
        return CheckNpe.toStringFormat("VideoExclusive:%s,%s,%s", LIZ());
    }

    public final boolean getCanCancelVideoExclusive() {
        return this.canCancelVideoExclusive;
    }

    public final String getCanCancelVideoExclusiveReason() {
        return this.canCancelVideoExclusiveReason;
    }

    public final int getType() {
        return this.type;
    }

    public VideoExclusive() {
        this(1, false, "");
    }

    public VideoExclusive(int i, boolean z, String canCancelVideoExclusiveReason) {
        Intrinsics.checkNotNullParameter(canCancelVideoExclusiveReason, "canCancelVideoExclusiveReason");
        this.type = i;
        this.canCancelVideoExclusive = z;
        this.canCancelVideoExclusiveReason = canCancelVideoExclusiveReason;
    }
}
