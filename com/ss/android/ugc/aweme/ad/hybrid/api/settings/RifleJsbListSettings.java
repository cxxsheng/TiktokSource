package com.ss.android.ugc.aweme.ad.hybrid.api.settings;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("rifle_jsb_list")
/* loaded from: classes26.dex */
public final class RifleJsbListSettings {

    @Group(isDefault = true)
    public static final String[] LIZ = {"adInfo", "reportAd", "showToast", "reportSlardarMonitor", "close", "updateNavBar", "x.close", "sendThirdTrack", "isAppInstall", "x.open", "x.showLoading", "x.getStorageInfo", "x.chooseMedia", "x.getSettings", "x.vibrate", "x.canIUse", "x.setStorageItem", "x.hideLoading", "x.getAPIParams", "x.sendSMS", "x.getAppInfo", "x.checkPermission", "x.request", "x.logout", "x.setCalendarEvent", "x.getMethodList", "x.showModal", "x.getUserInfo", "x.makePhoneCall", "x.getContainerID", "x.reportALog", "x.showToast", "x.login", "x.getStorageItem", "x.reportAppLog", "x.uploadImage", "x.removeStorageItem"};
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((RifleJsbListSettings$JSBLIST$2) new Function0<String[]>() { // from class: com.ss.android.ugc.aweme.ad.hybrid.api.settings.RifleJsbListSettings$JSBLIST$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ String[] invoke() {
            String[] strArr;
            try {
                strArr = (String[]) SettingsManager.getInstance().getValueSafely("rifle_jsb_list", String[].class, RifleJsbListSettings.LIZ);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ad.hy.api.set1.RifleJsbListSettings$JSBLIST$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                strArr = null;
            }
            if (strArr == null) {
                return RifleJsbListSettings.LIZ;
            }
            return strArr;
        }
    });
}
