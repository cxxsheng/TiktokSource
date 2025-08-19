package com.bytedance.ies.bullet.service.base.api;

import X.InterfaceC605402Hp;
import com.bytedance.ies.bullet.service.base.impl.ServiceMap;
import com.bytedance.ies.bullet.service.base.impl.ServiceProvider;
import kotlin.Deprecated;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes26.dex */
public interface IServiceCenter {
    IServiceCenter bind(String str, ServiceMap serviceMap);

    <T extends IBulletService> IServiceCenter bind(String str, Class<T> cls, T t2);

    IServiceCenter bindDefault(ServiceMap serviceMap);

    <T extends IBulletService> IServiceCenter bindDefault(Class<T> cls, T t2);

    boolean bindInitializeMethod(String str, Function0<Unit> function0);

    <T extends IBulletService> IServiceCenter bindProvider(String str, Class<T> cls, ServiceProvider<T> serviceProvider);

    <T extends IBulletService> T get(Class<T> cls);

    <T extends IBulletService> T get(String str, Class<T> cls);

    @Deprecated(message = "避免Rifle BreakChange故保留，返回恒为 null")
    /* synthetic */ InterfaceC605402Hp<String, Object> getMonitorInfo(String str);

    boolean tryInitialize(String str);
}
