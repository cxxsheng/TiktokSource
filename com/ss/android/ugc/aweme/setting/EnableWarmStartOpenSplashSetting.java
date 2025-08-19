package com.ss.android.ugc.aweme.setting;

import android.content.Intent;
import android.os.Bundle;
import com.GlobalProxyLancet;
import com.bytedance.bdp.bdpbase.util.JsonUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.common.util.ToolUtils;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

@SettingsKey("enable_push_warm_start_splash")
/* loaded from: classes21.dex */
public final class EnableWarmStartOpenSplashSetting {

    @Group(isDefault = true)
    public static final boolean DEFAULT = true;
    public static final EnableWarmStartOpenSplashSetting INSTANCE = new EnableWarmStartOpenSplashSetting();

    @JvmStatic
    public static final boolean enablePushWarmSplashShow(boolean z, Intent intent) {
        String string;
        Bundle extras;
        boolean zAreEqual = false;
        if ((intent == null || !(zAreEqual = intent.getBooleanExtra("from_notification", false))) && ToolUtils.isHuaweiDevice()) {
            JsonUtils.Companion companion = JsonUtils.Companion;
            if (intent != null && (extras = intent.getExtras()) != null) {
                string = extras.getString("analyticInfo");
            } else {
                string = null;
            }
            zAreEqual = Intrinsics.areEqual("Huawei Push", companion.safeToJsonObj(string).optString("source"));
        }
        if (zAreEqual && !z) {
            try {
                return SettingsManager.getInstance().getBooleanValue("enable_push_warm_start_splash", true);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.set.ena11", "enapuswar1sps", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            }
        }
        return true;
    }
}
