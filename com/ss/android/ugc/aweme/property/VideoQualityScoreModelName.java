package com.ss.android.ugc.aweme.property;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("tools_vq_score_model_name")
/* loaded from: classes.dex */
public final class VideoQualityScoreModelName {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((VideoQualityScoreModelName$model$2) new Function0<String>() { // from class: com.ss.android.ugc.aweme.property.VideoQualityScoreModelName$model$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ String invoke() {
            return ABManager.getInstance().getStringValue(true, "tools_vq_score_model_name", 31744, "algo_r2uqt7hlt8c5l95ghf");
        }
    });
}
