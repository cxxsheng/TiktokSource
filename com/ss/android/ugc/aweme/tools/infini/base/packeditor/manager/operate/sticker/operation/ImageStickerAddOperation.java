package com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.sticker.operation;

import X.C712020Rpd;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLEResType;
import com.bytedance.ies.nle.editor_jni.NLEResourceNode;
import com.bytedance.ies.nle.editor_jni.NLESegmentImageSticker;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.ies.nle.editor_jni.NLETrackType;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.BaseOperation;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.sticker.bean.ImageStickerParams;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class ImageStickerAddOperation extends BaseOperation {
    public final ImageStickerParams LIZLLL;

    public ImageStickerAddOperation(ImageStickerParams params) {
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
        nLETrack.setExtra("follow_max", String.valueOf(this.LIZLLL.getEditorProEnabled()));
        NLETrackSlot nLETrackSlot = new NLETrackSlot();
        NLESegmentImageSticker nLESegmentImageSticker = new NLESegmentImageSticker();
        nLESegmentImageSticker.LJIIL(this.LIZLLL.getUseNewEffectProtocol());
        NLEResourceNode nLEResourceNode = new NLEResourceNode();
        nLEResourceNode.LJIILJJIL(this.LIZLLL.a);
        nLEResourceNode.LJIJ(NLEResType.IMAGE_STICKER);
        nLESegmentImageSticker.LJIIJJI(nLEResourceNode);
        nLETrackSlot.LJLIIL(nLESegmentImageSticker);
        nLETrackSlot.LJJIJIIJIL(this.LIZLLL.b);
        nLETrackSlot.LJJIJIIJI(this.LIZLLL.c);
        new ImageStickerUpdateOperation(this.LIZLLL).LJIIIIZZ(nLETrackSlot);
        nLETrackSlot.setExtra("previewIconPath", this.LIZLLL.getPreviewIconPath());
        nLETrack.LJJJJ(nLETrackSlot);
        nleModel.LJJJI(nLETrack);
        this.LIZLLL.setUuid(nLETrackSlot.getUUID());
        this.LIZLLL.setSlot(nLETrackSlot);
    }
}
