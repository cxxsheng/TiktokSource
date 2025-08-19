package com.ss.android.ugc.aweme.task.commontask.videotask.setting;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;

@ABKey("enable_video_task_use_new_cache")
/* loaded from: classes.dex */
public final class VideoTaskSystemNewCache {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((VideoTaskSystemNewCache$value$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.task.commontask.videotask.setting.VideoTaskSystemNewCache$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            return Integer.valueOf(ABManager.getInstance().getIntValue(true, "enable_video_task_use_new_cache", 31744, 1));
        }
    });

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v12, types: [T, java.lang.Boolean] */
    /* JADX WARN: Type inference failed for: r0v6, types: [T, java.lang.Boolean] */
    @JvmStatic
    public static final boolean LIZ() {
        boolean z;
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        CallResult callResult = callScope.getCallResult();
        if (((Number) LIZ.getValue()).intValue() == 1) {
            z = true;
        } else {
            z = false;
        }
        callResult.value = Boolean.valueOf(z);
        callScope.setHasMatched(true);
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Boolean.FALSE;
        }
        return ((Boolean) callScope.getCallResult().value).booleanValue();
    }
}
