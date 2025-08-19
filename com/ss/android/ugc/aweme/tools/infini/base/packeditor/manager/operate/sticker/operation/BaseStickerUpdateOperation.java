package com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.sticker.operation;

import X.C711440Roh;
import X.C713800RsV;
import X.C713950Rsk;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLEResourceNode;
import com.bytedance.ies.nle.editor_jni.NLESegmentSticker;
import com.bytedance.ies.nle.editor_jni.NLEStyStickerAnim;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.BaseOperation;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.sticker.bean.BaseStickerParams;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class BaseStickerUpdateOperation extends BaseOperation {
    public final BaseStickerParams LIZLLL;

    public BaseStickerUpdateOperation(BaseStickerParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.LIZLLL = params;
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
            BaseStickerParams baseStickerParams = this.LIZLLL;
            String uuid = baseStickerParams.getUuid();
            Intrinsics.checkNotNull(uuid);
            baseStickerParams.setSlot(C711440Roh.LIZ(nleModel, uuid));
        }
        NLETrackSlot slot = this.LIZLLL.getSlot();
        if (slot != null) {
            LJIIIIZZ(slot);
        }
    }

    public final void LJIIIIZZ(NLETrackSlot slot) {
        int iIntValue;
        Intrinsics.checkNotNullParameter(slot, "slot");
        slot.LJJIIJ(this.LIZLLL.getLayer());
        slot.LJJIJLIJ(this.LIZLLL.getStartTime() * 1000);
        long endTime = -2;
        if (this.LIZLLL.getEndTime() != -2) {
            endTime = this.LIZLLL.getEndTime() * 1000;
        }
        slot.LJJIII(endTime);
        slot.LJJIL(C713950Rsk.LIZ(this.LIZLLL.getX()));
        slot.LJJIZ(C713950Rsk.LIZIZ(this.LIZLLL.getY()));
        slot.LJJIJIL(this.LIZLLL.getRotation());
        slot.LJJIJL(this.LIZLLL.getScale());
        slot.LJJIIZI(this.LIZLLL.getMirrorX());
        slot.LJJIJ(this.LIZLLL.getMirrorY());
        slot.setExtra("previewIconPath", this.LIZLLL.getPreviewIconPath());
        NLESegmentSticker nLESegmentStickerLIZ = NLESegmentSticker.LIZ(slot.LJJLIIIJILLIZJL());
        if (nLESegmentStickerLIZ != null) {
            nLESegmentStickerLIZ.setAlpha(this.LIZLLL.getAlpha());
            if (this.LIZLLL.getAnimation() == null) {
                nLESegmentStickerLIZ.LJFF(null);
                return;
            }
            C713800RsV animation = this.LIZLLL.getAnimation();
            if (animation == null) {
                return;
            }
            if (nLESegmentStickerLIZ.LIZIZ() == null) {
                nLESegmentStickerLIZ.LJFF(new NLEStyStickerAnim());
            }
            NLEStyStickerAnim nLEStyStickerAnimLIZIZ = nLESegmentStickerLIZ.LIZIZ();
            Integer num = animation.LIZJ;
            int iIntValue2 = 0;
            if (num != null) {
                Intrinsics.checkNotNull(num);
                iIntValue = (int) (num.intValue() * 1000);
            } else {
                iIntValue = 0;
            }
            nLEStyStickerAnimLIZIZ.LJIIIZ(iIntValue);
            Integer num2 = animation.LJ;
            if (num2 != null) {
                Intrinsics.checkNotNull(num2);
                iIntValue2 = (int) (num2.intValue() * 1000);
            }
            nLEStyStickerAnimLIZIZ.LJIIL(iIntValue2);
            nLEStyStickerAnimLIZIZ.LJIIJ(animation.LIZ);
            String str = animation.LIZIZ;
            if (str != null) {
                if (nLEStyStickerAnimLIZIZ.LIZIZ() == null) {
                    nLEStyStickerAnimLIZIZ.LJIIIIZZ(new NLEResourceNode());
                }
                nLEStyStickerAnimLIZIZ.LIZIZ().LJIILJJIL(str);
            }
            String str2 = animation.LIZLLL;
            if (str2 == null) {
                return;
            }
            if (nLEStyStickerAnimLIZIZ.LJ() == null) {
                nLEStyStickerAnimLIZIZ.LJIIJJI(new NLEResourceNode());
            }
            nLEStyStickerAnimLIZIZ.LJ().LJIILJJIL(str2);
        }
    }
}
