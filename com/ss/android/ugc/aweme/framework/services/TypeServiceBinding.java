package com.ss.android.ugc.aweme.framework.services;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* loaded from: classes12.dex */
public final class TypeServiceBinding<T> {
    public Map<Class<?>, Map<String, Set<ServiceProvider<?>>>> classProviderMaps;
    public Class<T> klass;
    public ServiceProvider<T> serviceProvider;
    public String[] types;

    public TypeServiceBinding<T> asSingleton() {
        if (!(this.serviceProvider instanceof SingletonProvider)) {
            Map<String, Set<ServiceProvider<?>>> map = this.classProviderMaps.get(this.klass);
            ServiceProvider<T> serviceProvider = this.serviceProvider;
            this.serviceProvider = new SingletonProvider(serviceProvider);
            for (String str : this.types) {
                Set set = map.get(str);
                set.remove(serviceProvider);
                set.add(this.serviceProvider);
            }
        }
        return this;
    }

    public TypeServiceBinding(Class<T> cls, String[] strArr, ServiceProvider<T> serviceProvider) {
        Map<Class<?>, Map<String, Set<ServiceProvider<?>>>> map = DynamicBindServiceManager.typeServiceProviderConcurrentHashMap;
        this.classProviderMaps = map;
        this.types = strArr;
        this.klass = cls;
        this.serviceProvider = serviceProvider;
        Map<String, Set<ServiceProvider<?>>> mapSynchronizedMap = map.get(cls);
        if (mapSynchronizedMap == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(cls.getName());
            sb.append(TypeServiceBinding.class.getName());
            synchronized (StringBuilderCache.release(sb)) {
                mapSynchronizedMap = this.classProviderMaps.get(this.klass);
                if (mapSynchronizedMap == null) {
                    mapSynchronizedMap = Collections.synchronizedMap(new HashMap());
                    this.classProviderMaps.put(cls, mapSynchronizedMap);
                }
            }
        }
        for (String str : strArr) {
            Set<ServiceProvider<?>> setSynchronizedSet = mapSynchronizedMap.get(str);
            if (setSynchronizedSet == null) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(cls.getName());
                sb2.append(str);
                synchronized (StringBuilderCache.release(sb2)) {
                    setSynchronizedSet = mapSynchronizedMap.get(str);
                    if (setSynchronizedSet == null) {
                        setSynchronizedSet = Collections.synchronizedSet(new HashSet());
                        mapSynchronizedMap.put(str, setSynchronizedSet);
                    }
                }
            }
            setSynchronizedSet.add(serviceProvider);
        }
    }
}
