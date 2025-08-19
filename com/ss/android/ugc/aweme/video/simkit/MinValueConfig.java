package com.ss.android.ugc.aweme.video.simkit;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes37.dex */
public final class MinValueConfig {

    @SerializedName("fling_max_duration")
    public final boolean flingMaxDuration;

    @SerializedName("fling_min_distance")
    public final boolean flingMinDistance;

    @SerializedName("fling_min_velocity")
    public final boolean flingMinVelocity;

    @SerializedName("next_slide_distance")
    public final boolean nextSlideDistance;

    @SerializedName("pre_slide_distance")
    public final boolean preSlideDistance;

    private Object[] getObjects() {
        return new Object[]{Boolean.valueOf(this.flingMaxDuration), Boolean.valueOf(this.flingMinDistance), Boolean.valueOf(this.flingMinVelocity), Boolean.valueOf(this.nextSlideDistance), Boolean.valueOf(this.preSlideDistance)};
    }

    public final MinValueConfig copy(boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        return new MinValueConfig(z, z2, z3, z4, z5);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof MinValueConfig) {
            return CheckNpe.checkEqual(((MinValueConfig) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("MinValueConfig:%s,%s,%s,%s,%s", getObjects());
    }

    public final boolean getFlingMaxDuration() {
        return this.flingMaxDuration;
    }

    public final boolean getFlingMinDistance() {
        return this.flingMinDistance;
    }

    public final boolean getFlingMinVelocity() {
        return this.flingMinVelocity;
    }

    public final boolean getNextSlideDistance() {
        return this.nextSlideDistance;
    }

    public final boolean getPreSlideDistance() {
        return this.preSlideDistance;
    }

    public MinValueConfig() {
        this(false, false, false, false, false);
    }

    public MinValueConfig(boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        this.flingMaxDuration = z;
        this.flingMinDistance = z2;
        this.flingMinVelocity = z3;
        this.nextSlideDistance = z4;
        this.preSlideDistance = z5;
    }
}
