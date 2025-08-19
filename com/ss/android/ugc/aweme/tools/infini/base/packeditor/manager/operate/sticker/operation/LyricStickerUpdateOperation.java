package com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.sticker.operation;

import X.C711440Roh;
import X.C713830RsY;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLEResType;
import com.bytedance.ies.nle.editor_jni.NLEResourceNode;
import com.bytedance.ies.nle.editor_jni.NLESegmentSubtitleSticker;
import com.bytedance.ies.nle.editor_jni.NLEStyStickerAnim;
import com.bytedance.ies.nle.editor_jni.NLEStyText;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.BaseOperation;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class LyricStickerUpdateOperation extends BaseOperation {
    public final C713830RsY LIZLLL;

    public LyricStickerUpdateOperation(C713830RsY lyricStickerParams) {
        Intrinsics.checkNotNullParameter(lyricStickerParams, "lyricStickerParams");
        this.LIZLLL = lyricStickerParams;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" 0.init ");
        sb.append(lyricStickerParams);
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
            C713830RsY c713830RsY = this.LIZLLL;
            String uuid = c713830RsY.getUuid();
            Intrinsics.checkNotNull(uuid);
            c713830RsY.setSlot(C711440Roh.LIZ(nleModel, uuid));
        }
        NLETrackSlot slot = this.LIZLLL.getSlot();
        if (slot != null) {
            LJIIIIZZ(slot);
        }
    }

    public final void LJIIIIZZ(NLETrackSlot slot) {
        Intrinsics.checkNotNullParameter(slot, "slot");
        NLESegmentSubtitleSticker nLESegmentSubtitleStickerLJIIIZ = NLESegmentSubtitleSticker.LJIIIZ(slot.LJJLIIIJILLIZJL());
        if (nLESegmentSubtitleStickerLJIIIZ != null) {
            nLESegmentSubtitleStickerLJIIIZ.LJIIIIZZ(this.LIZLLL.l);
            String str = this.LIZLLL.d;
            if (str != null) {
                if (nLESegmentSubtitleStickerLJIIIZ.LJIIL() == null) {
                    NLEResourceNode nLEResourceNode = new NLEResourceNode();
                    nLEResourceNode.LJIJ(NLEResType.SRT);
                    nLESegmentSubtitleStickerLJIIIZ.LJIIZILJ(nLEResourceNode);
                }
                nLESegmentSubtitleStickerLJIIIZ.LJIIL().LJIILJJIL(str);
            }
            C713830RsY c713830RsY = this.LIZLLL;
            if (c713830RsY.f == null && c713830RsY.g == null) {
                nLESegmentSubtitleStickerLJIIIZ.LJIJ(null);
            } else {
                if (nLESegmentSubtitleStickerLJIIIZ.LJIILIIL() == null) {
                    nLESegmentSubtitleStickerLJIIIZ.LJIJ(new NLEStyText());
                }
                if (this.LIZLLL.f != null) {
                    if (nLESegmentSubtitleStickerLJIIIZ.LJIILIIL().LJIIJ() == null) {
                        NLEStyText nLEStyTextLJIILIIL = nLESegmentSubtitleStickerLJIIIZ.LJIILIIL();
                        NLEResourceNode nLEResourceNode2 = new NLEResourceNode();
                        nLEResourceNode2.LJIJ(NLEResType.FONT);
                        nLEStyTextLJIILIIL.LJJIZ(nLEResourceNode2);
                    }
                    nLESegmentSubtitleStickerLJIIIZ.LJIILIIL().LJIIJ().LJIILJJIL(this.LIZLLL.f);
                } else {
                    nLESegmentSubtitleStickerLJIIIZ.LJIILIIL().LJJIZ(null);
                }
                if (this.LIZLLL.g != null) {
                    NLEStyText nLEStyTextLJIILIIL2 = nLESegmentSubtitleStickerLJIIIZ.LJIILIIL();
                    Intrinsics.checkNotNull(this.LIZLLL.g);
                    nLEStyTextLJIILIIL2.LJJJJI(r0.intValue());
                }
            }
            String str2 = this.LIZLLL.h;
            if (str2 != null) {
                nLESegmentSubtitleStickerLJIIIZ.LJIILL(str2);
            }
            nLESegmentSubtitleStickerLJIIIZ.setTimeClipStart(this.LIZLLL.j * 1000);
            long j = this.LIZLLL.k;
            long j2 = -2;
            if (j != -2) {
                j2 = j * 1000;
            }
            nLESegmentSubtitleStickerLJIIIZ.setTimeClipEnd(j2);
            if (nLESegmentSubtitleStickerLJIIIZ.LIZIZ() == null) {
                nLESegmentSubtitleStickerLJIIIZ.LJFF(new NLEStyStickerAnim());
            }
            nLESegmentSubtitleStickerLJIIIZ.LIZIZ().LJIIJ(this.LIZLLL.i);
        }
        new BaseStickerUpdateOperation(this.LIZLLL).LJIIIIZZ(slot);
    }
}
