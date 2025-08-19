package com.ss.android.ugc.aweme.framework.services;

import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes12.dex */
public final class Binding<T> {
    public Class<T> klass;
    public ServiceProvider<T> serviceProvider;

    public Binding<T> asSingleton() {
        Set set = DynamicBindServiceManager.classServiceProviderConcurrentHashMap.get(this.klass);
        ServiceProvider<T> serviceProvider = this.serviceProvider;
        if (!(serviceProvider instanceof SingletonProvider)) {
            set.remove(serviceProvider);
            SingletonProvider singletonProvider = new SingletonProvider(this.serviceProvider);
            this.serviceProvider = singletonProvider;
            set.add(singletonProvider);
        }
        return this;
    }

    public Binding(Class<T> cls, ServiceProvider<T> serviceProvider) {
        this.klass = cls;
        this.serviceProvider = serviceProvider;
        ConcurrentHashMap<Class<?>, Set<ServiceProvider<?>>> concurrentHashMap = DynamicBindServiceManager.classServiceProviderConcurrentHashMap;
        Set<ServiceProvider<?>> set = concurrentHashMap.get(cls);
        if (set == null) {
            Set<ServiceProvider<?>> setSynchronizedSet = Collections.synchronizedSet(new LinkedHashSet());
            setSynchronizedSet.add(serviceProvider);
            concurrentHashMap.put(cls, setSynchronizedSet);
            return;
        }
        set.add(serviceProvider);
    }
}
