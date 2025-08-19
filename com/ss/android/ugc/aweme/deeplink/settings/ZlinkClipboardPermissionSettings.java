package com.ss.android.ugc.aweme.deeplink.settings;

import android.os.Build;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("ug_zlink_clipboard_permission")
/* loaded from: classes.dex */
public final class ZlinkClipboardPermissionSettings {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((ZlinkClipboardPermissionSettings$enableZlinkCert$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.deeplink.settings.ZlinkClipboardPermissionSettings$enableZlinkCert$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            boolean booleanValue = true;
            try {
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.dee.set1.ZlinkClipboardPermissionSettings$enableZlinkCert$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                Lazy lazy = ZlinkClipboardPermissionSettings.LIZ;
            }
            if (Build.VERSION.SDK_INT < 31) {
                return Boolean.FALSE;
            }
            booleanValue = SettingsManager.getInstance().getBooleanValue("ug_zlink_clipboard_permission", true);
            return Boolean.valueOf(booleanValue);
        }
    });

    public static final boolean LIZ() {
        return ((Boolean) LIZ.getValue()).booleanValue();
    }
}
