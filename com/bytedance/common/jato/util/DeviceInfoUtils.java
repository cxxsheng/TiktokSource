package com.bytedance.common.jato.util;

import com.bytedance.android.live.browser.jsbridge.newmethods.FetchV3Method;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;

/* loaded from: classes21.dex */
public class DeviceInfoUtils {
    public static final String VENDOR_VERSION = System.getProperty("java.vm.version", "");
    public static int sIsEmulator = -1;
    public static int sIsEmulatorTrans2Arm = -1;
    public static volatile Boolean sIsRoot;

    public static int getPreviewVersion() {
        try {
            return Integer.parseInt(getSystemProperty("ro.build.version.preview_sdk"));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.com.jat5.uti.DeviceInfoUtils", "getPreviewVersion", "java/lang/Exception", ProfileManager.VERSION);
            return 0;
        }
    }

    public static boolean isART() {
        try {
            String str = VENDOR_VERSION;
            if (str != null && str.length() >= 1) {
                if (Integer.parseInt(String.valueOf(str.charAt(0))) >= 2) {
                    return true;
                }
                return false;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.com.jat5.uti.DeviceInfoUtils", "isART", "java/lang/Exception", ProfileManager.VERSION);
        }
        return true;
    }

    public static synchronized boolean isEmulator() {
        int i = sIsEmulator;
        boolean z = true;
        if (i != -1) {
            if (i <= 0) {
                z = false;
            }
            return z;
        }
        try {
            if (getSystemProperty("ro.kernel.qemu").equals(ProfileManager.VERSION)) {
                sIsEmulator = 1;
            } else {
                sIsEmulator = 0;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.com.jat5.uti.DeviceInfoUtils", "isEmulator", "java/lang/Throwable", ProfileManager.VERSION);
            sIsEmulator = 0;
        }
        if (sIsEmulator <= 0) {
            z = false;
        }
        return z;
    }

    public static synchronized boolean isEmulatorTrans2Arm() {
        int i = sIsEmulatorTrans2Arm;
        boolean z = true;
        if (i != -1) {
            if (i <= 0) {
                z = false;
            }
            return z;
        }
        if (new File("/system/lib/arm/nb/libc.so").exists()) {
            sIsEmulatorTrans2Arm = 1;
        } else {
            sIsEmulatorTrans2Arm = 0;
        }
        if (sIsEmulatorTrans2Arm <= 0) {
            z = false;
        }
        return z;
    }

    public static boolean checkIsRoot() {
        if (sIsRoot != null) {
            return sIsRoot.booleanValue();
        }
        String[] strArr = {"/data/local/su", "/data/local/bin/su", "/data/local/xbin/su", "/system/xbin/su", "/system/bin/su", "/system/bin/.ext/su", "/system/bin/failsafe/su", "/system/sd/xbin/su", "/system/usr/we-need-root/su", "/sbin/su", "/su/bin/su"};
        int i = 0;
        do {
            try {
                if (new File(strArr[i]).exists()) {
                    sIsRoot = Boolean.TRUE;
                    return true;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.com.jat5.uti.DeviceInfoUtils", "checkIsRoot", "java/lang/Throwable", ProfileManager.VERSION);
            }
            i++;
        } while (i < 11);
        sIsRoot = Boolean.FALSE;
        return false;
    }

    public static synchronized String getSystemProperty(String str) {
        Class<?> cls;
        cls = Class.forName("android.os.SystemProperties");
        return (String) cls.getDeclaredMethod(FetchV3Method.METHOD_GET, String.class).invoke(cls, str);
    }
}
