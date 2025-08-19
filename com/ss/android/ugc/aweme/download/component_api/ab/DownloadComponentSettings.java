package com.ss.android.ugc.aweme.download.component_api.ab;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.JvmStatic;

@SettingsKey("download_component_exp_switch")
/* loaded from: classes.dex */
public final class DownloadComponentSettings {

    @Group
    public static final boolean DEFAULT = false;
    public static final DownloadComponentSettings INSTANCE = new DownloadComponentSettings();

    public final boolean getDEFAULT() {
        return DEFAULT;
    }

    @JvmStatic
    public static final boolean isEnable() {
        try {
            return SettingsManager.getInstance().getBooleanValue("download_component_exp_switch", false);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.do.com45.ab.dow39", "isena", "java/lang/Throwable", ProfileManager.VERSION);
            return DEFAULT;
        }
    }
}
