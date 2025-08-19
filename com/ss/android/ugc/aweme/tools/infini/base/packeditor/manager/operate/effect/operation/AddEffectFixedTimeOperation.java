package com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.effect.operation;

import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLESegmentEffect;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.BaseOperation;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class AddEffectFixedTimeOperation extends BaseOperation {
    public final long LIZLLL;

    public AddEffectFixedTimeOperation(long j) {
        this.LIZLLL = j;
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
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            NLESegmentEffect nLESegmentEffectLIZLLL = NLESegmentEffect.LIZLLL(((NLETrackSlot) it2.next()).LJJLIIIJILLIZJL());
            if (nLESegmentEffectLIZLLL != null) {
                nLESegmentEffectLIZLLL.LJIIZILJ(this.LIZLLL * 1000);
            }
        }
    }
}
