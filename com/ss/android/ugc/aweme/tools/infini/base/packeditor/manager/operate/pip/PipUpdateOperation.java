package com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.pip;

import X.C714020Rsr;
import X.C714040Rst;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLENode;
import com.bytedance.ies.nle.editor_jni.NLEPreMvp;
import com.bytedance.ies.nle.editor_jni.NLESegmentPreMvp;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.BaseOperation;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class PipUpdateOperation extends BaseOperation {
    public final C714020Rsr LIZLLL;
    public final String LJ;

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.BaseOperation
    public final void LIZJ(NLEModel nleModel) {
        Object next;
        NLESegmentPreMvp nLESegmentPreMvpLJJJI;
        NLESegmentPreMvp nLESegmentPreMvpLJJJI2;
        NLESegmentPreMvp nLESegmentPreMvpLJJJI3;
        NLESegmentPreMvp nLESegmentPreMvpLJJJI4;
        NLESegmentPreMvp nLESegmentPreMvpLJJJI5;
        Intrinsics.checkNotNullParameter(nleModel, "nleModel");
        ArrayList<NLETrack> arrayListLJJLIIIJL = nleModel.LJJLIIIJL();
        Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJL, "getTracks(...)");
        ArrayList arrayList = new ArrayList();
        Iterator<NLETrack> it = arrayListLJJLIIIJL.iterator();
        while (it.hasNext()) {
            NLETrack next2 = it.next();
            if (!next2.LJJLIIIJ()) {
                arrayList.add(next2);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            ArrayList<NLETrackSlot> arrayListLJJLIIIJLLLLLLLZ = ((NLETrack) it2.next()).LJJLIIIJLLLLLLLZ();
            Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJLLLLLLLZ, "getSlots(...)");
            CollectionsKt__MutableCollectionsKt.addAll(arrayList2, arrayListLJJLIIIJLLLLLLLZ);
        }
        Iterator it3 = arrayList2.iterator();
        while (true) {
            if (it3.hasNext()) {
                next = it3.next();
                if (Intrinsics.areEqual(((NLENode) next).getUUID(), this.LJ)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        NLETrackSlot nLETrackSlot = (NLETrackSlot) next;
        if (nLETrackSlot != null) {
            nLETrackSlot.LJLILLLLZI(this.LIZLLL.a);
            nLETrackSlot.LJL(this.LIZLLL.b);
            nLETrackSlot.LJJIJIIJIL(this.LIZLLL.c);
            nLETrackSlot.LJJIJIIJI(this.LIZLLL.d);
            nLETrackSlot.LJJIL(C714040Rst.LIZ(this.LIZLLL.g) / 2.0f);
            nLETrackSlot.LJJIZ(-(C714040Rst.LIZIZ(this.LIZLLL.h) / 2.0f));
            nLETrackSlot.LJJIJL(this.LIZLLL.f);
            nLETrackSlot.LJJIJIL(this.LIZLLL.e);
            NLEPreMvp nLEPreMvpLJJLIIIJL = nLETrackSlot.LJJLIIIJL();
            if (nLEPreMvpLJJLIIIJL != null && (nLESegmentPreMvpLJJJI5 = nLEPreMvpLJJLIIIJL.LJJJI()) != null) {
                nLESegmentPreMvpLJJJI5.LJFF(C714040Rst.LIZ(this.LIZLLL.l) / 2.0f);
            }
            NLEPreMvp nLEPreMvpLJJLIIIJL2 = nLETrackSlot.LJJLIIIJL();
            if (nLEPreMvpLJJLIIIJL2 != null && (nLESegmentPreMvpLJJJI4 = nLEPreMvpLJJLIIIJL2.LJJJI()) != null) {
                nLESegmentPreMvpLJJJI4.LJI(-(C714040Rst.LIZIZ(this.LIZLLL.f2097m) / 2.0f));
            }
            NLEPreMvp nLEPreMvpLJJLIIIJL3 = nLETrackSlot.LJJLIIIJL();
            if (nLEPreMvpLJJLIIIJL3 != null && (nLESegmentPreMvpLJJJI3 = nLEPreMvpLJJLIIIJL3.LJJJI()) != null) {
                nLESegmentPreMvpLJJJI3.LJIIIIZZ(this.LIZLLL.k);
            }
            NLEPreMvp nLEPreMvpLJJLIIIJL4 = nLETrackSlot.LJJLIIIJL();
            if (nLEPreMvpLJJLIIIJL4 != null && (nLESegmentPreMvpLJJJI2 = nLEPreMvpLJJLIIIJL4.LJJJI()) != null) {
                nLESegmentPreMvpLJJJI2.LJII(this.LIZLLL.j);
            }
            NLEPreMvp nLEPreMvpLJJLIIIJL5 = nLETrackSlot.LJJLIIIJL();
            if (nLEPreMvpLJJLIIIJL5 != null && (nLESegmentPreMvpLJJJI = nLEPreMvpLJJLIIIJL5.LJJJI()) != null) {
                nLESegmentPreMvpLJJJI.LJIIIZ(this.LIZLLL.i);
            }
        }
    }

    public PipUpdateOperation(C714020Rsr params, String uuid) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        this.LIZLLL = params;
        this.LJ = uuid;
    }
}
