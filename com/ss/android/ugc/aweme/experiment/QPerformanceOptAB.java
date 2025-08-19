package com.ss.android.ugc.aweme.experiment;

import com.bytedance.ies.abmock.ABManager;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

/* loaded from: classes.dex */
public final class QPerformanceOptAB {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((QPerformanceOptAB$isQOptEnabled$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.experiment.QPerformanceOptAB$isQOptEnabled$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "q_ab_call_opt", 31744, true));
        }
    });
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((QPerformanceOptAB$isQOptCreateViewEnabled$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.experiment.QPerformanceOptAB$isQOptCreateViewEnabled$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "q_ab_call_opt_create_view", 31744, true));
        }
    });

    public static boolean LIZ() {
        return ((Boolean) LIZ.getValue()).booleanValue();
    }
}
