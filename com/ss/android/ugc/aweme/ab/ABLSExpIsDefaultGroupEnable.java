package com.ss.android.ugc.aweme.ab;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.common.util.ToolUtils;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;

@ABKey("ab_launch_snapshot_default_group_enable")
/* loaded from: classes.dex */
public final class ABLSExpIsDefaultGroupEnable {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((ABLSExpIsDefaultGroupEnable$enable$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.ab.ABLSExpIsDefaultGroupEnable$enable$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            boolean z = true;
            if (ToolUtils.isMainProcess(ApplicationHolder.getApplication())) {
                try {
                    Keva repo = Keva.getRepo("ab_repo_cold_boot");
                    Lazy lazy = ABLSExpIsDefaultGroupEnable.LIZ;
                    z = repo.getBoolean("ab_launch_snapshot_default_group_enable", true);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ab.ABLSExpIsDefaultGroupEnable$enable$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                    Lazy lazy2 = ABLSExpIsDefaultGroupEnable.LIZ;
                }
            } else {
                Lazy lazy3 = ABLSExpIsDefaultGroupEnable.LIZ;
            }
            return Boolean.valueOf(z);
        }
    });

    @JvmStatic
    public static final void LIZ() {
        if (ToolUtils.isMainProcess(ApplicationHolder.getApplication())) {
            try {
                Keva.getRepo("ab_repo_cold_boot").storeBoolean("ab_launch_snapshot_default_group_enable", ABManager.getInstance().getBooleanValue(true, "ab_launch_snapshot_default_group_enable", 31744, true));
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ab.ABLSExpIsDefaultGroupEnable", "u", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    }
}
