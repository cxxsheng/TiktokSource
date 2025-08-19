package com.ss.android.downloadlib.downloader;

import androidx.core.app.NotificationManagerCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.downloadlib.addownload.GlobalInfo;

/* loaded from: classes3.dex */
public final class NotificationPermissionHelperKt {
    public static final boolean isNotificationEnabled() {
        try {
            return NotificationManagerCompat.from(GlobalInfo.getContext()).areNotificationsEnabled();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.dow1.dow.NotificationPermissionHelperKt", "isnot2ena2", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            return true;
        }
    }
}
