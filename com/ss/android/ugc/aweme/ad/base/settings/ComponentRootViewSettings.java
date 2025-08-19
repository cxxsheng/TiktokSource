package com.ss.android.ugc.aweme.ad.base.settings;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("component_root_view")
/* loaded from: classes.dex */
public final class ComponentRootViewSettings {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((ComponentRootViewSettings$enable$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.ad.base.settings.ComponentRootViewSettings$enable$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            boolean booleanValue = false;
            try {
                booleanValue = SettingsManager.getInstance().getBooleanValue("component_root_view", false);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ad.ba.set1.ComponentRootViewSettings$enable$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                Lazy lazy = ComponentRootViewSettings.LIZ;
            }
            return Boolean.valueOf(booleanValue);
        }
    });
}
