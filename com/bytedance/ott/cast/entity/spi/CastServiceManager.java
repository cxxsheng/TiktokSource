package com.bytedance.ott.cast.entity.spi;

import java.util.HashMap;

/* loaded from: classes14.dex */
public final class CastServiceManager {
    public static final CastServiceManager INSTANCE = new CastServiceManager();
    public static final HashMap<Class<?>, Object> LIZ = new HashMap<>();

    public final <T> T getServiceOf(Class<T> cls) {
        T t2 = (T) LIZ.get(cls);
        if (!cls.isInstance(t2)) {
            return null;
        }
        return t2;
    }

    public final boolean registerService(Class<?> cls, Object obj) {
        if (!cls.isInstance(obj)) {
            return false;
        }
        LIZ.put(cls, obj);
        return true;
    }
}
