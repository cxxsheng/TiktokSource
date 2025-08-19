package com.bytedance.timonbase;

import java.util.HashMap;
import kotlin.jvm.JvmStatic;

/* loaded from: classes14.dex */
public final class TimonIgnoreToken {
    public static final TimonIgnoreToken INSTANCE = new TimonIgnoreToken();
    public static final ThreadLocal<HashMap<String, String>> threadLocal = new ThreadLocal<>();

    @JvmStatic
    public static final void remove(String str) {
        HashMap<String, String> map = threadLocal.get();
        if (map != null) {
            map.remove(str);
        }
    }

    public final String get(String str) {
        HashMap<String, String> map = threadLocal.get();
        if (map != null) {
            return map.get(str);
        }
        return null;
    }

    @JvmStatic
    public static final void add(String str, String str2) {
        ThreadLocal<HashMap<String, String>> threadLocal2 = threadLocal;
        HashMap<String, String> map = threadLocal2.get();
        if (map == null) {
            map = new HashMap<>();
            threadLocal2.set(map);
        }
        map.put(str, str2);
    }
}
