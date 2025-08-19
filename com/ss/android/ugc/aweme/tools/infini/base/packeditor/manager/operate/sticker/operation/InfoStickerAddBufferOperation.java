package com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.sticker.operation;

import X.C712020Rpd;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLESegmentInfoSticker;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.ies.nle.editor_jni.NLETrackType;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.BaseOperation;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.sticker.bean.InfoStickerParams;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class InfoStickerAddBufferOperation extends BaseOperation {
    public final InfoStickerParams LIZLLL;

    public final NLETrack LJIIIIZZ() {
        NLETrack nLETrack = new NLETrack();
        nLETrack.LJJIII(-2L);
        nLETrack.LJLIIL(NLETrackType.STICKER);
        nLETrack.setEnable(true);
        C712020Rpd.LJIL(nLETrack, this.LIZLLL.getType().name());
        return nLETrack;
    }

    public InfoStickerAddBufferOperation(InfoStickerParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.LIZLLL = params;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" 0.init ");
        sb.append(params);
        LJFF(StringBuilderCache.release(sb));
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.BaseOperation
    public final void LIZJ(NLEModel nleModel) {
        NLETrack nLETrackLJIIIIZZ;
        NLETrack next;
        Intrinsics.checkNotNullParameter(nleModel, "nleModel");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" 1.executeNLE ");
        sb.append(this.LIZLLL);
        LJFF(StringBuilderCache.release(sb));
        if (this.LIZLLL.getSingleTrack()) {
            ArrayList<NLETrack> arrayListLJJLIIIJL = nleModel.LJJLIIIJL();
            Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJL, "getTracks(...)");
            Iterator<NLETrack> it = arrayListLJJLIIIJL.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    NLETrack nLETrack = next;
                    Intrinsics.checkNotNull(nLETrack);
                    if (Intrinsics.areEqual(C712020Rpd.LJIIJ(nLETrack), this.LIZLLL.getType().name())) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            nLETrackLJIIIIZZ = next;
            if (nLETrackLJIIIIZZ == null) {
                nLETrackLJIIIIZZ = LJIIIIZZ();
                nleModel.LJJJI(nLETrackLJIIIIZZ);
            }
        } else {
            nLETrackLJIIIIZZ = LJIIIIZZ();
            nleModel.LJJJI(nLETrackLJIIIIZZ);
        }
        NLETrackSlot nLETrackSlot = new NLETrackSlot();
        NLESegmentInfoSticker nLESegmentInfoSticker = new NLESegmentInfoSticker();
        nLESegmentInfoSticker.LJIIL();
        nLETrackSlot.LJLIIL(nLESegmentInfoSticker);
        String stickerId = this.LIZLLL.getStickerId();
        if (stickerId != null) {
            C712020Rpd.LJIJJLI(stickerId, nLETrackSlot);
        }
        new InfoStickerUpdateOperation(this.LIZLLL).LJIIIIZZ(nLETrackSlot);
        nLETrackLJIIIIZZ.LJJJJ(nLETrackSlot);
        this.LIZLLL.setUuid(nLETrackSlot.getUUID());
        this.LIZLLL.setSlot(nLETrackSlot);
    }
}
