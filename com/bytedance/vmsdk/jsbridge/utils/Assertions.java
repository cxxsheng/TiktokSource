package com.bytedance.vmsdk.jsbridge.utils;

import java.util.List;
import java.util.Map;

/* loaded from: classes3.dex */
public class Assertions {
    public static void assumeCondition(boolean z) {
    }

    public static void assumeCondition(boolean z, String str) {
    }

    public static <T> T assumeNotNull(T t2) {
        return t2;
    }

    public static <T> T assumeNotNull(T t2, String str) {
        return t2;
    }

    public static AssertionError assertUnreachable() {
        throw new AssertionError();
    }

    public static void assertCondition(boolean z) {
        if (z) {
        } else {
            throw new AssertionError();
        }
    }

    public static <T> T assertNotNull(T t2) {
        if (t2 != null) {
            return t2;
        }
        throw new AssertionError();
    }

    public static AssertionError assertUnreachable(String str) {
        throw new AssertionError(str);
    }

    public static AssertionError assertUnreachable(Exception exc) {
        throw new AssertionError(exc);
    }

    public static <T> T getAssumingNotNull(List<T> list, int i) {
        return list.get(i);
    }

    public static <K, V> V getAssertingNotNull(Map<K, V> map, K k) {
        assertCondition(map.containsKey(k));
        V v = map.get(k);
        assertNotNull(v);
        return v;
    }

    public static <K, V> V getAssumingNotNull(Map<K, V> map, K k) {
        return map.get(k);
    }

    public static void assertCondition(boolean z, String str) {
        if (z) {
        } else {
            throw new AssertionError(str);
        }
    }

    public static <T> T assertNotNull(T t2, String str) {
        if (t2 != null) {
            return t2;
        }
        throw new AssertionError(str);
    }

    public static <T> T getAssertingNotNull(List<T> list, int i) {
        boolean z;
        if (i >= 0 && i < list.size()) {
            z = true;
        } else {
            z = false;
        }
        assertCondition(z);
        T t2 = list.get(i);
        assertNotNull(t2);
        return t2;
    }
}
