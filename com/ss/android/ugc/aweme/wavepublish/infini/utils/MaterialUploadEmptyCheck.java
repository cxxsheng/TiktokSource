package com.ss.android.ugc.aweme.wavepublish.infini.utils;

import X.C740490SuS;
import com.ss.android.ugc.aweme.scheduler.ForceRetryException;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import kotlin.jvm.internal.ALambdaS67S1000000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes11.dex */
public final class MaterialUploadEmptyCheck {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String scene, String str) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        if (str == null || str.length() == 0) {
            ToolsLogUtil.i(C740490SuS.LIZIZ, "MaterialUploadEmptyCheck", "tos is empty");
            CreativeMonitorExperiment.LJII("material_tos_empty_check_mob", new ALambdaS67S1000000_16(scene, 43));
            Object value = MaterialUploadEmptyForceCheckSwitch.LIZ.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            if (StringsKt__StringsKt.contains$default((CharSequence) value, (CharSequence) scene, false, 2, (Object) null)) {
                throw new ForceRetryException.MaterialTosCheckError(1000003, scene);
            }
        }
    }
}
