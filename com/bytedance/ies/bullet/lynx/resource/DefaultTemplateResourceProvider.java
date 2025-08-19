package com.bytedance.ies.bullet.lynx.resource;

import X.C1526560pid;
import X.C1529640pnb;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.forest.model.Response;
import com.bytedance.forest.model.Scene;
import com.bytedance.ies.bullet.core.BulletContext;
import com.bytedance.ies.bullet.forest.ForestInfoHelper;
import com.bytedance.ies.bullet.kit.resourceloader.ResourceLoader;
import com.bytedance.ies.bullet.kit.resourceloader.ResourceLoaderService;
import com.bytedance.ies.bullet.kit.resourceloader.config.TaskContext;
import com.bytedance.ies.bullet.lynx.resource.forest.ForestTemplateResourceProvider;
import com.bytedance.ies.bullet.service.base.api.IServiceToken;
import com.bytedance.ies.bullet.service.base.resourceloader.config.TaskConfig;
import com.bytedance.ies.bullet.service.schema.SchemaModelUnion;
import com.lynx.tasm.TemplateBundle;
import com.lynx.tasm.resourceprovider.LynxResourceCallback;
import com.lynx.tasm.resourceprovider.LynxResourceRequest;
import com.lynx.tasm.resourceprovider.template.LynxTemplateResourceFetcher;
import com.lynx.tasm.resourceprovider.template.TemplateProviderResult;
import java.lang.ref.WeakReference;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS113S1200000_31;
import kotlin.jvm.internal.ALambdaS504S0200000_31;
import kotlin.jvm.internal.ALambdaS915S0100000_31;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class DefaultTemplateResourceProvider extends LynxTemplateResourceFetcher implements ForestInfoHelper {
    public final IServiceToken a;
    public final WeakReference<IServiceToken> b;
    public final boolean c;
    public final String d;
    public final ForestTemplateResourceProvider e;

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

    public DefaultTemplateResourceProvider(IServiceToken token) {
        Intrinsics.checkNotNullParameter(token, "token");
        this.a = token;
        this.b = new WeakReference<>(this.a);
        this.c = C1526560pid.LJJ(this, token);
        this.d = "forest_sync_load";
        this.e = new ForestTemplateResourceProvider(C1526560pid.LJII(this, token), C1526560pid.LJIJJ(this, token), token);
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
    public final void fetchSSRData(LynxResourceRequest lynxResourceRequest, LynxResourceCallback<byte[]> lynxResourceCallback) {
        LynxResourceRequest.LynxResourceType resourceType;
        String url;
        String bid;
        IServiceToken iServiceToken;
        IServiceToken iServiceToken2;
        Map<Class<?>, Object> allDependency = null;
        if (lynxResourceRequest != null) {
            resourceType = lynxResourceRequest.getResourceType();
        } else {
            resourceType = null;
        }
        if (this.c) {
            this.e.fetchSSRData(lynxResourceRequest, lynxResourceCallback);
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
        ResourceLoader resourceLoader = ResourceLoader.INSTANCE;
        WeakReference<IServiceToken> weakReference = this.b;
        if (weakReference != null && (iServiceToken2 = weakReference.get()) != null) {
            bid = iServiceToken2.getBid();
        } else {
            bid = null;
        }
        ResourceLoaderService resourceLoaderServiceWith = resourceLoader.with(bid, "default_bid");
        TaskConfig taskConfig = new TaskConfig("");
        taskConfig.setResTag(C1526560pid.LJIIIZ(resourceType));
        TaskContext.Companion companion = TaskContext.Companion;
        WeakReference<IServiceToken> weakReference2 = this.b;
        if (weakReference2 != null && (iServiceToken = weakReference2.get()) != null) {
            allDependency = iServiceToken.getAllDependency();
        }
        taskConfig.setTaskContext(companion.from(allDependency));
        resourceLoaderServiceWith.loadAsync(url, taskConfig, new ALambdaS915S0100000_31(lynxResourceCallback, (LynxResourceCallback<byte[]>) 80), new ALambdaS504S0200000_31((LynxResourceCallback) lynxResourceCallback, (LynxResourceCallback<byte[]>) resourceType, (LynxResourceRequest.LynxResourceType) 38));
    }

    @Override // com.lynx.tasm.resourceprovider.template.LynxTemplateResourceFetcher
    public final void fetchTemplate(LynxResourceRequest lynxResourceRequest, LynxResourceCallback<TemplateProviderResult> lynxResourceCallback) {
        LynxResourceRequest.LynxResourceType resourceType;
        String url;
        String url2;
        String bid;
        IServiceToken iServiceToken;
        IServiceToken iServiceToken2;
        Map<Class<?>, Object> allDependency = null;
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
        if (this.c) {
            this.e.fetchTemplate(lynxResourceRequest, lynxResourceCallback);
            return;
        }
        if (lynxResourceRequest != null) {
            url2 = lynxResourceRequest.getUrl();
        } else {
            url2 = null;
        }
        if (!(!TextUtils.isEmpty(url2)) || url2 == null) {
            return;
        }
        ResourceLoader resourceLoader = ResourceLoader.INSTANCE;
        WeakReference<IServiceToken> weakReference = this.b;
        if (weakReference != null && (iServiceToken2 = weakReference.get()) != null) {
            bid = iServiceToken2.getBid();
        } else {
            bid = null;
        }
        ResourceLoaderService resourceLoaderServiceWith = resourceLoader.with(bid, "default_bid");
        TaskConfig taskConfig = new TaskConfig("");
        taskConfig.setResTag(C1526560pid.LJIIIZ(resourceType));
        TaskContext.Companion companion = TaskContext.Companion;
        WeakReference<IServiceToken> weakReference2 = this.b;
        if (weakReference2 != null && (iServiceToken = weakReference2.get()) != null) {
            allDependency = iServiceToken.getAllDependency();
        }
        taskConfig.setTaskContext(companion.from(allDependency));
        resourceLoaderServiceWith.loadAsync(url2, taskConfig, new ALambdaS113S1200000_31(queryParameter, (String) resourceType, (LynxResourceRequest.LynxResourceType) lynxResourceCallback, (LynxResourceCallback<TemplateProviderResult>) 6), new ALambdaS504S0200000_31((LynxResourceCallback) lynxResourceCallback, (LynxResourceCallback<byte[]>) resourceType, (LynxResourceRequest.LynxResourceType) 39));
    }
}
