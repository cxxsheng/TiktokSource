package com.bytedance.ies.bullet.lynx.resource;

import X.C1526560pid;
import X.C1528780pmD;
import X.C1529640pnb;
import android.graphics.Typeface;
import android.net.Uri;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.model.Response;
import com.bytedance.forest.model.Scene;
import com.bytedance.ies.bullet.base.utils.logger.HybridLogger;
import com.bytedance.ies.bullet.core.BulletContext;
import com.bytedance.ies.bullet.forest.ForestInfoHelper;
import com.bytedance.ies.bullet.kit.resourceloader.ResourceLoader;
import com.bytedance.ies.bullet.kit.resourceloader.ResourceLoaderService;
import com.bytedance.ies.bullet.kit.resourceloader.config.TaskContext;
import com.bytedance.ies.bullet.lynx.LynxKitService;
import com.bytedance.ies.bullet.lynx.resource.forest.ForestLynxGenericResourceProvider;
import com.bytedance.ies.bullet.service.base.BulletSettings;
import com.bytedance.ies.bullet.service.base.IPreLoadService;
import com.bytedance.ies.bullet.service.base.IPreloadV2Service;
import com.bytedance.ies.bullet.service.base.IPreloadV2ServiceKt;
import com.bytedance.ies.bullet.service.base.ISettingService;
import com.bytedance.ies.bullet.service.base.ResourceFrom;
import com.bytedance.ies.bullet.service.base.ResourceInfo;
import com.bytedance.ies.bullet.service.base.api.IServiceToken;
import com.bytedance.ies.bullet.service.base.impl.BaseBulletService;
import com.bytedance.ies.bullet.service.base.resourceloader.config.TaskConfig;
import com.bytedance.ies.bullet.service.base.standard.StandardServiceManager;
import com.bytedance.ies.bullet.service.base.utils.ExtKt;
import com.bytedance.ies.bullet.service.schema.SchemaModelUnion;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.tasm.TemplateBundle;
import com.lynx.tasm.resourceprovider.LynxResourceCallback;
import com.lynx.tasm.resourceprovider.LynxResourceRequest;
import com.lynx.tasm.resourceprovider.LynxResourceResponse;
import com.lynx.tasm.resourceprovider.generic.LynxGenericResourceFetcher;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS254S0300000_31;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONException;

/* loaded from: classes26.dex */
public final class DefaultLynxGenericResourceProvider extends LynxGenericResourceFetcher implements ForestInfoHelper {
    public final BaseBulletService a;
    public final String b;
    public final WeakReference<IServiceToken> c;
    public final boolean d;
    public final ForestLynxGenericResourceProvider e;

    @Override // com.bytedance.ies.bullet.forest.ForestInfoHelper
    public final boolean delayPreload(BulletContext bulletContext) {
        return C1526560pid.LIZIZ(bulletContext);
    }

    @Override // com.bytedance.ies.bullet.forest.ForestInfoHelper
    public final String forestDownloadEngine(SchemaModelUnion schemaModelUnion) {
        return C1526560pid.LJIIIIZZ(schemaModelUnion);
    }

    @Override // com.bytedance.ies.bullet.forest.ForestInfoHelper
    public final String getResTag(LynxResourceRequest.LynxResourceType lynxResourceType) {
        return C1526560pid.LJIIIZ(lynxResourceType);
    }

    @Override // com.bytedance.ies.bullet.forest.ForestInfoHelper
    public final Scene getSceneType(LynxResourceRequest.LynxResourceType lynxResourceType) {
        return C1526560pid.LJIIJ(lynxResourceType);
    }

    @Override // com.bytedance.ies.bullet.forest.ForestInfoHelper
    public final C1529640pnb<TemplateBundle> getTemplateBundleResponse(Response response) {
        return C1526560pid.LJIIJJI(response);
    }

    @Override // com.bytedance.ies.bullet.forest.ForestInfoHelper
    public final boolean hasGeckoModelInfo(SchemaModelUnion schemaModelUnion) {
        return C1526560pid.LJIILJJIL(schemaModelUnion);
    }

