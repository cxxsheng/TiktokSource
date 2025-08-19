package com.huawei.hms.kit.awareness;

import android.util.SparseArray;
import com.byted.mgl.merge.local.BuildConfig;
import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes19.dex */
public final class AwarenessStatusCodes {
    public static final SparseArray<String> CODE_MAP;

    static {
        SparseArray<String> sparseArray = new SparseArray<>();
        CODE_MAP = sparseArray;
        sparseArray.put(0, "success");
        sparseArray.put(10000, "unknown error code");
        sparseArray.put(10001, "binder is null error");
        sparseArray.put(BuildConfig.VERSION_CODE, "register barrier failed");
        sparseArray.put(10003, "timeout");
        sparseArray.put(10004, "access max count of barriers for single cp");
        sparseArray.put(10005, "barrier or capture frequency limit");
        sparseArray.put(10006, "barrier parameter error");
        sparseArray.put(10007, "request parameter error");
        sparseArray.put(10008, "AGC file error");
        sparseArray.put(10009, "capture result from service is invalid");
        sparseArray.put(10010, "bind method throw remote exception");
        sparseArray.put(10011, "wait service callback");
        sparseArray.put(10012, "this interface no longer provides service");
        sparseArray.put(10100, "sdk version error check if sdk version >= 24");
        sparseArray.put(10101, "app location permission denied");
        sparseArray.put(10102, "HMS location permission denied");
        sparseArray.put(10103, "app behavior permission denied");
        sparseArray.put(10200, "location no cache");
        sparseArray.put(10201, "location service not available");
        sparseArray.put(10202, "geofencing switch not open");
        sparseArray.put(10300, "beacon service not available");
        sparseArray.put(10400, "this hardware does not support bluetooth");
        sparseArray.put(1212, "awareness kit needs update");
        sparseArray.put(907135003, "HMS needs update");
        sparseArray.put(10013, "kit has no enough resource");
        sparseArray.put(10150, "CA meta data or provider not support");
        sparseArray.put(10151, "CA provider return error");
        sparseArray.put(10152, "intent framework deny service");
        sparseArray.put(10153, "intent framework param check fail");
        sparseArray.put(10154, "unknown intent framework error code");
        sparseArray.put(10155, "Failed to access the cloud service");
    }

    public static String getMessage(int i) {
        SparseArray<String> sparseArray = CODE_MAP;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("unknown error code: ");
        sb.append(i);
        return sparseArray.get(i, StringBuilderCache.release(sb));
    }
}
