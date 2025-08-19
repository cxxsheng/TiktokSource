package com.ss.android.ugc.aweme.ipc;

import android.content.Context;
import android.os.Build;
import android.view.accessibility.AccessibilityManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;

/* loaded from: classes14.dex */
public class IPCOpt {
    public static AccessibilityManager accessibilityManager;

    public static boolean isExternalStorageCacheAvailable() {
        return ExternalStorageChangeMonitor.isExternalStorageCacheAvailable();
    }

    public static boolean isNetworkCacheAvailable() {
        return NetworkChangeMonitor.isNetworkCacheAvailable();
    }

    public static boolean needCheck() {
        return IPCOptResultAB.INSTANCE.isEnable();
    }

    public static boolean open() {
        return IPCOptAB.INSTANCE.open();
    }

    public static boolean optDir() {
        return IPCOptAB.INSTANCE.cacheDir();
    }

    public static boolean optExternalStorage() {
        return IPCOptDevAB.INSTANCE.cacheExternalStorageDir();
    }

    public static boolean optImsi() {
        return IPCOptAB.INSTANCE.cacheIMSI();
    }

    public static boolean optNetwork() {
        return NetInfoOptAB.INSTANCE.open();
    }

    public static boolean optScreen() {
        return IPCOptAB.INSTANCE.cacheScreenInfo();
    }

    public static boolean optToolsScreen() {
        return IPCOptAB.INSTANCE.cacheToolsScreenInfo();
    }

    public static void monitor() {
        if (Build.VERSION.SDK_INT >= 24 && optNetwork()) {
            NetworkChangeMonitor.tryInit(AppContextManager.INSTANCE.getApplicationContext());
        }
        if (optExternalStorage()) {
            ExternalStorageChangeMonitor.tryInit(AppContextManager.INSTANCE.getApplicationContext());
        }
    }

    public static boolean isAccessibilityEnabled(Context context) {
        if (context != null) {
            if (accessibilityManager == null) {
                accessibilityManager = (AccessibilityManager) context.getSystemService("accessibility");
            }
            return accessibilityManager.isEnabled();
        }
        return false;
    }

    public static void debugLog(String str, Long l) {
        debugLog(str, l, false);
    }

    public static void compareOpt(String str, String str2, String str3) {
        IPCStat.compareOpt(str, str2, str3);
    }

    public static void debugLog(String str, Long l, boolean z) {
    }
}