    @Override // com.bytedance.ies.bullet.forest.ForestInfoHelper
    public final String preloadScope(SchemaModelUnion schemaModelUnion) {
        return C1526560pid.LJIIZILJ(schemaModelUnion);
    }

    @Override // com.bytedance.ies.bullet.forest.ForestInfoHelper
    public final String sessionID(BulletContext bulletContext) {
        return C1526560pid.LJIJI(bulletContext);
    }

    @Override // com.bytedance.ies.bullet.forest.ForestInfoHelper
    public final boolean useForest(BulletContext bulletContext) {
        return C1526560pid.LJIL(bulletContext);
    }

    @Override // com.bytedance.ies.bullet.forest.ForestInfoHelper
    public final boolean delayPreload(Uri uri) {
        return C1526560pid.LIZ(uri);
    }

    @Override // com.bytedance.ies.bullet.forest.ForestInfoHelper
    public final String forestDownloadEngine(Uri uri) {
        return C1526560pid.LJFF(uri);
    }

    @Override // com.bytedance.ies.bullet.forest.ForestInfoHelper
    public final boolean hasGeckoModelInfo(BulletContext bulletContext) {
        return C1526560pid.LJIIL(bulletContext);
    }

    @Override // com.bytedance.ies.bullet.forest.ForestInfoHelper
    public final String preloadScope(BulletContext bulletContext) {
        return C1526560pid.LJIILLIIL(bulletContext);
    }

    @Override // com.bytedance.ies.bullet.forest.ForestInfoHelper
    public final String sessionID(IServiceToken iServiceToken) {
        return C1526560pid.LJIJJ(this, iServiceToken);
    }

    @Override // com.bytedance.ies.bullet.forest.ForestInfoHelper
    public final boolean useForest(Uri uri) {
        return C1526560pid.LJIJJLI(uri);
    }

    @Override // com.bytedance.ies.bullet.forest.ForestInfoHelper
    public final boolean delayPreload(SchemaModelUnion schemaModelUnion) {
        return C1526560pid.LIZJ(schemaModelUnion);
    }

    @Override // com.bytedance.ies.bullet.forest.ForestInfoHelper
    public final String forestDownloadEngine(BulletContext bulletContext) {
        return C1526560pid.LJI(bulletContext);
    }

    @Override // com.bytedance.ies.bullet.forest.ForestInfoHelper
    public final boolean hasGeckoModelInfo(IServiceToken iServiceToken) {
        return C1526560pid.LJIILIIL(this, iServiceToken);
    }

    @Override // com.bytedance.ies.bullet.forest.ForestInfoHelper
    public final String preloadScope(Uri uri) {
        return C1526560pid.LJIILL(uri);
    }

    @Override // com.bytedance.ies.bullet.forest.ForestInfoHelper
    public final boolean useForest(SchemaModelUnion schemaModelUnion) {
        return C1526560pid.LJJI(schemaModelUnion);
    }

    @Override // com.bytedance.ies.bullet.forest.ForestInfoHelper
    public final String forestDownloadEngine(IServiceToken iServiceToken) {
        return C1526560pid.LJII(this, iServiceToken);
    }

    @Override // com.bytedance.ies.bullet.forest.ForestInfoHelper
    public final boolean useForest(IServiceToken iServiceToken) {
        return C1526560pid.LJJ(this, iServiceToken);
    }

    public DefaultLynxGenericResourceProvider(LynxKitService service, IServiceToken token) {
        Intrinsics.checkNotNullParameter(token, "token");
        Intrinsics.checkNotNullParameter(service, "service");
        this.a = service;
        this.b = "DefaultLynxGenericResourceProvider";
        this.c = new WeakReference<>(token);
        this.d = C1526560pid.LJJ(this, token);
        this.e = new ForestLynxGenericResourceProvider(C1526560pid.LJII(this, token), C1526560pid.LJIJJ(this, token));
    }

