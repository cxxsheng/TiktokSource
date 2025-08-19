package com.ss.android.ugc.aweme.main.settings;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;

@ABKey("main_activity_status_bar_change")
/* loaded from: classes.dex */
public final class MainActivityStatusBarChangeSettings {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.main.settings.MainActivityStatusBarChangeSettings$mDisable$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            boolean booleanValue = false;
            try {
                booleanValue = ABManager.getInstance().getBooleanValue(true, "main_activity_status_bar_change", 31744, false);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mai.set1.MainActivityStatusBarChangeSettings$mDisable$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                Lazy lazy = MainActivityStatusBarChangeSettings.LIZ;
            }
            return Boolean.valueOf(booleanValue);
        }
    });
}
