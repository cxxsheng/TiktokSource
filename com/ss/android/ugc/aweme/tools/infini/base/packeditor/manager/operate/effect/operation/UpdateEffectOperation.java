package com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.effect.operation;

import X.C712000Rpb;
import X.C712040Rpf;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLENode;
import com.bytedance.ies.nle.editor_jni.NLEResourceNode;
import com.bytedance.ies.nle.editor_jni.NLESegmentEffect;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.BaseOperation;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class UpdateEffectOperation extends BaseOperation {
    public final C712040Rpf LIZLLL;

    public UpdateEffectOperation(C712040Rpf params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.LIZLLL = params;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.BaseOperation
    public final void LIZJ(NLEModel nleModel) {
        Intrinsics.checkNotNullParameter(nleModel, "nleModel");
        ArrayList<NLETrack> arrayListLJJLIIIJL = nleModel.LJJLIIIJL();
        Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJL, "getTracks(...)");
        ArrayList arrayList = new ArrayList();
        Iterator<NLETrack> it = arrayListLJJLIIIJL.iterator();
        while (it.hasNext()) {
            ArrayList<NLETrackSlot> arrayListLJJLIIIJLLLLLLLZ = it.next().LJJLIIIJLLLLLLLZ();
            Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJLLLLLLLZ, "getSlots(...)");
            CollectionsKt__MutableCollectionsKt.addAll(arrayList, arrayListLJJLIIIJLLLLLLLZ);
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            Object next = it2.next();
            if (Intrinsics.areEqual(((NLENode) next).getUUID(), this.LIZLLL.LIZIZ)) {
                arrayList2.add(next);
            }
        }
        Iterator it3 = arrayList2.iterator();
        while (it3.hasNext()) {
            NLETrackSlot nLETrackSlot = (NLETrackSlot) it3.next();
            NLESegmentEffect nLESegmentEffectLIZLLL = NLESegmentEffect.LIZLLL(nLETrackSlot.LJJLIIIJILLIZJL());
            NLEResourceNode nLEResourceNodeLJIIIIZZ = nLESegmentEffectLIZLLL.LJIIIIZZ();
            String str = this.LIZLLL.LJ;
            String str2 = "";
            if (str == null) {
                str = "";
            }
            nLEResourceNodeLJIIIIZZ.LJIILJJIL(str);
            NLEResourceNode nLEResourceNodeLJIIIIZZ2 = nLESegmentEffectLIZLLL.LJIIIIZZ();
            String strLIZ = C712000Rpb.LIZ(this.LIZLLL.LJI);
            if (strLIZ == null) {
                strLIZ = "";
            }
            nLEResourceNodeLJIIIIZZ2.LJIILL(strLIZ);
            String str3 = this.LIZLLL.LJFF;
            if (str3 == null) {
                str3 = "";
            }
            nLESegmentEffectLIZLLL.LJIILLIIL(str3);
            String str4 = this.LIZLLL.LJIIL;
            if (str4 != null) {
                str2 = str4;
            }
            nLESegmentEffectLIZLLL.LJIIL(str2);
            nLESegmentEffectLIZLLL.LJIJ(this.LIZLLL.LJIILIIL);
            Intrinsics.checkNotNull(nLETrackSlot);
            C712040Rpf c712040Rpf = this.LIZLLL;
            long j = c712040Rpf.LIZJ;
            long j2 = c712040Rpf.LIZLLL;
            long j3 = -2;
            if (j != j2 && j2 != -2) {
                j3 = j2 * 1000;
            }
            nLETrackSlot.LJJIII(j3);
            nLETrackSlot.LJJIJLIJ(this.LIZLLL.LIZJ * 1000);
        }
    }
}
