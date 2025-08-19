package com.ss.android.ugc.aweme.tools.infini.base.scenario.decoration.clip;

import X.C714040Rst;
import com.bytedance.ies.nle.editor_jni.NLEPreMvp;
import com.bytedance.ies.nle.editor_jni.NLESegmentPreMvp;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class ClipPreMvpDecoration implements IClipDecoration, Serializable {

    @SerializedName("has_pip_resource")
    public final boolean hasPipResource;

    @SerializedName("pip_height")
    public final long pipHeight;

    @SerializedName("pip_relative_height")
    public final float pipRelativeHeight;

    @SerializedName("pip_relative_width")
    public final float pipRelativeWidth;

    @SerializedName("pip_resource_ratio")
    public final float pipResourceRatio;

    @SerializedName("pip_resource_rotation")
    public final float pipResourceRotation;

    @SerializedName("pip_resource_scale")
    public final float pipResourceScale;

    @SerializedName("pip_resource_trans_x")
    public final float pipResourceTransX;

    @SerializedName("pip_resource_trans_y")
    public final float pipResourceTransY;

    @SerializedName("pip_width")
    public final long pipWidth;

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.pipWidth), Long.valueOf(this.pipHeight), Float.valueOf(this.pipRelativeWidth), Float.valueOf(this.pipRelativeHeight), Float.valueOf(this.pipResourceRatio), Float.valueOf(this.pipResourceRotation), Float.valueOf(this.pipResourceScale), Float.valueOf(this.pipResourceTransX), Float.valueOf(this.pipResourceTransY), Boolean.valueOf(this.hasPipResource)};
    }

    public final ClipPreMvpDecoration copy(long j, long j2, float f, float f2, float f3, float f4, float f5, float f6, float f7, boolean z) {
        return new ClipPreMvpDecoration(j, j2, f, f2, f3, f4, f5, f6, f7, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ClipPreMvpDecoration) {
            return CheckNpe.checkEqual(((ClipPreMvpDecoration) obj).LIZ(), LIZ());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(LIZ());
    }

    public String toString() {
        return CheckNpe.toStringFormat("ClipPreMvpDecoration:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public final boolean getHasPipResource() {
        return this.hasPipResource;
    }

    public final long getPipHeight() {
        return this.pipHeight;
    }

    public final float getPipRelativeHeight() {
        return this.pipRelativeHeight;
    }

    public final float getPipRelativeWidth() {
        return this.pipRelativeWidth;
    }

    public final float getPipResourceRatio() {
        return this.pipResourceRatio;
    }

    public final float getPipResourceRotation() {
        return this.pipResourceRotation;
    }

    public final float getPipResourceScale() {
        return this.pipResourceScale;
    }

    public final float getPipResourceTransX() {
        return this.pipResourceTransX;
    }

    public final float getPipResourceTransY() {
        return this.pipResourceTransY;
    }

    public final long getPipWidth() {
        return this.pipWidth;
    }

    public final boolean hasPreMvp() {
        return this.hasPipResource;
    }

    public ClipPreMvpDecoration() {
        this(0L, 0L, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, false);
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.scenario.decoration.clip.IClipDecoration
    public void applyToClip(NLETrackSlot clip) {
        NLESegmentPreMvp nLESegmentPreMvpLJJJI;
        NLESegmentPreMvp nLESegmentPreMvpLJJJI2;
        NLESegmentPreMvp nLESegmentPreMvpLJJJI3;
        NLESegmentPreMvp nLESegmentPreMvpLJJJI4;
        NLESegmentPreMvp nLESegmentPreMvpLJJJI5;
        Intrinsics.checkNotNullParameter(clip, "clip");
        clip.LJLILLLLZI(this.pipWidth);
        clip.LJL(this.pipHeight);
        clip.LJJIJIIJIL(this.pipRelativeWidth);
        clip.LJJIJIIJI(this.pipRelativeHeight);
        NLEPreMvp nLEPreMvpLJJLIIIJL = clip.LJJLIIIJL();
        if (nLEPreMvpLJJLIIIJL != null && (nLESegmentPreMvpLJJJI5 = nLEPreMvpLJJLIIIJL.LJJJI()) != null) {
            nLESegmentPreMvpLJJJI5.LJFF(C714040Rst.LIZ(this.pipResourceTransX) / 2.0f);
        }
        NLEPreMvp nLEPreMvpLJJLIIIJL2 = clip.LJJLIIIJL();
        if (nLEPreMvpLJJLIIIJL2 != null && (nLESegmentPreMvpLJJJI4 = nLEPreMvpLJJLIIIJL2.LJJJI()) != null) {
            nLESegmentPreMvpLJJJI4.LJI(-(C714040Rst.LIZIZ(this.pipResourceTransY) / 2.0f));
        }
        NLEPreMvp nLEPreMvpLJJLIIIJL3 = clip.LJJLIIIJL();
        if (nLEPreMvpLJJLIIIJL3 != null && (nLESegmentPreMvpLJJJI3 = nLEPreMvpLJJLIIIJL3.LJJJI()) != null) {
            nLESegmentPreMvpLJJJI3.LJIIIIZZ(this.pipResourceScale);
        }
        NLEPreMvp nLEPreMvpLJJLIIIJL4 = clip.LJJLIIIJL();
        if (nLEPreMvpLJJLIIIJL4 != null && (nLESegmentPreMvpLJJJI2 = nLEPreMvpLJJLIIIJL4.LJJJI()) != null) {
            nLESegmentPreMvpLJJJI2.LJII(this.pipResourceRotation);
        }
        NLEPreMvp nLEPreMvpLJJLIIIJL5 = clip.LJJLIIIJL();
        if (nLEPreMvpLJJLIIIJL5 != null && (nLESegmentPreMvpLJJJI = nLEPreMvpLJJLIIIJL5.LJJJI()) != null) {
            nLESegmentPreMvpLJJJI.LJIIIZ(this.pipResourceRatio);
        }
    }

    public ClipPreMvpDecoration(long j, long j2, float f, float f2, float f3, float f4, float f5, float f6, float f7, boolean z) {
        this.pipWidth = j;
        this.pipHeight = j2;
        this.pipRelativeWidth = f;
        this.pipRelativeHeight = f2;
        this.pipResourceRatio = f3;
        this.pipResourceRotation = f4;
        this.pipResourceScale = f5;
        this.pipResourceTransX = f6;
        this.pipResourceTransY = f7;
        this.hasPipResource = z;
    }
}
