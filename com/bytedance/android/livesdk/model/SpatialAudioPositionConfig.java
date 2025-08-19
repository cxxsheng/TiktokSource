package com.bytedance.android.livesdk.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class SpatialAudioPositionConfig {

    @SerializedName("Orientation")
    public SpatialAudioHumanOrientation LIZ;

    @SerializedName("position")
    public SpatialPosition LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SpatialAudioPositionConfig)) {
            return false;
        }
        SpatialAudioPositionConfig spatialAudioPositionConfig = (SpatialAudioPositionConfig) obj;
        return Intrinsics.areEqual(this.LIZ, spatialAudioPositionConfig.LIZ) && Intrinsics.areEqual(this.LIZIZ, spatialAudioPositionConfig.LIZIZ);
    }

    public final int hashCode() {
        SpatialAudioHumanOrientation spatialAudioHumanOrientation = this.LIZ;
        int iHashCode = (spatialAudioHumanOrientation == null ? 0 : spatialAudioHumanOrientation.hashCode()) * 31;
        SpatialPosition spatialPosition = this.LIZIZ;
        return iHashCode + (spatialPosition != null ? spatialPosition.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SpatialAudioPositionConfig(orientation=");
        sb.append(this.LIZ);
        sb.append(", position=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final SpatialAudioHumanOrientation getOrientation() {
        return this.LIZ;
    }

    public final SpatialPosition getPosition() {
        return this.LIZIZ;
    }

    public SpatialAudioPositionConfig() {
        this(null, null);
    }

    public SpatialAudioPositionConfig(SpatialAudioHumanOrientation spatialAudioHumanOrientation, SpatialPosition spatialPosition) {
        this.LIZ = spatialAudioHumanOrientation;
        this.LIZIZ = spatialPosition;
    }
}
