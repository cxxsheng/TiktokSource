package com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.compile;

import X.C712730Rqm;
import android.graphics.BitmapFactory;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLENode;
import com.bytedance.ies.nle.editor_jni.NLEResType;
import com.bytedance.ies.nle.editor_jni.NLEResourceAV;
import com.bytedance.ies.nle.editor_jni.NLESegmentImageSticker;
import com.bytedance.ies.nle.editor_jni.NLESegmentInfoSticker;
import com.bytedance.ies.nle.editor_jni.NLESegmentTextSticker;
import com.bytedance.ies.nle.editor_jni.NLESegmentVideo;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.ies.nle.editor_jni.NLETrackType;
import com.ss.android.ugc.aweme.bitmap.ToolsBitmapService;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.BaseOperation;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public class OptimizedRatioTransformOperation extends BaseOperation {
    public final float LIZLLL;

    public OptimizedRatioTransformOperation(float f) {
        this.LIZLLL = f;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.BaseOperation
    public void LIZJ(NLEModel nleModel) {
        Intrinsics.checkNotNullParameter(nleModel, "nleModel");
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
                        LJIIIZ(next2, Float.valueOf(0.0f));
                        LJIIIIZZ(next2, nLESegmentVideoDynamicCast, null);
                    } else if (NLESegmentInfoSticker.LJIIIZ(next2.LJJLIIIJILLIZJL()) != null) {
                        Intrinsics.checkNotNull(next2);
                        LJIIIZ(next2, Float.valueOf(0.0f));
                    } else if (NLESegmentTextSticker.LJIIIZ(next2.LJJLIIIJILLIZJL()) != null) {
                        Intrinsics.checkNotNull(next2);
                        LJIIIZ(next2, Float.valueOf(0.0f));
                    } else if (NLESegmentImageSticker.LJIIIZ(next2.LJJLIIIJILLIZJL()) != null) {
                        Intrinsics.checkNotNull(next2);
                        LJIIIZ(next2, Float.valueOf(0.0f));
                        next2.LJJIJIIJI(next2.LJII() / this.LIZLLL);
                    }
                }
            }
        }
    }

    public final void LJIIIZ(NLETrackSlot slot, Float f) {
        float fFloatValue;
        Intrinsics.checkNotNullParameter(slot, "slot");
        float fLJIILIIL = slot.LJIILIIL();
        if (f != null) {
            fFloatValue = (f.floatValue() * slot.LJIIJ()) / this.LIZLLL;
        } else {
            fFloatValue = 0.0f;
        }
        slot.LJJIZ((fLJIILIIL / this.LIZLLL) + fFloatValue);
    }

    public final void LJIIIIZZ(NLETrackSlot slot, NLESegmentVideo segment, Float f) {
        NLEResType nLEResTypeLJIIIIZZ;
        String strLJ;
        int iLJIIIZ;
        int iLIZJ;
        float fLJIIJ;
        Intrinsics.checkNotNullParameter(slot, "slot");
        Intrinsics.checkNotNullParameter(segment, "segment");
        if (segment.getAVFile() != null && (nLEResTypeLJIIIIZZ = segment.getAVFile().LJIIIIZZ()) != null) {
            int i = C712730Rqm.LIZ[nLEResTypeLJIIIIZZ.ordinal()];
            if (i != 1) {
                if (i == 2 && segment.getAVFile().LJIIIZ() != 0 && segment.getAVFile().LIZJ() != 0) {
                    float fLJIIJ2 = slot.LJIIJ();
                    float fLJIIIZ = segment.getAVFile().LJIIIZ() / segment.getAVFile().LIZJ();
                    float f2 = this.LIZLLL;
                    if (fLJIIIZ < f2) {
                        slot.LJJIJL(fLJIIJ2 / f2);
                        return;
                    }
                    return;
                }
                return;
            }
            if (segment.getAVFile().LJIIIZ() != 0 && segment.getAVFile().LIZJ() != 0) {
                iLJIIIZ = (int) segment.getAVFile().LJIIIZ();
                iLIZJ = (int) segment.getAVFile().LIZJ();
            } else {
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inJustDecodeBounds = true;
                ToolsBitmapService toolsBitmapService = ToolsBitmapService.LIZ;
                NLEResourceAV aVFile = segment.getAVFile();
                if (aVFile != null) {
                    strLJ = aVFile.LJ();
                } else {
                    strLJ = null;
                }
                toolsBitmapService.LIZIZ(strLJ, options);
                iLJIIIZ = options.outWidth;
                if (iLJIIIZ <= 0 || (iLIZJ = options.outHeight) <= 0) {
                    return;
                }
            }
            float f3 = iLJIIIZ / iLIZJ;
            float f4 = this.LIZLLL;
            if (f3 >= f4) {
                return;
            }
            if (f != null) {
                fLJIIJ = (f4 * slot.LJIIJ()) / f3;
            } else {
                fLJIIJ = slot.LJIIJ() / this.LIZLLL;
            }
            slot.LJJIJL(fLJIIJ);
        }
    }
}
