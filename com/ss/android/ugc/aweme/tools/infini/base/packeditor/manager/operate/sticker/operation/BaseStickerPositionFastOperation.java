package com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.sticker.operation;

import X.C712020Rpd;
import X.C713950Rsk;
import android.text.TextUtils;
import com.bytedance.ies.nle.editor_jni.NLEEditorJniJNI;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.BaseOperation;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class BaseStickerPositionFastOperation extends BaseOperation {
    public final List<String> LIZLLL;
    public final Float LJ;
    public final Float LJFF;
    public final boolean LJI;
    public final String LJII;
    public final String LJIIIIZZ;

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.BaseOperation
    public final void LIZJ(NLEModel nleModel) {
        Intrinsics.checkNotNullParameter(nleModel, "nleModel");
        ArrayList<NLETrack> arrayListLJJLIIIJL = nleModel.LJJLIIIJL();
        Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJL, "getTracks(...)");
        ArrayList arrayList = new ArrayList();
        Iterator<NLETrack> it = arrayListLJJLIIIJL.iterator();
        while (it.hasNext()) {
            NLETrack next = it.next();
            NLETrack nLETrack = next;
            Intrinsics.checkNotNull(nLETrack);
            if (true ^ TextUtils.isEmpty(C712020Rpd.LJIIJ(nLETrack))) {
                arrayList.add(next);
            }
        }
        Iterator it2 = arrayList.iterator();
        boolean z = false;
        while (it2.hasNext()) {
            ArrayList<NLETrackSlot> arrayListLJJLIIIJLLLLLLLZ = ((NLETrack) it2.next()).LJJLIIIJLLLLLLLZ();
            Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJLLLLLLLZ, "getSlots(...)");
            Iterator<NLETrackSlot> it3 = arrayListLJJLIIIJLLLLLLLZ.iterator();
            while (it3.hasNext()) {
                NLETrackSlot next2 = it3.next();
                if (this.LIZLLL.contains(next2.getUUID())) {
                    Float f = this.LJ;
                    if (f != null) {
                        next2.LJJIL(C713950Rsk.LIZ(f.floatValue()));
                    }
                    Float f2 = this.LJFF;
                    if (f2 != null) {
                        next2.LJJIZ(C713950Rsk.LIZIZ(f2.floatValue()));
                    }
                    if (this.LJI) {
                        Intrinsics.checkNotNull(next2);
                        next2.setTransientExtra(this.LJII, this.LJIIIIZZ);
                    }
                    z = true;
                }
            }
        }
        if (this.LJI && z) {
            nleModel.setTransientExtra(this.LJII, this.LJIIIIZZ);
        }
    }

    public BaseStickerPositionFastOperation(List uuids, Float f, Float f2) {
        Intrinsics.checkNotNullParameter(uuids, "uuids");
        this.LIZLLL = uuids;
        this.LJ = f;
        this.LJFF = f2;
        this.LJI = false;
        String strNLEInstantMode_Key_get = NLEEditorJniJNI.NLEInstantMode_Key_get();
        Intrinsics.checkNotNullExpressionValue(strNLEInstantMode_Key_get, "getKey(...)");
        this.LJII = strNLEInstantMode_Key_get;
        String strNLEInstantMode_InstantStickerTransform_get = NLEEditorJniJNI.NLEInstantMode_InstantStickerTransform_get();
        Intrinsics.checkNotNullExpressionValue(strNLEInstantMode_InstantStickerTransform_get, "getInstantStickerTransform(...)");
        this.LJIIIIZZ = strNLEInstantMode_InstantStickerTransform_get;
    }
}
