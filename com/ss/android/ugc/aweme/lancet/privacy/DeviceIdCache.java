package com.ss.android.ugc.aweme.lancet.privacy;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes14.dex */
public class DeviceIdCache {
    public static final Map<Integer, String> IMEI_MAP = new ConcurrentHashMap();
    public static String cacheDeviceId;
    public static String cacheImei;

    public static String getCacheDeviceId() {
        return cacheDeviceId;
    }

    public static String getImei() {
        return cacheImei;
    }

    public static void clearCache() {
        cacheDeviceId = null;
        cacheImei = null;
        IMEI_MAP.clear();
    }

    public static void setDeviceId(String str) {
        cacheDeviceId = str;
    }

    public static void setImei(String str) {
        cacheImei = str;
    }

    public static String getImeiForSlot(int i) {
        return IMEI_MAP.get(Integer.valueOf(i));
    }

    public static void setImei(int i, String str) {
        IMEI_MAP.put(Integer.valueOf(i), str);
    }
}
