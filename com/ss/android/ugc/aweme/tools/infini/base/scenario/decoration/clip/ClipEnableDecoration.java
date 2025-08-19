package com.ss.android.ugc.aweme.tools.infini.base.scenario.decoration.clip;

import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class ClipEnableDecoration implements IClipDecoration, Serializable {

    @SerializedName("enable")
    public final boolean enable;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.enable)};
    }

    public final ClipEnableDecoration copy(boolean z) {
        return new ClipEnableDecoration(z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ClipEnableDecoration) {
            return CheckNpe.checkEqual(((ClipEnableDecoration) obj).LIZ(), LIZ());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(LIZ());
    }

    public String toString() {
        return CheckNpe.toStringFormat("ClipEnableDecoration:%s", LIZ());
    }

    public final boolean getEnable() {
        return this.enable;
    }

    public final boolean getEnableValue() {
        return this.enable;
    }

    public ClipEnableDecoration() {
        this(true);
    }

    public ClipEnableDecoration(boolean z) {
        this.enable = z;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.scenario.decoration.clip.IClipDecoration
    public void applyToClip(NLETrackSlot clip) {
        Intrinsics.checkNotNullParameter(clip, "clip");
        clip.setEnable(this.enable);
    }
}
