package com.bytedance.unitm.util;

import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes36.dex */
public class RomUtil {
    public static int UNKNOWN;

    public static boolean isOppoRom() {
        String str = SystemProperties.get("ro.product.brand", "");
        if (!TextUtils.isEmpty(str) && str.toLowerCase().contains("oppo")) {
            return true;
        }
        return false;
    }

    public static boolean isVivoRom() {
        String str = SystemProperties.get("ro.vivo.os.name", "");
        if (!TextUtils.isEmpty(str) && str.toLowerCase().contains("funtouch")) {
            return true;
        }
        return false;
    }

    public static int getRomType() {
        int i = UNKNOWN;
        if (isOppoRom()) {
            i = 2;
        } else if (isVivoRom()) {
            i = 3;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("current rom type:");
        sb.append(i);
        TLog.i(StringBuilderCache.release(sb));
        return i;
    }
}
