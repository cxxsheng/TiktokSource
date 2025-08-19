package com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.effect.operation;

import X.C712000Rpb;
import X.C712020Rpd;
import X.C712040Rpf;
import X.C712050Rpg;
import X.C712060Rph;
import X.C712070Rpi;
import com.bytedance.ies.nle.editor_jni.NLEEditorJniJNI;
import com.bytedance.ies.nle.editor_jni.NLEError;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLENewEffectSegmentType;
import com.bytedance.ies.nle.editor_jni.NLENode;
import com.bytedance.ies.nle.editor_jni.NLEResTag;
import com.bytedance.ies.nle.editor_jni.NLEResType;
import com.bytedance.ies.nle.editor_jni.NLEResourceNode;
import com.bytedance.ies.nle.editor_jni.NLESegmentEffect;
import com.bytedance.ies.nle.editor_jni.NLESegmentVideo;
import com.bytedance.ies.nle.editor_jni.NLEStringFloatPair;
import com.bytedance.ies.nle.editor_jni.NLEStringStringPair;
import com.bytedance.ies.nle.editor_jni.NLEStyCanvas;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.ies.nle.editor_jni.NLETrackType;
import com.bytedance.ies.nle.editor_jni.ResourceType;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.BaseOperation;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes10.dex */
public final class AddEffectOperation extends BaseOperation {
    public final C712040Rpf LIZLLL;

