package com.lynx.tasm.utils;

import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;

/* loaded from: classes14.dex */
public final class StyleCompatUtils {
    public static int toFontStyle(String str) {
        if (android.text.TextUtils.isEmpty(str)) {
            return 0;
        }
        str.getClass();
        if (!str.equals("oblique")) {
            if (!str.equals("italic")) {
                return 0;
            }
            return 1;
        }
        return 2;
    }

    public static int toFontWeight(String str) {
        if ((str == null || parseNumericFontWeight(str) < 500) && !"bold".equals(str)) {
            LiveAudienceAvatarConfig.DEFAULT.equals(str);
            return 0;
        }
        return 1;
    }

    public static int parseNumericFontWeight(String str) {
        if (str.length() == 3 && str.endsWith("00") && str.charAt(0) <= '9' && str.charAt(0) >= '1') {
            return (str.charAt(0) - '0') * 100;
        }
        return -1;
    }

    public static int toTextDecoration(String str) {
        if (android.text.TextUtils.isEmpty(str)) {
            return 0;
        }
        int i = 0;
        for (String str2 : str.split(" ")) {
            if ("underline".equals(str2)) {
                i |= 1;
            } else if ("line-through".equals(str2)) {
                i |= 2;
            }
        }
        return i;
    }

    public static boolean shouldCompat(Class cls, Class cls2, String str, Class<?>... clsArr) {
        if (cls == cls2) {
            return false;
        }
        if (cls.getDeclaredMethod(str, clsArr) == null) {
            return false;
        }
        return true;
    }
}
