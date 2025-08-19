package com.ss.android.ugc.aweme.pad_api.experiment;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("homepage_mediumvideo_support_filter")
/* loaded from: classes.dex */
public final class PadSupportFilterTabExperiment {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((PadSupportFilterTabExperiment$value$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.pad_api.experiment.PadSupportFilterTabExperiment$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "homepage_mediumvideo_support_filter", 31744, false));
        }
    });

    public static boolean LIZ() {
        return ((Boolean) LIZ.getValue()).booleanValue();
    }
}
