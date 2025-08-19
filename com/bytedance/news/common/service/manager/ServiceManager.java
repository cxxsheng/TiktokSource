package com.bytedance.news.common.service.manager;

import X.InterfaceC1286240jT1;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes21.dex */
public class ServiceManager {
    public static final ConcurrentHashMap<Class, Object> SERVICES = new ConcurrentHashMap<>();
    public static final ConcurrentHashMap<Class, ServiceCreator<?>> SERVICE_CREATORS = new ConcurrentHashMap<>();
    public static final ConcurrentHashMap<Class, InterfaceC1286240jT1> SERVICE_LOAD_LISTENERS = new ConcurrentHashMap<>();

    public static <T> T getService(Class<T> cls) {
        ConcurrentHashMap<Class, Object> concurrentHashMap = SERVICES;
        T t2 = (T) concurrentHashMap.get(cls);
        if (t2 == null) {
            synchronized (cls) {
                T t3 = (T) concurrentHashMap.get(cls);
                if (t3 != null) {
                    return t3;
                }
                ConcurrentHashMap<Class, ServiceCreator<?>> concurrentHashMap2 = SERVICE_CREATORS;
                ServiceCreator<?> serviceCreator = concurrentHashMap2.get(cls);
                if (serviceCreator != null) {
                    T t4 = (T) serviceCreator.create();
                    concurrentHashMap2.remove(cls);
                    if (t4 != null) {
                        putService(cls, t4);
                        return t4;
                    }
                }
                T t5 = (T) tryGetByReflect(cls);
                if (t5 != null) {
                    putService(cls, t5);
                    return t5;
                }
                return t5;
            }
        }
        return t2;
    }

    public static <T> T tryGetByReflect(Class<T> cls) throws IllegalAccessException, InstantiationException {
        try {
            Object objNewInstance = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(String.format("%s__ServiceProxy", cls.getName())).newInstance();
            if (objNewInstance instanceof IServiceProxy) {
                return (T) ((IServiceProxy) objNewInstance).newInstance();
            }
            return null;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.news.com.se.man.ser5", "tryGetByReflect", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public static <T> void registerService(Class<T> cls, T t2) {
        SERVICES.put(cls, t2);
    }

    public static <T> void registerServiceLoadListener(Class<T> cls, InterfaceC1286240jT1<T> interfaceC1286240jT1) {
        SERVICE_LOAD_LISTENERS.put(cls, interfaceC1286240jT1);
    }

    public static <T> void unregisterService(Class<T> cls, T t2) {
        SERVICES.remove(cls, t2);
    }

    public static <T> void registerService(Class<T> cls, ServiceCreator<T> serviceCreator) {
        SERVICE_CREATORS.put(cls, serviceCreator);
    }

    public static <T> void putService(Class<T> cls, T t2) {
        SERVICES.put(cls, t2);
        ConcurrentHashMap<Class, InterfaceC1286240jT1> concurrentHashMap = SERVICE_LOAD_LISTENERS;
        InterfaceC1286240jT1 interfaceC1286240jT1 = concurrentHashMap.get(cls);
        if (interfaceC1286240jT1 != null) {
            interfaceC1286240jT1.LIZ();
            concurrentHashMap.remove(cls);
        }
    }
}
