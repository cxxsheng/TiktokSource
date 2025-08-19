package com.bytedance.locallife.aweme.groupon.basicmodule.task.mob;

import X.C396701Zi;
import com.ss.android.ugc.aweme.commercialize.utils.AwemeAdRankUtilsKt;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS185S1100000_9;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class AtomicTaskMob {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String taskId) {
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        LIZJ("groupon_receive_task_msg", new C396701Zi(taskId, 100, "success").LIZ());
    }

    public static void LIZIZ(String taskId) {
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        LIZJ("groupon_trigger_task", new C396701Zi(taskId, CameraPositionSearchWaitTime.DEFAULT, "success").LIZ());
    }

    public static void LIZJ(String str, Map map) {
        AwemeAdRankUtilsKt.LIZJ(new ALambdaS185S1100000_9(str, (String) map, (Map<String, String>) 0));
    }
}
