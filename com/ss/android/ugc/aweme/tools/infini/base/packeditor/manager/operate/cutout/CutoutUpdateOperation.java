package com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.cutout;

import X.C713980Rsn;
import X.C714040Rst;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLENode;
import com.bytedance.ies.nle.editor_jni.NLETimeSpaceNode;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.BaseOperation;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class CutoutUpdateOperation extends BaseOperation {
    public final C713980Rsn LIZLLL;
    public final String LJ;

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.BaseOperation
    public final void LIZJ(NLEModel nleModel) {
        Object next;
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
        while (true) {
            if (it2.hasNext()) {
                next = it2.next();
                if (Intrinsics.areEqual(((NLENode) next).getUUID(), this.LJ)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        NLETimeSpaceNode nLETimeSpaceNode = (NLETimeSpaceNode) next;
        if (nLETimeSpaceNode != null) {
            nLETimeSpaceNode.LJJIL(C714040Rst.LIZ(this.LIZLLL.a) / 2.0f);
            nLETimeSpaceNode.LJJIZ(-(C714040Rst.LIZIZ(this.LIZLLL.b) / 2.0f));
            nLETimeSpaceNode.LJJIJL(this.LIZLLL.getScale());
            nLETimeSpaceNode.LJJIJIL(this.LIZLLL.getRotation());
            nLETimeSpaceNode.LJJIIZI(this.LIZLLL.getMirrorX());
        }
    }

    public CutoutUpdateOperation(C713980Rsn params, String uuid) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        this.LIZLLL = params;
        this.LJ = uuid;
    }
}
