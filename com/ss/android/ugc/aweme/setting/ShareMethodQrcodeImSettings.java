package com.ss.android.ugc.aweme.setting;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;

@SettingsKey("share_method_qr_platform_support_im")
/* loaded from: classes.dex */
public final class ShareMethodQrcodeImSettings {
    public static final ShareMethodQrcodeImSettings INSTANCE = new ShareMethodQrcodeImSettings();

    @Group
    public static final boolean VALUE = true;

    public final boolean getVALUE() {
        return VALUE;
    }

    public final boolean supportImChannel() {
        try {
            return SettingsManager.getInstance().getBooleanValue("share_method_qr_platform_support_im", true);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.set.sha98", "supimcha2", "java/lang/Throwable", ProfileManager.VERSION);
            return VALUE;
        }
    }
}
