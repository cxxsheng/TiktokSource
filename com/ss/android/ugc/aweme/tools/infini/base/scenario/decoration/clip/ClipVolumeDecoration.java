package com.ss.android.ugc.aweme.tools.infini.base.scenario.decoration.clip;

import com.bytedance.ies.nle.editor_jni.NLENode;
import com.bytedance.ies.nle.editor_jni.NLESegmentVideo;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class ClipVolumeDecoration implements IClipDecoration, Serializable {

    @SerializedName("volume")
    public final float theVolume;

    public final float getTheVolume() {
        return this.theVolume;
    }

    public ClipVolumeDecoration() {
        this(1.0f);
    }

    public ClipVolumeDecoration(float f) {
        this.theVolume = f;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.scenario.decoration.clip.IClipDecoration
    public void applyToClip(NLETrackSlot clip) {
        Intrinsics.checkNotNullParameter(clip, "clip");
        NLESegmentVideo nLESegmentVideoDynamicCast = NLESegmentVideo.dynamicCast((NLENode) clip.LJJLIIIJILLIZJL());
        if (nLESegmentVideoDynamicCast != null) {
            nLESegmentVideoDynamicCast.setVolume(this.theVolume);
        }
    }
}
