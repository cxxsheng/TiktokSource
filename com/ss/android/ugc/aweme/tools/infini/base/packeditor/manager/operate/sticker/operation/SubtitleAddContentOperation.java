package com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.sticker.operation;

import X.C712020Rpd;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLESegmentInfoSticker;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.BaseOperation;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.sticker.bean.InfoStickerParams;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class SubtitleAddContentOperation extends BaseOperation {
    public final InfoStickerParams LIZLLL;

    public SubtitleAddContentOperation(InfoStickerParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.LIZLLL = params;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.BaseOperation
    public final void LIZJ(NLEModel nleModel) {
        Intrinsics.checkNotNullParameter(nleModel, "nleModel");
        NLETrack nLETrackLJJJJI = nleModel.LJJJJI("StickerTrackType", "AUTO_SUBTITLE");
        if (nLETrackLJJJJI != null) {
            NLETrackSlot nLETrackSlot = new NLETrackSlot();
            NLESegmentInfoSticker nLESegmentInfoSticker = new NLESegmentInfoSticker();
            nLESegmentInfoSticker.LJIIL();
            nLETrackSlot.LJLIIL(nLESegmentInfoSticker);
            String stickerId = this.LIZLLL.getStickerId();
            if (stickerId != null) {
                C712020Rpd.LJIJJLI(stickerId, nLETrackSlot);
            }
            new InfoStickerUpdateOperation(this.LIZLLL).LJIIIIZZ(nLETrackSlot);
            nLETrackLJJJJI.LJJJJ(nLETrackSlot);
            this.LIZLLL.setUuid(nLETrackSlot.getUUID());
        }
    }
}
