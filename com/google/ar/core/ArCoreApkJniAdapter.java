package com.google.ar.core;

import android.app.Activity;
import android.content.Context;
import com.google.ar.core.ArCoreApk;
import com.google.ar.core.exceptions.ResourceExhaustedException;
import com.google.ar.core.exceptions.UnavailableApkTooOldException;
import com.google.ar.core.exceptions.UnavailableArcoreNotInstalledException;
import com.google.ar.core.exceptions.UnavailableDeviceNotCompatibleException;
import com.google.ar.core.exceptions.UnavailableSdkTooOldException;
import com.google.ar.core.exceptions.UnavailableUserDeclinedInstallationException;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes30.dex */
public class ArCoreApkJniAdapter {
    public static final Map<Class<? extends Throwable>, Integer> LIZ;

    static {
        HashMap map = new HashMap();
        LIZ = map;
        map.put(IllegalArgumentException.class, Integer.valueOf(af.ERROR_INVALID_ARGUMENT.G));
        map.put(ResourceExhaustedException.class, Integer.valueOf(af.ERROR_RESOURCE_EXHAUSTED.G));
        map.put(UnavailableArcoreNotInstalledException.class, Integer.valueOf(af.UNAVAILABLE_ARCORE_NOT_INSTALLED.G));
        map.put(UnavailableDeviceNotCompatibleException.class, Integer.valueOf(af.UNAVAILABLE_DEVICE_NOT_COMPATIBLE.G));
        map.put(UnavailableApkTooOldException.class, Integer.valueOf(af.UNAVAILABLE_APK_TOO_OLD.G));
        map.put(UnavailableSdkTooOldException.class, Integer.valueOf(af.UNAVAILABLE_SDK_TOO_OLD.G));
        map.put(UnavailableUserDeclinedInstallationException.class, Integer.valueOf(af.UNAVAILABLE_USER_DECLINED_INSTALLATION.G));
    }

    public static int LIZ(Throwable th) {
        Class<?> cls = th.getClass();
        HashMap map = (HashMap) LIZ;
        if (map.containsKey(cls)) {
            return ((Integer) map.get(cls)).intValue();
        }
        return af.ERROR_FATAL.G;
    }

    public static int checkAvailability(Context context) {
        try {
            return ArCoreApk.getInstance().checkAvailability(context).nativeCode;
        } catch (Throwable th) {
            LIZ(th);
            return ArCoreApk.Availability.UNKNOWN_ERROR.nativeCode;
        }
    }

    public static int requestInstall(Activity activity, boolean z, int[] iArr) {
        try {
            iArr[0] = ArCoreApk.getInstance().requestInstall(activity, z).nativeCode;
            return af.SUCCESS.G;
        } catch (Throwable th) {
            return LIZ(th);
        }
    }

    public static int requestInstallCustom(Activity activity, boolean z, int i, int i2, int[] iArr) {
        try {
            iArr[0] = ArCoreApk.getInstance().requestInstall(activity, z, ArCoreApk.InstallBehavior.forNumber(i), ArCoreApk.UserMessageType.forNumber(i2)).nativeCode;
            return af.SUCCESS.G;
        } catch (Throwable th) {
            return LIZ(th);
        }
    }
}
