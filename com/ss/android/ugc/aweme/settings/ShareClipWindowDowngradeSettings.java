package com.ss.android.ugc.aweme.settings;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("share_clip_window_downgrade_settings")
/* loaded from: classes.dex */
public final class ShareClipWindowDowngradeSettings {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((ShareClipWindowDowngradeSettings$useDowngrade$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.settings.ShareClipWindowDowngradeSettings$useDowngrade$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            boolean booleanValue = false;
            try {
                booleanValue = SettingsManager.getInstance().getBooleanValue("share_clip_window_downgrade_settings", false);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.set1.ShareClipWindowDowngradeSettings$useDowngrade$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            }
            return Boolean.valueOf(booleanValue);
        }
    });
}
