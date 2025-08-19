package com.ss.bytertc.base.media.screen;

import android.app.ForegroundServiceStartNotAllowedException;
import android.content.Context;
import android.os.Build;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.realx.base.ContextUtils;

/* loaded from: classes30.dex */
public class ScreenServiceManager {
    public void stopService() {
        if (Build.VERSION.SDK_INT > 28 && RXScreenCaptureService.serviceStarted.get()) {
            try {
                Context applicationContext = ContextUtils.getApplicationContext();
                applicationContext.startForegroundService(RXScreenCaptureService.getServiceIntent(applicationContext, 9, null));
            } catch (ForegroundServiceStartNotAllowedException e) {
                CatcherTrace.reportThrowable(e, "c.s.byt.ba.med.scr1.ScreenServiceManager", "stoser", "android/app/ForegroundServiceStartNotAllowedException", ProfileManager.VERSION);
            }
        }
    }
}
