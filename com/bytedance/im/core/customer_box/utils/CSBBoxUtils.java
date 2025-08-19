package com.bytedance.im.core.customer_box.utils;

import X.C20442514s8;
import X.InterfaceC20413314nQ;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.model.csbbox.CSBConversationModel;
import com.bytedance.im.core.model.csbbox.CSBMessageModel;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class CSBBoxUtils {
    public static final CSBBoxUtils LIZ = new CSBBoxUtils();

    @JvmStatic
    public static final void LIZ(IMSdkContext imSdkContext, CSBConversationModel target, CSBConversationModel local, boolean z) {
        long jLIZ;
        Intrinsics.checkNotNullParameter(imSdkContext, "imSdkContext");
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(local, "local");
        if (z) {
            CSBMessageModel cSBMessageModel = target.LJIIJJI;
            CSBMessageModel cSBMessageModel2 = local.LJIIJJI;
            if (cSBMessageModel == null) {
                target.LJIIJJI = cSBMessageModel2;
                target.LJIIJ = local.LJIIJ;
                return;
            }
            return;
        }
        target.LIZLLL = Math.max(target.LIZLLL, local.LIZLLL);
        target.LJ = Math.max(target.LJ, local.LJ);
        target.LJFF = Math.max(target.LJFF, local.LJFF);
        target.LJI = Math.max(target.LJI, local.LJI);
        target.LJII = Math.max(target.LJII, local.LJII);
        CSBMessageModel cSBMessageModel3 = target.LJIIJJI;
        CSBMessageModel cSBMessageModel4 = local.LJIIJJI;
        if (cSBMessageModel3 == null) {
            target.LJIIJJI = cSBMessageModel4;
        } else if (cSBMessageModel4 != null && cSBMessageModel4.LIZ > cSBMessageModel3.LIZ) {
            cSBMessageModel3.LIZLLL = cSBMessageModel4.LIZLLL;
            cSBMessageModel3.LIZIZ = cSBMessageModel4.LIZIZ;
            String str = cSBMessageModel4.LJ;
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            cSBMessageModel3.LJ = str;
            cSBMessageModel3.LIZ = cSBMessageModel4.LIZ;
        }
        InterfaceC20413314nQ cSBBoxBridge = imSdkContext.getBridge().getCSBBoxBridge();
        if (cSBBoxBridge != null) {
            jLIZ = ((C20442514s8) cSBBoxBridge).LIZ(target);
        } else {
            jLIZ = 0;
        }
        target.LJIIJ = jLIZ;
    }
}
