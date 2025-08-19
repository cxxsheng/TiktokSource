package com.ss.android.ugc.aweme.tools.infini.effect.slide;

import X.C1879550yty;
import com.bytedance.creationkit.jni.NPDynamicSlotInfo;
import com.bytedance.creationkit.jni.NPDynamicSlotUtil;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import java.util.ArrayList;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS482S0200000_9;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class SlideSlipUtilKt {
    public static final int LIZ(CKGenericTemplateModel cKGenericTemplateModel) {
        boolean z;
        if (cKGenericTemplateModel == null) {
            return 0;
        }
        String strLIZIZ = C1879550yty.LIZIZ(cKGenericTemplateModel);
        if (strLIZIZ.length() > 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            ArrayList<NPDynamicSlotInfo> dynamicSlotInfosFromSummary = NPDynamicSlotUtil.getDynamicSlotInfosFromSummary(strLIZIZ);
            Intrinsics.checkNotNull(dynamicSlotInfosFromSummary);
            if (!dynamicSlotInfosFromSummary.isEmpty()) {
                return dynamicSlotInfosFromSummary.size();
            }
        }
        String strLIZ = C1879550yty.LIZ(cKGenericTemplateModel);
        if (strLIZ.length() > 0) {
            ArrayList<NPDynamicSlotInfo> dynamicSlotInfosFromLVExtra = NPDynamicSlotUtil.getDynamicSlotInfosFromLVExtra(strLIZ);
            Intrinsics.checkNotNull(dynamicSlotInfosFromLVExtra);
            if (!dynamicSlotInfosFromLVExtra.isEmpty()) {
                return dynamicSlotInfosFromLVExtra.size();
            }
        }
        CreativeMonitorExperiment.LJII("pixel_plastic_gson_convert", new ALambdaS900S0100000_16(cKGenericTemplateModel, 1015));
        return 0;
    }

    public static final void LIZIZ(String eventName, CreationData creationData, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        CreativeMonitorExperiment.LJII(eventName, new ALambdaS482S0200000_9((Map) map, (Map<String, String>) creationData, (CreationData) 239));
    }
}
