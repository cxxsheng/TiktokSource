package com.bytedance.ies.bullet.lynx.resource.forest;

import X.C1526560pid;
import X.C1528520pln;
import X.C1529640pnb;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.forest.model.Response;
import com.bytedance.forest.model.Scene;
import com.bytedance.ies.bullet.core.BulletContext;
import com.bytedance.ies.bullet.forest.ForestInfoHelper;
import com.bytedance.ies.bullet.forest.ForestLoader;
import com.bytedance.ies.bullet.kit.resourceloader.config.TaskContext;
import com.bytedance.ies.bullet.service.base.api.IServiceToken;
import com.bytedance.ies.bullet.service.base.resourceloader.config.TaskConfig;
import com.bytedance.ies.bullet.service.schema.SchemaModelUnion;
import com.lynx.tasm.TemplateBundle;
import com.lynx.tasm.resourceprovider.LynxResourceCallback;
import com.lynx.tasm.resourceprovider.LynxResourceRequest;
import com.lynx.tasm.resourceprovider.template.LynxTemplateResourceFetcher;
import com.lynx.tasm.resourceprovider.template.TemplateProviderResult;
import kotlin.jvm.internal.ALambdaS504S0200000_31;
import kotlin.jvm.internal.ALambdaS59S1300000_31;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class ForestTemplateResourceProvider extends LynxTemplateResourceFetcher implements ForestInfoHelper {
    public final String a;
    public final String b;
    public final IServiceToken c;
    public final String d;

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

    @Override // com.lynx.tasm.resourceprovider.template.LynxTemplateResourceFetcher
    public final void fetchSSRData(LynxResourceRequest lynxResourceRequest, LynxResourceCallback<byte[]> lynxResourceCallback) throws Throwable {
        LynxResourceRequest.LynxResourceType resourceType;
        String url;
        if (lynxResourceRequest != null) {
            resourceType = lynxResourceRequest.getResourceType();
            url = lynxResourceRequest.getUrl();
        } else {
            resourceType = null;
            url = null;
        }
        if ((!TextUtils.isEmpty(url)) && url != null) {
            ForestLoader forestLoader = ForestLoader.INSTANCE;
            String str = this.a;
            TaskConfig taskConfig = new TaskConfig("");
            taskConfig.setResTag(C1526560pid.LJIIIZ(resourceType));
            IServiceToken iServiceToken = this.c;
            if (iServiceToken != null) {
                taskConfig.setTaskContext(TaskContext.Companion.from(iServiceToken.getAllDependency()));
            }
            ForestLoader.loadAsync$default(forestLoader, null, url, str, C1526560pid.LJIIJ(resourceType), this.b, taskConfig, false, null, new ALambdaS504S0200000_31((LynxResourceCallback) lynxResourceCallback, (LynxResourceCallback<byte[]>) resourceType, (LynxResourceRequest.LynxResourceType) 40), 193, null);
        }
    }

    @Override // com.lynx.tasm.resourceprovider.template.LynxTemplateResourceFetcher
    public final void fetchTemplate(LynxResourceRequest lynxResourceRequest, LynxResourceCallback<TemplateProviderResult> lynxResourceCallback) throws Throwable {
        LynxResourceRequest.LynxResourceType resourceType;
        String url;
        String url2;
        if (lynxResourceRequest != null) {
            resourceType = lynxResourceRequest.getResourceType();
            url = lynxResourceRequest.getUrl();
        } else {
            resourceType = null;
            url = null;
        }
        String queryParameter = Uri.parse(url).getQueryParameter(this.d);
        if (queryParameter == null) {
            queryParameter = "0";
        }
        if (lynxResourceRequest != null) {
            url2 = lynxResourceRequest.getUrl();
        } else {
            url2 = null;
        }
        if ((!TextUtils.isEmpty(url2)) && url2 != null) {
            ForestLoader forestLoader = ForestLoader.INSTANCE;
            String str = this.a;
            TaskConfig taskConfig = new TaskConfig("");
            taskConfig.setResTag(C1526560pid.LJIIIZ(resourceType));
            IServiceToken iServiceToken = this.c;
            if (iServiceToken != null) {
                taskConfig.setTaskContext(TaskContext.Companion.from(iServiceToken.getAllDependency()));
            }
            ForestLoader.LIZJ(forestLoader, url2, str, C1526560pid.LJIIJ(resourceType), this.b, taskConfig, new C1528520pln(null, 3), null, new ALambdaS59S1300000_31(resourceType, (LynxResourceRequest.LynxResourceType) queryParameter, (String) lynxResourceCallback, (LynxResourceCallback<TemplateProviderResult>) this, (ForestTemplateResourceProvider) 2), 321);
        }
    }

    public ForestTemplateResourceProvider(String downloadEngine, String str, IServiceToken iServiceToken) {
        Intrinsics.checkNotNullParameter(downloadEngine, "downloadEngine");
        this.a = downloadEngine;
        this.b = str;
        this.c = iServiceToken;
        this.d = "forest_sync_load";
    }
}
