package com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.sticker.operation;

import X.C713850Rsa;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.BaseOperation;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class SubtitleStickerStyleFastOperation extends BaseOperation {
    public final C713850Rsa LIZLLL;

    public SubtitleStickerStyleFastOperation(C713850Rsa styleParams) {
        Intrinsics.checkNotNullParameter(styleParams, "styleParams");
        this.LIZLLL = styleParams;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.BaseOperation
    public final void LIZJ(NLEModel nleModel) {
        Intrinsics.checkNotNullParameter(nleModel, "nleModel");
        NLETrack nLETrackLJJJJI = nleModel.LJJJJI("StickerTrackType", "AUTO_SUBTITLE");
        if (nLETrackLJJJJI != null) {
            ArrayList<NLETrackSlot> arrayListLJJLIIIJLLLLLLLZ = nLETrackLJJJJI.LJJLIIIJLLLLLLLZ();
            Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJLLLLLLLZ, "getSlots(...)");
            Iterator<NLETrackSlot> it = arrayListLJJLIIIJLLLLLLLZ.iterator();
            while (it.hasNext()) {
                NLETrackSlot next = it.next();
                next.setExtra("fontType", this.LIZLLL.LJFF);
                next.setExtra("fontId", this.LIZLLL.LJ);
                next.setExtra("fontPath", this.LIZLLL.LJI);
                next.setExtra("color", String.valueOf(this.LIZLLL.LIZIZ));
                next.setExtra("bgMode", String.valueOf(this.LIZLLL.LIZJ));
                next.setExtra("align", String.valueOf(this.LIZLLL.LIZLLL));
            }
        }
    }
}
