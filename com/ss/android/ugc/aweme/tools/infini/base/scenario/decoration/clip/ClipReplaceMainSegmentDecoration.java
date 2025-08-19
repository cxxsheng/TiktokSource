package com.ss.android.ugc.aweme.tools.infini.base.scenario.decoration.clip;

import com.bytedance.ies.nle.editor_jni.NLENode;
import com.bytedance.ies.nle.editor_jni.NLEResourceAV;
import com.bytedance.ies.nle.editor_jni.NLESegmentVideo;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.ss.android.ugc.aweme.bitmap.ToolsBitmapService;
import java.io.Serializable;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class ClipReplaceMainSegmentDecoration implements IClipDecoration, Serializable {
    public final String resourcePath;

    public final String getResourcePath() {
        return this.resourcePath;
    }

    public ClipReplaceMainSegmentDecoration(String resourcePath) {
        Intrinsics.checkNotNullParameter(resourcePath, "resourcePath");
        this.resourcePath = resourcePath;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.scenario.decoration.clip.IClipDecoration
    public void applyToClip(NLETrackSlot clip) {
        Intrinsics.checkNotNullParameter(clip, "clip");
        NLESegmentVideo nLESegmentVideoDynamicCast = NLESegmentVideo.dynamicCast((NLENode) clip.LJJLIIIJILLIZJL());
        if (nLESegmentVideoDynamicCast != null) {
            NLEResourceAV aVFile = nLESegmentVideoDynamicCast.getAVFile();
            if (aVFile != null) {
                aVFile.LJIILJJIL(this.resourcePath);
            }
            NLEResourceAV aVFile2 = nLESegmentVideoDynamicCast.getAVFile();
            if (aVFile2 != null) {
                aVFile2.LJIILL(this.resourcePath);
            }
            Pair<Integer, Integer> pairLIZJ = ToolsBitmapService.LIZ.LIZJ(this.resourcePath);
            NLEResourceAV aVFile3 = nLESegmentVideoDynamicCast.getAVFile();
            if (aVFile3 != null) {
                aVFile3.LJIJI(pairLIZJ.getFirst().intValue());
            }
            NLEResourceAV aVFile4 = nLESegmentVideoDynamicCast.getAVFile();
            if (aVFile4 != null) {
                aVFile4.LJIILIIL(pairLIZJ.getSecond().intValue());
            }
        }
    }
}
