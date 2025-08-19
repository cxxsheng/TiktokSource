package com.bytedance.ies.bullet.lynx.resource.forest;

import X.C1526560pid;
import X.C1528780pmD;
import X.C1529640pnb;
import android.graphics.Typeface;
import android.net.Uri;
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
import com.bytedance.ies.bullet.service.base.api.IServiceToken;
import com.bytedance.ies.bullet.service.schema.SchemaModelUnion;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.tasm.TemplateBundle;
import com.lynx.tasm.resourceprovider.LynxResourceCallback;
import com.lynx.tasm.resourceprovider.LynxResourceRequest;
import com.lynx.tasm.resourceprovider.LynxResourceResponse;
import com.lynx.tasm.resourceprovider.generic.LynxGenericResourceFetcher;
import java.io.File;
import kotlin.jvm.internal.AFLambdaS389S0000000_31;
import kotlin.jvm.internal.ALambdaS254S0300000_31;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class ForestLynxGenericResourceProvider extends LynxGenericResourceFetcher implements ForestInfoHelper {
    public final String a;
    public final String b;
    public final String c;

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

    public ForestLynxGenericResourceProvider(String downloadEngine, String str) {
        Intrinsics.checkNotNullParameter(downloadEngine, "downloadEngine");
        this.a = downloadEngine;
        this.b = str;
        this.c = "ForestLynxGenericResourceProvider";
    }

    @Override // com.lynx.tasm.resourceprovider.generic.LynxGenericResourceFetcher
    public final void fetchResource(LynxResourceRequest lynxResourceRequest, LynxResourceCallback<byte[]> lynxResourceCallback) throws Throwable {
        String url;
        LynxResourceRequest.LynxResourceType resourceType = null;
        if (lynxResourceRequest != null) {
            resourceType = lynxResourceRequest.getResourceType();
            url = lynxResourceRequest.getUrl();
        } else {
            url = null;
        }
        if ((!TextUtils.isEmpty(url)) && url != null) {
            ForestLoader.loadAsync$default(ForestLoader.INSTANCE, null, url, this.a, C1526560pid.LJIIJ(resourceType), this.b, null, false, null, new ALambdaS254S0300000_31((LynxResourceCallback) lynxResourceCallback, (LynxResourceCallback<byte[]>) this, (ForestLynxGenericResourceProvider) resourceType, (LynxResourceRequest.LynxResourceType) 13), 225, null);
        }
    }

    @Override // com.lynx.tasm.resourceprovider.generic.LynxGenericResourceFetcher
    public final void fetchResourcePath(LynxResourceRequest lynxResourceRequest, LynxResourceCallback<String> lynxResourceCallback) throws Throwable {
        String url;
        String url2;
        LynxResourceRequest.LynxResourceType resourceType;
        String strRelease;
        String strName;
        String strName2;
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
        if (resourceType == lynxResourceType && C1528780pmD.LIZ(url2)) {
            if (lynxResourceCallback != null) {
                lynxResourceCallback.onResponse(LynxResourceResponse.onSuccess(url2));
                return;
            }
            return;
        }
        Response responseLoadSync$default = ForestLoader.loadSync$default(ForestLoader.INSTANCE, null, url2, "downloader", C1526560pid.LJIIJ(resourceType), this.b, null, AFLambdaS389S0000000_31.get$arr$(35), 33, null);
        if (responseLoadSync$default != null) {
            if (!responseLoadSync$default.isSucceed()) {
                HybridLogger hybridLogger = HybridLogger.INSTANCE;
                String str = this.c;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Forest load ");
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
                    sb2.append("Forest load ");
                    if (resourceType != null) {
                        strName2 = resourceType.name();
                    } else {
                        strName2 = null;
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
            String filePath = responseLoadSync$default.getFilePath();
            if (filePath != null && filePath.length() != 0) {
                if (resourceType == lynxResourceType) {
                    try {
                        String filePath2 = responseLoadSync$default.getFilePath();
                        Intrinsics.checkNotNull(filePath2);
                        Typeface typefaceCom_bytedance_sysoptimizer_TypeFaceLancet_createFromFile = GlobalProxyLancet.com_bytedance_sysoptimizer_TypeFaceLancet_createFromFile(new File(filePath2));
                        if (typefaceCom_bytedance_sysoptimizer_TypeFaceLancet_createFromFile != null) {
                            C1528780pmD.LIZJ(typefaceCom_bytedance_sysoptimizer_TypeFaceLancet_createFromFile, url2);
                            HybridLogger hybridLogger2 = HybridLogger.INSTANCE;
                            String str2 = this.c;
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("Forest cache font for ");
                            sb3.append(url2);
                            hybridLogger2.e(str2, StringBuilderCache.release(sb3), null, null);
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.ie.bul.ly.res2.for2.for65", "fetres2pat", "java/lang/Exception", ProfileManager.VERSION);
                        String message = e.getMessage();
                        if (message != null) {
                            HybridLogger.INSTANCE.e(this.c, message, null, null);
                            return;
                        }
                        return;
                    }
                }
                if (lynxResourceCallback != null) {
                    String filePath3 = responseLoadSync$default.getFilePath();
                    if (responseLoadSync$default.getFrom() == ResourceFrom.BUILTIN) {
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
                return;
            }
            HybridLogger.INSTANCE.e(this.c, "Forest's filePath is empty", null, null);
            if (lynxResourceCallback != null) {
                LynxResourceResponse<String> lynxResourceResponseOnFailed3 = LynxResourceResponse.onFailed(new Throwable("Forest's filePath is empty"));
                Intrinsics.checkNotNull(lynxResourceResponseOnFailed3, "null cannot be cast to non-null type com.lynx.tasm.resourceprovider.LynxResourceResponse<kotlin.String>");
                lynxResourceCallback.onResponse(lynxResourceResponseOnFailed3);
            }
        }
    }
}
