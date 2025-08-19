package com.ss.android.ugc.aweme.sidebar.setting;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;

@ABKey("sidebar_first_frame_task_delay")
/* loaded from: classes.dex */
public final class SideBarFirstFrameTaskDelay {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0<Long>() { // from class: com.ss.android.ugc.aweme.sidebar.setting.SideBarFirstFrameTaskDelay$delayTime$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Long invoke() {
            long longValue;
            try {
                longValue = ABManager.getInstance().getLongValue(true, "sidebar_first_frame_task_delay", 31744, 5000L);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.si.set.SideBarFirstFrameTaskDelay$delayTime$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                Lazy lazy = SideBarFirstFrameTaskDelay.LIZ;
                longValue = 5000;
            }
            return Long.valueOf(longValue);
        }
    });
}
