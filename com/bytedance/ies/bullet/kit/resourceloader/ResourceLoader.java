package com.bytedance.ies.bullet.kit.resourceloader;

import X.C1529670pne;
import X.C1529780pnp;
import X.C1529800pnr;
import X.C1531300pqH;
import android.app.Application;
import com.bytedance.ies.bullet.kit.resourceloader.LoadTask;
import com.bytedance.ies.bullet.kit.resourceloader.loggger.RLLogger;
import com.bytedance.ies.bullet.service.base.ResourceInfo;
import com.bytedance.ies.bullet.service.base.resourceloader.config.IXResourceLoader;
import com.bytedance.ies.bullet.service.base.resourceloader.config.ResourceLoaderConfig;
import com.bytedance.ies.bullet.service.base.resourceloader.config.TaskConfig;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class ResourceLoader {
    public static Application application;
    public static boolean isDebug;
    public static IXResourceLoader preloadLoader;
    public static C1531300pqH resourceLoaderEnvData;
    public static final ResourceLoader INSTANCE = new ResourceLoader();
    public static ConcurrentHashMap<String, ResourceLoaderService> rlsMap = new ConcurrentHashMap<>();
    public static ResourceLoaderService placeHolder = new ResourceLoaderService() { // from class: X.0pnn
        @Override // com.bytedance.ies.bullet.kit.resourceloader.ResourceLoaderService
        public final ResourceInfo loadSync(String uri, TaskConfig config) {
            Intrinsics.checkNotNullParameter(uri, "uri");
            Intrinsics.checkNotNullParameter(config, "config");
            RLLogger rLLogger = RLLogger.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("placeHolder loadSync ");
            sb.append(uri);
            String strRelease = StringBuilderCache.release(sb);
            rLLogger.getClass();
            RLLogger.LIZIZ(strRelease);
            return null;
        }

        @Override // com.bytedance.ies.bullet.kit.resourceloader.ResourceLoaderService
        public final LoadTask loadAsync(String uri, TaskConfig config, Function1<? super ResourceInfo, Unit> resolve, Function1<? super Throwable, Unit> reject) {
            Intrinsics.checkNotNullParameter(uri, "uri");
            Intrinsics.checkNotNullParameter(config, "config");
            Intrinsics.checkNotNullParameter(resolve, "resolve");
            Intrinsics.checkNotNullParameter(reject, "reject");
            RLLogger rLLogger = RLLogger.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("placeHolder loadAsync ");
            sb.append(uri);
            String strRelease = StringBuilderCache.release(sb);
            rLLogger.getClass();
            RLLogger.LIZIZ(strRelease);
            reject.invoke(new Throwable("rl not init"));
            return new LoadTask(null, 0, null);
        }
    };

    public final Application getApplication() {
        return application;
    }

    public final IXResourceLoader getPreloadLoader() {
        return preloadLoader;
    }

    public final C1531300pqH getResourceLoaderEnvData() {
        return resourceLoaderEnvData;
    }

    public final boolean isDebug() {
        return isDebug;
    }

    public final void setDebug(boolean z) {
        isDebug = z;
    }

    public final void setPreloadLoader(IXResourceLoader iXResourceLoader) {
        preloadLoader = iXResourceLoader;
    }

    public final void setResourceLoaderEnvData(C1531300pqH resourceLoaderEnvData2) {
        Intrinsics.checkNotNullParameter(resourceLoaderEnvData2, "resourceLoaderEnvData");
        resourceLoaderEnvData = resourceLoaderEnvData2;
    }

    public final void unRegister(String bid) {
        Intrinsics.checkNotNullParameter(bid, "bid");
        RLLogger rLLogger = RLLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ResourceLoader unRegister with ");
        sb.append(bid);
        String strRelease = StringBuilderCache.release(sb);
        rLLogger.getClass();
        RLLogger.LIZ(strRelease);
        rlsMap.remove(bid);
    }

    public final boolean containsBid(String str, String fallback) {
        Intrinsics.checkNotNullParameter(fallback, "fallback");
        if (!rlsMap.containsKey(str) && !rlsMap.containsKey(fallback)) {
            return false;
        }
        return true;
    }

    public final void init(Application application2, boolean z) {
        Intrinsics.checkNotNullParameter(application2, "application");
        RLLogger.INSTANCE.getClass();
        RLLogger.LIZ("init ResourceLoader");
        application = application2;
        setDebug(z);
    }

    public final ResourceLoaderService with(String str, String fallback) {
        Intrinsics.checkNotNullParameter(fallback, "fallback");
        ResourceLoaderService resourceLoaderService = rlsMap.get(str);
        if (resourceLoaderService == null) {
            ResourceLoaderService resourceLoaderService2 = rlsMap.get(fallback);
            if (resourceLoaderService2 == null) {
                return placeHolder;
            }
            return resourceLoaderService2;
        }
        return resourceLoaderService;
    }

    public final void register(String bid, ResourceLoaderConfig config) {
        Intrinsics.checkNotNullParameter(bid, "bid");
        Intrinsics.checkNotNullParameter(config, "config");
        RLLogger rLLogger = RLLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("register ResourceLoader with ");
        sb.append(bid);
        String strRelease = StringBuilderCache.release(sb);
        rLLogger.getClass();
        RLLogger.LIZ(strRelease);
        C1529670pne.LIZ.LIZ(bid, config);
        ConcurrentHashMap<String, ResourceLoaderService> concurrentHashMap = rlsMap;
        ResourceLoaderService resourceLoaderService = new ResourceLoaderService();
        resourceLoaderService.setBid(bid);
        resourceLoaderService.setConfig(config);
        resourceLoaderService.registerGeckoConfig(config.getDftGeckoCfg().getAccessKey(), config.getDftGeckoCfg());
        concurrentHashMap.put(bid, resourceLoaderService);
        C1529780pnp.LJ.getClass();
        C1529800pnr.LIZ().LIZJ(config.getMaxMem());
    }

    public final void register(String bid, ResourceLoaderService service, ResourceLoaderConfig config) {
        Intrinsics.checkNotNullParameter(bid, "bid");
        Intrinsics.checkNotNullParameter(service, "service");
        Intrinsics.checkNotNullParameter(config, "config");
        RLLogger rLLogger = RLLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("register ResourceLoader with ");
        sb.append(bid);
        String strRelease = StringBuilderCache.release(sb);
        rLLogger.getClass();
        RLLogger.LIZ(strRelease);
        C1529670pne.LIZ.LIZ(bid, config);
        ConcurrentHashMap<String, ResourceLoaderService> concurrentHashMap = rlsMap;
        service.setBid(bid);
        service.setConfig(config);
        service.registerGeckoConfig(config.getDftGeckoCfg().getAccessKey(), config.getDftGeckoCfg());
        concurrentHashMap.put(bid, service);
        C1529780pnp.LJ.getClass();
        C1529800pnr.LIZ().LIZJ(config.getMaxMem());
    }

    @JvmStatic
    public static final void updateResourceLoaderConfig(boolean z, int i, boolean z2, Map<String, String> prefix2ak) {
        Intrinsics.checkNotNullParameter(prefix2ak, "prefix2ak");
        Iterator<Map.Entry<String, ResourceLoaderService>> it = rlsMap.entrySet().iterator();
        while (it.hasNext()) {
            ResourceLoaderConfig resourceConfig = it.next().getValue().getResourceConfig();
            resourceConfig.setEnableMemCache(z);
            resourceConfig.setMaxMem(i);
            resourceConfig.setEnableRemoteConfig(z2);
            resourceConfig.getDefaultPrefix2Ak().putAll(prefix2ak);
        }
    }
}
