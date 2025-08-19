package com.ss.android.ugc.aweme.setting;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes17.dex */
public final class TakePhotoAnimationSettingsModel {

    @SerializedName("time")
    public final long animationDuring;

    @SerializedName("scale")
    public final float animationScale;

    private Object[] getObjects() {
        return new Object[]{Long.valueOf(this.animationDuring), Float.valueOf(this.animationScale)};
    }

    public final TakePhotoAnimationSettingsModel copy(long j, float f) {
        return new TakePhotoAnimationSettingsModel(j, f);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof TakePhotoAnimationSettingsModel) {
            return CheckNpe.checkEqual(((TakePhotoAnimationSettingsModel) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("TakePhotoAnimationSettingsModel:%s,%s", getObjects());
    }

    public final long getAnimationDuring() {
        return this.animationDuring;
    }

    public final float getAnimationScale() {
        return this.animationScale;
    }

    public TakePhotoAnimationSettingsModel() {
        this(80L, 0.9f);
    }

    public TakePhotoAnimationSettingsModel(long j, float f) {
        this.animationDuring = j;
        this.animationScale = f;
    }
}
