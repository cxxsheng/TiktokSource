package com.ss.android.ugc.aweme.settings;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("ft_stagger_dual_column_large_font")
/* loaded from: classes.dex */
public final class FtStaggerDualColumnLargeFont {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((FtStaggerDualColumnLargeFont$isOpen$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.settings.FtStaggerDualColumnLargeFont$isOpen$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            boolean z = false;
            try {
                if (SettingsManager.getInstance().getIntValue("ft_stagger_dual_column_large_font", -1) == 1) {
                    z = true;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.set1.FtStaggerDualColumnLargeFont$isOpen$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            }
            return Boolean.valueOf(z);
        }
    });

    public static boolean LIZ() {
        return ((Boolean) LIZ.getValue()).booleanValue();
    }
}
