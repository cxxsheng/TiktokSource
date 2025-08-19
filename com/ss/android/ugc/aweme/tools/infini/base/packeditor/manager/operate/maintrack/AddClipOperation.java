package com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.maintrack;

import X.C725320SQl;
import X.C766890Tvw;
import X.C766980Tw5;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.NLECanvasClip;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.model.CanvasClip;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.model.TrackModel;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class AddClipOperation extends TrackOperation {
    public final CanvasClip LJ;
    public final int LJFF;
    public NLEModel LJI;

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.maintrack.TrackOperation
    public final void LJIIIIZZ(TrackModel mainTrackModel) {
        Intrinsics.checkNotNullParameter(mainTrackModel, "mainTrackModel");
        mainTrackModel.getTrack().addClip(this.LJFF, this.LJ);
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.BaseOperation
    public final void LIZ(C725320SQl nleSession) {
        NLETrack next;
        ArrayList<NLETrackSlot> arrayListLJJLIIJ;
        Intrinsics.checkNotNullParameter(nleSession, "nleSession");
        NLEModel nLEModel = this.LJI;
        if (nLEModel != null) {
            ArrayList<NLETrack> arrayListLJJLIIIJL = nLEModel.LJJLIIIJL();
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
            if (nLETrack2 != null && (arrayListLJJLIIJ = nLETrack2.LJJLIIJ()) != null) {
                Iterator<NLETrackSlot> it2 = arrayListLJJLIIJ.iterator();
                while (it2.hasNext()) {
                    NLETrackSlot next2 = it2.next();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("afterCommit: slot ");
                    sb.append(next2.LJIIJJI());
                    sb.append(" to ");
                    sb.append(next2.LIZIZ());
                    LJFF(StringBuilderCache.release(sb));
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.maintrack.TrackOperation
    public final void LJIIIZ(NLEModel nleModel) {
        NLETrack nLETrack;
        NLETrack next;
        ArrayList<NLETrackSlot> arrayListLJJLIIJ;
        Intrinsics.checkNotNullParameter(nleModel, "nleModel");
        this.LJI = nleModel;
        ArrayList<NLETrack> arrayListLJJLIIIJL = nleModel.LJJLIIIJL();
        Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJL, "getTracks(...)");
        Iterator<NLETrack> it = arrayListLJJLIIIJL.iterator();
        while (true) {
            nLETrack = null;
            if (it.hasNext()) {
                next = it.next();
                NLETrack nLETrack2 = next;
                Intrinsics.checkNotNull(nLETrack2);
                if (C766980Tw5.LIZ(nLETrack2, this.LIZLLL)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        NLETrack nLETrack3 = next;
        if (nLETrack3 != null) {
            NLETrackSlot nLETrackSlot = new NLETrackSlot();
            CanvasClip canvasClip = this.LJ;
            Intrinsics.checkNotNull(canvasClip, "null cannot be cast to non-null type com.ss.android.ugc.aweme.tools.infini.base.scenario.NLECanvasClip");
            C766890Tvw.LIZIZ(nLETrackSlot, (NLECanvasClip) canvasClip);
            nLETrack3.LJJJJJ(nLETrackSlot, this.LJFF);
            ArrayList<NLETrack> arrayListLJJLIIIJL2 = nleModel.LJJLIIIJL();
            Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJL2, "getTracks(...)");
            Iterator<NLETrack> it2 = arrayListLJJLIIIJL2.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                NLETrack next2 = it2.next();
                NLETrack nLETrack4 = next2;
                Intrinsics.checkNotNull(nLETrack4);
                if (C766980Tw5.LIZ(nLETrack4, this.LIZLLL)) {
                    nLETrack = next2;
                    break;
                }
            }
            NLETrack nLETrack5 = nLETrack;
            if (nLETrack5 != null && (arrayListLJJLIIJ = nLETrack5.LJJLIIJ()) != null) {
                Iterator<NLETrackSlot> it3 = arrayListLJJLIIJ.iterator();
                while (it3.hasNext()) {
                    NLETrackSlot next3 = it3.next();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("doExecuteNLE: slot ");
                    sb.append(next3.LJIIJJI());
                    sb.append(" to ");
                    sb.append(next3.LIZIZ());
                    LJFF(StringBuilderCache.release(sb));
                }
            }
            nLETrack3.LJLJJI();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AddClipOperation(TrackModel trackModel, CanvasClip canvasClip, int i) {
        super(trackModel);
        Intrinsics.checkNotNullParameter(trackModel, "trackModel");
        Intrinsics.checkNotNullParameter(canvasClip, "canvasClip");
        this.LJ = canvasClip;
        this.LJFF = i;
    }
}
