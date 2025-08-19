package com.bytedance.kit.nglynx.resource;

import X.C1526560pid;
import X.C1529640pnb;
import android.net.Uri;
import com.bytedance.forest.model.Response;
import com.bytedance.forest.model.Scene;
import com.bytedance.ies.bullet.core.BulletContext;
import com.bytedance.ies.bullet.forest.ForestInfoHelper;
import com.bytedance.ies.bullet.kit.resourceloader.ResourceLoader;
import com.bytedance.ies.bullet.kit.resourceloader.ResourceLoaderService;
import com.bytedance.ies.bullet.kit.resourceloader.config.TaskContext;
import com.bytedance.ies.bullet.lynx.resource.forest.ForestLynxRequestProvider;
import com.bytedance.ies.bullet.service.base.api.IServiceToken;
import com.bytedance.ies.bullet.service.base.resourceloader.config.TaskConfig;
import com.bytedance.ies.bullet.service.schema.SchemaModelUnion;
import com.lynx.tasm.TemplateBundle;
import com.lynx.tasm.provider.LynxResCallback;
import com.lynx.tasm.provider.LynxResRequest;
import com.lynx.tasm.provider.LynxResResponse;
import com.lynx.tasm.provider.ResProvider;
import com.lynx.tasm.resourceprovider.LynxResourceRequest;
import kotlin.jvm.internal.ALambdaS254S0300000_31;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class DefaultLynxRequestProvider implements ResProvider, ForestInfoHelper {
    public final IServiceToken a;
    public final ForestLynxRequestProvider b;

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

    public DefaultLynxRequestProvider(IServiceToken _token) {
        Intrinsics.checkNotNullParameter(_token, "_token");
        this.a = _token;
        this.b = new ForestLynxRequestProvider(_token);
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

    @Override // com.lynx.tasm.provider.ResProvider
    public final void request(LynxResRequest requestParams, LynxResCallback lynxResCallback) {
        Intrinsics.checkNotNullParameter(requestParams, "requestParams");
        if (C1526560pid.LJJ(this, this.a)) {
            this.b.request(requestParams, lynxResCallback);
            return;
        }
        LynxResResponse lynxResResponse = new LynxResResponse();
        ResourceLoaderService resourceLoaderServiceWith = ResourceLoader.INSTANCE.with(this.a.getBid(), "default_bid");
        String url = requestParams.getUrl();
        Intrinsics.checkNotNullExpressionValue(url, "requestParams.url");
        TaskConfig taskConfig = new TaskConfig("");
        taskConfig.setTaskContext(TaskContext.Companion.from(this.a.getAllDependency()));
        resourceLoaderServiceWith.loadAsync(url, taskConfig, new ALambdaS254S0300000_31(lynxResResponse, lynxResCallback, requestParams, 19), new ALambdaS254S0300000_31(requestParams, lynxResCallback, lynxResResponse, 20));
    }
}
