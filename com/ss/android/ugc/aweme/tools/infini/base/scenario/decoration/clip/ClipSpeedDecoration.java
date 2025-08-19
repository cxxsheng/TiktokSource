package com.ss.android.ugc.aweme.tools.infini.base.scenario.decoration.clip;

import com.bytedance.ies.nle.editor_jni.NLENode;
import com.bytedance.ies.nle.editor_jni.NLESegmentVideo;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class ClipSpeedDecoration implements IClipDecoration, Serializable {

    @SerializedName("speed")
    public final float speed;

    public final Object[] LIZ() {
        return new Object[]{Float.valueOf(this.speed)};
    }

    public final ClipSpeedDecoration copy(float f) {
        return new ClipSpeedDecoration(f);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ClipSpeedDecoration) {
            return CheckNpe.checkEqual(((ClipSpeedDecoration) obj).LIZ(), LIZ());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(LIZ());
    }

    public String toString() {
        return CheckNpe.toStringFormat("ClipSpeedDecoration:%s", LIZ());
    }

    public final float getSpeed() {
        return this.speed;
    }

    public ClipSpeedDecoration() {
        this(1.0f);
    }

    public final boolean hasChangeSpeed() {
        boolean z;
        if (this.speed == 1.0f) {
            z = true;
        } else {
            z = false;
        }
        return !z;
    }

    public ClipSpeedDecoration(float f) {
        this.speed = f;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.scenario.decoration.clip.IClipDecoration
    public void applyToClip(NLETrackSlot clip) {
        Intrinsics.checkNotNullParameter(clip, "clip");
        NLESegmentVideo.dynamicCast((NLENode) clip.LJJLIIIJILLIZJL()).setAbsSpeed(this.speed);
    }
}
