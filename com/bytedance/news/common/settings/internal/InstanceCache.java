package com.bytedance.news.common.settings.internal;

import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes52.dex */
public class InstanceCache {
    public static final ConcurrentHashMap<Class, Object> CACHE = new ConcurrentHashMap<>();
    public static final ConcurrentHashMap<Class, Object> CACHE_LOCKS = new ConcurrentHashMap<>();

    public static <T> T obtain(Class<T> cls, InstanceCreator instanceCreator) {
        Object obj;
        T t2;
        ConcurrentHashMap<Class, Object> concurrentHashMap = CACHE;
        T t3 = (T) concurrentHashMap.get(cls);
        if (t3 == null) {
            ConcurrentHashMap<Class, Object> concurrentHashMap2 = CACHE_LOCKS;
            synchronized (concurrentHashMap2) {
                if (concurrentHashMap2.containsKey(cls)) {
                    obj = concurrentHashMap2.get(cls);
                } else {
                    obj = null;
                }
                if (obj == null) {
                    obj = new Object();
                    concurrentHashMap2.put(cls, obj);
                }
            }
            synchronized (obj) {
                t2 = (T) concurrentHashMap.get(cls);
                if (t2 == null && (t2 = (T) instanceCreator.create(cls)) != null) {
                    concurrentHashMap.put(cls, t2);
                }
            }
            return t2;
        }
        ConcurrentHashMap<Class, Object> concurrentHashMap3 = CACHE_LOCKS;
        if (concurrentHashMap3.containsKey(cls)) {
            concurrentHashMap3.remove(cls);
        }
        return t3;
    }
}
