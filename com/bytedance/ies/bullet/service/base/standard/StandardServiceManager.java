package com.bytedance.ies.bullet.service.base.standard;

import com.bytedance.ies.bullet.service.base.api.IServiceCenter;
import com.bytedance.ies.bullet.service.base.impl.ServiceCenter;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class StandardServiceManager {
    public static final StandardServiceManager INSTANCE = new StandardServiceManager();
    public static final Map<String, Map<Class<?>, Object>> serviceGroupMap = new ConcurrentHashMap(3);

    public final <T> T get(Class<T> cls) {
        Intrinsics.checkNotNullParameter(cls, "cls");
        return (T) get("default_bid", cls);
    }

    public final void put(Object service, Class<?> cls) {
        Intrinsics.checkNotNullParameter(service, "service");
        put("default_bid", service, cls);
    }

    public final void put(String bid, Object service) {
        Intrinsics.checkNotNullParameter(bid, "bid");
        Intrinsics.checkNotNullParameter(service, "service");
        put(bid, service, service.getClass());
    }

    public final <T> T get(String str, Class<T> cls) {
        Map<Class<?>, Object> map;
        T t2;
        String str2;
        Intrinsics.checkNotNullParameter(cls, "cls");
        Map<String, Map<Class<?>, Object>> map2 = serviceGroupMap;
        Map<Class<?>, Object> map3 = map2.get(str);
        if (map3 == null) {
            IServiceCenter iServiceCenterInstance = ServiceCenter.Companion.instance();
            if (str == null) {
                str2 = "default_bid";
            } else {
                str2 = str;
            }
            if (iServiceCenterInstance.tryInitialize(str2)) {
                map3 = map2.get(str);
            }
        }
        if ((map3 == null || (t2 = (T) map3.get(cls)) == null) && ((map = map2.get("default_bid")) == null || (t2 = (T) map.get(cls)) == null)) {
            return null;
        }
        return t2;
    }

    @Deprecated(message = "为了平衡工作量提供的临时接口，请勿使用")
    public final void put(String bid, Object service, Class<?> cls) {
        Intrinsics.checkNotNullParameter(bid, "bid");
        Intrinsics.checkNotNullParameter(service, "service");
        Map<String, Map<Class<?>, Object>> map = serviceGroupMap;
        Map<Class<?>, Object> concurrentHashMap = map.get(bid);
        if (concurrentHashMap == null) {
            concurrentHashMap = new ConcurrentHashMap<>(3);
            map.put(bid, concurrentHashMap);
        }
        if (cls == null) {
            cls = service.getClass();
        }
        concurrentHashMap.put(cls, service);
    }
}
