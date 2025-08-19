package com.ss.android.ugc.aweme.experiment;

import X.C334801Bn;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;

@ABKey("enable_reuse_external_image_include_static_image")
/* loaded from: classes.dex */
public final class StaticImageReuseExternalImageExperiment {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((StaticImageReuseExternalImageExperiment$needClose$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.experiment.StaticImageReuseExternalImageExperiment$needClose$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "enable_reuse_external_image_include_static_image", 31744, true));
        }
    });

    @JvmStatic
    public static final boolean LIZ() {
        if (C334801Bn.LIZ) {
            return ((Boolean) LIZ.getValue()).booleanValue();
        }
        return ABManager.getInstance().getBooleanValue(true, "enable_reuse_external_image_include_static_image", 31744, true);
    }
}
