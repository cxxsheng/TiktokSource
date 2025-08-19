package com.ss.android.ugc.aweme.simradar.lancet;

import android.content.Intent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import me.ele.lancet.base.Origin;

/* loaded from: classes14.dex */
public class LocationManagerLancet {
    public static Boolean isLocationEnableStatic = null;
    public static boolean isLocationEnableValid = true;

    public boolean isLocationEnabled() {
        Boolean bool = isLocationEnableStatic;
        if (bool != null && isLocationEnableValid) {
            return bool.booleanValue();
        }
        boolean zBooleanValue = ((Boolean) Origin.call()).booleanValue();
        if (!PlayerSettingCenter.isEnableLocationManagerLancet()) {
            return zBooleanValue;
        }
        isLocationEnableStatic = Boolean.valueOf(zBooleanValue);
        return zBooleanValue;
    }

    public static void dealWithLocationEnableChanged(Intent intent) {
        if (intent == null || !"android.location.MODE_CHANGED".equals(intent.getAction()) || !PlayerSettingCenter.isEnableLocationManagerLancet()) {
            return;
        }
        try {
            if (intent.hasExtra("android.location.extra.LOCATION_ENABLED")) {
                isLocationEnableStatic = Boolean.valueOf(intent.getBooleanExtra("android.location.extra.LOCATION_ENABLED", false));
                isLocationEnableValid = true;
            } else {
                isLocationEnableValid = false;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sim31.la.loc68", "deawloc1enacha1", "java/lang/Throwable", ProfileManager.VERSION);
            isLocationEnableValid = false;
        }
    }
}
