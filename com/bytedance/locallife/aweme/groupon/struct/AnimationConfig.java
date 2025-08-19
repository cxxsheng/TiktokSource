package com.bytedance.locallife.aweme.groupon.struct;

import X.C783110Uh0;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes13.dex */
public final class AnimationConfig implements Serializable {
    public static final C783110Uh0 Companion = new Object() { // from class: X.0Uh0
    };

    @SerializedName("container")
    public final int containerAnimType;

    @SerializedName("target")
    public final int targetAnimType;

    @SerializedName("target_scale")
    public final float targetScale;

    private Object[] getObjects() {
        return new Object[]{Integer.valueOf(this.containerAnimType), Integer.valueOf(this.targetAnimType), Float.valueOf(this.targetScale)};
    }

    public final AnimationConfig copy(int i, int i2, float f) {
        return new AnimationConfig(i, i2, f);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof AnimationConfig) {
            return CheckNpe.checkEqual(((AnimationConfig) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("AnimationConfig:%s,%s,%s", getObjects());
    }

    public final int getContainerAnimType() {
        return this.containerAnimType;
    }

    public final int getTargetAnimType() {
        return this.targetAnimType;
    }

    public final float getTargetScale() {
        return this.targetScale;
    }

    public AnimationConfig() {
        this(0, 0, 0.0f);
    }

    public AnimationConfig(int i, int i2, float f) {
        this.containerAnimType = i;
        this.targetAnimType = i2;
        this.targetScale = f;
    }
}
