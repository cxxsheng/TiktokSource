package com.ss.android.ugc.aweme.backflow.experiment;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("ug_command_self_backflow")
/* loaded from: classes.dex */
public final class CommandSelfBackFlowSettings {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((CommandSelfBackFlowSettings$enableSelfBackFlow$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.backflow.experiment.CommandSelfBackFlowSettings$enableSelfBackFlow$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            boolean booleanValue = true;
            try {
                booleanValue = SettingsManager.getInstance().getBooleanValue("ug_command_self_backflow", true);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.bac.ex.CommandSelfBackFlowSettings$enableSelfBackFlow$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                Lazy lazy = CommandSelfBackFlowSettings.LIZ;
            }
            return Boolean.valueOf(booleanValue);
        }
    });
}
