package com.bytedance.ies.security.settings;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;

@SettingsKey("webview_csrf_switch")
/* loaded from: classes4.dex */
public final class WebViewCSRFSettings {
    public static final WebViewCSRFSettings INSTANCE = new WebViewCSRFSettings();

    public final boolean get() {
        boolean booleanValue = false;
        try {
            booleanValue = SettingsManager.getInstance().getBooleanValue("webview_csrf_switch", false);
            return booleanValue;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.sec.set1.web69", "g", "java/lang/Throwable", ProfileManager.VERSION);
            return booleanValue;
        }
    }
}
