package com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.sticker.operation;

import X.C0S1P;
import X.C711440Roh;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLESegmentTextSticker;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.BaseOperation;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class TextStickerUpdateOperation extends BaseOperation {
    public final C0S1P LIZLLL;

    public TextStickerUpdateOperation(C0S1P params) {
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
            C0S1P c0s1p = this.LIZLLL;
            String uuid = c0s1p.getUuid();
            Intrinsics.checkNotNull(uuid);
            c0s1p.setSlot(C711440Roh.LIZ(nleModel, uuid));
        }
        NLETrackSlot slot = this.LIZLLL.getSlot();
        if (slot != null) {
            LJIIIIZZ(slot);
        }
    }

    public final void LJIIIIZZ(NLETrackSlot slot) {
        Intrinsics.checkNotNullParameter(slot, "slot");
        NLESegmentTextSticker nLESegmentTextStickerLJIIIZ = NLESegmentTextSticker.LJIIIZ(slot.LJJLIIIJILLIZJL());
        if (nLESegmentTextStickerLJIIIZ != null && !Intrinsics.areEqual(nLESegmentTextStickerLJIIIZ.LJIILL(), this.LIZLLL.a)) {
            nLESegmentTextStickerLJIIIZ.LJIILIIL(this.LIZLLL.a);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("set effect sdk json string:");
            sb.append(this.LIZLLL.a);
            LJFF(StringBuilderCache.release(sb));
        }
        new BaseStickerUpdateOperation(this.LIZLLL).LJIIIIZZ(slot);
    }
}
