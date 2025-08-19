package com.ss.android.ugc.aweme.tools.infini.base.scenario.decoration.clip;

import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class ClipTransformDecoration implements IClipDecoration, Serializable {

    @SerializedName("fit_scale")
    public final float fitScale;

    @SerializedName("function_rotation")
    public final float functionRotation;

    @SerializedName("isMirrorX")
    public final boolean isMirrorX;

    @SerializedName("isMirrorY")
    public final boolean isMirrorY;

    @SerializedName("rotation")
    public final float rotation;

    @SerializedName("scale")
    public final float scale;

    @SerializedName("transX")
    public final float transX;

    @SerializedName("transY")
    public final float transY;

    public final Object[] LIZ() {
        return new Object[]{Float.valueOf(this.transX), Float.valueOf(this.transY), Float.valueOf(this.scale), Float.valueOf(this.fitScale), Boolean.valueOf(this.isMirrorX), Boolean.valueOf(this.isMirrorY), Float.valueOf(this.rotation), Float.valueOf(this.functionRotation)};
    }

    public final ClipTransformDecoration copy(float f, float f2, float f3, float f4, boolean z, boolean z2, float f5, float f6) {
        return new ClipTransformDecoration(f, f2, f3, f4, z, z2, f5, f6);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ClipTransformDecoration) {
            return CheckNpe.checkEqual(((ClipTransformDecoration) obj).LIZ(), LIZ());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(LIZ());
    }

    public String toString() {
        return CheckNpe.toStringFormat("ClipTransformDecoration:%s,%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public final float getFitScale() {
        return this.fitScale;
    }

    public final float getFunctionRotation() {
        return this.functionRotation;
    }

    public final float getRotation() {
        return this.rotation;
    }

    public final float getScale() {
        return this.scale;
    }

    public final float getTransX() {
        return this.transX;
    }

    public final float getTransY() {
        return this.transY;
    }

    public final boolean isMirrorX() {
        return this.isMirrorX;
    }

    public final boolean isMirrorY() {
        return this.isMirrorY;
    }

    public ClipTransformDecoration() {
        this(0.0f, 0.0f, 1.0f, 1.0f, false, false, 0.0f, 0.0f);
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.scenario.decoration.clip.IClipDecoration
    public void applyToClip(NLETrackSlot clip) {
        Intrinsics.checkNotNullParameter(clip, "clip");
        clip.LJJIJL(this.scale);
        clip.LJJIL(this.transX);
        clip.LJJIZ(this.transY);
        clip.LJJJ(0);
        clip.LJJIJIL((this.rotation + this.functionRotation) % 360);
        clip.LJJIIZI(this.isMirrorX);
        clip.LJJIJ(this.isMirrorY);
        clip.setExtra("fit_scale", String.valueOf(this.fitScale));
        clip.setExtra("function_rotation", String.valueOf(this.functionRotation));
    }

    public ClipTransformDecoration(float f, float f2, float f3, float f4, boolean z, boolean z2, float f5, float f6) {
        this.transX = f;
        this.transY = f2;
        this.scale = f3;
        this.fitScale = f4;
        this.isMirrorX = z;
        this.isMirrorY = z2;
        this.rotation = f5;
        this.functionRotation = f6;
    }
}
