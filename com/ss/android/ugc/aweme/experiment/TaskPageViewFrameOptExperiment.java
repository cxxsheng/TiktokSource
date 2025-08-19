package com.ss.android.ugc.aweme.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;

@ABKey("task_page_view_frame_opt_enable")
/* loaded from: classes19.dex */
public final class TaskPageViewFrameOptExperiment {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(249));

    public static boolean LIZ() {
        return ((Boolean) LIZ.getValue()).booleanValue();
    }
}
