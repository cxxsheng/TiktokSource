package com.ss.android.ugc.aweme.miniapp_impl.abtest.experiment;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("bdp_get_settings_close_opt")
/* loaded from: classes.dex */
public final class BdpGetHostSettingsCloseOpt {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((BdpGetHostSettingsCloseOpt$closeOpt$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.miniapp_impl.abtest.experiment.BdpGetHostSettingsCloseOpt$closeOpt$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            long longValue;
            boolean z;
            try {
                longValue = ABManager.getInstance().getLongValue(true, "bdp_get_settings_close_opt", 31744, 0L);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min.ab.ex.BdpGetHostSettingsCloseOpt$closeOpt$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                Lazy lazy = BdpGetHostSettingsCloseOpt.LIZ;
                longValue = 0;
            }
            if (longValue == 1) {
                z = true;
            } else {
                z = false;
            }
            return Boolean.valueOf(z);
        }
    });
}
