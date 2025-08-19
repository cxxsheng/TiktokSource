package com.bytedance.ies.bullet.lynx.resource;

import X.C1526560pid;
import X.C1528780pmD;
import X.C1529640pnb;
import android.content.Context;
import android.content.res.AssetManager;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.model.ResourceFrom;
import com.bytedance.forest.model.Response;
import com.bytedance.forest.model.Scene;
import com.bytedance.ies.bullet.base.utils.logger.HybridLogger;
import com.bytedance.ies.bullet.core.BulletContext;
import com.bytedance.ies.bullet.forest.ForestInfoHelper;
import com.bytedance.ies.bullet.forest.ForestLoader;
import com.bytedance.ies.bullet.kit.resourceloader.ResourceLoader;
import com.bytedance.ies.bullet.kit.resourceloader.ResourceLoaderService;
import com.bytedance.ies.bullet.kit.resourceloader.config.TaskContext;
import com.bytedance.ies.bullet.lynx.LynxKitService;
import com.bytedance.ies.bullet.preloadv2.redirect.RedirectManager;
import com.bytedance.ies.bullet.service.base.BulletSettings;
import com.bytedance.ies.bullet.service.base.IPreLoadService;
import com.bytedance.ies.bullet.service.base.IPreloadV2Service;
import com.bytedance.ies.bullet.service.base.IPreloadV2ServiceKt;
import com.bytedance.ies.bullet.service.base.ISettingService;
import com.bytedance.ies.bullet.service.base.ResourceInfo;
import com.bytedance.ies.bullet.service.base.api.IServiceContext;
import com.bytedance.ies.bullet.service.base.api.IServiceToken;
import com.bytedance.ies.bullet.service.base.resourceloader.config.TaskConfig;
import com.bytedance.ies.bullet.service.base.standard.StandardServiceManager;
import com.bytedance.ies.bullet.service.schema.SchemaModelUnion;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.tasm.TemplateBundle;
import com.lynx.tasm.provider.LynxResourceCallback;
import com.lynx.tasm.provider.LynxResourceProvider;
import com.lynx.tasm.provider.LynxResourceRequest;
import com.lynx.tasm.provider.LynxResourceResponse;
import com.lynx.tasm.resourceprovider.LynxResourceRequest;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.Map;
import kotlin.jvm.internal.AFLambdaS389S0000000_31;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes26.dex */
public final class FontResourceProvider extends LynxResourceProvider<LynxResourceRequest<Bundle>, String> implements ForestInfoHelper {
    public final String a;
    public final WeakReference<IServiceToken> b;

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

    public FontResourceProvider(LynxKitService service, IServiceToken token) {
        Intrinsics.checkNotNullParameter(token, "token");
        Intrinsics.checkNotNullParameter(service, "service");
        this.a = "FontResourceProvider";
        this.b = new WeakReference<>(token);
    }

