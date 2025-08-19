package com.lynx.tasm.service;

import com.GlobalProxyLancet;
import com.lynx.tasm.base.TraceEvent;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes26.dex */
public class LynxServiceCenter extends LynxLazyInitializer {
    public static volatile LynxServiceCenter instance;
    public final ConcurrentHashMap<Class, IServiceProvider> mServiceMap = new ConcurrentHashMap<>();
    public final AtomicBoolean mManualRegister = new AtomicBoolean(false);

    public void unregisterAllService() {
        this.mServiceMap.clear();
    }

    public LynxServiceCenter() {
        initialize();
    }

    public static LynxServiceCenter inst() {
        if (instance == null) {
            synchronized (LynxServiceCenter.class) {
                if (instance == null) {
                    instance = new LynxServiceCenter();
                }
            }
        }
        return instance;
    }

    @Override // com.lynx.tasm.service.LynxLazyInitializer
    public boolean doInitialize() {
        try {
            TraceEvent.beginSection("LynxServiceCenter.doInitialize");
            Iterator it = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ServiceLoaderLancet_load(IServiceProvider.class).iterator();
            while (it.hasNext()) {
                registerService((IServiceProvider) it.next(), false);
            }
        } catch (Throwable unused) {
        }
        TraceEvent.endSection("LynxServiceCenter.doInitialize");
        return true;
    }

    public void registerService(IServiceProvider iServiceProvider) {
        registerService(iServiceProvider, true);
    }

    public void unregisterService(Class<? extends IServiceProvider> cls) {
        this.mServiceMap.remove(cls);
    }

    public <T extends IServiceProvider> T getService(Class<T> cls) {
        T t2 = (T) this.mServiceMap.get(cls);
        if (t2 == null && !this.mManualRegister.get()) {
            ensureInitialized();
            return (T) this.mServiceMap.get(cls);
        }
        return t2;
    }

    public void registerService(Class<? extends IServiceProvider> cls, IServiceProvider iServiceProvider) {
        registerService(iServiceProvider);
    }

    private void registerService(IServiceProvider iServiceProvider, boolean z) {
        if (z) {
            this.mManualRegister.set(true);
        }
        Class<? extends IServiceProvider> serviceClass = iServiceProvider.getServiceClass();
        if (!serviceClass.isInstance(iServiceProvider)) {
            return;
        }
        if (z) {
            this.mServiceMap.put(serviceClass, iServiceProvider);
        } else {
            this.mServiceMap.putIfAbsent(serviceClass, iServiceProvider);
        }
    }
}
