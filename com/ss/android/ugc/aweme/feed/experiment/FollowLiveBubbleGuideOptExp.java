package com.ss.android.ugc.aweme.feed.experiment;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("common_red_point_duration")
/* loaded from: classes.dex */
public final class FollowLiveBubbleGuideOptExp {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((FollowLiveBubbleGuideOptExp$duration$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.feed.experiment.FollowLiveBubbleGuideOptExp$duration$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            int intValue = -1;
            try {
                intValue = ABManager.getInstance().getIntValue(true, "common_red_point_duration", 31744, -1);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.ex.FollowLiveBubbleGuideOptExp$duration$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                Lazy lazy = FollowLiveBubbleGuideOptExp.LIZ;
            }
            return Integer.valueOf(intValue);
        }
    });
}