    @Override // com.lynx.tasm.provider.LynxResourceProvider
    public final void request(com.lynx.tasm.provider.LynxResourceRequest<com.lynx.tasm.provider.LynxResourceRequest<Bundle>> request, LynxResourceCallback<String> callback) throws Throwable {
        boolean enableLynxFontCache;
        IServiceToken iServiceToken;
        String bid;
        String strRelease;
        IServiceToken iServiceToken2;
        IServiceToken iServiceToken3;
        IServiceToken iServiceToken4;
        String bid2;
        IServiceToken iServiceToken5;
        Typeface typefaceCom_bytedance_sysoptimizer_TypeFaceLancet_createFromFile;
        IServiceToken iServiceToken6;
        IServiceContext serviceContext;
        Context context;
        IServiceToken iServiceToken7;
        ISettingService iSettingService;
        BulletSettings bulletSettingsProvideBulletSettings;
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (TextUtils.isEmpty(request.getUrl())) {
            LynxResourceResponse<String> lynxResourceResponseFailed = LynxResourceResponse.failed(-1, new Throwable("request.url is null"));
            Intrinsics.checkNotNull(lynxResourceResponseFailed, "null cannot be cast to non-null type com.lynx.tasm.provider.LynxResourceResponse<kotlin.String>");
            callback.onResponse(lynxResourceResponseFailed);
            return;
        }
        WeakReference<IServiceToken> weakReference = this.b;
        if (weakReference != null && (iServiceToken7 = weakReference.get()) != null && (iSettingService = (ISettingService) iServiceToken7.getService(ISettingService.class)) != null && (bulletSettingsProvideBulletSettings = iSettingService.provideBulletSettings()) != null) {
            enableLynxFontCache = bulletSettingsProvideBulletSettings.getEnableLynxFontCache();
        } else {
            enableLynxFontCache = true;
        }
        if (enableLynxFontCache) {
            String url = request.getUrl();
            Intrinsics.checkNotNullExpressionValue(url, "request.url");
            if (C1528780pmD.LIZ(url)) {
                callback.onResponse(LynxResourceResponse.success(request.getUrl()));
                return;
            }
        }
        WeakReference<IServiceToken> weakReference2 = this.b;
        Map<Class<?>, Object> allDependency = null;
        String strRemovePrefix = null;
        allDependency = null;
        if (weakReference2 != null) {
            iServiceToken = weakReference2.get();
        } else {
            iServiceToken = null;
        }
        if (C1526560pid.LJJ(this, iServiceToken)) {
            String url2 = request.getUrl();
            Intrinsics.checkNotNullExpressionValue(url2, "request.url");
            if (!StringsKt__StringsJVMKt.startsWith$default(url2, "base64:", false, 2, null)) {
                ForestLoader forestLoader = ForestLoader.INSTANCE;
                String url3 = request.getUrl();
                WeakReference<IServiceToken> weakReference3 = this.b;
                if (weakReference3 != null) {
                    iServiceToken5 = weakReference3.get();
                } else {
                    iServiceToken5 = null;
                }
                String strLJIJJ = C1526560pid.LJIJJ(this, iServiceToken5);
                Scene scene = Scene.LYNX_FONT;
                Intrinsics.checkNotNullExpressionValue(url3, "url");
                Response responseLoadSync$default = ForestLoader.loadSync$default(forestLoader, null, url3, "downloader", scene, strLJIJJ, null, AFLambdaS389S0000000_31.get$arr$(34), 33, null);
                if (responseLoadSync$default != null) {
                    if (!responseLoadSync$default.isSucceed()) {
                        HybridLogger.INSTANCE.e(this.a, "Forest load fontFace failed", null, null);
                        LynxResourceResponse<String> lynxResourceResponseFailed2 = LynxResourceResponse.failed(-1, new Throwable("Forest load fontFace failed"));
                        Intrinsics.checkNotNull(lynxResourceResponseFailed2, "null cannot be cast to non-null type com.lynx.tasm.provider.LynxResourceResponse<kotlin.String>");
                        callback.onResponse(lynxResourceResponseFailed2);
                        return;
                    }
                    String filePath = responseLoadSync$default.getFilePath();
                    if (filePath != null && filePath.length() != 0) {
                        ResourceFrom from = responseLoadSync$default.getFrom();
                        if (from == ResourceFrom.MEMORY || from == null) {
                            from = responseLoadSync$default.getOriginFrom();
                        }
                        RedirectManager redirectManager = RedirectManager.INSTANCE;
                        String filePath2 = responseLoadSync$default.getFilePath();
                        Intrinsics.checkNotNull(filePath2);
                        String strWrapRedirectPath = redirectManager.wrapRedirectPath(filePath2, from);
                        callback.onResponse(LynxResourceResponse.success(strWrapRedirectPath));
                        try {
                            Uri uri = Uri.parse(strWrapRedirectPath);
                            if (from == ResourceFrom.BUILTIN && !Intrinsics.areEqual(uri.getScheme(), "file")) {
                                WeakReference<IServiceToken> weakReference4 = this.b;
                                if (weakReference4 != null && (iServiceToken6 = weakReference4.get()) != null && (serviceContext = iServiceToken6.getServiceContext()) != null && (context = serviceContext.getContext()) != null) {
                                    AssetManager assets = context.getAssets();
                                    String path = uri.getPath();
                                    if (path != null) {
                                        strRemovePrefix = StringsKt__StringsKt.removePrefix(path, (CharSequence) "/");
                                    }
                                    typefaceCom_bytedance_sysoptimizer_TypeFaceLancet_createFromFile = Typeface.createFromAsset(assets, strRemovePrefix);
                                } else {
                                    return;
                                }
                            } else {
                                String path2 = uri.getPath();
                                if (path2 != null) {
                                    typefaceCom_bytedance_sysoptimizer_TypeFaceLancet_createFromFile = GlobalProxyLancet.com_bytedance_sysoptimizer_TypeFaceLancet_createFromFile(new File(path2));
                                } else {
                                    return;
                                }
                            }
                            if (typefaceCom_bytedance_sysoptimizer_TypeFaceLancet_createFromFile != null) {
                                String url4 = request.getUrl();
                                Intrinsics.checkNotNullExpressionValue(url4, "request.url");
                                C1528780pmD.LIZJ(typefaceCom_bytedance_sysoptimizer_TypeFaceLancet_createFromFile, url4);
                                HybridLogger hybridLogger = HybridLogger.INSTANCE;
                                String str = this.a;
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("Forest cache font for ");
                                sb.append(request);
                                sb.append(".url");
                                hybridLogger.e(str, StringBuilderCache.release(sb), null, null);
                                return;
                            }
                            return;
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.ie.bul.ly.res2.fon1", "re", "java/lang/Exception", ProfileManager.VERSION);
                            String message = e.getMessage();
                            if (message != null) {
                                HybridLogger.INSTANCE.e(this.a, message, null, null);
                                return;
                            }
                            return;
                        }
                    }
                    HybridLogger.INSTANCE.e(this.a, "Forest's filePath is empty", null, null);
                    LynxResourceResponse<String> lynxResourceResponseFailed3 = LynxResourceResponse.failed(-1, new Throwable("Forest's filePath is empty"));
                    Intrinsics.checkNotNull(lynxResourceResponseFailed3, "null cannot be cast to non-null type com.lynx.tasm.provider.LynxResourceResponse<kotlin.String>");
                    callback.onResponse(lynxResourceResponseFailed3);
                    return;
                }
                return;
            }
        }
        WeakReference<IServiceToken> weakReference5 = this.b;
        if (weakReference5 != null && (iServiceToken4 = weakReference5.get()) != null && (bid2 = iServiceToken4.getBid()) != null) {
            IPreloadV2Service preloadV2Service = IPreloadV2ServiceKt.getPreloadV2Service();
            if (preloadV2Service != null) {
                String url5 = request.getUrl();
                Intrinsics.checkNotNullExpressionValue(url5, "request.url");
                Typeface cacheFont = preloadV2Service.getCacheFont(bid2, url5);
                if (cacheFont != null) {
                    if (enableLynxFontCache) {
                        String url6 = request.getUrl();
                        Intrinsics.checkNotNullExpressionValue(url6, "request.url");
                        C1528780pmD.LIZJ(cacheFont, url6);
                    }
                    callback.onResponse(LynxResourceResponse.success(request.getUrl()));
                    return;
                }
            }
            IPreLoadService iPreLoadService = (IPreLoadService) StandardServiceManager.INSTANCE.get(IPreLoadService.class);
            if (iPreLoadService != null) {
                String url7 = request.getUrl();
                Intrinsics.checkNotNullExpressionValue(url7, "request.url");
                Object cache = iPreLoadService.getCache(url7, 2);
                if (cache != null && (cache instanceof Typeface)) {
                    HybridLogger.INSTANCE.i(this.a, "get typeface from preload service", null, null);
                    if (enableLynxFontCache) {
                        String url8 = request.getUrl();
                        Intrinsics.checkNotNullExpressionValue(url8, "request.url");
                        C1528780pmD.LIZJ((Typeface) cache, url8);
                    }
                    callback.onResponse(LynxResourceResponse.success(request.getUrl()));
                    return;
                }
            }
        }
        ResourceLoader resourceLoader = ResourceLoader.INSTANCE;
        WeakReference<IServiceToken> weakReference6 = this.b;
        if (weakReference6 != null && (iServiceToken3 = weakReference6.get()) != null) {
            bid = iServiceToken3.getBid();
        } else {
            bid = null;
        }
        ResourceLoaderService resourceLoaderServiceWith = resourceLoader.with(bid, "default_bid");
        String url9 = request.getUrl();
        Intrinsics.checkNotNullExpressionValue(url9, "request.url");
        TaskConfig taskConfig = new TaskConfig("");
        TaskContext.Companion companion = TaskContext.Companion;
        WeakReference<IServiceToken> weakReference7 = this.b;
        if (weakReference7 != null && (iServiceToken2 = weakReference7.get()) != null) {
            allDependency = iServiceToken2.getAllDependency();
        }
        taskConfig.setTaskContext(companion.from(allDependency));
        taskConfig.setResTag("sub_resource");
        ResourceInfo resourceInfoLoadSync = resourceLoaderServiceWith.loadSync(url9, taskConfig);
        if (resourceInfoLoadSync == null) {
            HybridLogger.INSTANCE.e(this.a, "Load fontFace failed", null, null);
            LynxResourceResponse<String> lynxResourceResponseFailed4 = LynxResourceResponse.failed(-1, new Throwable("Load fontFace failed"));
            Intrinsics.checkNotNull(lynxResourceResponseFailed4, "null cannot be cast to non-null type com.lynx.tasm.provider.LynxResourceResponse<kotlin.String>");
            callback.onResponse(lynxResourceResponseFailed4);
            return;
        }
        String filePath3 = resourceInfoLoadSync.getFilePath();
        if (filePath3 != null && filePath3.length() != 0) {
            String filePath4 = resourceInfoLoadSync.getFilePath();
            if (resourceInfoLoadSync.getFrom() == com.bytedance.ies.bullet.service.base.ResourceFrom.BUILTIN) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("asset://");
                sb2.append(filePath4);
                strRelease = StringBuilderCache.release(sb2);
            } else {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("file://");
                sb3.append(filePath4);
                strRelease = StringBuilderCache.release(sb3);
            }
            callback.onResponse(LynxResourceResponse.success(strRelease));
            try {
                String filePath5 = resourceInfoLoadSync.getFilePath();
                Intrinsics.checkNotNull(filePath5);
                Typeface typefaceCom_bytedance_sysoptimizer_TypeFaceLancet_createFromFile2 = GlobalProxyLancet.com_bytedance_sysoptimizer_TypeFaceLancet_createFromFile(new File(filePath5));
                if (typefaceCom_bytedance_sysoptimizer_TypeFaceLancet_createFromFile2 != null) {
                    String url10 = request.getUrl();
                    Intrinsics.checkNotNullExpressionValue(url10, "request.url");
                    C1528780pmD.LIZJ(typefaceCom_bytedance_sysoptimizer_TypeFaceLancet_createFromFile2, url10);
                    HybridLogger hybridLogger2 = HybridLogger.INSTANCE;
                    String str2 = this.a;
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("cache font for ");
                    sb4.append(request);
                    sb4.append(".url");
                    hybridLogger2.e(str2, StringBuilderCache.release(sb4), null, null);
                    return;
                }
                return;
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.b.ie.bul.ly.res2.fon1", "re", "java/lang/Exception", ProfileManager.VERSION);
                String message2 = e2.getMessage();
                if (message2 != null) {
                    HybridLogger.INSTANCE.e(this.a, message2, null, null);
                    return;
                }
                return;
            }
        }
        HybridLogger.INSTANCE.e(this.a, "ResourceInfo's filePath is empty", null, null);
        LynxResourceResponse<String> lynxResourceResponseFailed5 = LynxResourceResponse.failed(-1, new Throwable("ResourceInfo's filePath is empty"));
        Intrinsics.checkNotNull(lynxResourceResponseFailed5, "null cannot be cast to non-null type com.lynx.tasm.provider.LynxResourceResponse<kotlin.String>");
        callback.onResponse(lynxResourceResponseFailed5);
    }
}
