package com.google.common.base;

import java.util.Arrays;

/* loaded from: classes39.dex */
public final class Objects extends ExtraObjectsMethodsForWeb {
    public static int hashCode(Object... objArr) {
        return Arrays.hashCode(objArr);
    }

    public static boolean equal(Object obj, Object obj2) {
        if (obj != obj2) {
            if (obj != null && obj.equals(obj2)) {
                return true;
            }
            return false;
        }
        return true;
    }
}
