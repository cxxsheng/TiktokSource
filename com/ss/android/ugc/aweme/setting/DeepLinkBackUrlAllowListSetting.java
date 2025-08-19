package com.ss.android.ugc.aweme.setting;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.JvmStatic;

@SettingsKey("deep_link_back_url_allow_list")
/* loaded from: classes.dex */
public final class DeepLinkBackUrlAllowListSetting {
    public static final DeepLinkBackUrlAllowListSetting INSTANCE = new DeepLinkBackUrlAllowListSetting();

    @Group("deep_link_back_url_allow_list")
    public static final String[] deepLinkBackUrlAllowList = null;

    public final String[] getDeepLinkBackUrlAllowList() {
        return deepLinkBackUrlAllowList;
    }

    @JvmStatic
    public static final String[] getDeepLinkBackUrlAllowListSetting() {
        String[] strArr = {"android"};
        try {
            return (String[]) SettingsManager.getInstance().getValue("deep_link_back_url_allow_list", String[].class);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.set.dee21", "gdeelinbacurallliset", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            return strArr;
        }
    }
}
