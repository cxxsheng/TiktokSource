package com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.sticker.operation;

import X.C711440Roh;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLEResourceNode;
import com.bytedance.ies.nle.editor_jni.NLESegmentImageSticker;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.BaseOperation;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.sticker.bean.ImageStickerParams;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class ImageStickerUpdateOperation extends BaseOperation {
    public final ImageStickerParams LIZLLL;

    public ImageStickerUpdateOperation(ImageStickerParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.LIZLLL = params;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" 0.init ");
        sb.append(params);
        LJFF(StringBuilderCache.release(sb));
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.BaseOperation
    public final void LIZJ(NLEModel nleModel) {
        Intrinsics.checkNotNullParameter(nleModel, "nleModel");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" 1.executeNLE ");
        sb.append(this.LIZLLL);
        LJFF(StringBuilderCache.release(sb));
        if (this.LIZLLL.getSlot() == null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(" 1.executeNLE ");
            sb2.append(this.LIZLLL);
            sb2.append(" no cache");
            LJFF(StringBuilderCache.release(sb2));
            ImageStickerParams imageStickerParams = this.LIZLLL;
            String uuid = imageStickerParams.getUuid();
            Intrinsics.checkNotNull(uuid);
            imageStickerParams.setSlot(C711440Roh.LIZ(nleModel, uuid));
        }
        NLETrackSlot slot = this.LIZLLL.getSlot();
        if (slot != null) {
            LJIIIIZZ(slot);
        }
    }

    public final void LJIIIIZZ(NLETrackSlot slot) {
        Intrinsics.checkNotNullParameter(slot, "slot");
        if (NLESegmentImageSticker.LJIIIZ(slot.LJJLIIIJILLIZJL()) != null) {
            if (this.LIZLLL.d != null) {
                if (slot.LJJLIIIJJIZ() == null) {
                    slot.LJLIL(new NLEResourceNode());
                }
                slot.LJJLIIIJJIZ().LJIILJJIL(this.LIZLLL.d);
            } else {
                slot.LJLIL(null);
            }
            slot.LJJIJIIJIL(this.LIZLLL.b);
            slot.LJJIJIIJI(this.LIZLLL.c);
        }
        new BaseStickerUpdateOperation(this.LIZLLL).LJIIIIZZ(slot);
    }
}
