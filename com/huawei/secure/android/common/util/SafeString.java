package com.huawei.secure.android.common.util;

/* loaded from: classes3.dex */
public class SafeString {
    public static String substring(String str, int i) {
        if (str != null && str.length() >= i && i >= 0) {
            try {
                return str.substring(i);
            } catch (Exception unused) {
            }
        }
        return "";
    }

    public static String replace(String str, CharSequence charSequence, CharSequence charSequence2) {
        if (str != null && charSequence != null && charSequence2 != null) {
            try {
                return str.replace(charSequence, charSequence2);
            } catch (Exception unused) {
                return str;
            }
        }
        return str;
    }

    public static String substring(String str, int i, int i2) {
        if (str != null && i >= 0 && i2 <= str.length() && i2 >= i) {
            try {
                return str.substring(i, i2);
            } catch (Exception unused) {
            }
        }
        return "";
    }
}
