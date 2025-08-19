package com.bytedance.ies.android.loki_base.init_params;

import X.C1565490qjQ;
import X.C1574080qxH;
import X.C1574940qyf;
import com.bytedance.ies.android.loki_base.LokiComponentContextHolder;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class LokiNativeDSLInitParamsKt {
    public static final LokiNativeDSLInitParams generateNativeDSLInitParams(LokiComponentContextHolder generateNativeDSLInitParams) {
        boolean z;
        C1565490qjQ c1565490qjQ;
        Intrinsics.checkNotNullParameter(generateNativeDSLInitParams, "$this$generateNativeDSLInitParams");
        String componentAccessKey = generateNativeDSLInitParams.LJFF.getComponentAccessKey();
        if (componentAccessKey == null) {
            C1574940qyf data = generateNativeDSLInitParams.LJ.getData();
            if (data != null && (c1565490qjQ = data.LIZIZ) != null) {
                componentAccessKey = c1565490qjQ.LIZ;
            } else {
                componentAccessKey = null;
            }
        }
        LokiNativeDSLInitParams lokiNativeDSLInitParams = new LokiNativeDSLInitParams(generateNativeDSLInitParams, generateNativeDSLInitParams.LJFF.getTemplateUrl(), generateNativeDSLInitParams.LJ.getHostResourceLoadDepend());
        lokiNativeDSLInitParams.LIZ = new C1565490qjQ(componentAccessKey, 2);
        C1574080qxH c1574080qxHLJIIJJI = generateNativeDSLInitParams.LJ.LJIIJJI();
        if (c1574080qxHLJIIJJI != null) {
            z = c1574080qxHLJIIJJI.LIZJ;
        } else {
            z = false;
        }
        lokiNativeDSLInitParams.LIZIZ = z;
        return lokiNativeDSLInitParams;
    }
}
