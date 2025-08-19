package com.bytedance.bdlocation.permission;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import androidx.core.content.ContextCompat;
import com.bytedance.bdlocation.LocationUtil;
import com.bytedance.bdlocation.callback.IPermissionChecker;
import com.bytedance.bdlocation.client.BDLocationConfig;
import com.bytedance.bdlocation.log.Logger;
import com.bytedance.bdlocation.monitor.LocationMonitor;
import com.bytedance.bdlocation.monitor.LocationTraceLogger;
import com.bytedance.bdlocation.store.LocationCache;
import com.bytedance.bdlocation.utils.DimLocationCheckUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes41.dex */
public class PermissionManager {
    public static int BLUETOOTH_PERMISSION_NO = 71;
    public static int BLUETOOTH_PERMISSION_OK = 1;
    public static int LOCATION_PERMISSION_NO = 71;
    public static int LOCATION_PERMISSION_OK = 1;
    public static int LOCATION_PERMISSION_UNKNOWN;

    public static boolean canRequestLocationPermission() {
        if (System.currentTimeMillis() - LocationCache.getInstance().getLocationDenyTime() > 172800000) {
            return true;
        }
        return false;
    }

    public static int checkLocationPermissions(Context context) {
        return checkLocationPermissions(context, false);
    }

    public static boolean isApproximateLocation(Context context) {
        return isApproximateLocation(context, false);
    }

    public static boolean hasBluetoothPermissions(Context context) {
        if (checkBluetoothPermissions(context) == BLUETOOTH_PERMISSION_OK) {
            return true;
        }
        return false;
    }

    public static boolean hasLocationPermissions(Context context) {
        if (checkLocationPermissions(context) == LOCATION_PERMISSION_OK) {
            return true;
        }
        return false;
    }

    public static int checkBluetoothScanPermission(Context context) {
        if (LocationUtil.getTargetSdkVersion() >= 31 && Build.VERSION.SDK_INT >= 31) {
            if (ContextCompat.checkSelfPermission(context, "android.permission.BLUETOOTH_SCAN") == 0) {
                return BLUETOOTH_PERMISSION_OK;
            }
            return BLUETOOTH_PERMISSION_NO;
        }
        return BLUETOOTH_PERMISSION_OK;
    }

    public static int checkBluetoothPermissions(Context context) {
        try {
            if (hasAnyPermission(context, "android.permission.BLUETOOTH_SCAN", "android.permission.BLUETOOTH_CONNECT", "android.permission.BLUETOOTH_ADVERTISE")) {
                return BLUETOOTH_PERMISSION_OK;
            }
            return BLUETOOTH_PERMISSION_NO;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bdl.per.PermissionManager", "checkBluetoothPermissions", "java/lang/Exception", ProfileManager.VERSION);
            return BLUETOOTH_PERMISSION_NO;
        }
    }

    public static boolean hasAnyPermission(String... strArr) {
        return hasAnyPermission(BDLocationConfig.getContext(), strArr);
    }

    public static boolean hasAnyPermission(Context context, String... strArr) {
        return hasAnyPermission(context, false, strArr);
    }

    public static int forceUseSystemCheckSelfPermission(Context context, String str) {
        if (context != null && !TextUtils.isEmpty(str)) {
            IPermissionChecker permissionChecker = BDLocationConfig.getPermissionChecker();
            if (permissionChecker != null) {
                return permissionChecker.systemCheckSelfPermission(context, str);
            }
            return ContextCompat.checkSelfPermission(context, str);
        }
        return -1;
    }

    public static int checkLocationPermissions(Context context, boolean z) {
        try {
            if (hasAnyPermission(context, z, "android.permission.ACCESS_FINE_LOCATION", "android.permission.ACCESS_COARSE_LOCATION")) {
                return LOCATION_PERMISSION_OK;
            }
            return LOCATION_PERMISSION_NO;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bdl.per.PermissionManager", "checkLocationPermissions", "java/lang/Exception", ProfileManager.VERSION);
            return LOCATION_PERMISSION_NO;
        }
    }

    public static boolean isApproximateLocation(Context context, boolean z) {
        boolean zHasAnyPermission = hasAnyPermission(context, "android.permission.ACCESS_FINE_LOCATION");
        boolean zHasAnyPermission2 = hasAnyPermission(context, "android.permission.ACCESS_COARSE_LOCATION");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PermissionManager isApproximateLocation coarseLocationPermission:");
        sb.append(zHasAnyPermission2);
        sb.append("--fineLocationPermission:");
        sb.append(zHasAnyPermission);
        Logger.i(StringBuilderCache.release(sb));
        if (zHasAnyPermission2 && !zHasAnyPermission) {
            return true;
        }
        if (z || !BDLocationConfig.enableDimLocationCheck() || (!LocationUtil.isTargetBrand("xiaomi") && !LocationUtil.isTargetBrand("vivo"))) {
            return false;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("PermissionManager isApproximateLocation getDimLocationState:");
        sb2.append(DimLocationCheckUtil.getDimLocationState());
        Logger.i(StringBuilderCache.release(sb2));
        if (DimLocationCheckUtil.getDimLocationState() == 1) {
            return true;
        }
        return false;
    }

    public static int checkSelfPermissionWrapper(boolean z, Context context, String str) {
        if (z) {
            return forceUseSystemCheckSelfPermission(context, str);
        }
        return ContextCompat.checkSelfPermission(context, str);
    }

    public static boolean hasAnyPermission(Context context, LocationTraceLogger locationTraceLogger, String... strArr) {
        LocationMonitor.locationTraceLogBegin(locationTraceLogger, "check_location_permission_duration");
        boolean zHasAnyPermission = hasAnyPermission(context, false, strArr);
        LocationMonitor.locationTraceLogEnd(locationTraceLogger, "check_location_permission_duration");
        return zHasAnyPermission;
    }

    public static List<String> getDeniedPermissions(Context context, boolean z, String... strArr) {
        if (context == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (String str : strArr) {
            if (checkSelfPermissionWrapper(z, context, str) == -1) {
                arrayList.add(str);
            }
        }
        return arrayList;
    }

    public static boolean hasAnyPermission(Context context, boolean z, String... strArr) {
        if (context == null) {
            return false;
        }
        return checkPermissions(context, z, strArr);
    }

    public static boolean checkPermissions(Context context, boolean z, String... strArr) {
        if (Build.VERSION.SDK_INT < 31 && !BDLocationConfig.enableUseCoarseLocation()) {
            List<String> deniedPermissions = getDeniedPermissions(context, z, strArr);
            if (deniedPermissions == null || deniedPermissions.isEmpty()) {
                return true;
            }
            return false;
        }
        for (String str : strArr) {
            if (!TextUtils.isEmpty(str) && checkSelfPermissionWrapper(z, context, str) == 0) {
                return true;
            }
        }
        return false;
    }
}
