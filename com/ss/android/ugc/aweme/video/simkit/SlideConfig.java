package com.ss.android.ugc.aweme.video.simkit;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes37.dex */
public final class SlideConfig {

    @SerializedName("fling_max_duration")
    public final long flingMaxDuration;

    @SerializedName("fling_min_distance")
    public final float flingMinDistance;

    @SerializedName("fling_min_velocity")
    public final int flingMinVelocity;

    @SerializedName("next_slide_distance")
    public final float nextSlideDistance;

    @SerializedName("pre_slide_distance")
    public final float preSlideDistance;

    private Object[] getObjects() {
        return new Object[]{Long.valueOf(this.flingMaxDuration), Float.valueOf(this.flingMinDistance), Integer.valueOf(this.flingMinVelocity), Float.valueOf(this.nextSlideDistance), Float.valueOf(this.preSlideDistance)};
    }

    public final SlideConfig copy(long j, float f, int i, float f2, float f3) {
        return new SlideConfig(j, f, i, f2, f3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof SlideConfig) {
            return CheckNpe.checkEqual(((SlideConfig) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("SlideConfig:%s,%s,%s,%s,%s", getObjects());
    }

    public final long getFlingMaxDuration() {
        return this.flingMaxDuration;
    }

    public final float getFlingMinDistance() {
        return this.flingMinDistance;
    }

    public final int getFlingMinVelocity() {
        return this.flingMinVelocity;
    }

    public final float getNextSlideDistance() {
        return this.nextSlideDistance;
    }

    public final float getPreSlideDistance() {
        return this.preSlideDistance;
    }

    public SlideConfig() {
        this(-1L, -1.0f, -1, -1.0f, -1.0f);
    }

    public SlideConfig(long j, float f, int i, float f2, float f3) {
        this.flingMaxDuration = j;
        this.flingMinDistance = f;
        this.flingMinVelocity = i;
        this.nextSlideDistance = f2;
        this.preSlideDistance = f3;
    }
}
