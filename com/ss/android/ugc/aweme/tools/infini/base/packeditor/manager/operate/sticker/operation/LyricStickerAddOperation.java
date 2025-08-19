package com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.sticker.operation;

import X.C712000Rpb;
import X.C712020Rpd;
import X.C713830RsY;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLEResType;
import com.bytedance.ies.nle.editor_jni.NLEResourceNode;
import com.bytedance.ies.nle.editor_jni.NLESegmentSubtitleSticker;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.ies.nle.editor_jni.NLETrackType;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.BaseOperation;
import java.util.ArrayList;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class LyricStickerAddOperation extends BaseOperation {
    public final C713830RsY LIZLLL;

    public LyricStickerAddOperation(C713830RsY params) {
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
        NLETrack nLETrack = new NLETrack();
        nLETrack.LJLIIL(NLETrackType.STICKER);
        nLETrack.setEnable(true);
        C712020Rpd.LJIL(nLETrack, this.LIZLLL.getType().name());
        NLETrackSlot nLETrackSlot = new NLETrackSlot();
        NLESegmentSubtitleSticker nLESegmentSubtitleSticker = new NLESegmentSubtitleSticker();
        NLEResourceNode nLEResourceNode = new NLEResourceNode();
        String str = this.LIZLLL.a;
        String str2 = "";
        if (str == null) {
            str = "";
        }
        nLEResourceNode.LJIILJJIL(str);
        nLEResourceNode.LJIJ(NLEResType.SUBTITLE_STICKER);
        String strLIZ = C712000Rpb.LIZ(this.LIZLLL.c);
        if (strLIZ != null) {
            str2 = strLIZ;
        }
        nLEResourceNode.LJIILL(str2);
        nLESegmentSubtitleSticker.LJIILLIIL(nLEResourceNode);
        String[] strArr = this.LIZLLL.b;
        if (strArr != null && strArr.length != 0) {
            ArrayList<String> arrayList = new ArrayList<>();
            CollectionsKt__MutableCollectionsKt.addAll(arrayList, strArr);
            nLESegmentSubtitleSticker.LJII(arrayList);
        }
        nLETrackSlot.LJLIIL(nLESegmentSubtitleSticker);
        nLETrackSlot.LJJIJLIJ(0L);
        nLETrackSlot.LJJIII(-2L);
        String str3 = this.LIZLLL.c;
        if (str3 != null) {
            C712020Rpd.LJIJJLI(str3, nLETrackSlot);
        }
        new LyricStickerUpdateOperation(this.LIZLLL).LJIIIIZZ(nLETrackSlot);
        nLETrack.LJJJJ(nLETrackSlot);
        nleModel.LJJJI(nLETrack);
        this.LIZLLL.setUuid(nLETrackSlot.getUUID());
        this.LIZLLL.setSlot(nLETrackSlot);
    }
}
