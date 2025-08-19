package com.bytedance.ies.bullet.service.base.impl;

import X.C789820Urp;
import X.InterfaceC605402Hp;
import com.bytedance.ies.bullet.service.base.api.IBulletService;
import com.bytedance.ies.bullet.service.base.api.IServiceCenter;
import com.bytedance.ies.bullet.service.base.impl.ServiceMap;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class ServiceCenter implements IServiceCenter {
    public static final Companion Companion = new Companion();
    public static volatile IServiceCenter sServiceCenter = new ServiceCenter();
    public final ConcurrentHashMap<String, ServiceMap> bidServiceMap = new ConcurrentHashMap<>();
    public final ConcurrentHashMap<String, C789820Urp> initializeStateMap = new ConcurrentHashMap<>();

    @JvmStatic
    public static final IServiceCenter instance() {
        return Companion.instance();
    }

    @Override // com.bytedance.ies.bullet.service.base.api.IServiceCenter
    public InterfaceC605402Hp<String, Object> getMonitorInfo(String sessionId) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        return null;
    }

    /* loaded from: classes5.dex */
    public static final class Companion {
        @JvmStatic
        public final IServiceCenter instance() {
            return ServiceCenter.sServiceCenter;
        }
    }

    @Override // com.bytedance.ies.bullet.service.base.api.IServiceCenter
    public IServiceCenter bindDefault(ServiceMap serviceMap) {
        Intrinsics.checkNotNullParameter(serviceMap, "serviceMap");
        bind("default_bid", serviceMap);
        return this;
    }

    @Override // com.bytedance.ies.bullet.service.base.api.IServiceCenter
    public <T extends IBulletService> T get(Class<T> clazz) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        return (T) get("default_bid", clazz);
    }

    private final ServiceMap createOrGetBy(String str) {
        ServiceMap serviceMap = this.bidServiceMap.get(str);
        if (serviceMap == null) {
            ServiceMap.Builder builder = new ServiceMap.Builder();
            builder.bid(str);
            ServiceMap serviceMapBuild = builder.build();
            this.bidServiceMap.put(str, serviceMapBuild);
            tryInitialize(str);
            return serviceMapBuild;
        }
        return serviceMap;
    }

    @Override // com.bytedance.ies.bullet.service.base.api.IServiceCenter
    public boolean tryInitialize(String bid) {
        Intrinsics.checkNotNullParameter(bid, "bid");
        C789820Urp c789820Urp = this.initializeStateMap.get(bid);
        if (c789820Urp == null || !c789820Urp.LIZIZ) {
            return false;
        }
        c789820Urp.LIZIZ = false;
        c789820Urp.LIZ.invoke();
        return true;
    }

    @Override // com.bytedance.ies.bullet.service.base.api.IServiceCenter
    public IServiceCenter bind(String bid, ServiceMap serviceMap) {
        Intrinsics.checkNotNullParameter(bid, "bid");
        Intrinsics.checkNotNullParameter(serviceMap, "serviceMap");
        createOrGetBy(bid).merge(serviceMap);
        return this;
    }

    @Override // com.bytedance.ies.bullet.service.base.api.IServiceCenter
    public <T extends IBulletService> IServiceCenter bindDefault(Class<T> clazz, T serviceInst) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Intrinsics.checkNotNullParameter(serviceInst, "serviceInst");
        bind("default_bid", clazz, serviceInst);
        return this;
    }

    @Override // com.bytedance.ies.bullet.service.base.api.IServiceCenter
    public boolean bindInitializeMethod(String bid, Function0<Unit> initializeMethod) {
        Intrinsics.checkNotNullParameter(bid, "bid");
        Intrinsics.checkNotNullParameter(initializeMethod, "initializeMethod");
        if (this.initializeStateMap.containsKey(bid)) {
            return false;
        }
        this.initializeStateMap.put(bid, new C789820Urp(initializeMethod));
        return true;
    }

    @Override // com.bytedance.ies.bullet.service.base.api.IServiceCenter
    public <T extends IBulletService> T get(String bid, Class<T> clazz) {
        Intrinsics.checkNotNullParameter(bid, "bid");
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        ServiceMap serviceMapCreateOrGetBy = createOrGetBy(bid);
        String name = clazz.getName();
        Intrinsics.checkNotNullExpressionValue(name, "clazz.name");
        ServiceProvider serviceProvider = (T) serviceMapCreateOrGetBy.get(name);
        if (serviceProvider instanceof ServiceProvider) {
            T t2 = (T) serviceProvider.createService();
            Intrinsics.checkNotNull(t2, "null cannot be cast to non-null type T of com.bytedance.ies.bullet.service.base.impl.ServiceCenter.get");
            ServiceMap serviceMapCreateOrGetBy2 = createOrGetBy(bid);
            String name2 = clazz.getName();
            Intrinsics.checkNotNullExpressionValue(name2, "clazz.name");
            serviceMapCreateOrGetBy2.put(name2, t2);
            return t2;
        }
        if (serviceProvider == null) {
            ServiceMap serviceMapCreateOrGetBy3 = createOrGetBy("default_bid");
            String name3 = clazz.getName();
            Intrinsics.checkNotNullExpressionValue(name3, "clazz.name");
            T t3 = (T) serviceMapCreateOrGetBy3.get(name3);
            if (!(t3 instanceof IBulletService)) {
                return null;
            }
            return t3;
        }
        return serviceProvider;
    }

    @Override // com.bytedance.ies.bullet.service.base.api.IServiceCenter
    public <T extends IBulletService> IServiceCenter bindProvider(String bid, Class<T> clazz, ServiceProvider<T> provider) {
        Intrinsics.checkNotNullParameter(bid, "bid");
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Intrinsics.checkNotNullParameter(provider, "provider");
        ServiceMap serviceMapCreateOrGetBy = createOrGetBy(bid);
        String name = clazz.getName();
        Intrinsics.checkNotNullExpressionValue(name, "clazz.name");
        serviceMapCreateOrGetBy.put(name, provider);
        return this;
    }

    @Override // com.bytedance.ies.bullet.service.base.api.IServiceCenter
    public <T extends IBulletService> IServiceCenter bind(String bid, Class<T> clazz, T serviceInst) {
        Intrinsics.checkNotNullParameter(bid, "bid");
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Intrinsics.checkNotNullParameter(serviceInst, "serviceInst");
        ServiceMap serviceMapCreateOrGetBy = createOrGetBy(bid);
        String name = clazz.getName();
        Intrinsics.checkNotNullExpressionValue(name, "clazz.name");
        serviceMapCreateOrGetBy.put(name, serviceInst);
        return this;
    }
}
