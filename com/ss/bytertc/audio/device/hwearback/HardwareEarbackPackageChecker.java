package com.ss.bytertc.audio.device.hwearback;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.realx.base.ContextUtils;
import com.hihonor.android.magicx.media.audio.interfaces.HnAudioClient;
import com.huawei.multimedia.audiokit.interfaces.HwAudioKit;

/* loaded from: classes49.dex */
public class HardwareEarbackPackageChecker {
    public static boolean isHwEarbackPackageSupported() {
        try {
            new HwAudioKit(ContextUtils.getApplicationContext(), null);
            return true;
        } catch (NoClassDefFoundError e) {
            CatcherTrace.reportThrowable(e, "c.s.byt.au.dev.hwe.HardwareEarbackPackageChecker", "isHwEarbackPackageSupported", "java/lang/NoClassDefFoundError", ProfileManager.VERSION);
            return false;
        }
    }

    public static boolean isHnEarbackPackageSupported() {
        boolean zIsDeviceSupported;
        try {
            zIsDeviceSupported = HnAudioClient.isDeviceSupported(ContextUtils.getApplicationContext());
        } catch (NoClassDefFoundError e) {
            e = e;
            zIsDeviceSupported = false;
        }
        if (!zIsDeviceSupported) {
            return false;
        }
        try {
            new HnAudioClient(ContextUtils.getApplicationContext(), null);
        } catch (NoClassDefFoundError e2) {
            e = e2;
            CatcherTrace.reportThrowable(e, "c.s.byt.au.dev.hwe.HardwareEarbackPackageChecker", "isHnEarbackPackageSupported", "java/lang/NoClassDefFoundError", ProfileManager.VERSION);
            if (!zIsDeviceSupported || 0 == 0) {
                return false;
            }
            return true;
        }
        return true;
    }
}
