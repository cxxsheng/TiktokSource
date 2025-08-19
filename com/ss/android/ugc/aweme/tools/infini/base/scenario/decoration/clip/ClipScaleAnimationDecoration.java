package com.ss.android.ugc.aweme.tools.infini.base.scenario.decoration.clip;

import com.bytedance.ies.nle.editor_jni.NLESegmentImageVideoAnimation;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.ies.nle.editor_jni.NLEVideoAnimation;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class ClipScaleAnimationDecoration implements IClipDecoration, Serializable {

    @SerializedName("end_time")
    public final Long animEndTime;

    @SerializedName("start_time")
    public final Long animStartTime;

    @SerializedName("begin_scale")
    public final float beginScale;

    @SerializedName("duration")
    public final long duration;

    @SerializedName("end_scale")
    public final float endScale;

    @Override // com.ss.android.ugc.aweme.tools.infini.base.scenario.decoration.clip.IClipDecoration
    public void applyToClip(NLETrackSlot clip) {
        long jLJIIJJI;
        long jLIZIZ;
        Intrinsics.checkNotNullParameter(clip, "clip");
        NLEVideoAnimation nLEVideoAnimation = new NLEVideoAnimation();
        Long l = this.animStartTime;
        if (l != null) {
            jLJIIJJI = l.longValue() * 1000;
        } else {
            jLJIIJJI = clip.LJIIJJI();
        }
        nLEVideoAnimation.LJJIJLIJ(jLJIIJJI);
        Long l2 = this.animEndTime;
        if (l2 != null) {
            jLIZIZ = l2.longValue() * 1000;
        } else {
            jLIZIZ = clip.LIZIZ();
        }
        nLEVideoAnimation.LJJIII(jLIZIZ);
        NLESegmentImageVideoAnimation nLESegmentImageVideoAnimation = new NLESegmentImageVideoAnimation();
        nLESegmentImageVideoAnimation.LJFF(this.duration);
        nLESegmentImageVideoAnimation.LJIIL(this.beginScale);
        nLESegmentImageVideoAnimation.LJIILIIL(this.endScale);
        nLEVideoAnimation.LJJJJ(nLESegmentImageVideoAnimation);
        clip.LJJJJI(nLEVideoAnimation);
    }

    public ClipScaleAnimationDecoration(float f, float f2, long j, Long l, Long l2) {
        this.beginScale = f;
        this.endScale = f2;
        this.duration = j;
        this.animStartTime = l;
        this.animEndTime = l2;
    }
}
