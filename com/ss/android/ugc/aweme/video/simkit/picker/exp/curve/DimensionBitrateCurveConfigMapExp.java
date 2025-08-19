package com.ss.android.ugc.aweme.video.simkit.picker.exp.curve;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.google.gson.JsonElement;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("enable_dimension_bitrate_curve_config_map")
/* loaded from: classes.dex */
public final class DimensionBitrateCurveConfigMapExp {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((DimensionBitrateCurveConfigMapExp$config$2) new Function0<JsonElement>() { // from class: com.ss.android.ugc.aweme.video.simkit.picker.exp.curve.DimensionBitrateCurveConfigMapExp$config$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ JsonElement invoke() {
            ABManager aBManager = ABManager.getInstance();
            Lazy lazy = DimensionBitrateCurveConfigMapExp.LIZ;
            return (JsonElement) aBManager.getValueSafely(true, "enable_dimension_bitrate_curve_config_map", 31744, JsonElement.class, null);
        }
    });
}
