package com.bytedane.aweme.map.api.data;

import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class AnimationStyle {
    public long duration;
    public float from;
    public Interpolator interpolator;
    public float to;
    public int type;

    private Object[] getObjects() {
        return new Object[]{Integer.valueOf(this.type), Float.valueOf(this.from), Float.valueOf(this.to), Long.valueOf(this.duration), this.interpolator};
    }

    public final AnimationStyle copy(int i, float f, float f2, long j, Interpolator interpolator) {
        Intrinsics.checkNotNullParameter(interpolator, "interpolator");
        return new AnimationStyle(i, f, f2, j, interpolator);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof AnimationStyle) {
            return CheckNpe.checkEqual(((AnimationStyle) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("AnimationStyle:%s,%s,%s,%s,%s", getObjects());
    }

    public final long getDuration() {
        return this.duration;
    }

    public final float getFrom() {
        return this.from;
    }

    public final Interpolator getInterpolator() {
        return this.interpolator;
    }

    public final float getTo() {
        return this.to;
    }

    public final int getType() {
        return this.type;
    }

    public AnimationStyle() {
        this(0, 1.0f, 1.0f, 250L, new LinearInterpolator());
    }

    public final void setDuration(long j) {
        this.duration = j;
    }

    public final void setFrom(float f) {
        this.from = f;
    }

    public final void setTo(float f) {
        this.to = f;
    }

    public final void setType(int i) {
        this.type = i;
    }

    public final void setInterpolator(Interpolator interpolator) {
        Intrinsics.checkNotNullParameter(interpolator, "<set-?>");
        this.interpolator = interpolator;
    }

    public AnimationStyle(int i, float f, float f2, long j, Interpolator interpolator) {
        Intrinsics.checkNotNullParameter(interpolator, "interpolator");
        this.type = i;
        this.from = f;
        this.to = f2;
        this.duration = j;
        this.interpolator = interpolator;
    }
}
