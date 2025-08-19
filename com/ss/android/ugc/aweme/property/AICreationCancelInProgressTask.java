package com.ss.android.ugc.aweme.property;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS339S0000000_41;

@ABKey("tools_ai_creation_cancel_in_progress_ai_task_type")
/* loaded from: classes37.dex */
public final class AICreationCancelInProgressTask {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS339S0000000_41.get$arr$(558));

    public static int LIZ() {
        return ((Number) LIZ.getValue()).intValue();
    }

    public static boolean LIZIZ() {
        if (LIZ() == 1 || LIZ() == 2) {
            return true;
        }
        return false;
    }
}
