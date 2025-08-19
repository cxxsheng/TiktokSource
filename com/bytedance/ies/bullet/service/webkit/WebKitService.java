package com.bytedance.ies.bullet.service.webkit;

import X.AbstractC1525780phN;
import X.C0W9A;
import android.app.Application;
import android.content.Context;
import android.webkit.WebView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.base.utils.logger.HybridLogger;
import com.bytedance.ies.bullet.core.BulletContext;
import com.bytedance.ies.bullet.core.BulletContextKt;
import com.bytedance.ies.bullet.core.BulletContextManager;
import com.bytedance.ies.bullet.core.BulletEnv;
import com.bytedance.ies.bullet.kit.web.SSWebView;
import com.bytedance.ies.bullet.kit.web.WebKitView;
import com.bytedance.ies.bullet.kit.web.impl.DefaultWebKitDelegate;
import com.bytedance.ies.bullet.service.base.BulletLogger;
import com.bytedance.ies.bullet.service.base.IKitConfig;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.service.base.api.IServiceToken;
import com.bytedance.ies.bullet.service.base.api.LogLevel;
import com.bytedance.ies.bullet.service.base.impl.BaseBulletService;
import com.bytedance.ies.bullet.service.base.standard.StandardServiceManager;
import com.bytedance.ies.bullet.service.base.web.IWebKitService;
import com.bytedance.ies.bullet.service.base.web.IWebPreCreateService;
import com.bytedance.ies.bullet.service.base.web.IWebViewDelegate;
import com.bytedance.ies.bullet.service.base.web.IWebXExtensionService;
import com.bytedance.ies.bullet.service.base.web.WebKitServiceConfig;
import com.bytedance.ies.bullet.service.base.web.WebPreCreateServiceConfig;
import com.bytedance.ies.bullet.service.base.web.WebViewDelegateConfig;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.webx.WebX;
import com.bytedance.webx.WebXEnv;
import com.bytedance.webx.core.webview.WebviewManager;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public class WebKitService extends BaseBulletService implements IWebKitService {
    public AtomicBoolean hasInitialized;
    public boolean isTTWeb;
    public IKitConfig kitConfig;
    public final IWebKitDelegateProvider provider;

    @Override // com.bytedance.ies.bullet.service.base.IKitService
    public void beginSection(String sectionName) {
        Intrinsics.checkNotNullParameter(sectionName, "sectionName");
    }

    @Override // com.bytedance.ies.bullet.service.base.IKitService
    public void endSection(String sectionName) {
        Intrinsics.checkNotNullParameter(sectionName, "sectionName");
    }

    @Override // com.bytedance.ies.bullet.service.base.IKitService
    public IKitConfig getKitConfig() {
        return this.kitConfig;
    }

    public final boolean isTTWeb() {
        return this.isTTWeb;
    }

    public WebKitService() {
        this(null, null);
    }

    @Override // com.bytedance.ies.bullet.service.base.IKitService
    public boolean ready() {
        return this.hasInitialized.get();
    }

    public final void setTTWeb(boolean z) {
        this.isTTWeb = z;
    }

    @Override // com.bytedance.ies.bullet.service.base.IKitService
    public void setKitConfig(IKitConfig iKitConfig) {
        Intrinsics.checkNotNullParameter(iKitConfig, "<set-?>");
        this.kitConfig = iKitConfig;
    }

    @Override // com.bytedance.ies.bullet.service.base.IKitService
    public IKitViewService createKitView(IServiceToken context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new WebKitView(this, context);
    }

    public IWebViewDelegate createWebDelegate(WebViewDelegateConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        return new WebViewDelegate(this, config);
    }

    @Override // com.bytedance.ies.bullet.service.base.IKitService
    public void initKit(IServiceToken context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Application application = BulletEnv.Companion.getInstance().getApplication();
        if (application != null) {
            initWebX(application, getKitConfig());
        }
    }

    public final AbsWebKitDelegate provideDelegate(IServiceToken context) {
        AbsWebKitDelegate absWebKitDelegateProvideWebKitDelegate;
        Intrinsics.checkNotNullParameter(context, "context");
        IWebKitDelegateProvider iWebKitDelegateProvider = this.provider;
        if (iWebKitDelegateProvider == null || (absWebKitDelegateProvideWebKitDelegate = iWebKitDelegateProvider.provideWebKitDelegate(this, context)) == null) {
            return new DefaultWebKitDelegate(this);
        }
        return absWebKitDelegateProvideWebKitDelegate;
    }

    @Override // com.bytedance.ies.bullet.service.base.web.IWebKitService
    public IKitViewService createKitViewWithSessionId(String sessionId, IServiceToken context) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(context, "context");
        return new WebKitView(context, this, sessionId);
    }

    @Override // com.bytedance.ies.bullet.service.base.web.IWebKitService
    public void init(Context application, WebKitServiceConfig webKitServiceConfig) {
        Intrinsics.checkNotNullParameter(application, "application");
        IKitConfig kitConfig = webKitServiceConfig;
        if (webKitServiceConfig == null) {
            kitConfig = getKitConfig();
        }
        initWebX(application, kitConfig);
    }

    public WebKitService(IKitConfig iKitConfig, IWebKitDelegateProvider iWebKitDelegateProvider) {
        this.provider = iWebKitDelegateProvider;
        this.hasInitialized = new AtomicBoolean(false);
        this.kitConfig = iKitConfig == null ? new WebKitServiceConfig() { // from class: X.0phM
            {
                WebPreCreateServiceConfig webPreCreateServiceConfig = new WebPreCreateServiceConfig();
                webPreCreateServiceConfig.setWebViewFactory(new WebPreCreateServiceConfig.IWebViewFactory() { // from class: X.0W99
                    @Override // com.bytedance.ies.bullet.service.base.web.WebPreCreateServiceConfig.IWebViewFactory
                    public final WebView create(Context context) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        BulletLogger.INSTANCE.printLog("DefaultWebKitServiceConfig precreate webview", LogLevel.I, "");
                        try {
                            Object objCreateContainer = ((WebviewManager) WebX.getContainerManager("webx_webkit", WebviewManager.class)).createContainer(context, (Class<Object>) SSWebView.class);
                            Intrinsics.checkNotNullExpressionValue(objCreateContainer, "{\n                      …va)\n                    }");
                            return (WebView) objCreateContainer;
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.ie.bul.ki.web.im.DefaultWebKitServiceConfig$1$1", "c", "java/lang/Throwable", ProfileManager.VERSION);
                            return new SSWebView(context, null, 6, 0);
                        }
                    }
                });
                setWebPreCreateServiceConfig(webPreCreateServiceConfig);
            }
        } : iKitConfig;
    }

    private final void initWebX(Context context, IKitConfig iKitConfig) {
        IWebPreCreateService iWebPreCreateService;
        BulletLogger bulletLogger = BulletLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("initWebX: ");
        sb.append(context);
        sb.append(", ");
        sb.append(iKitConfig);
        bulletLogger.printLog(StringBuilderCache.release(sb), LogLevel.I, "XWebKit");
        if (!this.hasInitialized.get()) {
            this.hasInitialized.set(true);
            if (WebXEnv.LJI == null) {
                WebXEnv.LJI = context.getApplicationContext();
                WebXEnv.LJII = new C0W9A();
            }
            WebXEnv.initInstance("webx_webkit", WebviewManager.class, new WebXEnv.InitBuilder() { // from class: X.0phK
                @Override // com.bytedance.webx.WebXEnv.InitBuilder
                public final void LIZ(WebXEnv.Builder builder) {
                    Intrinsics.checkNotNullParameter(builder, "builder");
                    IWebXExtensionService iWebXExtensionService = (IWebXExtensionService) this.LIZ.getService(IWebXExtensionService.class);
                    if (iWebXExtensionService != null) {
                        iWebXExtensionService.addExtension(builder);
                    }
                }
            });
            IWebXExtensionService iWebXExtensionService = (IWebXExtensionService) getService(IWebXExtensionService.class);
            if (iWebXExtensionService != null) {
                iWebXExtensionService.initExtension();
            }
            if (!(iKitConfig instanceof WebKitServiceConfig)) {
                iKitConfig = null;
            }
            Intrinsics.checkNotNull(iKitConfig, "null cannot be cast to non-null type com.bytedance.ies.bullet.service.base.web.WebKitServiceConfig");
            WebPreCreateServiceConfig webPreCreateServiceConfig = ((WebKitServiceConfig) iKitConfig).getWebPreCreateServiceConfig();
            if (webPreCreateServiceConfig != null && (iWebPreCreateService = (IWebPreCreateService) StandardServiceManager.INSTANCE.get(IWebPreCreateService.class)) != null) {
                iWebPreCreateService.init(context, webPreCreateServiceConfig);
            }
        }
    }

    public final AbsWebKitDelegate provideDelegate(IServiceToken context, String sessionId) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        IWebKitDelegateProvider iWebKitDelegateProvider = this.provider;
        if (iWebKitDelegateProvider != null) {
            if (iWebKitDelegateProvider instanceof AbstractC1525780phN) {
                return ((AbstractC1525780phN) iWebKitDelegateProvider).LIZ();
            }
            return iWebKitDelegateProvider.provideWebKitDelegate(this, context);
        }
        DefaultWebKitDelegate defaultWebKitDelegate = new DefaultWebKitDelegate(this);
        try {
            BulletContext context2 = BulletContextManager.Companion.getInstance().getContext(sessionId);
            Intrinsics.checkNotNull(context2);
            Intrinsics.checkNotNullParameter(context2, "<set-?>");
            defaultWebKitDelegate.d = context2;
            defaultWebKitDelegate.l = BulletContextKt.LIZJ(defaultWebKitDelegate.getBulletContext());
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.bul.ki.web.im.DefaultWebKitDelegate", "<i", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            HybridLogger hybridLogger = HybridLogger.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("constructor failure:");
            sb.append(thM1869exceptionOrNullimpl.getMessage());
            hybridLogger.i("DefaultWebKitDelegate", StringBuilderCache.release(sb), null, null);
        }
        return defaultWebKitDelegate;
    }
}
