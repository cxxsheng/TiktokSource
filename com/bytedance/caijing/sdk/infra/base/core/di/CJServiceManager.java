package com.bytedance.caijing.sdk.infra.base.core.di;

import O.O;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.manager.BdpRuntimeProvider;
import com.bytedance.bdp.bdpbase.manager.IBdpRuntimeProvider;
import com.bytedance.bdp.bdpbase.service.BdpServiceImplInfo;
import com.bytedance.bdp.bdpbase.service.IBdpService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class CJServiceManager {
    public static final CJServiceManager INSTANCE = new CJServiceManager();
    public static final BdpRuntimeProvider hostRuntimeProvider = new BdpRuntimeProvider();
    public static final ConcurrentHashMap<String, IBdpService> hostInstanceCacheMap = new ConcurrentHashMap<>();
    public static final ConcurrentHashMap<String, IBdpService> pluginInstanceMap = new ConcurrentHashMap<>();
    public static final ConcurrentHashMap<String, IBdpService> currentInstanceMap = new ConcurrentHashMap<>();
    public static boolean newDIMode = true;
    public static DILogger logger = new DILogger() { // from class: com.bytedance.caijing.sdk.infra.base.core.di.CJServiceManager$logger$1
        @Override // com.bytedance.caijing.sdk.infra.base.core.di.CJServiceManager.DILogger
        public void i(String tag, String msg) {
            Intrinsics.checkNotNullParameter(tag, "tag");
            Intrinsics.checkNotNullParameter(msg, "msg");
        }
    };

    public interface DILogger {
        void i(String str, String str2);
    }

    public final boolean getNewDIMode() {
        return newDIMode;
    }

    public final void setNewDIMode(boolean z) {
        newDIMode = z;
    }

    public final void setLogger(DILogger logger2) {
        Intrinsics.checkNotNullParameter(logger2, "logger");
        logger = logger2;
    }

    public final <T extends ICJService> T getServiceOrNull(Class<T> clazz) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        return (T) getServiceInner(clazz);
    }

    public final <T extends ICJService> T getService(Class<T> clazz) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        if (!newDIMode) {
            return (T) BdpManager.getInst().getService(clazz);
        }
        return (T) getServiceInner(clazz);
    }

    private final <T> T createNewInstance(Class<T> cls) {
        if (cls == null) {
            return null;
        }
        try {
            return cls.newInstance();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.cai.sd.inf1.ba.co.di.cjs", "cneins1", "java/lang/Exception", ProfileManager.VERSION);
            logger.i("CJServiceManager", O.C("createNewInstance exception", e.getMessage()));
            return null;
        }
    }

    public final <T extends ICJService> T getServiceNonNull(Class<T> clazz) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        T t2 = (T) getService(clazz);
        if (t2 != null) {
            return t2;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CJServiceManager getServiceImplFail: ");
        sb.append(clazz.getName());
        sb.append(" . Check if necessary caijing components are missing.");
        throw new Error(StringBuilderCache.release(sb));
    }

    private final <T extends ICJService> T getServiceInner(Class<T> cls) {
        String name = cls.getName();
        ConcurrentHashMap<String, IBdpService> concurrentHashMap = currentInstanceMap;
        IBdpService iBdpService = concurrentHashMap.get(name);
        if (iBdpService != null) {
            return (T) iBdpService;
        }
        BdpRuntimeProvider bdpRuntimeProvider = hostRuntimeProvider;
        ConcurrentHashMap<String, IBdpService> concurrentHashMap2 = hostInstanceCacheMap;
        T t2 = (T) getServiceFromProvider(cls, bdpRuntimeProvider, concurrentHashMap2);
        if (t2 != null) {
            concurrentHashMap.put(name, t2);
            return t2;
        }
        CJPluginAbilityService cJPluginAbilityService = (CJPluginAbilityService) getServiceFromProvider(CJPluginAbilityService.class, bdpRuntimeProvider, concurrentHashMap2);
        if (cJPluginAbilityService != null) {
            IBdpRuntimeProvider pluginRuntimeProvider = cJPluginAbilityService.getPluginRuntimeProvider();
            if (pluginRuntimeProvider != null) {
                T t3 = (T) getServiceFromProvider(cls, pluginRuntimeProvider, pluginInstanceMap);
                if (t3 != null) {
                    concurrentHashMap.put(name, t3);
                    return t3;
                }
                DILogger dILogger = logger;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("serviceImpl ");
                sb.append(name);
                sb.append(" not in pluginProvider");
                dILogger.i("CJServiceManager", StringBuilderCache.release(sb));
                return null;
            }
            logger.i("CJServiceManager", "pluginProvider is null");
            return null;
        }
        logger.i("CJServiceManager", "Not PluginMode cjPluginAbilityService is null");
        return null;
    }

    public final <T extends ICJService> void registerService(Class<T> service, T serviceImpl) {
        Intrinsics.checkNotNullParameter(service, "service");
        Intrinsics.checkNotNullParameter(serviceImpl, "serviceImpl");
        if (newDIMode) {
            currentInstanceMap.put(service.getName(), serviceImpl);
        }
        BdpManager.getInst().registerService(service, serviceImpl);
    }

    public final <T extends ICJService> T getService(Class<T> clazz, T fallback) {
        T t2;
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Intrinsics.checkNotNullParameter(fallback, "fallback");
        try {
            t2 = (T) getService(clazz);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.cai.sd.inf1.ba.co.di.cjs", "gser", "java/lang/Throwable", ProfileManager.VERSION);
            logger.i("CJServiceManager", O.C("get service impl ", clazz.getName(), " fail!"));
        }
        if (t2 != null) {
            return t2;
        }
        return fallback;
    }

    private final <T extends ICJService> T getServiceFromProvider(Class<T> cls, IBdpRuntimeProvider iBdpRuntimeProvider, ConcurrentHashMap<String, IBdpService> concurrentHashMap) {
        String serviceName;
        IBdpService iBdpService;
        BdpServiceImplInfo bdpServiceImplInfo = iBdpRuntimeProvider.getServiceClassMap().get(cls.getName());
        if (bdpServiceImplInfo != null) {
            try {
                serviceName = bdpServiceImplInfo.getServiceName();
                iBdpService = concurrentHashMap.get(serviceName);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.cai.sd.inf1.ba.co.di.cjs", "gserfpro8", "java/lang/Exception", ProfileManager.VERSION);
                logger.i("CJServiceManager", O.C("getServiceInternal fail, ", e.getMessage()));
            }
            if (iBdpService != null) {
                return (T) iBdpService;
            }
            synchronized (bdpServiceImplInfo) {
                IBdpService iBdpService2 = concurrentHashMap.get(serviceName);
                if (iBdpService2 != null) {
                    return (T) iBdpService2;
                }
                logger.i("CJServiceManager", O.C("createNewInstance: ", serviceName));
                Object objCreateNewInstance = INSTANCE.createNewInstance(bdpServiceImplInfo.getService());
                if (objCreateNewInstance != null) {
                    concurrentHashMap.put(serviceName, (ICJService) objCreateNewInstance);
                    return (T) objCreateNewInstance;
                }
                logger.i("CJServiceManager", "getServiceInternal fail，return null");
            }
        }
        return null;
    }
}
