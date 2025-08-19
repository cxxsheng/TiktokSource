package com.bytedance.vmsdk;

import X.C457880Hqh;
import X.C458260HrJ;
import X.C458640Hrv;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mira.Mira;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.vmsdk.service.IVmSdkHostService;
import com.bytedance.vmsdk.service.VmSdkServiceManager;
import java.io.File;

/* loaded from: classes47.dex */
public class VmSdk {
    public static String getVmsdkAndroidVersion() {
        return "2.13.4-rc.1-worker";
    }

    public static String getLynxPluginName() {
        IVmSdkHostService iVmSdkHostService = (IVmSdkHostService) VmSdkServiceManager.getInstance().getService(IVmSdkHostService.class);
        if (iVmSdkHostService == null) {
            return "";
        }
        return iVmSdkHostService.getLynxPluginName();
    }

    public static String getV8PluginName() {
        IVmSdkHostService iVmSdkHostService = (IVmSdkHostService) VmSdkServiceManager.getInstance().getService(IVmSdkHostService.class);
        if (iVmSdkHostService == null) {
            return "";
        }
        return iVmSdkHostService.getV8PluginName();
    }

    public static String getVmSdkPluginName() {
        IVmSdkHostService iVmSdkHostService = (IVmSdkHostService) VmSdkServiceManager.getInstance().getService(IVmSdkHostService.class);
        if (iVmSdkHostService == null) {
            return "";
        }
        return iVmSdkHostService.getVmSdkPluginName();
    }

    public static boolean isSettingsEnable() {
        IVmSdkHostService iVmSdkHostService = (IVmSdkHostService) VmSdkServiceManager.getInstance().getService(IVmSdkHostService.class);
        if (iVmSdkHostService != null && iVmSdkHostService.isVmSdkPluginSettingsEnable()) {
            return true;
        }
        return false;
    }

    public static boolean loadQuickJsLibrary() {
        if (!isSettingsEnable()) {
            return false;
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary("quick");
            return true;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.vms.VmSdk", "loadQuickJsLibrary", "java/lang/Throwable", ProfileManager.VERSION);
            return false;
        }
    }

    public static String mapLibraryName(String str) {
        if (!GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("lib\\w+\\.so").matcher(str).matches()) {
            return System.mapLibraryName(str);
        }
        return str;
    }

    public static boolean loadV8Library(String str) {
        if (!isSettingsEnable()) {
            return false;
        }
        String[] strArr = {"v8_libbase.cr", "v8_libplatform.cr", "v8.cr"};
        int i = 0;
        while (C458260HrJ.LIZ(str, strArr[i])) {
            i++;
            if (i >= 3) {
                return true;
            }
        }
        return false;
    }

    public static boolean preloadPlugin(String str) {
        if (!isSettingsEnable()) {
            return false;
        }
        try {
            if (!C457880Hqh.LIZ(str)) {
                return Mira.loadPlugin(str);
            }
            return true;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.vms.VmSdk", "preloadPlugin", "java/lang/Throwable", ProfileManager.VERSION);
            return false;
        }
    }

    public static boolean preloadPluginInHost(String str) {
        IVmSdkHostService iVmSdkHostService;
        if (!isSettingsEnable() || (iVmSdkHostService = (IVmSdkHostService) VmSdkServiceManager.getInstance().getService(IVmSdkHostService.class)) == null) {
            return false;
        }
        if (iVmSdkHostService.isPluginInstalled(str)) {
            return true;
        }
        return iVmSdkHostService.loadPlugin(str);
    }

    public static boolean loadWorkerLibrary(String str) {
        if (!isSettingsEnable()) {
            return false;
        }
        if (TextUtils.isEmpty(str)) {
            str = getVmSdkPluginName();
        }
        String[] strArr = {"quick", "napi", "worker"};
        int i = 0;
        do {
            String pluginLibAbsPath = getPluginLibAbsPath(str, strArr[i]);
            if (TextUtils.isEmpty(pluginLibAbsPath)) {
                return false;
            }
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_load_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_load(pluginLibAbsPath);
                i++;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.vms.VmSdk", "loadWorkerLibrary", "java/lang/Throwable", ProfileManager.VERSION);
                return false;
            }
        } while (i < 3);
        return true;
    }

    public static String getPluginLibAbsPath(String str, String str2) {
        if (!isSettingsEnable()) {
            return "";
        }
        try {
            return new File(C458640Hrv.LJII(str, C457880Hqh.LJFF(str)), mapLibraryName(str2)).getPath();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.vms.VmSdk", "getPluginLibAbsPath", "java/lang/Throwable", ProfileManager.VERSION);
            return "";
        }
    }

    public static boolean loadLibrary(String str, String str2) {
        String str3;
        if (!isSettingsEnable() || TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return false;
        }
        boolean zLIZ = C458260HrJ.LIZ(str, str2);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("loadLibrary: soname : lib");
        sb.append(str2);
        sb.append(".so, PluginName: ");
        sb.append(str);
        if (zLIZ) {
            str3 = " Success";
        } else {
            str3 = " Failed";
        }
        sb.append(str3);
        StringBuilderCache.release(sb);
        return zLIZ;
    }

    public static boolean tryLoadPlugin(String str, int i) {
        if (!isSettingsEnable()) {
            return false;
        }
        if (Mira.LIZIZ(str)) {
            return true;
        }
        for (int i2 = 0; i2 < i; i2++) {
            if (Mira.loadPlugin(str)) {
                return true;
            }
            try {
                Thread.sleep(100L);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.vms.VmSdk", "tryLoadPlugin", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        return false;
    }
}
