package com.bytedance.ies.bullet.service.base.impl;

import com.bytedance.ies.bullet.service.base.api.IBulletService;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class ServiceMap {
    public String bid;
    public final ConcurrentHashMap<String, IBulletService> serviceMap;

    public static final class Builder {
        public final ConcurrentHashMap<String, IBulletService> serviceMap = new ConcurrentHashMap<>();
        public String bid = "default_bid";

        public final String getBid() {
            return this.bid;
        }

        public final ConcurrentHashMap<String, IBulletService> getServiceMap() {
            return this.serviceMap;
        }

        public final ServiceMap build() {
            return new ServiceMap(this);
        }

        public final Builder bid(String bid) {
            Intrinsics.checkNotNullParameter(bid, "bid");
            this.bid = bid;
            return this;
        }

        public final void setBid(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.bid = str;
        }

        public final <T extends IBulletService> Builder register(Class<? extends T> clazz, T serviceInst) {
            Intrinsics.checkNotNullParameter(clazz, "clazz");
            Intrinsics.checkNotNullParameter(serviceInst, "serviceInst");
            ConcurrentHashMap<String, IBulletService> concurrentHashMap = this.serviceMap;
            String name = clazz.getName();
            Intrinsics.checkNotNullExpressionValue(name, "clazz.name");
            concurrentHashMap.put(name, serviceInst);
            return this;
        }

        public final <T extends IBulletService> Builder registerProvider(Class<? extends T> clazz, ServiceProvider<T> serviceInst) {
            Intrinsics.checkNotNullParameter(clazz, "clazz");
            Intrinsics.checkNotNullParameter(serviceInst, "serviceInst");
            ConcurrentHashMap<String, IBulletService> concurrentHashMap = this.serviceMap;
            String name = clazz.getName();
            Intrinsics.checkNotNullExpressionValue(name, "clazz.name");
            concurrentHashMap.put(name, serviceInst);
            return this;
        }
    }

    public ServiceMap() {
        this.serviceMap = new ConcurrentHashMap<>();
    }

    public final List<String> getAllClazzName() {
        ArrayList arrayList = new ArrayList();
        Iterator<Map.Entry<String, IBulletService>> it = this.serviceMap.entrySet().iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().getKey());
        }
        return arrayList;
    }

    public final IBulletService get(String clazzName) {
        Intrinsics.checkNotNullParameter(clazzName, "clazzName");
        return this.serviceMap.get(clazzName);
    }

    public ServiceMap(Builder builder) {
        this();
        this.bid = builder.getBid();
        this.serviceMap.putAll(builder.getServiceMap());
    }

    public final void merge(ServiceMap other) {
        Intrinsics.checkNotNullParameter(other, "other");
        for (Map.Entry<String, IBulletService> entry : other.serviceMap.entrySet()) {
            put(entry.getKey(), entry.getValue());
        }
    }

    public final void put(String clazzName, IBulletService serviceInst) {
        Intrinsics.checkNotNullParameter(clazzName, "clazzName");
        Intrinsics.checkNotNullParameter(serviceInst, "serviceInst");
        IBulletService iBulletService = this.serviceMap.get(clazzName);
        if (iBulletService != null) {
            iBulletService.onUnRegister();
        }
        String str = this.bid;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bid");
            str = null;
        }
        serviceInst.onRegister(str);
        this.serviceMap.put(clazzName, serviceInst);
    }
}
