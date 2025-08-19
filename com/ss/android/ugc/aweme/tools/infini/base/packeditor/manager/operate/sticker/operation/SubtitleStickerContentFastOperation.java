package com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.sticker.operation;

import X.C713850Rsa;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.BaseOperation;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class SubtitleStickerContentFastOperation extends BaseOperation {
    public final C713850Rsa LIZLLL;
    public final int LJ;
    public final int LJFF;

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.BaseOperation
    public final void LIZJ(NLEModel nleModel) {
        NLETrackSlot nLETrackSlotLJJJJZ;
        Intrinsics.checkNotNullParameter(nleModel, "nleModel");
        NLETrack nLETrackLJJJJI = nleModel.LJJJJI("StickerTrackType", "AUTO_SUBTITLE");
        if (nLETrackLJJJJI != null && (nLETrackSlotLJJJJZ = nLETrackLJJJJI.LJJJJZ(this.LIZLLL.LIZ)) != null) {
            nLETrackSlotLJJJJZ.LJJIJLIJ(this.LJ * 1000);
            nLETrackSlotLJJJJZ.LJJIII(this.LJFF * 1000);
            nLETrackSlotLJJJJZ.setExtra(MiPushMessage.KEY_CONTENT, this.LIZLLL.LJII);
        }
    }

    public SubtitleStickerContentFastOperation(C713850Rsa styleParams, int i, int i2) {
        Intrinsics.checkNotNullParameter(styleParams, "styleParams");
        this.LIZLLL = styleParams;
        this.LJ = i;
        this.LJFF = i2;
    }
}
