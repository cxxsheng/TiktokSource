package com.ss.texturerender;

import android.os.Build;

/* loaded from: classes46.dex */
public class DeviceManager {
    public static int mIsVRDevice = -1;

    public static boolean isVRDevice() {
        if (mIsVRDevice < 0) {
            mIsVRDevice = Build.MANUFACTURER.equalsIgnoreCase("Pico") ? 1 : 0;
        }
        if (mIsVRDevice == 1) {
            return true;
        }
        return false;
    }

    public static void setDeviceType(int i) {
        mIsVRDevice = i;
    }
}
