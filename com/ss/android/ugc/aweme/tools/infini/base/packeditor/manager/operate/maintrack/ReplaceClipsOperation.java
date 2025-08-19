package com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.maintrack;

import X.C712020Rpd;
import X.C761400Tn5;
import X.C761410Tn6;
import X.C762070ToA;
import X.C766890Tvw;
import X.C766980Tw5;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLEResourceAV;
import com.bytedance.ies.nle.editor_jni.NLESegmentVideo;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.ss.android.ugc.aweme.tools.biz.render.RenderBuz;
import com.ss.android.ugc.aweme.tools.biz.render.RenderChangeFrom;
import com.ss.android.ugc.aweme.tools.biz.render.RenderOp;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.NLECanvasClip;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.model.CanvasClip;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.model.CanvasTrack;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.model.TrackModel;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.model.factory.RefactorImageQualityEventAB;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class ReplaceClipsOperation extends TrackOperation {
    public final TrackModel LJ;
    public final List<CanvasClip> LJFF;
    public final List<String> LJI;
    public final RenderBuz LJII;

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.maintrack.TrackOperation
    public final void LJIIIIZZ(TrackModel trackModel) {
        int i;
        List<String> list;
        Intrinsics.checkNotNullParameter(trackModel, "trackModel");
        CanvasTrack track = this.LJ.getTrack();
        Iterator<CanvasClip> clipIterator = track.getClipIterator();
        while (true) {
            i = 0;
            if (!clipIterator.hasNext()) {
                break;
            }
            CanvasClip next = clipIterator.next();
            if (next != null && (list = this.LJI) != null && list.contains(next.getUuid())) {
                clipIterator.remove();
            }
        }
        int size = track.mo982getClipList().size();
        for (Object obj : this.LJFF) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            track.addClip(i + size, (CanvasClip) obj);
            i = i2;
        }
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.maintrack.TrackOperation
    public final void LJIIIZ(NLEModel nleModel) {
        NLETrack next;
        int i;
        NLESegmentVideo nLESegmentVideoLIZ;
        NLEResourceAV aVFile;
        String strLJ;
        boolean z;
        List<String> list;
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
        if (nLETrack2 != null) {
            ArrayList arrayList = new ArrayList();
            ArrayList<NLETrackSlot> arrayListLJJLIIIJLLLLLLLZ = nLETrack2.LJJLIIIJLLLLLLLZ();
            Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJLLLLLLLZ, "getSlots(...)");
            Iterator<NLETrackSlot> it2 = arrayListLJJLIIIJLLLLLLLZ.iterator();
            while (true) {
                i = 1;
                if (!it2.hasNext()) {
                    break;
                }
                NLETrackSlot next2 = it2.next();
                if (next2 != null && (list = this.LJI) != null && list.contains(next2.getUUID())) {
                    arrayList.add(next2);
                }
            }
            Iterator it3 = arrayList.iterator();
            while (it3.hasNext()) {
                nLETrack2.LJL((NLETrackSlot) it3.next());
            }
            int i2 = 0;
            for (Object obj : this.LJFF) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                CanvasClip canvasClip = (CanvasClip) obj;
                NLETrackSlot nLETrackSlot = new NLETrackSlot();
                Intrinsics.checkNotNull(canvasClip, "null cannot be cast to non-null type com.ss.android.ugc.aweme.tools.infini.base.scenario.NLECanvasClip");
                C766890Tvw.LIZIZ(nLETrackSlot, (NLECanvasClip) canvasClip);
                nLETrack2.LJJJJIZL(nLETrackSlot);
                NLETrackSlot nLETrackSlot2 = (NLETrackSlot) CollectionsKt___CollectionsKt.getOrNull(arrayList, i2);
                if (nLETrackSlot2 != null && (nLESegmentVideoLIZ = C712020Rpd.LIZ(nLETrackSlot2)) != null && (aVFile = nLESegmentVideoLIZ.getAVFile()) != null && (strLJ = aVFile.LJ()) != null && !RefactorImageQualityEventAB.LIZ()) {
                    C762070ToA c762070ToA = C761400Tn5.LIZLLL;
                    String originalPath = canvasClip.getOriginalPath();
                    String resourcePath = canvasClip.getResourcePath();
                    int resourceWidth = canvasClip.getResourceWidth();
                    int resourceHeight = canvasClip.getResourceHeight();
                    if (canvasClip.getResourceType() == i) {
                        z = true;
                    } else {
                        z = false;
                    }
                    c762070ToA.LIZ(new C761410Tn6(strLJ, originalPath, new RenderChangeFrom(this.LJII, RenderOp.REPLACE_TRACK), resourcePath, resourceWidth, resourceHeight, z));
                }
                i2 = i3;
                i = 1;
            }
            nLETrack2.LJLJJI();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ReplaceClipsOperation(TrackModel mainTrackModel, List<? extends CanvasClip> newCanvasClips, List<String> list, RenderBuz buz) {
        super(mainTrackModel);
        Intrinsics.checkNotNullParameter(mainTrackModel, "mainTrackModel");
        Intrinsics.checkNotNullParameter(newCanvasClips, "newCanvasClips");
        Intrinsics.checkNotNullParameter(buz, "buz");
        this.LJ = mainTrackModel;
        this.LJFF = newCanvasClips;
        this.LJI = list;
        this.LJII = buz;
    }
}