    public AddEffectOperation(C712040Rpf params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.LIZLLL = params;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.BaseOperation
    public final void LIZJ(NLEModel nleModel) {
        NLESegmentEffect nLESegmentEffect;
        int iIntValue;
        C712060Rph c712060Rph;
        Iterator<String> itKeys;
        Double dValueOf;
        NLESegmentVideo nLESegmentVideoDynamicCast;
        boolean zBooleanValue;
        Intrinsics.checkNotNullParameter(nleModel, "nleModel");
        NLETrackSlot nLETrackSlot = new NLETrackSlot();
        Integer num = this.LIZLLL.LJIILL;
        if (num != null && num.intValue() == 1) {
            NLEError.swigToEnum(NLEEditorJniJNI.NLENewEffectProtocolUtil_convertPrefabToNLETrackSlot(NLENewEffectSegmentType.EFFECT_SEGMENT.swigValue(), 0, ResourceType.PREFAB.swigValue(), this.LIZLLL.LJ, NLETrackSlot.LJJJJZI(nLETrackSlot), nLETrackSlot, "", false, "", ""));
        }
        NLETrack nLETrackLJJJLL = nleModel.LJJJLL();
        if (nLETrackLJJJLL.LJJLIIIJLLLLLLLZ().size() > 0 && this.LIZLLL.LJIIJJI != null && (nLESegmentVideoDynamicCast = NLESegmentVideo.dynamicCast((NLENode) nLETrackLJJJLL.LJJLIIIJL(0).LJJLIIIJILLIZJL())) != null) {
            if (nLESegmentVideoDynamicCast.getCanvasStyle() == null) {
                nLESegmentVideoDynamicCast.setCanvasStyle(new NLEStyCanvas());
            } else {
                NLEStyCanvas nLEStyCanvasLIZ = NLEStyCanvas.LIZ(nLESegmentVideoDynamicCast.getCanvasStyle());
                Intrinsics.checkNotNullExpressionValue(nLEStyCanvasLIZ, "dynamicCast(...)");
                Boolean bool = this.LIZLLL.LJIIJJI;
                if (bool != null) {
                    zBooleanValue = bool.booleanValue();
                } else {
                    zBooleanValue = false;
                }
                C712020Rpd.LJIJI(nLEStyCanvasLIZ, zBooleanValue);
            }
        }
        Integer num2 = this.LIZLLL.LJIILL;
        if (num2 == null || num2.intValue() != 1 || (nLESegmentEffect = NLESegmentEffect.LIZLLL(nLETrackSlot.LJJLIIIJILLIZJL())) == null) {
            nLESegmentEffect = new NLESegmentEffect();
        }
        if (this.LIZLLL.LJIJI) {
            nLESegmentEffect.LJIJI(true);
            nLESegmentEffect.LJIJJ(NLENewEffectSegmentType.STICKER_SEGMENT);
            nLETrackSlot.LJJIIJ(1100);
        }
        nLESegmentEffect.LJIILJJIL(this.LIZLLL.LIZ);
        NLEResourceNode nLEResourceNode = new NLEResourceNode();
        nLEResourceNode.LJIJ(NLEResType.EFFECT);
        String str = this.LIZLLL.LJ;
        String str2 = "";
        if (str == null) {
            str = "";
        }
        nLEResourceNode.LJIILJJIL(str);
        String strLIZ = C712000Rpb.LIZ(this.LIZLLL.LJI);
        if (strLIZ == null) {
            strLIZ = "";
        }
        nLEResourceNode.LJIILL(strLIZ);
        String str3 = this.LIZLLL.LJIIL;
        if (str3 == null) {
            str3 = "";
        }
        nLESegmentEffect.LJIIL(str3);
        nLESegmentEffect.LJIJ(this.LIZLLL.LJIILIIL);
        C712040Rpf c712040Rpf = this.LIZLLL;
        if (c712040Rpf.LJIJI) {
            nLEResourceNode.LJIILLIIL(c712040Rpf.LJI);
        }
        nLESegmentEffect.LJIILL(nLEResourceNode);
        String str4 = this.LIZLLL.LJFF;
        if (str4 != null) {
            nLESegmentEffect.LJIILLIIL(str4);
        }
        C712040Rpf c712040Rpf2 = this.LIZLLL;
        C712040Rpf c712040Rpf3 = null;
        if ((c712040Rpf2 instanceof C712060Rph) && (c712060Rph = (C712060Rph) c712040Rpf2) != null) {
            nLESegmentEffect.getResource().LJIIZILJ(NLEResTag.AMAZING);
            nLESegmentEffect.LJIIJJI(c712060Rph.LJIJJLI);
            nLETrackSlot.LJJJ(c712060Rph.LJIJJ);
            JSONObject jSONObject = c712060Rph.LJIL;
            if (jSONObject != null && (itKeys = jSONObject.keys()) != null) {
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    JSONObject jSONObject2 = c712060Rph.LJIL;
                    if (jSONObject2 != null && (dValueOf = Double.valueOf(jSONObject2.optDouble(next))) != null) {
                        dValueOf.doubleValue();
                        NLEStringFloatPair nLEStringFloatPair = new NLEStringFloatPair();
                        nLEStringFloatPair.LJ(next);
                        nLEStringFloatPair.LJFF((float) dValueOf.doubleValue());
                        nLESegmentEffect.LIZ(nLEStringFloatPair);
                    }
                }
            }
        }
        C712040Rpf c712040Rpf4 = this.LIZLLL;
        if ((c712040Rpf4 instanceof C712070Rpi) && c712040Rpf4 != null) {
            nLESegmentEffect.getResource().LJIIZILJ(NLEResTag.NORMAL);
        }
        Map<String, String> map = this.LIZLLL.LJIILJJIL;
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                String key = entry.getKey();
                String value = entry.getValue();
                NLEStringStringPair nLEStringStringPair = new NLEStringStringPair();
                nLEStringStringPair.LIZJ(key);
                nLEStringStringPair.LIZLLL(value);
                nLESegmentEffect.LIZIZ(nLEStringStringPair);
            }
        }
        if (this.LIZLLL.LJIJ != null) {
            NLEResourceNode nLEResourceNode2 = new NLEResourceNode();
            nLEResourceNode2.LJIILJJIL(this.LIZLLL.LJIJ);
            String strLIZ2 = C712000Rpb.LIZ(this.LIZLLL.LJIIZILJ);
            if (strLIZ2 == null) {
                strLIZ2 = "";
            }
            nLEResourceNode2.LJIILL(strLIZ2);
            nLEResourceNode2.LJIILLIIL(this.LIZLLL.LJIILLIIL);
            nLESegmentEffect.LJIILIIL(nLEResourceNode2);
        }
        Integer num3 = this.LIZLLL.LJIILL;
        if (num3 != null && num3.intValue() == 2) {
            nLESegmentEffect.LJIJJ(NLENewEffectSegmentType.STICKER_SEGMENT);
            nLESegmentEffect.LJIJI(true);
        }
        nLESegmentEffect.setExtra("nleExtraEffectSelectedColor", String.valueOf(this.LIZLLL.LJII));
        String str5 = this.LIZLLL.LJI;
        if (str5 == null) {
            str5 = "";
        }
        nLESegmentEffect.setExtra("nleExtraEffectKey", str5);
        nLESegmentEffect.setExtra("nleExtraEffectType", String.valueOf(this.LIZLLL.LJIIIIZZ));
        String str6 = this.LIZLLL.LJIIIZ;
        if (str6 != null) {
            str2 = str6;
        }
        nLESegmentEffect.setExtra("nleExtraEffectCategory", str2);
        nLESegmentEffect.setExtra("nleExtraEffectTabIndex", String.valueOf(this.LIZLLL.LJIIJ));
        Integer num4 = this.LIZLLL.LJIILL;
        if (num4 != null) {
            iIntValue = num4.intValue();
        } else {
            iIntValue = -1;
        }
        nLESegmentEffect.setExtra("nleExtraEffectResourceType", String.valueOf(iIntValue));
        nLETrackSlot.LJLIIL(nLESegmentEffect);
        C712040Rpf c712040Rpf5 = this.LIZLLL;
        long j = c712040Rpf5.LIZJ;
        long j2 = c712040Rpf5.LIZLLL;
        long j3 = -2;
        if (j != j2 && j2 != -2) {
            j3 = j2 * 1000;
        }
        nLETrackSlot.LJJIII(j3);
        nLETrackSlot.LJJIJLIJ(this.LIZLLL.LIZJ * 1000);
        NLETrack nLETrack = new NLETrack();
        nLETrack.LJLIIL(NLETrackType.EFFECT);
        C712040Rpf c712040Rpf6 = this.LIZLLL;
        if (c712040Rpf6 instanceof C712050Rpg) {
            c712040Rpf3 = c712040Rpf6;
        }
        if (c712040Rpf3 != null) {
            nLETrack.setExtra("EffectTrackType", "NORMAL_ADV");
        } else {
            nLETrack.setExtra("EffectTrackType", "NORMAL");
        }
        nLETrack.LJJJJ(nLETrackSlot);
        nleModel.LJJJI(nLETrack);
        C712040Rpf c712040Rpf7 = this.LIZLLL;
        String uuid = nLETrackSlot.getUUID();
        Intrinsics.checkNotNullExpressionValue(uuid, "getUUID(...)");
        c712040Rpf7.LIZIZ(uuid);
    }
}
