package com.bytedance.stark.container;

/* loaded from: classes4.dex */
public class APKProtectorUtils {
    public static String sAPKPath;

    public static String getAPKPath() {
        String str = sAPKPath;
        if (str != null && !str.isEmpty()) {
            return sAPKPath;
        }
        return "";
    }

    public static void setAPKPath(String str) {
        sAPKPath = str;
    }
}
