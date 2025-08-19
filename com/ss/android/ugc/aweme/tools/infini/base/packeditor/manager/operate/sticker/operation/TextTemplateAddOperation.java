package com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.sticker.operation;

import X.C712020Rpd;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLEResourceNode;
import com.bytedance.ies.nle.editor_jni.NLESegmentTextTemplate;
import com.bytedance.ies.nle.editor_jni.NLEStyText;
import com.bytedance.ies.nle.editor_jni.NLETextTemplateClip;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.ies.nle.editor_jni.NLETrackType;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.BaseOperation;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.sticker.bean.TextTemplateParams;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class TextTemplateAddOperation extends BaseOperation {
    public final TextTemplateParams LIZLLL;

    public TextTemplateAddOperation(TextTemplateParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.LIZLLL = params;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" 0.init ");
        sb.append(params);
        LJFF(StringBuilderCache.release(sb));
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.BaseOperation
    public final void LIZJ(NLEModel nleModel) {
        NLEResourceNode nLEResourceNodeLJIIJ;
        Intrinsics.checkNotNullParameter(nleModel, "nleModel");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" 1.executeNLE ");
        sb.append(this.LIZLLL);
        LJFF(StringBuilderCache.release(sb));
        NLETrack nLETrack = new NLETrack();
        nLETrack.LJLIIL(NLETrackType.STICKER);
        nLETrack.setEnable(true);
        C712020Rpd.LJIL(nLETrack, this.LIZLLL.getType().name());
        C712020Rpd.LJIJJ(nLETrack, this.LIZLLL.getPresetUUIDs());
        NLETrackSlot nLETrackSlot = new NLETrackSlot();
        NLESegmentTextTemplate nLESegmentTextTemplate = new NLESegmentTextTemplate();
        nLESegmentTextTemplate.LJII(this.LIZLLL.getUseNewEffectProtocol());
        NLEResourceNode nLEResourceNode = new NLEResourceNode();
        nLEResourceNode.LJIILJJIL(this.LIZLLL.a);
        nLEResourceNode.LJIIL(this.LIZLLL.f);
        nLESegmentTextTemplate.LJI(nLEResourceNode);
        int i = 0;
        for (Object obj : this.LIZLLL.i) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            NLEResourceNode nLEResourceNode2 = new NLEResourceNode();
            nLEResourceNode2.LJIILJJIL((String) obj);
            nLEResourceNode2.LJIILL(this.LIZLLL.h.get(i));
            nLESegmentTextTemplate.LIZ(nLEResourceNode2);
            i = i2;
        }
        int i3 = 0;
        for (Object obj2 : this.LIZLLL.j) {
            int i4 = i3 + 1;
            if (i3 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            NLEStyText nLEStyText = (NLEStyText) obj2;
            NLETextTemplateClip nLETextTemplateClip = new NLETextTemplateClip();
            nLETextTemplateClip.LJI(i3);
            nLETextTemplateClip.LJ(this.LIZLLL.b.get(Integer.valueOf(i3)));
            nLETextTemplateClip.LJFF(nLEStyText);
            if (nLEStyText != null && (nLEResourceNodeLJIIJ = nLEStyText.LJIIJ()) != null) {
                TextTemplateParams textTemplateParams = this.LIZLLL;
                int iIndexOf = CollectionsKt___CollectionsKt.indexOf((List<? extends V>) textTemplateParams.h, textTemplateParams.e.get(Integer.valueOf(i3)));
                if (iIndexOf != -1) {
                    nLEResourceNodeLJIIJ.LJIILL(this.LIZLLL.h.get(iIndexOf));
                    nLEResourceNodeLJIIJ.LJIILJJIL(this.LIZLLL.i.get(iIndexOf));
                }
            }
            nLESegmentTextTemplate.LIZIZ(nLETextTemplateClip);
            i3 = i4;
        }
        for (TextTemplateParams.TextTemplateBizDataKey textTemplateBizDataKey : TextTemplateParams.TextTemplateBizDataKey.values()) {
            String str = this.LIZLLL.z.get(textTemplateBizDataKey);
            if (str != null) {
                nLESegmentTextTemplate.setExtra(textTemplateBizDataKey.name(), str);
            }
        }
        nLETrackSlot.LJLIIL(nLESegmentTextTemplate);
        new TextTemplateUpdateOperation(this.LIZLLL).LJIIIIZZ(nLETrackSlot);
        nLETrack.LJJJJ(nLETrackSlot);
        nleModel.LJJJI(nLETrack);
        this.LIZLLL.setUuid(nLETrackSlot.getUUID());
        this.LIZLLL.setSlot(nLETrackSlot);
    }
}
