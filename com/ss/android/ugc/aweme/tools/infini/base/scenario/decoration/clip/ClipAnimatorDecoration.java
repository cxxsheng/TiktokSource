package com.ss.android.ugc.aweme.tools.infini.base.scenario.decoration.clip;

import com.bytedance.ies.nle.editor_jni.NLEResType;
import com.bytedance.ies.nle.editor_jni.NLEResourceNode;
import com.bytedance.ies.nle.editor_jni.NLESegmentVideoAnimation;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.ies.nle.editor_jni.NLEVideoAnimation;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class ClipAnimatorDecoration implements IClipDecoration, Serializable {
    public final long MAX_ANIMATION_DURATION;

    @SerializedName("animJsonParam")
    public final String animJsonParam;

    @SerializedName("animPath")
    public String animPath;

    public final String getAnimJsonParam() {
        return this.animJsonParam;
    }

    public final String getAnimPath() {
        return this.animPath;
    }

    public ClipAnimatorDecoration() {
        this("", "null");
    }

    public final void setAnimPath(String str) {
        this.animPath = str;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.scenario.decoration.clip.IClipDecoration
    public void applyToClip(NLETrackSlot clip) {
        String str;
        NLEVideoAnimation next;
        NLESegmentVideoAnimation nLESegmentVideoAnimationLJJJIL;
        Intrinsics.checkNotNullParameter(clip, "clip");
        String str2 = this.animJsonParam;
        if (str2 != null && str2.length() != 0 && (str = this.animPath) != null && str.length() != 0) {
            if (clip.LJJLIL().isEmpty()) {
                NLESegmentVideoAnimation nLESegmentVideoAnimation = new NLESegmentVideoAnimation();
                nLESegmentVideoAnimation.LJ(this.animJsonParam);
                NLEResourceNode nLEResourceNode = new NLEResourceNode();
                nLEResourceNode.LJIILJJIL(this.animPath);
                nLEResourceNode.LJIJ(NLEResType.ANIMATION_VIDEO);
                nLESegmentVideoAnimation.LJI(nLEResourceNode);
                nLESegmentVideoAnimation.LJFF(this.MAX_ANIMATION_DURATION);
                NLEVideoAnimation nLEVideoAnimation = new NLEVideoAnimation();
                nLEVideoAnimation.LJJJJ(nLESegmentVideoAnimation);
                clip.LJJJJI(nLEVideoAnimation);
                return;
            }
            ArrayList<NLEVideoAnimation> arrayListLJJLIL = clip.LJJLIL();
            Intrinsics.checkNotNullExpressionValue(arrayListLJJLIL, "getVideoAnims(...)");
            Iterator<NLEVideoAnimation> it = arrayListLJJLIL.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (Intrinsics.areEqual(next.LJJJIL().LIZJ().LJ(), this.animPath)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            NLEVideoAnimation nLEVideoAnimation2 = next;
            if (nLEVideoAnimation2 == null || (nLESegmentVideoAnimationLJJJIL = nLEVideoAnimation2.LJJJIL()) == null) {
                return;
            }
            nLESegmentVideoAnimationLJJJIL.LJ(this.animJsonParam);
        }
    }

    public ClipAnimatorDecoration(String str, String str2) {
        this.animJsonParam = str;
        this.animPath = str2;
        this.MAX_ANIMATION_DURATION = 86400000000000L;
    }
}
