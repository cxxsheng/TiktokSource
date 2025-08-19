package com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.aienhance;

import X.C712020Rpd;
import com.bytedance.ies.nle.editor_jni.NLELokiResourceProtocol;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLEResType;
import com.bytedance.ies.nle.editor_jni.NLEResourceNode;
import com.bytedance.ies.nle.editor_jni.NLESegmentComposerFilter;
import com.bytedance.ies.nle.editor_jni.NLEStringStringPair;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.BaseOperation;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class UpdateAiEnhanceOperation extends BaseOperation {
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final float LJI;
    public final String LJII;

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.BaseOperation
    public final void LIZJ(NLEModel nleModel) {
        NLETrack next;
        Intrinsics.checkNotNullParameter(nleModel, "nleModel");
        ArrayList<NLETrack> arrayListLJJLIIIJL = nleModel.LJJLIIIJL();
        Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJL, "getTracks(...)");
        Iterator<NLETrack> it = arrayListLJJLIIIJL.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                NLETrack nLETrack = next;
                Intrinsics.checkNotNull(nLETrack);
                if (Intrinsics.areEqual(C712020Rpd.LJFF(nLETrack), "AI_ENHANCE") && Intrinsics.areEqual(nLETrack.getExtra("extra_effect_id"), this.LIZLLL)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        NLETrack nLETrack2 = next;
        if (nLETrack2 != null) {
            ArrayList<NLETrackSlot> arrayListLJJLIIIJLLLLLLLZ = nLETrack2.LJJLIIIJLLLLLLLZ();
            Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJLLLLLLLZ, "getSlots(...)");
            NLESegmentComposerFilter nLESegmentComposerFilterLJIILL = NLESegmentComposerFilter.LJIILL(((NLETrackSlot) CollectionsKt___CollectionsKt.first((List) arrayListLJJLIIIJLLLLLLLZ)).LJJLIIIJILLIZJL());
            Intrinsics.checkNotNullExpressionValue(nLESegmentComposerFilterLJIILL, "dynamicCast(...)");
            LJIIIIZZ(nLESegmentComposerFilterLJIILL);
            return;
        }
        NLETrack nLETrack3 = new NLETrack();
        C712020Rpd.LJIJ(nLETrack3, "AI_ENHANCE");
        nLETrack3.setExtra("extra_effect_id", this.LIZLLL);
        nleModel.LJJJI(nLETrack3);
        NLETrackSlot nLETrackSlot = new NLETrackSlot();
        NLESegmentComposerFilter nLESegmentComposerFilter = new NLESegmentComposerFilter();
        NLEResourceNode nLEResourceNode = new NLEResourceNode();
        nLEResourceNode.LJIILL(new NLELokiResourceProtocol(this.LIZLLL).LIZIZ());
        nLEResourceNode.LJIILJJIL(this.LJ);
        nLEResourceNode.LJIJ(NLEResType.COMPOSER);
        nLEResourceNode.setExtra("ResId", this.LIZLLL);
        LJIIIIZZ(nLESegmentComposerFilter);
        nLESegmentComposerFilter.LJIIIZ(nLEResourceNode);
        nLETrackSlot.LJLIIL(nLESegmentComposerFilter);
        nLETrackSlot.LJJIJLIJ(0L);
        nLETrackSlot.LJJIII(-2L);
        nLETrack3.LJJJJ(nLETrackSlot);
    }

    public final void LJIIIIZZ(NLESegmentComposerFilter nLESegmentComposerFilter) {
        NLEStringStringPair nLEStringStringPair;
        NLEStringStringPair next;
        NLEStringStringPair next2;
        ArrayList<NLEStringStringPair> arrayListLJIJ = nLESegmentComposerFilter.LJIJ();
        Intrinsics.checkNotNullExpressionValue(arrayListLJIJ, "getRenderCacheStringss(...)");
        Iterator<NLEStringStringPair> it = arrayListLJIJ.iterator();
        while (true) {
            nLEStringStringPair = null;
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(next.LIZIZ(), "auto_enhance_filepath")) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        NLEStringStringPair nLEStringStringPair2 = next;
        if (nLEStringStringPair2 != null) {
            nLEStringStringPair2.LIZLLL(this.LJFF);
        } else {
            NLEStringStringPair nLEStringStringPair3 = new NLEStringStringPair();
            nLEStringStringPair3.LIZJ("auto_enhance_filepath");
            nLEStringStringPair3.LIZLLL(this.LJFF);
            nLESegmentComposerFilter.LJIILJJIL(nLEStringStringPair3);
        }
        ArrayList<NLEStringStringPair> arrayListLJIJ2 = nLESegmentComposerFilter.LJIJ();
        Intrinsics.checkNotNullExpressionValue(arrayListLJIJ2, "getRenderCacheStringss(...)");
        Iterator<NLEStringStringPair> it2 = arrayListLJIJ2.iterator();
        while (true) {
            if (it2.hasNext()) {
                next2 = it2.next();
                if (Intrinsics.areEqual(next2.LIZIZ(), "auto_enhance_intensity")) {
                    break;
                }
            } else {
                next2 = null;
                break;
            }
        }
        NLEStringStringPair nLEStringStringPair4 = next2;
        if (nLEStringStringPair4 != null) {
            nLEStringStringPair4.LIZLLL(String.valueOf(this.LJI));
        } else {
            NLEStringStringPair nLEStringStringPair5 = new NLEStringStringPair();
            nLEStringStringPair5.LIZJ("auto_enhance_intensity");
            nLEStringStringPair5.LIZLLL(String.valueOf(this.LJI));
            nLESegmentComposerFilter.LJIILJJIL(nLEStringStringPair5);
        }
        ArrayList<NLEStringStringPair> arrayListLJIJ3 = nLESegmentComposerFilter.LJIJ();
        Intrinsics.checkNotNullExpressionValue(arrayListLJIJ3, "getRenderCacheStringss(...)");
        Iterator<NLEStringStringPair> it3 = arrayListLJIJ3.iterator();
        while (true) {
            if (!it3.hasNext()) {
                break;
            }
            NLEStringStringPair next3 = it3.next();
            if (Intrinsics.areEqual(next3.LIZIZ(), "auto_enhance_luttag")) {
                nLEStringStringPair = next3;
                break;
            }
        }
        NLEStringStringPair nLEStringStringPair6 = nLEStringStringPair;
        if (nLEStringStringPair6 != null) {
            nLEStringStringPair6.LIZLLL(this.LJII);
            return;
        }
        NLEStringStringPair nLEStringStringPair7 = new NLEStringStringPair();
        nLEStringStringPair7.LIZJ("auto_enhance_luttag");
        nLEStringStringPair7.LIZLLL(this.LJII);
        nLESegmentComposerFilter.LJIILJJIL(nLEStringStringPair7);
    }

    public UpdateAiEnhanceOperation(String resId, String resFile, String originPath, float f, String featureTag) {
        Intrinsics.checkNotNullParameter(resId, "resId");
        Intrinsics.checkNotNullParameter(resFile, "resFile");
        Intrinsics.checkNotNullParameter(originPath, "originPath");
        Intrinsics.checkNotNullParameter(featureTag, "featureTag");
        this.LIZLLL = resId;
        this.LJ = resFile;
        this.LJFF = originPath;
        this.LJI = f;
        this.LJII = featureTag;
        LJFF(" 0.init");
    }
}
