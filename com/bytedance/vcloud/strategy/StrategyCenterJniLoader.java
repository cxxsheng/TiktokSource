package com.bytedance.vcloud.strategy;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;

/* loaded from: classes3.dex */
public class StrategyCenterJniLoader {
    public static volatile boolean isLibraryLoaded;

    public static boolean copyFile(File file, File file2, boolean z) {
        return false;
    }

    public static String getDebugLibPath(Context context) {
        return "";
    }

    public static boolean isDebugLibEnabled(Context context) {
        return false;
    }

    public static boolean loadDebugLib(Context context) {
        return false;
    }

    public static boolean moveFile(File file, File file2, boolean z) {
        return false;
    }

    public static synchronized void loadCustomLibrary() {
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary("AndroidPitayaProxy");
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.vcloud.str.StrategyCenterJniLoader", "loadCustomLibrary", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public static File getDebugDir(Context context) {
        return new File("");
    }

    public static synchronized void loadLibrary(Context context) {
        if (isLibraryLoaded) {
            return;
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary("preload");
            isLibraryLoaded = true;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.vcloud.str.StrategyCenterJniLoader", "lolib", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }
}
