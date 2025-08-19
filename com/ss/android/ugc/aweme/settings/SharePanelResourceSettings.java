package com.ss.android.ugc.aweme.settings;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("live_share_panel_resource_refresh_settings")
/* loaded from: classes.dex */
public final class SharePanelResourceSettings {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((SharePanelResourceSettings$enable$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.settings.SharePanelResourceSettings$enable$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            boolean booleanValue = true;
            try {
                booleanValue = ABManager.getInstance().getBooleanValue(true, "live_share_panel_resource_refresh_settings", 31744, true);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.set1.SharePanelResourceSettings$enable$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                Lazy lazy = SharePanelResourceSettings.LIZ;
            }
            return Boolean.valueOf(booleanValue);
        }
    });
}
