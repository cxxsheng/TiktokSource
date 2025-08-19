package com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.sticker.operation;

import X.C712020Rpd;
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
public final class BaseStickerScaleFastOperation extends BaseOperation {
    public final List<String> LIZLLL;
    public final float LJ;
    public final boolean LJFF;
    public final String LJI;
    public final String LJII;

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
                    next2.LJJIJL(this.LJ);
                    if (this.LJFF) {
                        Intrinsics.checkNotNull(next2);
                        next2.setTransientExtra(this.LJI, this.LJII);
                    }
                    z = true;
                }
            }
        }
        if (this.LJFF && z) {
            nleModel.setTransientExtra(this.LJI, this.LJII);
        }
    }

    public BaseStickerScaleFastOperation(List uuids, float f) {
        Intrinsics.checkNotNullParameter(uuids, "uuids");
        this.LIZLLL = uuids;
        this.LJ = f;
        this.LJFF = false;
        String strNLEInstantMode_Key_get = NLEEditorJniJNI.NLEInstantMode_Key_get();
        Intrinsics.checkNotNullExpressionValue(strNLEInstantMode_Key_get, "getKey(...)");
        this.LJI = strNLEInstantMode_Key_get;
        String strNLEInstantMode_InstantStickerScale_get = NLEEditorJniJNI.NLEInstantMode_InstantStickerScale_get();
        Intrinsics.checkNotNullExpressionValue(strNLEInstantMode_InstantStickerScale_get, "getInstantStickerScale(...)");
        this.LJII = strNLEInstantMode_InstantStickerScale_get;
    }
}
