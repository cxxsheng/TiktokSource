package com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.sticker.operation;

import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.BaseOperation;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class SubtitleRemoveClipOperation extends BaseOperation {
    public final String LIZLLL;

    public SubtitleRemoveClipOperation(String uuid) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        this.LIZLLL = uuid;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.BaseOperation
    public final void LIZJ(NLEModel nleModel) {
        Intrinsics.checkNotNullParameter(nleModel, "nleModel");
        NLETrack nLETrackLJJJJI = nleModel.LJJJJI("StickerTrackType", "AUTO_SUBTITLE");
        if (nLETrackLJJJJI != null) {
            NLETrackSlot nLETrackSlotLJJJJZ = nLETrackLJJJJI.LJJJJZ(this.LIZLLL);
            if (nLETrackSlotLJJJJZ != null && nLETrackLJJJJI.LJJLIIIJLLLLLLLZ().size() == 1) {
                nleModel.LJJLIIIJLLLLLLLZ(nLETrackLJJJJI);
            } else {
                nLETrackLJJJJI.LJL(nLETrackSlotLJJJJZ);
            }
        }
    }
}
