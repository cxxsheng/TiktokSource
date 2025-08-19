package com.ss.android.ugc.aweme.experiment;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("plugin_register_dex_opt_ab")
/* loaded from: classes.dex */
public final class PluginRegisterDexOptAB {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((PluginRegisterDexOptAB$value$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.experiment.PluginRegisterDexOptAB$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            boolean booleanValue = false;
            try {
                booleanValue = ABManager.getInstance().getBooleanValue(true, "plugin_register_dex_opt_ab", 31744, false);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ex.PluginRegisterDexOptAB$value$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            }
            return Boolean.valueOf(booleanValue);
        }
    });
}
