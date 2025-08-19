package com.bytedance.android.livesdk.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class SpatialAudioHumanOrientation {

    @SerializedName("forward")
    public SpatialOrientation LIZ;

    @SerializedName("right")
    public SpatialOrientation LIZIZ;

    @SerializedName("up")
    public SpatialOrientation LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SpatialAudioHumanOrientation)) {
            return false;
        }
        SpatialAudioHumanOrientation spatialAudioHumanOrientation = (SpatialAudioHumanOrientation) obj;
        return Intrinsics.areEqual(this.LIZ, spatialAudioHumanOrientation.LIZ) && Intrinsics.areEqual(this.LIZIZ, spatialAudioHumanOrientation.LIZIZ) && Intrinsics.areEqual(this.LIZJ, spatialAudioHumanOrientation.LIZJ);
    }

    public final int hashCode() {
        SpatialOrientation spatialOrientation = this.LIZ;
        int iHashCode = (spatialOrientation == null ? 0 : spatialOrientation.hashCode()) * 31;
        SpatialOrientation spatialOrientation2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (spatialOrientation2 == null ? 0 : spatialOrientation2.hashCode())) * 31;
        SpatialOrientation spatialOrientation3 = this.LIZJ;
        return iHashCode2 + (spatialOrientation3 != null ? spatialOrientation3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SpatialAudioHumanOrientation(forward=");
        sb.append(this.LIZ);
        sb.append(", right=");
        sb.append(this.LIZIZ);
        sb.append(", up=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final SpatialOrientation getForward() {
        return this.LIZ;
    }

    public final SpatialOrientation getRight() {
        return this.LIZIZ;
    }

    public final SpatialOrientation getUp() {
        return this.LIZJ;
    }

    public SpatialAudioHumanOrientation() {
        this(new SpatialOrientation(1.0f, 0.0f, 0.0f), new SpatialOrientation(0.0f, 1.0f, 0.0f), new SpatialOrientation(0.0f, 0.0f, 1.0f));
    }

    public SpatialAudioHumanOrientation(SpatialOrientation spatialOrientation, SpatialOrientation spatialOrientation2, SpatialOrientation spatialOrientation3) {
        this.LIZ = spatialOrientation;
        this.LIZIZ = spatialOrientation2;
        this.LIZJ = spatialOrientation3;
    }
}
