package com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.maintrack;

import X.C766980Tw5;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.model.CanvasClip;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.model.CanvasTrack;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.model.TrackModel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class MoveClipOperation extends TrackOperation {
    public final int LJ;
    public final int LJFF;

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.maintrack.TrackOperation
    public final void LJIIIIZZ(TrackModel mainTrackModel) {
        Intrinsics.checkNotNullParameter(mainTrackModel, "mainTrackModel");
        CanvasTrack track = mainTrackModel.getTrack();
        List<CanvasClip> listMo982getClipList = track.mo982getClipList();
        if (this.LJ < listMo982getClipList.size() && this.LJFF < listMo982getClipList.size() && this.LJ != this.LJFF) {
            CanvasClip canvasClip = track.mo982getClipList().get(this.LJ);
            track.removeClip(canvasClip.getUuid());
            track.addClip(this.LJFF, canvasClip);
        }
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.maintrack.TrackOperation
    public final void LJIIIZ(NLEModel nleModel) {
        NLETrack next;
        int i;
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
            ArrayList<NLETrackSlot> arrayListLJJLIIJ = nLETrack2.LJJLIIJ();
            if (this.LJ < arrayListLJJLIIJ.size() && this.LJFF < arrayListLJJLIIJ.size() && (i = this.LJ) != this.LJFF) {
                NLETrackSlot nLETrackSlot = arrayListLJJLIIJ.get(i);
                ArrayList<NLETrackSlot> arrayListLJJLIIJ2 = nLETrack2.LJJLIIJ();
                Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIJ2, "getSortedSlots(...)");
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayListLJJLIIJ2, 10));
                Iterator<NLETrackSlot> it2 = arrayListLJJLIIJ2.iterator();
                while (it2.hasNext()) {
                    NLETrackSlot next2 = it2.next();
                    arrayList.add(Long.valueOf((next2.LIZIZ() - next2.LJIIJJI()) / 1000));
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("before is ");
                sb.append(arrayList);
                sb.append(",move from ");
                sb.append(this.LJ);
                sb.append(" to ");
                sb.append(this.LJFF);
                LJFF(StringBuilderCache.release(sb));
                nLETrack2.LJL(nLETrackSlot);
                nLETrack2.LJJJJJ(nLETrackSlot, this.LJFF);
                nLETrack2.LJLJJI();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("after is ");
                sb2.append(arrayList);
                LJFF(StringBuilderCache.release(sb2));
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MoveClipOperation(TrackModel mainTrackModel, int i, int i2) {
        super(mainTrackModel);
        Intrinsics.checkNotNullParameter(mainTrackModel, "mainTrackModel");
        this.LJ = i;
        this.LJFF = i2;
    }
}
