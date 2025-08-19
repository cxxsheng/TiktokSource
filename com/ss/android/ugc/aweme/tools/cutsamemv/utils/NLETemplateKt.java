package com.ss.android.ugc.aweme.tools.cutsamemv.utils;

import X.C02AC;
import X.C424470Gdu;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.tools.cutsamemv.model.CutsameDataItem;
import kotlin.jvm.internal.ALambdaS16S0000100_9;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class NLETemplateKt {
    public static final boolean LIZ(CutsameDataItem cutsameDataItem, long j) {
        String templateVersion;
        boolean z;
        if (cutsameDataItem == null) {
            return false;
        }
        if (cutsameDataItem.isNLETemplateUrlEmpty()) {
            CreativeMonitorExperiment.LJII("nle_template_url_empty", new ALambdaS16S0000100_9(j, 6));
        }
        if (C424470Gdu.LIZ()) {
            return true;
        }
        String templateVersion2 = cutsameDataItem.getTemplateVersion();
        if (templateVersion2 != null && templateVersion2.length() != 0) {
            templateVersion = cutsameDataItem.getTemplateVersion();
        } else {
            templateVersion = "1.0.0";
        }
        Intrinsics.checkNotNull(templateVersion);
        if (C02AC.LIZ(templateVersion, "0.0.0") > 0) {
            z = true;
        } else {
            z = false;
        }
        if (!cutsameDataItem.isValidForNLETemplate() || !z) {
            return false;
        }
        return true;
    }
}
