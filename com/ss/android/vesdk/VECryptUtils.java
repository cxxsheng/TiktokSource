package com.ss.android.vesdk;

import X.C1765120vvP;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.FileDescriptor;
import java.io.InputStream;

/* loaded from: classes30.dex */
public final class VECryptUtils {
    public static native String nativeQueryCryptJson(String str);

    public static String queryCryptJson(String str) {
        return nativeQueryCryptJson(str);
    }

    public static InputStream cryptGetInputStream(FileDescriptor fileDescriptor, String str) {
        try {
            return new TECryptStream(fileDescriptor, str);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.ve.VECryptUtils", "cryptGetInputStream", "java/lang/Throwable", ProfileManager.VERSION);
            C1765120vvP.LIZJ("VECryptUtils", th.getLocalizedMessage());
            return null;
        }
    }

    public static InputStream cryptGetInputStream(String str, String str2) {
        try {
            return new TECryptStream(str, str2);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.ve.VECryptUtils", "cryptGetInputStream", "java/lang/Throwable", ProfileManager.VERSION);
            C1765120vvP.LIZJ("VECryptUtils", th.getLocalizedMessage());
            return null;
        }
    }
}
