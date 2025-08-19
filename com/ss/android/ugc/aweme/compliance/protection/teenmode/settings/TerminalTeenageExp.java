package com.ss.android.ugc.aweme.compliance.protection.teenmode.settings;

import X.C385001Uv;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("terminal_teenage_exp")
/* loaded from: classes.dex */
public final class TerminalTeenageExp {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((TerminalTeenageExp$isOpen$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.compliance.protection.teenmode.settings.TerminalTeenageExp$isOpen$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            int iLIZJ = 0;
            try {
                C385001Uv c385001UvLJ = C385001Uv.LJ("ab_repo_cold_boot");
                Lazy lazy = TerminalTeenageExp.LIZ;
                iLIZJ = c385001UvLJ.LIZJ(0, "terminal_teenage_exp", "com/ss/android/ugc/aweme/compliance/protection/teenmode/settings/TerminalTeenageExp", "ExpGroup1");
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com6.pro1.tee.set1.TerminalTeenageExp$isOpen$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                Lazy lazy2 = TerminalTeenageExp.LIZ;
            }
            return Integer.valueOf(iLIZJ);
        }
    });
}
