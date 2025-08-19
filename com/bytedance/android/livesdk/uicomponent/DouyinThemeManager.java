package com.bytedance.android.livesdk.uicomponent;

import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* loaded from: classes23.dex */
public class DouyinThemeManager {
    public static boolean isDouyinLight() {
        try {
            return ((IHostAction) ServiceManager.getService(IHostAction.class)).isLightMode();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.uic.dou46", "isdou2lig", "java/lang/Throwable", ProfileManager.VERSION);
            return false;
        }
    }
}
