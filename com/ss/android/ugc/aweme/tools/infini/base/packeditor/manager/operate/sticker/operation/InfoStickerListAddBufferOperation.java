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
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class InfoStickerListAddBufferOperation extends BaseOperation {
    public final List<InfoStickerParams> LIZLLL;

    public InfoStickerListAddBufferOperation(List<InfoStickerParams> paramsList) {
        Intrinsics.checkNotNullParameter(paramsList, "paramsList");
        this.LIZLLL = paramsList;
    }

    public static NLETrack LJIIIIZZ(InfoStickerParams infoStickerParams) {
        NLETrack nLETrack = new NLETrack();
        nLETrack.LJJIII(-2L);
        nLETrack.LJLIIL(NLETrackType.STICKER);
        nLETrack.setEnable(true);
        C712020Rpd.LJIL(nLETrack, infoStickerParams.getType().name());
        return nLETrack;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.BaseOperation
    public final void LIZJ(NLEModel nleModel) {
        NLETrack nLETrackLJIIIIZZ;
        NLETrack next;
        Intrinsics.checkNotNullParameter(nleModel, "nleModel");
        for (InfoStickerParams infoStickerParams : this.LIZLLL) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(" 1.executeNLE ");
            sb.append(infoStickerParams);
            LJFF(StringBuilderCache.release(sb));
            infoStickerParams.setBuffer(true);
            if (infoStickerParams.getSingleTrack()) {
                ArrayList<NLETrack> arrayListLJJLIIIJL = nleModel.LJJLIIIJL();
                Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJL, "getTracks(...)");
                Iterator<NLETrack> it = arrayListLJJLIIIJL.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        NLETrack nLETrack = next;
                        Intrinsics.checkNotNull(nLETrack);
                        if (Intrinsics.areEqual(C712020Rpd.LJIIJ(nLETrack), infoStickerParams.getType().name())) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                nLETrackLJIIIIZZ = next;
                if (nLETrackLJIIIIZZ == null) {
                    nLETrackLJIIIIZZ = LJIIIIZZ(infoStickerParams);
                    nleModel.LJJJI(nLETrackLJIIIIZZ);
                }
            } else {
                nLETrackLJIIIIZZ = LJIIIIZZ(infoStickerParams);
                nleModel.LJJJI(nLETrackLJIIIIZZ);
            }
            NLETrackSlot nLETrackSlot = new NLETrackSlot();
            NLESegmentInfoSticker nLESegmentInfoSticker = new NLESegmentInfoSticker();
            nLESegmentInfoSticker.LJIIL();
            nLETrackSlot.LJLIIL(nLESegmentInfoSticker);
            String stickerId = infoStickerParams.getStickerId();
            if (stickerId != null) {
                C712020Rpd.LJIJJLI(stickerId, nLETrackSlot);
            }
            new InfoStickerUpdateOperation(infoStickerParams).LJIIIIZZ(nLETrackSlot);
            nLETrackLJIIIIZZ.LJJJJ(nLETrackSlot);
            infoStickerParams.setUuid(nLETrackSlot.getUUID());
            infoStickerParams.setSlot(nLETrackSlot);
        }
    }
}
