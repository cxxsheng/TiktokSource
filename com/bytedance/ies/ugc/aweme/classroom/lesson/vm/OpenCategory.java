package com.bytedance.ies.ugc.aweme.classroom.lesson.vm;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class OpenCategory implements Serializable {
    public final OrientationType fromOrientation;
    public final boolean open;
    public final boolean prepared;
    public final long time;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.open), Boolean.valueOf(this.prepared), this.fromOrientation, Long.valueOf(this.time)};
    }

    public final OpenCategory copy(boolean z, boolean z2, OrientationType fromOrientation, long j) {
        Intrinsics.checkNotNullParameter(fromOrientation, "fromOrientation");
        return new OpenCategory(z, z2, fromOrientation, j);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof OpenCategory) {
            return CheckNpe.checkEqual(((OpenCategory) obj).LIZ(), LIZ());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(LIZ());
    }

    public String toString() {
        return CheckNpe.toStringFormat("OpenCategory:%s,%s,%s,%s", LIZ());
    }

    public final OrientationType getFromOrientation() {
        return this.fromOrientation;
    }

    public final boolean getOpen() {
        return this.open;
    }

    public final boolean getPrepared() {
        return this.prepared;
    }

    public final long getTime() {
        return this.time;
    }

    public OpenCategory(boolean z, boolean z2, OrientationType fromOrientation, long j) {
        Intrinsics.checkNotNullParameter(fromOrientation, "fromOrientation");
        this.open = z;
        this.prepared = z2;
        this.fromOrientation = fromOrientation;
        this.time = j;
    }
}
