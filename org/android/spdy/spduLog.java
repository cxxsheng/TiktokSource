package org.android.spdy;

/* loaded from: classes3.dex */
public class spduLog {
    public static long savedTraffic;

    public static void Logf(String str, String str2) {
    }

    public static long getSavedTraffic() {
        return savedTraffic;
    }

    public static long now() {
        if (SpdyAgent.enableDebug) {
            return System.nanoTime();
        }
        return 0L;
    }

    public static void addTraffic(long j) {
        savedTraffic += j;
    }

    public static void Logd(String str, String str2) {
    }

    public static void Loge(String str, String str2) {
    }

    public static void Logi(String str, String str2) {
    }

    public static void Logv(String str, String str2) {
    }

    public static void Logw(String str, String str2) {
    }

    public static void Logd(String str, String str2, long j) {
    }
}
