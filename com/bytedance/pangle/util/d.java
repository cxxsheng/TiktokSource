package com.bytedance.pangle.util;

/* loaded from: classes3.dex */
public final class d {
    public static <T> boolean a(T[] tArr) {
        if (tArr != null && tArr.length != 0) {
            return false;
        }
        return true;
    }

    public static <T> boolean a(T[] tArr, T[] tArr2) {
        if (tArr2 == null) {
            return true;
        }
        for (T t2 : tArr2) {
            if (!a(tArr, t2)) {
                return false;
            }
        }
        return true;
    }

    public static <T> boolean a(T[] tArr, T t2) {
        if (tArr != null) {
            for (int i = 0; i < tArr.length; i++) {
                T t3 = tArr[i];
                if (t3 == t2 || (t3 != null && t3.equals(t2))) {
                    if (i != -1) {
                        return true;
                    }
                }
            }
        }
        return false;
    }
}
