package com.ss.android.ugc.aweme.feedback.settings;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("feedback_hprof_memory_threshold")
/* loaded from: classes.dex */
public final class FeedbackHprofExpr {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((FeedbackHprofExpr$value$2) new Function0<Float>() { // from class: com.ss.android.ugc.aweme.feedback.settings.FeedbackHprofExpr$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Float invoke() {
            return Float.valueOf(ABManager.getInstance().getFloatValue(true, "feedback_hprof_memory_threshold", 31744, 0.0f));
        }
    });
}
