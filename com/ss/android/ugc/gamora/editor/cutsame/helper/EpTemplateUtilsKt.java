package com.ss.android.ugc.gamora.editor.cutsame.helper;

import X.C02AC;
import X.C424470Gdu;
import X.C434170GtY;
import X.C712030Rpe;
import cn.everphoto.model.EpTemplate;
import cn.everphoto.model.MergedTemplateItem;
import cn.everphoto.model.TemplateResponseItem;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLENode;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class EpTemplateUtilsKt {
    public static final void LIZJ(NLEModel nLEModel) {
        Intrinsics.checkNotNullParameter(nLEModel, "<this>");
        ArrayList<NLETrack> arrayListLJJLIIIJL = nLEModel.LJJLIIIJL();
        Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJL, "getTracks(...)");
        Iterator<NLETrack> it = arrayListLJJLIIIJL.iterator();
        while (it.hasNext()) {
            NLETrack next = it.next();
            Intrinsics.checkNotNull(next);
            if (Intrinsics.areEqual(C712030Rpe.LIZJ(next), "cutsame")) {
                nLEModel.LJJLIIIJLLLLLLLZ(next);
            }
        }
    }

    public static final void LIZ(NLEModel nLEModel, NLEModel nLEModel2) {
        NLENode nLENodeDeepClone;
        Intrinsics.checkNotNullParameter(nLEModel, "<this>");
        if (nLEModel2 != null) {
            nLENodeDeepClone = nLEModel2.deepClone();
        } else {
            nLENodeDeepClone = null;
        }
        NLEModel nLEModelLJJJJ = NLEModel.LJJJJ(nLENodeDeepClone);
        if (nLEModelLJJJJ == null) {
            return;
        }
        ArrayList<NLETrack> arrayListLJJLIIIJL = nLEModelLJJJJ.LJJLIIIJL();
        Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJL, "getTracks(...)");
        Iterator<NLETrack> it = arrayListLJJLIIIJL.iterator();
        while (it.hasNext()) {
            NLETrack next = it.next();
            Intrinsics.checkNotNull(next);
            C712030Rpe.LJJI(next);
            nLEModel.LJJJI(next);
        }
    }

    public static final boolean LIZIZ(EpTemplate epTemplate, boolean z) {
        MergedTemplateItem mergedTemplateItem;
        TemplateResponseItem cutSameInfo;
        boolean z2;
        boolean z3;
        boolean z4;
        if (epTemplate != null && (mergedTemplateItem = epTemplate.getMergedTemplateItem()) != null && (cutSameInfo = mergedTemplateItem.getCutSameInfo()) != null) {
            if (cutSameInfo.isNLETemplateUrlEmpty()) {
                CreativeMonitorExperiment.LJII("nle_template_url_empty", new ALambdaS902S0100000_18(cutSameInfo, 947));
            }
            if (C424470Gdu.LIZ()) {
                return true;
            }
            if (cutSameInfo.getNleTemplateUrl().length() > 0 && !Intrinsics.areEqual(cutSameInfo.getNleTemplateUrl(), "not_set") && cutSameInfo.getNleTemplateMd5().length() > 0 && !Intrinsics.areEqual(cutSameInfo.getNleTemplateMd5(), "not_set")) {
                z2 = true;
            } else {
                z2 = false;
            }
            String templateVersion = cutSameInfo.getTemplateVersion();
            if (templateVersion.length() <= 0) {
                templateVersion = "1.0.0";
            }
            if (z) {
                String stringValue = ABManager.getInstance().getStringValue(true, "smart_video_version_threshold_for_nle_template", 31744, "40.0.0");
                Intrinsics.checkNotNullExpressionValue(stringValue, "getValue(...)");
                if (C02AC.LIZ(templateVersion, stringValue) > 0) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                if (C434170GtY.LIZ() && z2 && z4) {
                    return true;
                }
            } else {
                if (C02AC.LIZ(templateVersion, "0.0.0") > 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (z2 && z3) {
                    return true;
                }
            }
        }
        return false;
    }
}
