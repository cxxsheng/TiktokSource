package com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.compile;

import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLENode;
import com.bytedance.ies.nle.editor_jni.NLESegmentImageSticker;
import com.bytedance.ies.nle.editor_jni.NLESegmentVideo;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.ies.nle.editor_jni.NLETrackType;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class SingleImageOptimizedRatioTransformOperation extends OptimizedRatioTransformOperation {
    public final Float LJ;

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.compile.OptimizedRatioTransformOperation, com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.BaseOperation
    public final void LIZJ(NLEModel nleModel) {
        float fLJIIJ;
        float f;
        Intrinsics.checkNotNullParameter(nleModel, "nleModel");
        if (this.LJ != null) {
            ArrayList<NLETrack> arrayListLJJLIIIJL = nleModel.LJJLIIIJL();
            Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJL, "getTracks(...)");
            Iterator<NLETrack> it = arrayListLJJLIIIJL.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            while (it.hasNext()) {
                NLETrack next = it.next();
                Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                NLETrack nLETrack = next;
                NLETrackType nLETrackTypeLJJLJ = nLETrack.LJJLJ();
                if (nLETrackTypeLJJLJ == NLETrackType.VIDEO || nLETrackTypeLJJLJ == NLETrackType.STICKER) {
                    Iterator<NLETrackSlot> it2 = nLETrack.LJJLIIIJLLLLLLLZ().iterator();
                    Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
                    while (it2.hasNext()) {
                        NLETrackSlot next2 = it2.next();
                        NLESegmentVideo nLESegmentVideoDynamicCast = NLESegmentVideo.dynamicCast((NLENode) next2.LJJLIIIJILLIZJL());
                        if (nLESegmentVideoDynamicCast != null) {
                            Intrinsics.checkNotNull(next2);
                            LJIIIZ(next2, this.LJ);
                            LJIIIIZZ(next2, nLESegmentVideoDynamicCast, this.LJ);
                        } else if (NLESegmentImageSticker.LJIIIZ(next2.LJJLIIIJILLIZJL()) != null) {
                            Intrinsics.checkNotNull(next2);
                            float fFloatValue = this.LJ.floatValue();
                            float fLJIILIIL = next2.LJIILIIL();
                            if (this.LIZLLL == 1.0f) {
                                fLJIIJ = fFloatValue * 3.8f * next2.LJIIJ();
                                f = this.LIZLLL;
                            } else {
                                fLJIIJ = fFloatValue * 2 * next2.LJIIJ();
                                f = this.LIZLLL;
                            }
                            next2.LJJIZ((fLJIILIIL / this.LIZLLL) + (-(fLJIIJ / f)));
                            next2.LJJIJIIJI(next2.LJII() / next2.LJIIJ());
                        }
                    }
                }
            }
            return;
        }
        Iterator<NLETrackSlot> it3 = nleModel.LJJJLL().LJJLIIIJLLLLLLLZ().iterator();
        Intrinsics.checkNotNullExpressionValue(it3, "iterator(...)");
        while (it3.hasNext()) {
            NLETrackSlot next3 = it3.next();
            NLESegmentVideo nLESegmentVideoDynamicCast2 = NLESegmentVideo.dynamicCast((NLENode) next3.LJJLIIIJILLIZJL());
            if (nLESegmentVideoDynamicCast2 != null) {
                Intrinsics.checkNotNull(next3);
                LJIIIZ(next3, Float.valueOf(0.0f));
                LJIIIIZZ(next3, nLESegmentVideoDynamicCast2, null);
            }
        }
    }

    public SingleImageOptimizedRatioTransformOperation(float f, Float f2) {
        super(f);
        this.LJ = f2;
    }
}
