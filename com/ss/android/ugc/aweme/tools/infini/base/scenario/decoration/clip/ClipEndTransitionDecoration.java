package com.ss.android.ugc.aweme.tools.infini.base.scenario.decoration.clip;

import com.bytedance.ies.nle.editor_jni.NLEResourceNode;
import com.bytedance.ies.nle.editor_jni.NLESegmentTransition;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class ClipEndTransitionDecoration implements IClipDecoration, Serializable {
    public final String effectSDKTransitionResource;
    public final boolean overlap;
    public final long transDuration;

    public final String getEffectSDKTransitionResource() {
        return this.effectSDKTransitionResource;
    }

    public final boolean getOverlap() {
        return this.overlap;
    }

    public final long getTransDuration() {
        return this.transDuration;
    }

    public ClipEndTransitionDecoration() {
        this(0L, false, null);
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.scenario.decoration.clip.IClipDecoration
    public void applyToClip(NLETrackSlot clip) {
        Intrinsics.checkNotNullParameter(clip, "clip");
        NLESegmentTransition nLESegmentTransition = new NLESegmentTransition();
        nLESegmentTransition.LJI(this.transDuration * 1000);
        String str = this.effectSDKTransitionResource;
        if (str != null) {
            NLEResourceNode nLEResourceNode = new NLEResourceNode();
            nLEResourceNode.LJIILJJIL(str);
            nLESegmentTransition.LJ(nLEResourceNode);
        }
        nLESegmentTransition.LJFF(this.overlap);
        clip.LJJZZIII(nLESegmentTransition);
    }

    public ClipEndTransitionDecoration(long j, boolean z, String str) {
        this.transDuration = j;
        this.overlap = z;
        this.effectSDKTransitionResource = str;
    }
}
