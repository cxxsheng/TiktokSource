package com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.image;

import X.C712020Rpd;
import X.C771590U8k;
import com.bytedance.ies.nle.editor_jni.NLEEditorJniJNI;
import com.bytedance.ies.nle.editor_jni.NLEMediaPublicJniJNI;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLENode;
import com.bytedance.ies.nle.editor_jni.NLEResourceComposite;
import com.bytedance.ies.nle.editor_jni.NLESegment;
import com.bytedance.ies.nle.editor_jni.NLESegmentComposite;
import com.bytedance.ies.nle.editor_jni.NLESegmentVideo;
import com.bytedance.ies.nle.editor_jni.NLEStyCanvas;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackImageTemplateEffect;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.ies.nle.editor_jni.NLETrackType;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.BaseOperation;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class ImageTemplateAddOperation extends BaseOperation {
    public final C771590U8k LIZLLL;

    public ImageTemplateAddOperation(C771590U8k params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.LIZLLL = params;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.BaseOperation
    public final void LIZJ(NLEModel nleModel) {
        NLETrack next;
        NLETrackSlot nLETrackSlotLJJLIIIJL;
        NLEResourceComposite nLEResourceCompositeLIZ;
        NLESegmentVideo nLESegmentVideoDynamicCast;
        boolean zBooleanValue;
        Intrinsics.checkNotNullParameter(nleModel, "nleModel");
        NLETrack nLETrackLJJJLL = nleModel.LJJJLL();
        if (nLETrackLJJJLL.LJJLIIIJLLLLLLLZ() != null && this.LIZLLL.LIZIZ != null && nLETrackLJJJLL.LJJLIIIJLLLLLLLZ().size() > 0 && (nLESegmentVideoDynamicCast = NLESegmentVideo.dynamicCast((NLENode) nLETrackLJJJLL.LJJLIIIJL(0).LJJLIIIJILLIZJL())) != null) {
            if (nLESegmentVideoDynamicCast.getCanvasStyle() == null) {
                nLESegmentVideoDynamicCast.setCanvasStyle(new NLEStyCanvas());
            } else {
                NLEStyCanvas nLEStyCanvasLIZ = NLEStyCanvas.LIZ(nLESegmentVideoDynamicCast.getCanvasStyle());
                Intrinsics.checkNotNullExpressionValue(nLEStyCanvasLIZ, "dynamicCast(...)");
                Boolean bool = this.LIZLLL.LIZIZ;
                if (bool != null) {
                    zBooleanValue = bool.booleanValue();
                } else {
                    zBooleanValue = false;
                }
                C712020Rpd.LJIJI(nLEStyCanvasLIZ, zBooleanValue);
            }
        }
        C771590U8k c771590U8k = this.LIZLLL;
        NLEModel nLEModel = c771590U8k.LIZ;
        if (nLEModel == null) {
            String str = c771590U8k.LIZJ;
            if (str != null && str.length() > 0) {
                long jNLEImageTemplateEffectUtil_openImageTemplateAsEffect__SWIG_0 = NLEMediaPublicJniJNI.NLEImageTemplateEffectUtil_openImageTemplateAsEffect__SWIG_0(str, LJ().LIZJ().LJJIII().getPreviewInfo().getRenderCanvasWidth(), LJ().LIZJ().LJJIII().getPreviewInfo().getRenderCanvasHeight(), LJ().LIZJ().LJJIII().getPreviewInfo().getCanvasWidthOnSurface(), LJ().LIZJ().LJJIII().getPreviewInfo().getCanvasHeightOnSurface(), this.LIZLLL.LIZLLL);
                if (jNLEImageTemplateEffectUtil_openImageTemplateAsEffect__SWIG_0 == 0 || (nLEModel = new NLEModel(jNLEImageTemplateEffectUtil_openImageTemplateAsEffect__SWIG_0, true)) == null) {
                    return;
                }
            } else {
                return;
            }
        }
        ArrayList<NLETrack> arrayListLJJLIIIJL = nleModel.LJJLIIIJL();
        Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJL, "getTracks(...)");
        Iterator<NLETrack> it = arrayListLJJLIIIJL.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (next.LJJLJ() == NLETrackType.IMAGE_TEMPLATE_EFFECT) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        NLETrack nLETrack = next;
        if (nLETrack != null) {
            nLETrack.setEnable(true);
            long jNLETrackImageTemplateEffect_dynamicCast = NLEEditorJniJNI.NLETrackImageTemplateEffect_dynamicCast(NLENode.getCPtr(nLETrack), nLETrack);
            if (jNLETrackImageTemplateEffect_dynamicCast != 0 && (nLETrackSlotLJJLIIIJL = new NLETrackImageTemplateEffect(jNLETrackImageTemplateEffect_dynamicCast, true).LJJLIIIJL(0)) != null) {
                nLETrackSlotLJJLIIIJL.LJJIII(-2L);
                nLETrackSlotLJJLIIIJL.setName("IMAGE_TEMPLATE");
                NLESegment nLESegmentLJJLIIIJILLIZJL = nLETrackSlotLJJLIIIJL.LJJLIIIJILLIZJL();
                long jNLESegmentComposite_dynamicCast = NLEEditorJniJNI.NLESegmentComposite_dynamicCast(NLENode.getCPtr(nLESegmentLJJLIIIJILLIZJL), nLESegmentLJJLIIIJILLIZJL);
                if (jNLESegmentComposite_dynamicCast != 0 && (nLEResourceCompositeLIZ = new NLESegmentComposite(jNLESegmentComposite_dynamicCast, true).LIZ()) != null) {
                    nLEResourceCompositeLIZ.LJIJJLI(nLEModel);
                }
            }
        } else {
            NLETrack nLETrackImageTemplateEffect = new NLETrackImageTemplateEffect();
            NLETrackSlot nLETrackSlot = new NLETrackSlot();
            NLESegmentComposite nLESegmentComposite = new NLESegmentComposite();
            NLEResourceComposite nLEResourceComposite = new NLEResourceComposite();
            nLEResourceComposite.LJIJJLI(nLEModel);
            nLESegmentComposite.LIZIZ(nLEResourceComposite);
            nLETrackSlot.LJLIIL(nLESegmentComposite);
            nLETrackSlot.LJJIII(-2L);
            nLETrackSlot.setName("IMAGE_TEMPLATE");
            nLETrackImageTemplateEffect.LJJJJ(nLETrackSlot);
            nleModel.LJJJI(nLETrackImageTemplateEffect);
        }
        this.LIZLLL.LIZ = nLEModel;
    }
}
