package com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.pip;

import X.C713950Rsk;
import X.C714020Rsr;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLEPreMvp;
import com.bytedance.ies.nle.editor_jni.NLEResourceNode;
import com.bytedance.ies.nle.editor_jni.NLESegment;
import com.bytedance.ies.nle.editor_jni.NLESegmentPreMvp;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.BaseFetcher;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class PipFetcher extends BaseFetcher<LinkedList<C714020Rsr>> {
    public final Function1<NLETrack, Boolean> LIZ;

    /* JADX WARN: Multi-variable type inference failed */
    public PipFetcher(Function1<? super NLETrack, Boolean> fetchFilter) {
        Intrinsics.checkNotNullParameter(fetchFilter, "fetchFilter");
        this.LIZ = fetchFilter;
    }

    public final LinkedList<C714020Rsr> LIZIZ(NLEModel nleModel) {
        float fLJ;
        float fLIZJ;
        float fLIZLLL;
        float fLIZJ2;
        boolean z;
        String strLJ;
        NLEResourceNode resource;
        NLESegmentPreMvp nLESegmentPreMvpLJJJI;
        NLESegmentPreMvp nLESegmentPreMvpLJJJI2;
        NLESegmentPreMvp nLESegmentPreMvpLJJJI3;
        NLESegmentPreMvp nLESegmentPreMvpLJJJI4;
        NLESegmentPreMvp nLESegmentPreMvpLJJJI5;
        Intrinsics.checkNotNullParameter(nleModel, "nleModel");
        LinkedList<C714020Rsr> linkedList = new LinkedList<>();
        ArrayList<NLETrack> arrayListLJJLIIIJ = nleModel.LJJLIIIJ();
        Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJ, "getSortedTracks(...)");
        ArrayList arrayList = new ArrayList();
        Iterator<NLETrack> it = arrayListLJJLIIIJ.iterator();
        while (it.hasNext()) {
            NLETrack next = it.next();
            Function1<NLETrack, Boolean> function1 = this.LIZ;
            Intrinsics.checkNotNull(next);
            if (function1.invoke(next).booleanValue()) {
                arrayList.add(next);
            }
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            NLETrack nLETrack = (NLETrack) it2.next();
            ArrayList<NLETrackSlot> arrayListLJJLIIJ = nLETrack.LJJLIIJ();
            Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIJ, "getSortedSlots(...)");
            Iterator<NLETrackSlot> it3 = arrayListLJJLIIJ.iterator();
            while (it3.hasNext()) {
                NLETrackSlot next2 = it3.next();
                Intrinsics.checkNotNull(next2);
                nLETrack.LJJLIIIJ();
                C714020Rsr c714020Rsr = new C714020Rsr();
                c714020Rsr.setLayer(next2.LIZJ());
                long j = 1000;
                c714020Rsr.setStartTime(next2.LJIIJJI() / j);
                long jLIZIZ = -2;
                if (next2.LIZIZ() != -2) {
                    jLIZIZ = next2.LIZIZ() / j;
                }
                c714020Rsr.setEndTime(jLIZIZ);
                c714020Rsr.a = next2.LJJLJLI();
                c714020Rsr.b = next2.LJJJZ();
                c714020Rsr.c = next2.LJIIIIZZ();
                c714020Rsr.d = next2.LJII();
                c714020Rsr.e = next2.LJIIIZ();
                c714020Rsr.f = next2.LJIIJ();
                c714020Rsr.g = C713950Rsk.LIZJ(next2.LJIIL() * 2.0f);
                c714020Rsr.h = C713950Rsk.LIZLLL(-(next2.LJIILIIL() * 2.0f));
                next2.LJIILJJIL();
                NLEPreMvp nLEPreMvpLJJLIIIJL = next2.LJJLIIIJL();
                float fLIZLLL2 = 0.0f;
                if (nLEPreMvpLJJLIIIJL != null && (nLESegmentPreMvpLJJJI5 = nLEPreMvpLJJLIIIJL.LJJJI()) != null) {
                    fLJ = (float) nLESegmentPreMvpLJJJI5.LJ();
                } else {
                    fLJ = 0.0f;
                }
                c714020Rsr.i = fLJ;
                if (next2.LJJLIIIJILLIZJL().getResource() != null) {
                    c714020Rsr.n = next2.LJJLIIIJILLIZJL().getResource().LJIIIZ();
                    c714020Rsr.o = next2.LJJLIIIJILLIZJL().getResource().LIZJ();
                }
                NLEPreMvp nLEPreMvpLJJLIIIJL2 = next2.LJJLIIIJL();
                if (nLEPreMvpLJJLIIIJL2 != null && (nLESegmentPreMvpLJJJI4 = nLEPreMvpLJJLIIIJL2.LJJJI()) != null) {
                    fLIZJ = (float) nLESegmentPreMvpLJJJI4.LIZJ();
                } else {
                    fLIZJ = 0.0f;
                }
                c714020Rsr.j = fLIZJ;
                NLEPreMvp nLEPreMvpLJJLIIIJL3 = next2.LJJLIIIJL();
                if (nLEPreMvpLJJLIIIJL3 != null && (nLESegmentPreMvpLJJJI3 = nLEPreMvpLJJLIIIJL3.LJJJI()) != null) {
                    fLIZLLL = (float) nLESegmentPreMvpLJJJI3.LIZLLL();
                } else {
                    fLIZLLL = 1.0f;
                }
                c714020Rsr.k = fLIZLLL;
                NLEPreMvp nLEPreMvpLJJLIIIJL4 = next2.LJJLIIIJL();
                if (nLEPreMvpLJJLIIIJL4 != null && (nLESegmentPreMvpLJJJI2 = nLEPreMvpLJJLIIIJL4.LJJJI()) != null) {
                    fLIZJ2 = C713950Rsk.LIZJ(((float) nLESegmentPreMvpLJJJI2.LIZ()) * 2.0f);
                } else {
                    fLIZJ2 = 0.0f;
                }
                c714020Rsr.l = fLIZJ2;
                NLEPreMvp nLEPreMvpLJJLIIIJL5 = next2.LJJLIIIJL();
                if (nLEPreMvpLJJLIIIJL5 != null && (nLESegmentPreMvpLJJJI = nLEPreMvpLJJLIIIJL5.LJJJI()) != null) {
                    fLIZLLL2 = C713950Rsk.LIZLLL(-(((float) nLESegmentPreMvpLJJJI.LIZIZ()) * 2.0f));
                }
                c714020Rsr.f2097m = fLIZLLL2;
                if (next2.LJJLIIIJL() != null) {
                    z = true;
                } else {
                    z = false;
                }
                c714020Rsr.q = z;
                NLESegment nLESegmentLJJLIIIJILLIZJL = next2.LJJLIIIJILLIZJL();
                if (nLESegmentLJJLIIIJILLIZJL == null || (resource = nLESegmentLJJLIIIJILLIZJL.getResource()) == null || (strLJ = resource.LJ()) == null) {
                    strLJ = "";
                }
                c714020Rsr.p = strLJ;
                Intrinsics.checkNotNullExpressionValue(next2.getExtra("extra_key_mutable_slot_key"), "getExtra(...)");
                c714020Rsr.setRotation(-next2.LJIIIZ());
                c714020Rsr.setScale(next2.LJIIJ());
                c714020Rsr.setX(C713950Rsk.LIZJ(next2.LJIIL() * 2.0f));
                c714020Rsr.setY(C713950Rsk.LIZLLL(-(next2.LJIILIIL() * 2.0f)));
                c714020Rsr.setLayer(next2.LJIILJJIL());
                c714020Rsr.setMirrorX(next2.LJFF());
                c714020Rsr.setMirrorY(next2.LJI());
                c714020Rsr.setUuid(next2.getUUID());
                c714020Rsr.setSlot(next2);
                linkedList.add(c714020Rsr);
            }
        }
        return linkedList;
    }
}
