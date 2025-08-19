package com.ss.android.ugc.aweme.sidebar.experiment;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("profile_sidebar_help_desk_dynamic_schema_request_time")
/* loaded from: classes.dex */
public final class ProfileHelpDeskRequestInterval {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((ProfileHelpDeskRequestInterval$interval$2) new Function0<Long>() { // from class: com.ss.android.ugc.aweme.sidebar.experiment.ProfileHelpDeskRequestInterval$interval$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Long invoke() {
            long longValue;
            try {
                longValue = ABManager.getInstance().getLongValue(true, "profile_sidebar_help_desk_dynamic_schema_request_time", 31744, 86400L);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.si.ex.ProfileHelpDeskRequestInterval$interval$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                Lazy lazy = ProfileHelpDeskRequestInterval.LIZ;
                longValue = 86400;
            }
            return Long.valueOf(longValue);
        }
    });
}
