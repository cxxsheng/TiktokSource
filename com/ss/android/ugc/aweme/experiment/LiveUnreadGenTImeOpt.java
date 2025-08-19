package com.ss.android.ugc.aweme.experiment;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("live_unread_gen_time_opt")
/* loaded from: classes.dex */
public final class LiveUnreadGenTImeOpt {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((LiveUnreadGenTImeOpt$enable$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.experiment.LiveUnreadGenTImeOpt$enable$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            boolean booleanValue = false;
            try {
                booleanValue = ABManager.getInstance().getBooleanValue(true, "live_unread_gen_time_opt", 31744, false);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ex.LiveUnreadGenTImeOpt$enable$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                Lazy lazy = LiveUnreadGenTImeOpt.LIZ;
            }
            return Boolean.valueOf(booleanValue);
        }
    });

    public static boolean LIZ() {
        return ((Boolean) LIZ.getValue()).booleanValue();
    }
}
