package com.huawei.hms.framework.common;

import android.app.usage.UsageStatsManager;
import android.content.Context;
import android.net.ConnectivityManager;
import android.os.Build;
import android.os.PowerManager;
import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes3.dex */
public class PowerUtils {

    public static final class PowerMode {
        public static int POWER_MODE_DEFAULT_RETURN_VALUE = 0;
        public static int POWER_SAVER_MODE = 4;
        public static String SMART_MODE_STATUS = "SmartModeStatus";
    }

    public static boolean isAppIdleMode(Context context) {
        if (context != null) {
            String packageName = context.getPackageName();
            Object systemService = context.getSystemService("usagestats");
            if (systemService instanceof UsageStatsManager) {
                UsageStatsManager usageStatsManager = (UsageStatsManager) systemService;
                if (usageStatsManager != null) {
                    return usageStatsManager.isAppInactive(packageName);
                }
                Logger.i("PowerUtils", "isAppIdleMode statsManager is null!");
            }
            return false;
        }
        Logger.i("PowerUtils", "isAppIdleMode Context is null!");
        return false;
    }

    public static boolean isDozeIdleMode(Context context) {
        PowerManager powerManager;
        boolean zIsDeviceIdleMode = false;
        if (context != null) {
            Object systemService = ContextCompat.getSystemService(context, "power");
            if ((systemService instanceof PowerManager) && (powerManager = (PowerManager) systemService) != null) {
                try {
                    zIsDeviceIdleMode = powerManager.isDeviceIdleMode();
                    return zIsDeviceIdleMode;
                } catch (RuntimeException e) {
                    Logger.e("PowerUtils", "dealType rethrowFromSystemServer:", e);
                    return zIsDeviceIdleMode;
                }
            }
            Logger.i("PowerUtils", "isDozeIdleMode powerManager is null!");
            return false;
        }
        Logger.i("PowerUtils", "isDozeIdleMode Context is null!");
        return false;
    }

    public static boolean isInteractive(Context context) {
        if (context != null) {
            Object systemService = ContextCompat.getSystemService(context, "power");
            if (systemService instanceof PowerManager) {
                try {
                    return ((PowerManager) systemService).isInteractive();
                } catch (RuntimeException e) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("getActiveNetworkInfo failed, exception:");
                    sb.append(e.getClass().getSimpleName());
                    sb.append(e.getMessage());
                    Logger.i("PowerUtils", StringBuilderCache.release(sb));
                    return false;
                }
            }
            return false;
        }
        return false;
    }

    public static boolean isWhilteList(Context context) {
        PowerManager powerManager;
        if (context != null) {
            Object systemService = ContextCompat.getSystemService(context, "power");
            if (systemService instanceof PowerManager) {
                powerManager = (PowerManager) systemService;
            } else {
                powerManager = null;
            }
            String packageName = context.getPackageName();
            if (powerManager != null) {
                try {
                    return powerManager.isIgnoringBatteryOptimizations(packageName);
                } catch (RuntimeException e) {
                    Logger.e("PowerUtils", "dealType rethrowFromSystemServer:", e);
                    return false;
                }
            }
            return false;
        }
        return false;
    }

    public static int readPowerSaverMode(Context context) {
        PowerManager powerManager;
        if (context != null) {
            int systemInt = SettingUtil.getSystemInt(context.getContentResolver(), PowerMode.SMART_MODE_STATUS, PowerMode.POWER_MODE_DEFAULT_RETURN_VALUE);
            if (systemInt == PowerMode.POWER_MODE_DEFAULT_RETURN_VALUE) {
                Object systemService = ContextCompat.getSystemService(context, "power");
                if ((systemService instanceof PowerManager) && (powerManager = (PowerManager) systemService) != null) {
                    try {
                        if (powerManager.isPowerSaveMode()) {
                            return PowerMode.POWER_SAVER_MODE;
                        }
                        return PowerMode.POWER_MODE_DEFAULT_RETURN_VALUE;
                    } catch (RuntimeException e) {
                        Logger.e("PowerUtils", "dealType rethrowFromSystemServer:", e);
                        return systemInt;
                    }
                }
                return systemInt;
            }
            return systemInt;
        }
        Logger.i("PowerUtils", "readPowerSaverMode Context is null!");
        return 0;
    }

    public static int readDataSaverMode(Context context) {
        ConnectivityManager connectivityManager;
        if (context != null) {
            Object systemService = context.getSystemService("connectivity");
            if ((systemService instanceof ConnectivityManager) && (connectivityManager = (ConnectivityManager) systemService) != null) {
                int i = Build.VERSION.SDK_INT;
                if (ContextCompat.checkSelfPermission(context, "android.permission.ACCESS_NETWORK_STATE")) {
                    return 0;
                }
                if (connectivityManager.isActiveNetworkMetered()) {
                    if (i < 24) {
                        return 0;
                    }
                    return connectivityManager.getRestrictBackgroundStatus();
                }
                Logger.v("PowerUtils", "ConnectType is not Mobile Network!");
                return 0;
            }
            Logger.i("PowerUtils", "readDataSaverMode Context is null!");
            return 0;
        }
        Logger.i("PowerUtils", "readDataSaverMode manager is null!");
        return 0;
    }
}
