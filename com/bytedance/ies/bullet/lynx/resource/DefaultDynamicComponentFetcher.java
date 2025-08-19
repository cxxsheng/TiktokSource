package com.bytedance.ies.bullet.lynx.resource;

import X.C1526560pid;
import X.C1527410pk0;
import X.C1529640pnb;
import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.model.Response;
import com.bytedance.forest.model.Scene;
import com.bytedance.ies.bullet.core.BulletContext;
import com.bytedance.ies.bullet.forest.ForestInfoHelper;
import com.bytedance.ies.bullet.kit.resourceloader.ResourceLoader;
import com.bytedance.ies.bullet.kit.resourceloader.config.TaskContext;
import com.bytedance.ies.bullet.kit.resourceloader.loggger.RLLogger;
import com.bytedance.ies.bullet.service.base.BulletLogger;
import com.bytedance.ies.bullet.service.base.api.IServiceToken;
import com.bytedance.ies.bullet.service.base.resourceloader.config.TaskConfig;
import com.bytedance.ies.bullet.service.base.utils.ExtKt;
import com.bytedance.ies.bullet.service.schema.SchemaModelUnion;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.tasm.TemplateBundle;
import com.lynx.tasm.component.DynamicComponentFetcher;
import com.lynx.tasm.resourceprovider.LynxResourceRequest;
import java.lang.ref.WeakReference;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS156S1100000_31;
import kotlin.jvm.internal.ALambdaS915S0100000_31;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public class DefaultDynamicComponentFetcher implements DynamicComponentFetcher, ForestInfoHelper {
    public final WeakReference<IServiceToken> a;
    public final boolean b;
    public final C1527410pk0 c;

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

    public DefaultDynamicComponentFetcher(IServiceToken context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = C1526560pid.LJJ(this, context);
        this.c = new C1527410pk0(C1526560pid.LJII(this, context), C1526560pid.LJIJJ(this, context));
        this.a = new WeakReference<>(context);
    }

    @Override // com.bytedance.ies.bullet.forest.ForestInfoHelper
    public final String forestDownloadEngine(IServiceToken iServiceToken) {
        return C1526560pid.LJII(this, iServiceToken);
    }

    @Override // com.bytedance.ies.bullet.forest.ForestInfoHelper
    public final boolean useForest(IServiceToken iServiceToken) {
        return C1526560pid.LJJ(this, iServiceToken);
    }

    @Override // com.lynx.tasm.component.DynamicComponentFetcher
    public void loadDynamicComponent(String str, DynamicComponentFetcher.LoadedHandler loadedHandler) {
        Map<Class<?>, Object> allDependency;
        IServiceToken iServiceToken;
        IServiceToken iServiceToken2;
        if (loadedHandler == null) {
            return;
        }
        String bid = null;
        if (str == null) {
            loadedHandler.onComponentLoaded(null, new Throwable("url is null"));
            return;
        }
        RLLogger rLLogger = RLLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DefaultDynamicComponentFetcher start to load ");
        sb.append(str);
        String strRelease = StringBuilderCache.release(sb);
        rLLogger.getClass();
        RLLogger.LIZLLL(strRelease);
        if (this.b) {
            this.c.loadDynamicComponent(str, loadedHandler);
            return;
        }
        Uri uri = Uri.parse(str);
        String queryParameter = uri.getQueryParameter("dynamic_component_rl_callback_type");
        if (queryParameter == null) {
            queryParameter = "async";
        }
        TaskConfig taskConfig = new TaskConfig("");
        TaskContext.Companion companion = TaskContext.Companion;
        WeakReference<IServiceToken> weakReference = this.a;
        if (weakReference != null && (iServiceToken2 = weakReference.get()) != null) {
            allDependency = iServiceToken2.getAllDependency();
        } else {
            allDependency = null;
        }
        taskConfig.setTaskContext(companion.from(allDependency));
        taskConfig.setResTag("component");
        try {
            String cdn = ExtKt.getCDN(uri, "default_bid");
            if (cdn != null) {
                taskConfig.setCdnUrl(cdn);
            }
            String queryParameter2 = uri.getQueryParameter("channel");
            if (queryParameter2 != null) {
                taskConfig.setChannel(queryParameter2);
            }
            String queryParameter3 = uri.getQueryParameter("bundle");
            if (queryParameter3 != null) {
                taskConfig.setBundle(queryParameter3);
            }
            taskConfig.setDynamic(1);
            String queryParameter4 = uri.getQueryParameter("dynamic");
            if (queryParameter4 != null) {
                taskConfig.setDynamic(Integer.valueOf(Integer.parseInt(queryParameter4)));
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.bul.ly.res2.def35", "lodycom2", "java/lang/Throwable", ProfileManager.VERSION);
            BulletLogger.INSTANCE.printReject(th, "DefaultDynamicComponentFetcher parse url error", "XLynxKit");
        }
        ResourceLoader resourceLoader = ResourceLoader.INSTANCE;
        WeakReference<IServiceToken> weakReference2 = this.a;
        if (weakReference2 != null && (iServiceToken = weakReference2.get()) != null) {
            bid = iServiceToken.getBid();
        }
        resourceLoader.with(bid, "default_bid").loadAsync(str, taskConfig, new ALambdaS156S1100000_31(queryParameter, loadedHandler, 8), new ALambdaS915S0100000_31(loadedHandler, 77));
    }
}
