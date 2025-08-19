package com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.maintrack;

import X.C712020Rpd;
import X.C761400Tn5;
import X.C761410Tn6;
import X.C762070ToA;
import X.C766890Tvw;
import X.C766980Tw5;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLEResType;
import com.bytedance.ies.nle.editor_jni.NLEResourceAV;
import com.bytedance.ies.nle.editor_jni.NLESegmentVideo;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.ss.android.ugc.aweme.tools.biz.render.RenderBuz;
import com.ss.android.ugc.aweme.tools.biz.render.RenderChangeFrom;
import com.ss.android.ugc.aweme.tools.biz.render.RenderOp;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.NLECanvasClip;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.model.CanvasClip;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.model.TrackModel;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.model.factory.RefactorImageQualityEventAB;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class ResourceReplaceOperation extends TrackOperation {
    public final CanvasClip LJ;
    public final RenderBuz LJFF;

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.maintrack.TrackOperation
    public final void LJIIIIZZ(TrackModel mainTrackModel) {
        Intrinsics.checkNotNullParameter(mainTrackModel, "mainTrackModel");
        int i = 0;
        int i2 = -1;
        for (Object obj : mainTrackModel.getTrack().mo982getClipList()) {
            int i3 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            if (Intrinsics.areEqual(((CanvasClip) obj).getUuid(), this.LJ.getUuid())) {
                i2 = i;
            }
            i = i3;
        }
        if (i2 != -1) {
            mainTrackModel.getTrack().removeClip(this.LJ.getUuid());
            mainTrackModel.getTrack().addClip(i2, this.LJ);
        }
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.maintrack.TrackOperation
    public final void LJIIIZ(NLEModel nleModel) {
        NLETrack next;
        NLETrackSlot nLETrackSlotLJJJJZ;
        NLESegmentVideo nLESegmentVideoLIZ;
        boolean z;
        Intrinsics.checkNotNullParameter(nleModel, "nleModel");
        ArrayList<NLETrack> arrayListLJJLIIIJL = nleModel.LJJLIIIJL();
        Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJL, "getTracks(...)");
        Iterator<NLETrack> it = arrayListLJJLIIIJL.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                NLETrack nLETrack = next;
                Intrinsics.checkNotNull(nLETrack);
                if (C766980Tw5.LIZ(nLETrack, this.LIZLLL)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        NLETrack nLETrack2 = next;
        if (nLETrack2 != null && (nLETrackSlotLJJJJZ = nLETrack2.LJJJJZ(this.LJ.getUuid())) != null && (nLESegmentVideoLIZ = C712020Rpd.LIZ(nLETrackSlotLJJJJZ)) != null) {
            String strLJ = nLESegmentVideoLIZ.getAVFile().LJ();
            NLEResourceAV aVFile = nLESegmentVideoLIZ.getAVFile();
            Intrinsics.checkNotNullExpressionValue(aVFile, "getAVFile(...)");
            C766890Tvw.LIZ(aVFile, this.LJ);
            if (!RefactorImageQualityEventAB.LIZ()) {
                C762070ToA c762070ToA = C761400Tn5.LIZLLL;
                Intrinsics.checkNotNull(strLJ);
                String strLJFF = nLESegmentVideoLIZ.getAVFile().LJFF();
                Intrinsics.checkNotNullExpressionValue(strLJFF, "getResourceId(...)");
                String strLJ2 = nLESegmentVideoLIZ.getAVFile().LJ();
                Intrinsics.checkNotNullExpressionValue(strLJ2, "getResourceFile(...)");
                int iLJIIIZ = (int) nLESegmentVideoLIZ.getAVFile().LJIIIZ();
                int iLIZJ = (int) nLESegmentVideoLIZ.getAVFile().LIZJ();
                if (nLESegmentVideoLIZ.getAVFile().LJIIIIZZ() == NLEResType.IMAGE) {
                    z = true;
                } else {
                    z = false;
                }
                c762070ToA.LIZ(new C761410Tn6(strLJ, strLJFF, new RenderChangeFrom(this.LJFF, RenderOp.REPLACE_MATERIAL), strLJ2, iLJIIIZ, iLIZJ, z));
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ResourceReplaceOperation(TrackModel mainTrackModel, NLECanvasClip newCanvasClip, RenderBuz buz) {
        super(mainTrackModel);
        Intrinsics.checkNotNullParameter(mainTrackModel, "mainTrackModel");
        Intrinsics.checkNotNullParameter(newCanvasClip, "newCanvasClip");
        Intrinsics.checkNotNullParameter(buz, "buz");
        this.LJ = newCanvasClip;
        this.LJFF = buz;
    }
}
