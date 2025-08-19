package com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.sticker.operation;

import X.C711440Roh;
import X.C713950Rsk;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLESegmentTextSticker;
import com.bytedance.ies.nle.editor_jni.NLESegmentTextTemplate;
import com.bytedance.ies.nle.editor_jni.NLETextTemplateClip;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.BaseOperation;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.sticker.bean.TextTemplateParams;
import java.util.ArrayList;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class TextTemplateUpdateOperation extends BaseOperation {
    public final TextTemplateParams LIZLLL;

    public TextTemplateUpdateOperation(TextTemplateParams params) {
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
            TextTemplateParams textTemplateParams = this.LIZLLL;
            String uuid = textTemplateParams.getUuid();
            Intrinsics.checkNotNull(uuid);
            textTemplateParams.setSlot(C711440Roh.LIZ(nleModel, uuid));
        }
        NLETrackSlot slot = this.LIZLLL.getSlot();
        if (slot != null) {
            LJIIIIZZ(slot);
        }
    }

    public final void LJIIIIZZ(NLETrackSlot slot) {
        Intrinsics.checkNotNullParameter(slot, "slot");
        slot.LJJIIJ(this.LIZLLL.getLayer());
        slot.LJJIJLIJ(this.LIZLLL.getStartTime() * 1000);
        long endTime = -2;
        if (this.LIZLLL.getEndTime() != -2) {
            endTime = this.LIZLLL.getEndTime() * 1000;
        }
        slot.LJJIII(endTime);
        slot.LJJIL(C713950Rsk.LIZ(this.LIZLLL.getX()));
        if (this.LIZLLL.getAlpha() == 0.0f) {
            slot.LJJIZ(10086.0f);
        } else {
            slot.LJJIZ(C713950Rsk.LIZIZ(this.LIZLLL.getY()));
        }
        slot.LJJIJIL(this.LIZLLL.getRotation());
        slot.LJJIJL(this.LIZLLL.getScale());
        if (this.LIZLLL.l) {
            NLESegmentTextSticker nLESegmentTextStickerLJIIIZ = NLESegmentTextSticker.LJIIIZ(slot.LJJLIIIJILLIZJL());
            if (nLESegmentTextStickerLJIIIZ != null) {
                for (Map.Entry<Integer, String> entry : this.LIZLLL.b.entrySet()) {
                    entry.getKey().intValue();
                    nLESegmentTextStickerLJIIIZ.LJIIL(entry.getValue());
                }
            }
        } else {
            NLESegmentTextTemplate nLESegmentTextTemplateLIZJ = NLESegmentTextTemplate.LIZJ(slot.LJJLIIIJILLIZJL());
            if (nLESegmentTextTemplateLIZJ != null) {
                for (Map.Entry<Integer, String> entry2 : this.LIZLLL.b.entrySet()) {
                    int iIntValue = entry2.getKey().intValue();
                    String value = entry2.getValue();
                    ArrayList<NLETextTemplateClip> arrayListLJFF = nLESegmentTextTemplateLIZJ.LJFF();
                    Intrinsics.checkNotNullExpressionValue(arrayListLJFF, "getTextClips(...)");
                    NLETextTemplateClip nLETextTemplateClip = (NLETextTemplateClip) CollectionsKt___CollectionsKt.getOrNull(arrayListLJFF, iIntValue);
                    if (nLETextTemplateClip != null) {
                        nLETextTemplateClip.LJ(value);
                    }
                }
            }
        }
        for (TextTemplateParams.TextTemplateBizDataKey textTemplateBizDataKey : TextTemplateParams.TextTemplateBizDataKey.values()) {
            String str = this.LIZLLL.z.get(textTemplateBizDataKey);
            if (str == null) {
                if (slot.hasExtra(textTemplateBizDataKey.name())) {
                    slot.removeExtraWithKey(textTemplateBizDataKey.name());
                }
            } else {
                slot.setExtra(textTemplateBizDataKey.name(), str);
            }
        }
    }
}
