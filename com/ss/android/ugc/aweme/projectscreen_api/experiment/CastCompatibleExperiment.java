package com.ss.android.ugc.aweme.projectscreen_api.experiment;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("screen_cast_top_speed_cast_config_android")
/* loaded from: classes.dex */
public final class CastCompatibleExperiment {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((CastCompatibleExperiment$value$2) new Function0<String>() { // from class: com.ss.android.ugc.aweme.projectscreen_api.experiment.CastCompatibleExperiment$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ String invoke() {
            return ABManager.getInstance().getStringValue(true, "screen_cast_top_speed_cast_config_android", 31744, "{\"enable\": false}");
        }
    });
}
