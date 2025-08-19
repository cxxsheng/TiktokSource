package com.ss.android.ugc.aweme.experiment;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("hcomponent_switch_page_opt")
/* loaded from: classes.dex */
public final class HComponentSwitchPageOpt {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((HComponentSwitchPageOpt$isEnable$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.experiment.HComponentSwitchPageOpt$isEnable$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            boolean z = false;
            try {
                int intValue = ABManager.getInstance().getIntValue(true, "hcomponent_switch_page_opt", 31744, 0);
                Lazy lazy = HComponentSwitchPageOpt.LIZ;
                if (intValue == 1) {
                    z = true;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ex.HComponentSwitchPageOpt$isEnable$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            }
            return Boolean.valueOf(z);
        }
    });
}
