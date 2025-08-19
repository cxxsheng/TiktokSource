package com.bytedance.locallife.groupon.struct;

import X.C783100Ugz;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes13.dex */
public final class AnimationConfig implements Serializable {
    public static final C783100Ugz Companion = new Object() { // from class: X.0Ugz
    };

    @SerializedName("container")
    public final int containerAnimType;

    @SerializedName("target")
    public final int targetAnimType;

    private Object[] getObjects() {
        return new Object[]{Integer.valueOf(this.containerAnimType), Integer.valueOf(this.targetAnimType)};
    }

    public final AnimationConfig copy(int i, int i2) {
        return new AnimationConfig(i, i2);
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
        return CheckNpe.toStringFormat("AnimationConfig:%s,%s", getObjects());
    }

    public final int getContainerAnimType() {
        return this.containerAnimType;
    }

    public final int getTargetAnimType() {
        return this.targetAnimType;
    }

    public AnimationConfig() {
        this(0, 0);
    }

    public AnimationConfig(int i, int i2) {
        this.containerAnimType = i;
        this.targetAnimType = i2;
    }
}
