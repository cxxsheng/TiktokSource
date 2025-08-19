package com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.sticker.operation;

import X.C711440Roh;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.BaseOperation;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.sticker.bean.BaseStickerParams;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class StickerRemoveOperation extends BaseOperation {
    public final BaseStickerParams LIZLLL;

    public StickerRemoveOperation(BaseStickerParams baseStickerParams) {
        Intrinsics.checkNotNullParameter(baseStickerParams, "baseStickerParams");
        this.LIZLLL = baseStickerParams;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" 0.init ");
        sb.append(baseStickerParams);
        LJFF(StringBuilderCache.release(sb));
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.BaseOperation
    public final void LIZJ(NLEModel nleModel) {
        Intrinsics.checkNotNullParameter(nleModel, "nleModel");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" 1.executeNLE ");
        sb.append(this.LIZLLL);
        LJFF(StringBuilderCache.release(sb));
        String uuid = this.LIZLLL.getUuid();
        Intrinsics.checkNotNull(uuid);
        Pair<NLETrack, NLETrackSlot> pairLIZIZ = C711440Roh.LIZIZ(nleModel, uuid);
        if (pairLIZIZ != null) {
            pairLIZIZ.getFirst().LJL(pairLIZIZ.getSecond());
            if (pairLIZIZ.getFirst().LJJLIIIJLLLLLLLZ().size() <= 0) {
                nleModel.LJJLIIIJLLLLLLLZ(pairLIZIZ.getFirst());
            }
        }
    }
}
