package com.ss.android.ugc.aweme.framework.services;

import X.C212584181b;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes12.dex */
public class DynamicBindServiceManager {
    public static final ConcurrentHashMap<Class<?>, Set<ServiceProvider<?>>> classServiceProviderConcurrentHashMap = new ConcurrentHashMap<>();
    public static final Map<Class<?>, Map<String, Set<ServiceProvider<?>>>> typeServiceProviderConcurrentHashMap = Collections.synchronizedMap(new HashMap());

    /* JADX WARN: Removed duplicated region for block: B:19:0x0053  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static <T> T getDynamicService(java.lang.Class<T> r8) {
        /*
            java.util.concurrent.ConcurrentHashMap<java.lang.Class<?>, java.util.Set<com.ss.android.ugc.aweme.framework.services.ServiceProvider<?>>> r0 = com.ss.android.ugc.aweme.framework.services.DynamicBindServiceManager.classServiceProviderConcurrentHashMap
            java.lang.Object r1 = r0.get(r8)
            java.util.Set r1 = (java.util.Set) r1
            r7 = 0
            if (r1 == 0) goto L53
            boolean r0 = r1.isEmpty()
            if (r0 != 0) goto L53
            java.lang.Object[] r1 = r1.toArray()
            int r0 = r1.length
            if (r0 <= 0) goto L53
            r0 = r1[r7]
            com.ss.android.ugc.aweme.framework.services.ServiceProvider r0 = (com.ss.android.ugc.aweme.framework.services.ServiceProvider) r0
            java.lang.Object r6 = r0.get()
        L20:
            java.util.Map<java.lang.Class<?>, java.util.Map<java.lang.String, java.util.Set<com.ss.android.ugc.aweme.framework.services.ServiceProvider<?>>>> r0 = com.ss.android.ugc.aweme.framework.services.DynamicBindServiceManager.typeServiceProviderConcurrentHashMap
            java.lang.Object r5 = r0.get(r8)
            java.util.Map r5 = (java.util.Map) r5
            if (r6 != 0) goto L4f
            if (r5 == 0) goto L4f
            java.util.Set r0 = r5.keySet()
            java.lang.Object[] r4 = r0.toArray()
            int r3 = r4.length
            r2 = 0
        L36:
            if (r2 >= r3) goto L4f
            r0 = r4[r2]
            java.lang.Object r0 = r5.get(r0)
            java.util.Set r0 = (java.util.Set) r0
            java.lang.Object[] r1 = r0.toArray()
            int r0 = r1.length
            if (r0 <= 0) goto L50
            r0 = r1[r7]
            com.ss.android.ugc.aweme.framework.services.ServiceProvider r0 = (com.ss.android.ugc.aweme.framework.services.ServiceProvider) r0
            java.lang.Object r6 = r0.get()
        L4f:
            return r6
        L50:
            int r2 = r2 + 1
            goto L36
        L53:
            r6 = 0
            goto L20
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.framework.services.DynamicBindServiceManager.getDynamicService(java.lang.Class):java.lang.Object");
    }

    public static <T> Set<T> getDynamicServices(Class<T> cls) {
        Set setSynchronizedSet;
        Set<ServiceProvider<?>> set = classServiceProviderConcurrentHashMap.get(cls);
        if (set != null && !set.isEmpty()) {
            setSynchronizedSet = Collections.synchronizedSet(new LinkedHashSet());
            Object[] array = set.toArray();
            for (Object obj : array) {
                setSynchronizedSet.add(((ServiceProvider) obj).get());
            }
        } else {
            setSynchronizedSet = null;
        }
        Map<String, Set<ServiceProvider<?>>> map = typeServiceProviderConcurrentHashMap.get(cls);
        if (map != null && !map.isEmpty()) {
            if (setSynchronizedSet == null) {
                setSynchronizedSet = Collections.synchronizedSet(new LinkedHashSet());
            }
            for (Object obj2 : map.keySet().toArray()) {
                for (Object obj3 : map.get(obj2).toArray()) {
                    setSynchronizedSet.add(((ServiceProvider) obj3).get());
                }
            }
        }
        return setSynchronizedSet;
    }

    public static <T> T getDynamicService(Class<T> cls, String str) {
        Set<ServiceProvider<?>> set;
        Map<String, Set<ServiceProvider<?>>> map = typeServiceProviderConcurrentHashMap.get(cls);
        if (map != null && (set = map.get(str)) != null) {
            Object[] array = set.toArray();
            if (array.length > 0) {
                return (T) ((ServiceProvider) array[0]).get();
            }
            return null;
        }
        return null;
    }

    public static <T> Set<T> getDynamicServices(Class<T> cls, String str) {
        Set<ServiceProvider<?>> set;
        Map<String, Set<ServiceProvider<?>>> map = typeServiceProviderConcurrentHashMap.get(cls);
        if (map != null && (set = map.get(str)) != null) {
            C212584181b c212584181b = (Set<T>) Collections.synchronizedSet(new LinkedHashSet());
            Object[] array = set.toArray();
            for (Object obj : array) {
                c212584181b.add(((ServiceProvider) obj).get());
            }
            return c212584181b;
        }
        return null;
    }

    public static <T> Set<T> getDynamicServices(Class<T> cls, ServiceTypeFilter serviceTypeFilter) {
        Map<String, Set<ServiceProvider<?>>> map = typeServiceProviderConcurrentHashMap.get(cls);
        if (map != null && !map.isEmpty()) {
            C212584181b c212584181b = (Set<T>) Collections.synchronizedSet(new LinkedHashSet());
            for (Object obj : map.keySet().toArray()) {
                if (serviceTypeFilter.filter((String) obj)) {
                    Object[] array = map.get(obj).toArray();
                    for (Object obj2 : array) {
                        c212584181b.add(((ServiceProvider) obj2).get());
                    }
                }
            }
            return c212584181b;
        }
        return null;
    }
}
