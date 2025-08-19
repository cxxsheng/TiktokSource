package com.bytedance.ott.sourceui.api.utils.extension;

import java.util.HashMap;

/* loaded from: classes3.dex */
public final class HashMapExtKt {
    public static final <T> T get(HashMap<String, Object> map, String str) {
        T t2 = (T) map.get(str);
        if (!(t2 instanceof Object)) {
            return null;
        }
        return t2;
    }

    public static final <T> T get(HashMap<String, Object> map, String str, T t2) {
        T t3 = (T) map.get(str);
        if ((t3 instanceof Object) && t3 != null) {
            return t3;
        }
        return t2;
    }
}