    @Override // com.lynx.tasm.resourceprovider.generic.LynxGenericResourceFetcher
    public final void fetchResource(LynxResourceRequest lynxResourceRequest, LynxResourceCallback<byte[]> lynxResourceCallback) {
        LynxResourceRequest.LynxResourceType resourceType;
        String url;
        IServiceToken iServiceToken;
        Map<Class<?>, Object> allDependency = null;
        if (lynxResourceRequest != null) {
            resourceType = lynxResourceRequest.getResourceType();
        } else {
            resourceType = null;
        }
        if (this.d) {
            this.e.fetchResource(lynxResourceRequest, lynxResourceCallback);
            return;
        }
        if (lynxResourceRequest != null) {
            url = lynxResourceRequest.getUrl();
        } else {
            url = null;
        }
        if (!(!TextUtils.isEmpty(url)) || url == null) {
            return;
        }
        ResourceLoaderService resourceLoaderServiceWith = ResourceLoader.INSTANCE.with(this.a.getBid(), "default_bid");
        TaskConfig taskConfig = new TaskConfig("");
        taskConfig.setResTag(C1526560pid.LJIIIZ(resourceType));
        TaskContext.Companion companion = TaskContext.Companion;
        WeakReference<IServiceToken> weakReference = this.c;
        if (weakReference != null && (iServiceToken = weakReference.get()) != null) {
            allDependency = iServiceToken.getAllDependency();
        }
        taskConfig.setTaskContext(companion.from(allDependency));
        try {
            Uri uri = Uri.parse(url);
            Intrinsics.checkNotNullExpressionValue(uri, "uri");
            String cdn = ExtKt.getCDN(uri, "default_bid");
            if (cdn != null) {
                taskConfig.setCdnUrl(cdn);
            }
            String queryParameter = uri.getQueryParameter("channel");
            if (queryParameter != null) {
                taskConfig.setChannel(queryParameter);
            }
            String queryParameter2 = uri.getQueryParameter("bundle");
            if (queryParameter2 != null) {
                taskConfig.setBundle(queryParameter2);
            }
            String queryParameter3 = uri.getQueryParameter("dynamic");
            if (queryParameter3 != null) {
                taskConfig.setDynamic(Integer.valueOf(Integer.parseInt(queryParameter3)));
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.bul.ly.res2.def15", "fetres2", "java/lang/Throwable", ProfileManager.VERSION);
            HybridLogger hybridLogger = HybridLogger.INSTANCE;
            String str = this.b;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("DefaultLynxGenericResourceProvider parse url error, e: ");
            sb.append(th.getMessage());
            hybridLogger.e(str, StringBuilderCache.release(sb), null, null);
            if (lynxResourceCallback != null) {
                LynxResourceResponse<byte[]> lynxResourceResponseOnFailed = LynxResourceResponse.onFailed(th);
                Intrinsics.checkNotNull(lynxResourceResponseOnFailed, "null cannot be cast to non-null type com.lynx.tasm.resourceprovider.LynxResourceResponse<kotlin.ByteArray>");
                lynxResourceCallback.onResponse(lynxResourceResponseOnFailed);
            }
        }
        resourceLoaderServiceWith.loadAsync(url, taskConfig, new ALambdaS254S0300000_31((LynxResourceCallback) lynxResourceCallback, (LynxResourceCallback<byte[]>) this, (DefaultLynxGenericResourceProvider) resourceType, (LynxResourceRequest.LynxResourceType) 11), new ALambdaS254S0300000_31((LynxResourceCallback) lynxResourceCallback, (LynxResourceCallback<byte[]>) this, (DefaultLynxGenericResourceProvider) resourceType, (LynxResourceRequest.LynxResourceType) 12));
    }

    @Override // com.lynx.tasm.resourceprovider.generic.LynxGenericResourceFetcher
    public final void fetchResourcePath(LynxResourceRequest lynxResourceRequest, LynxResourceCallback<String> lynxResourceCallback) throws JSONException {
        String url;
        String url2;
        LynxResourceRequest.LynxResourceType resourceType;
        boolean enableLynxFontCache;
        String bid;
        Map<Class<?>, Object> allDependency;
        String strRelease;
        String strName;
        IServiceToken iServiceToken;
        IServiceToken iServiceToken2;
        IServiceToken iServiceToken3;
        String bid2;
        Object cache;
        Typeface cacheFont;
        IServiceToken iServiceToken4;
        ISettingService iSettingService;
        BulletSettings bulletSettingsProvideBulletSettings;
        String strName2 = null;
        if (lynxResourceRequest != null) {
            url = lynxResourceRequest.getUrl();
        } else {
            url = null;
        }
        if (TextUtils.isEmpty(url)) {
            if (lynxResourceCallback != null) {
                LynxResourceResponse<String> lynxResourceResponseOnFailed = LynxResourceResponse.onFailed(new Throwable("request.url is null"));
                Intrinsics.checkNotNull(lynxResourceResponseOnFailed, "null cannot be cast to non-null type com.lynx.tasm.resourceprovider.LynxResourceResponse<kotlin.String>");
                lynxResourceCallback.onResponse(lynxResourceResponseOnFailed);
                return;
            }
            return;
        }
        if (lynxResourceRequest == null || (url2 = lynxResourceRequest.getUrl()) == null) {
            url2 = "";
        }
        if (lynxResourceRequest != null) {
            resourceType = lynxResourceRequest.getResourceType();
        } else {
            resourceType = null;
        }
        LynxResourceRequest.LynxResourceType lynxResourceType = LynxResourceRequest.LynxResourceType.LynxResourceTypeFont;
        if (resourceType == lynxResourceType) {
            WeakReference<IServiceToken> weakReference = this.c;
            if (weakReference != null && (iServiceToken4 = weakReference.get()) != null && (iSettingService = (ISettingService) iServiceToken4.getService(ISettingService.class)) != null && (bulletSettingsProvideBulletSettings = iSettingService.provideBulletSettings()) != null) {
                enableLynxFontCache = bulletSettingsProvideBulletSettings.getEnableLynxFontCache();
                if (enableLynxFontCache) {
                }
            } else {
                enableLynxFontCache = true;
            }
            if (C1528780pmD.LIZ(url2)) {
                if (lynxResourceCallback != null) {
                    lynxResourceCallback.onResponse(LynxResourceResponse.onSuccess(url2));
                    return;
                }
                return;
            }
        } else {
            enableLynxFontCache = true;
        }
        if (this.d && !StringsKt__StringsJVMKt.startsWith$default(url2, "base64:", false, 2, null)) {
            this.e.fetchResourcePath(lynxResourceRequest, lynxResourceCallback);
            return;
        }
        WeakReference<IServiceToken> weakReference2 = this.c;
        if (weakReference2 != null && (iServiceToken3 = weakReference2.get()) != null && (bid2 = iServiceToken3.getBid()) != null && resourceType == lynxResourceType) {
            IPreloadV2Service preloadV2Service = IPreloadV2ServiceKt.getPreloadV2Service();
            if (preloadV2Service != null && (cacheFont = preloadV2Service.getCacheFont(bid2, url2)) != null) {
                if (enableLynxFontCache) {
                    C1528780pmD.LIZJ(cacheFont, url2);
                }
                if (lynxResourceCallback != null) {
                    lynxResourceCallback.onResponse(LynxResourceResponse.onSuccess(url2));
                    return;
                }
                return;
            }
            IPreLoadService iPreLoadService = (IPreLoadService) StandardServiceManager.INSTANCE.get(IPreLoadService.class);
            if (iPreLoadService != null && (cache = iPreLoadService.getCache(url2, 2)) != null && (cache instanceof Typeface)) {
                HybridLogger.INSTANCE.i(this.b, "get typeface from preload service", null, null);
                if (enableLynxFontCache) {
                    C1528780pmD.LIZJ((Typeface) cache, url2);
                }
                if (lynxResourceCallback != null) {
                    lynxResourceCallback.onResponse(LynxResourceResponse.onSuccess(url2));
                    return;
                }
                return;
            }
        }
        ResourceLoader resourceLoader = ResourceLoader.INSTANCE;
        WeakReference<IServiceToken> weakReference3 = this.c;
        if (weakReference3 != null && (iServiceToken2 = weakReference3.get()) != null) {
            bid = iServiceToken2.getBid();
        } else {
            bid = null;
        }
        ResourceLoaderService resourceLoaderServiceWith = resourceLoader.with(bid, "default_bid");
        TaskConfig taskConfig = new TaskConfig("");
        TaskContext.Companion companion = TaskContext.Companion;
        WeakReference<IServiceToken> weakReference4 = this.c;
        if (weakReference4 != null && (iServiceToken = weakReference4.get()) != null) {
            allDependency = iServiceToken.getAllDependency();
        } else {
            allDependency = null;
        }
        taskConfig.setTaskContext(companion.from(allDependency));
        taskConfig.setResTag(C1526560pid.LJIIIZ(resourceType));
        ResourceInfo resourceInfoLoadSync = resourceLoaderServiceWith.loadSync(url2, taskConfig);
        if (resourceInfoLoadSync == null) {
            HybridLogger hybridLogger = HybridLogger.INSTANCE;
            String str = this.b;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Load ");
            if (resourceType != null) {
                strName = resourceType.name();
            } else {
                strName = null;
            }
            sb.append(strName);
            sb.append(" failed");
            hybridLogger.e(str, StringBuilderCache.release(sb), null, null);
            if (lynxResourceCallback != null) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("Load ");
                if (resourceType != null) {
                    strName2 = resourceType.name();
                }
                sb2.append(strName2);
                sb2.append(" failed");
                LynxResourceResponse<String> lynxResourceResponseOnFailed2 = LynxResourceResponse.onFailed(new Throwable(StringBuilderCache.release(sb2)));
                Intrinsics.checkNotNull(lynxResourceResponseOnFailed2, "null cannot be cast to non-null type com.lynx.tasm.resourceprovider.LynxResourceResponse<kotlin.String>");
                lynxResourceCallback.onResponse(lynxResourceResponseOnFailed2);
                return;
            }
            return;
        }
        String filePath = resourceInfoLoadSync.getFilePath();
        if (filePath != null && filePath.length() != 0) {
            if (resourceType == lynxResourceType) {
                try {
                    String filePath2 = resourceInfoLoadSync.getFilePath();
                    Intrinsics.checkNotNull(filePath2);
                    Typeface typefaceCom_bytedance_sysoptimizer_TypeFaceLancet_createFromFile = GlobalProxyLancet.com_bytedance_sysoptimizer_TypeFaceLancet_createFromFile(new File(filePath2));
                    if (typefaceCom_bytedance_sysoptimizer_TypeFaceLancet_createFromFile != null) {
                        C1528780pmD.LIZJ(typefaceCom_bytedance_sysoptimizer_TypeFaceLancet_createFromFile, url2);
                        HybridLogger hybridLogger2 = HybridLogger.INSTANCE;
                        String str2 = this.b;
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("cache font for ");
                        sb3.append(url2);
                        hybridLogger2.e(str2, StringBuilderCache.release(sb3), null, null);
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.ie.bul.ly.res2.def15", "fetres2pat", "java/lang/Exception", ProfileManager.VERSION);
                    String message = e.getMessage();
                    if (message == null) {
                        return;
                    }
                    HybridLogger.INSTANCE.e(this.b, message, null, null);
                    return;
                }
            }
            if (lynxResourceCallback == null) {
                return;
            }
            String filePath3 = resourceInfoLoadSync.getFilePath();
            if (resourceInfoLoadSync.getFrom() == ResourceFrom.BUILTIN) {
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("asset://");
                sb4.append(filePath3);
                strRelease = StringBuilderCache.release(sb4);
            } else {
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("file://");
                sb5.append(filePath3);
                strRelease = StringBuilderCache.release(sb5);
            }
            lynxResourceCallback.onResponse(LynxResourceResponse.onSuccess(strRelease));
            return;
        }
        HybridLogger.INSTANCE.e(this.b, "ResourceInfo's filePath is empty", null, null);
        if (lynxResourceCallback != null) {
            LynxResourceResponse<String> lynxResourceResponseOnFailed3 = LynxResourceResponse.onFailed(new Throwable("ResourceInfo's filePath is empty"));
            Intrinsics.checkNotNull(lynxResourceResponseOnFailed3, "null cannot be cast to non-null type com.lynx.tasm.resourceprovider.LynxResourceResponse<kotlin.String>");
            lynxResourceCallback.onResponse(lynxResourceResponseOnFailed3);
        }
    }
}
