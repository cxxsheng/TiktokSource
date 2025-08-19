package com.tt.miniapp.util;

import android.text.TextUtils;
import android.util.Log;

/* loaded from: classes4.dex */
public class Trick4MoneyUtil {
    public static boolean isDouYinHooKReleaseImage() {
        String stackTraceString = Log.getStackTraceString(new Error("teststack"));
        if (stackTraceString.contains("ViewGroup.dispatchDetachedFromWindow") && stackTraceString.contains("lancet")) {
            return true;
        }
        return false;
    }

    public static boolean ignoreWebViewScheme(String str, String str2) {
        if (TextUtils.equals("tt8535f3881a1ffba5", str2)) {
            if (TextUtils.equals(str, "tbopen") || TextUtils.equals(str, "tmall")) {
                return true;
            }
            return false;
        }
        return false;
    }
}
