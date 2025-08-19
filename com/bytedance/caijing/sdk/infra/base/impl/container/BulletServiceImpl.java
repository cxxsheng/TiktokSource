package com.bytedance.caijing.sdk.infra.base.impl.container;

import X.C1224980hsD;
import X.C1506540pCL;
import X.InterfaceC1506530pCK;
import X.InterfaceC1519570pXM;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.net.Uri;
import android.view.View;
import android.webkit.WebView;
import com.GlobalProxyLancet;
import com.android.ttcjpaysdk.base.ktextension.ICJTag;
import com.android.ttcjpaysdk.base.ktextension.ICJTagKt;
import com.android.ttcjpaysdk.ktextension.CJSchemaExtensionKt;
import com.bytedance.android.anniex.assemble.AnnieX;
import com.bytedance.caijing.sdk.infra.base.api.container.IAnnieXRouterHelper;
import com.bytedance.caijing.sdk.infra.base.api.container.IBulletHelper;
import com.bytedance.caijing.sdk.infra.base.api.container.IBulletService;
import com.bytedance.caijing.sdk.infra.base.api.container.ICJUILifecycleListener;
import com.bytedance.caijing.sdk.infra.base.api.container.annie_container.ICJAnnieContext;
import com.bytedance.caijing.sdk.infra.base.api.container.annie_container.IPageConfig;
import com.bytedance.caijing.sdk.infra.base.api.container.dependency.ICJContextProvider;
import com.bytedance.caijing.sdk.infra.base.api.container.jsbDependency.ContainerName;
import com.bytedance.caijing.sdk.infra.base.api.container.jsbDependency.ContainerType;
import com.bytedance.caijing.sdk.infra.base.api.container.jsbDependency.IContainerContext;
import com.bytedance.caijing.sdk.infra.base.api.container.jsbDependency.IContainerUIDepend;
import com.bytedance.caijing.sdk.infra.base.api.container.jsbDependency.IEvent;
import com.bytedance.caijing.sdk.infra.base.api.container.jsbDependency.IPageNaviStyle;
import com.bytedance.caijing.sdk.infra.base.api.container.jsbDependency.webview.IWebView;
import com.bytedance.caijing.sdk.infra.base.impl.container.BulletServiceImpl;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.base.BulletSdk;
import com.bytedance.ies.bullet.core.BulletContext;
import com.bytedance.ies.bullet.core.container.IBulletActivityWrapper;
import com.bytedance.ies.bullet.core.container.IBulletContainer;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.core.model.context.IContextProvider;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.service.base.IPreRenderCallback;
import com.bytedance.ies.bullet.service.base.IPreRenderService;
import com.bytedance.ies.bullet.service.base.PoolResult;
import com.bytedance.ies.bullet.service.base.api.IBulletUIComponent;
import com.bytedance.ies.bullet.service.base.api.IBulletUILifecycleListener;
import com.bytedance.ies.bullet.service.base.router.config.RouterOpenConfig;
import com.bytedance.ies.bullet.service.base.standard.StandardServiceManager;
import com.bytedance.ies.bullet.service.base.utils.KitType;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.auth.SecurityContextUtils;
import com.bytedance.sdk.xbridge.cn.runtime.depend.IHostStyleUIDepend;
import com.bytedance.sdk.xbridge.cn.runtime.depend.PageTitleBar;
import com.bytedance.sdk.xbridge.cn.runtime.depend.XBaseRuntime;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes26.dex */
public final class BulletServiceImpl implements IBulletService, ICJTag {
    @Override // com.android.ttcjpaysdk.base.ktextension.ICJTag
    public final String CJTag() {
        return "BulletServiceImpl";
    }

    /* renamed from: com.bytedance.caijing.sdk.infra.base.impl.container.BulletServiceImpl$getBulletHelper$1, reason: invalid class name and case insensitive filesystem */
    public static final class C2428291 implements IBulletHelper {
        public final ConcurrentHashMap<Class<?>, InterfaceC1506530pCK<?>> LIZ = new ConcurrentHashMap<>();

        /* renamed from: com.bytedance.caijing.sdk.infra.base.impl.container.BulletServiceImpl$getBulletHelper$1$WhenMappings */
        /* loaded from: classes20.dex */
        public /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] LIZ;

            static {
                int[] iArr = new int[KitType.values().length];
                try {
                    iArr[KitType.WEB.ordinal()] = 1;
                } catch (NoSuchFieldError e) {
                    CatcherTrace.reportThrowable(e, "c.b.cai.sd.inf1.ba.im.con.BulletServiceImpl$getBulletHelper$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                }
                try {
                    iArr[KitType.LYNX.ordinal()] = 2;
                } catch (NoSuchFieldError e2) {
                    CatcherTrace.reportThrowable(e2, "c.b.cai.sd.inf1.ba.im.con.BulletServiceImpl$getBulletHelper$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                }
                try {
                    iArr[KitType.RN.ordinal()] = 3;
                } catch (NoSuchFieldError e3) {
                    CatcherTrace.reportThrowable(e3, "c.b.cai.sd.inf1.ba.im.con.BulletServiceImpl$getBulletHelper$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                }
                LIZ = iArr;
            }
        }

        @Override // com.bytedance.caijing.sdk.infra.base.api.container.IBulletHelper
        public final IContainerContext getContainerContext() {
            return new IContainerContext() { // from class: com.bytedance.caijing.sdk.infra.base.impl.container.BulletServiceImpl$getBulletHelper$1$getContainerContext$1

                /* loaded from: classes20.dex */
                public /* synthetic */ class WhenMappings {
                    public static final /* synthetic */ int[] LIZ;

                    static {
                        int[] iArr = new int[KitType.values().length];
                        try {
                            iArr[KitType.LYNX.ordinal()] = 1;
                        } catch (NoSuchFieldError e) {
                            CatcherTrace.reportThrowable(e, "c.b.cai.sd.inf1.ba.im.con.BulletServiceImpl$getBulletHelper$1$getContainerContext$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                        }
                        try {
                            iArr[KitType.WEB.ordinal()] = 2;
                        } catch (NoSuchFieldError e2) {
                            CatcherTrace.reportThrowable(e2, "c.b.cai.sd.inf1.ba.im.con.BulletServiceImpl$getBulletHelper$1$getContainerContext$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                        }
                        LIZ = iArr;
                    }
                }

                @Override // com.bytedance.caijing.sdk.infra.base.api.container.jsbDependency.IContainerContext
                public final Map<String, String> getReportParams() {
                    return MapsKt__MapsKt.emptyMap();
                }

                @Override // com.bytedance.caijing.sdk.infra.base.api.container.jsbDependency.IContainerContext
                public final ContainerName getContaierName() {
                    XCoreBridgeMethod xCoreBridgeMethod = (XCoreBridgeMethod) this.a.LIZ(XCoreBridgeMethod.class);
                    if (xCoreBridgeMethod != null && xCoreBridgeMethod.provideContext(ContextProviderFactory.class) != null) {
                        return ContainerName.BULLET;
                    }
                    return ContainerName.UNKNOWN;
                }

                @Override // com.bytedance.caijing.sdk.infra.base.api.container.jsbDependency.IContainerContext
                public final String getContainerId() {
                    ContextProviderFactory contextProviderFactory;
                    IBulletContainer iBulletContainer;
                    String sessionId;
                    XCoreBridgeMethod xCoreBridgeMethod = (XCoreBridgeMethod) this.a.LIZ(XCoreBridgeMethod.class);
                    if (xCoreBridgeMethod != null && (contextProviderFactory = (ContextProviderFactory) xCoreBridgeMethod.provideContext(ContextProviderFactory.class)) != null && (iBulletContainer = (IBulletContainer) contextProviderFactory.provideInstance(IBulletContainer.class)) != null && (sessionId = iBulletContainer.getSessionId()) != null) {
                        return sessionId;
                    }
                    return "";
                }

                @Override // com.bytedance.caijing.sdk.infra.base.api.container.jsbDependency.IContainerContext
                public final ContainerType getContainerType() {
                    ContextProviderFactory contextProviderFactory;
                    IBulletContainer iBulletContainer;
                    IKitViewService kitView;
                    KitType kitType;
                    XCoreBridgeMethod xCoreBridgeMethod = (XCoreBridgeMethod) this.a.LIZ(XCoreBridgeMethod.class);
                    if (xCoreBridgeMethod != null && (contextProviderFactory = (ContextProviderFactory) xCoreBridgeMethod.provideContext(ContextProviderFactory.class)) != null && (iBulletContainer = (IBulletContainer) contextProviderFactory.provideInstance(IBulletContainer.class)) != null && (kitView = iBulletContainer.getKitView()) != null && (kitType = kitView.getKitType()) != null) {
                        int i = WhenMappings.LIZ[kitType.ordinal()];
                        if (i != 1) {
                            if (i == 2) {
                                return ContainerType.H5;
                            }
                        } else {
                            return ContainerType.LYNX;
                        }
                    }
                    return ContainerType.UNKNOWN;
                }

                @Override // com.bytedance.caijing.sdk.infra.base.api.container.jsbDependency.IContainerContext
                public final String getSchema() {
                    XCoreBridgeMethod xCoreBridgeMethod;
                    CallContext callContext;
                    String url;
                    ContextProviderFactory contextProviderFactory;
                    IBulletContainer iBulletContainer;
                    Uri currentUri;
                    XCoreBridgeMethod xCoreBridgeMethod2 = (XCoreBridgeMethod) this.a.LIZ(XCoreBridgeMethod.class);
                    if ((xCoreBridgeMethod2 != null && (contextProviderFactory = (ContextProviderFactory) xCoreBridgeMethod2.provideContext(ContextProviderFactory.class)) != null && (iBulletContainer = (IBulletContainer) contextProviderFactory.provideInstance(IBulletContainer.class)) != null && (currentUri = iBulletContainer.getCurrentUri()) != null && (url = currentUri.toString()) != null) || ((xCoreBridgeMethod = (XCoreBridgeMethod) this.a.LIZ(XCoreBridgeMethod.class)) != null && (callContext = (CallContext) xCoreBridgeMethod.provideContext(CallContext.class)) != null && (url = callContext.getUrl()) != null)) {
                        return url;
                    }
                    return "";
                }

                @Override // com.bytedance.caijing.sdk.infra.base.api.container.jsbDependency.IContainerContext
                public final Map<String, String> getSecurityHeader() {
                    ContextProviderFactory contextProviderFactory;
                    InterfaceC1519570pXM interfaceC1519570pXM;
                    XCoreBridgeMethod xCoreBridgeMethod = (XCoreBridgeMethod) this.a.LIZ(XCoreBridgeMethod.class);
                    if (xCoreBridgeMethod == null || (contextProviderFactory = (ContextProviderFactory) xCoreBridgeMethod.provideContext(ContextProviderFactory.class)) == null || (interfaceC1519570pXM = (InterfaceC1519570pXM) contextProviderFactory.provideInstance(InterfaceC1519570pXM.class)) == null) {
                        return null;
                    }
                    List<String> list = SecurityContextUtils.LIZ;
                    String strLIZJ = SecurityContextUtils.LIZJ(interfaceC1519570pXM);
                    if ("x-security-argus" == 0 || "x-security-argus".length() == 0 || strLIZJ == null || strLIZJ.length() == 0) {
                        return null;
                    }
                    return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("x-security-argus", strLIZJ));
                }
            };
        }

        @Override // com.bytedance.caijing.sdk.infra.base.api.container.IBulletHelper
        public final IContainerUIDepend getContainerUIDepend() {
            final BulletServiceImpl bulletServiceImpl = BulletServiceImpl.this;
            return new IContainerUIDepend() { // from class: com.bytedance.caijing.sdk.infra.base.impl.container.BulletServiceImpl$getBulletHelper$1$getContainerUIDepend$1
                public final IHostStyleUIDepend a;

                @Override // com.bytedance.caijing.sdk.infra.base.api.container.jsbDependency.IContainerUIDepend
                public final void hideLoading() {
                    Boolean boolHideLoading;
                    IHostStyleUIDepend iHostStyleUIDepend = this.a;
                    if (iHostStyleUIDepend != null) {
                        BulletServiceImpl.C2428291 c2428291 = this.b;
                        c2428291.getClass();
                        boolHideLoading = iHostStyleUIDepend.hideLoading(new BulletServiceImpl$getBulletHelper$1$getIBDXBridgeContext$1(c2428291));
                    } else {
                        boolHideLoading = null;
                    }
                    BulletServiceImpl bulletServiceImpl2 = bulletServiceImpl;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("hideLoading result: ");
                    sb.append(boolHideLoading);
                    ICJTagKt.i(bulletServiceImpl2, StringBuilderCache.release(sb));
                }

                @Override // com.bytedance.caijing.sdk.infra.base.api.container.jsbDependency.IContainerUIDepend
                public final void showLoading() {
                    Boolean boolShowLoading;
                    IHostStyleUIDepend iHostStyleUIDepend = this.a;
                    if (iHostStyleUIDepend != null) {
                        BulletServiceImpl.C2428291 c2428291 = this.b;
                        c2428291.getClass();
                        boolShowLoading = iHostStyleUIDepend.showLoading(new BulletServiceImpl$getBulletHelper$1$getIBDXBridgeContext$1(c2428291));
                    } else {
                        boolShowLoading = null;
                    }
                    BulletServiceImpl bulletServiceImpl2 = bulletServiceImpl;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("showLoading result: ");
                    sb.append(boolShowLoading);
                    ICJTagKt.i(bulletServiceImpl2, StringBuilderCache.release(sb));
                }

                @Override // com.bytedance.caijing.sdk.infra.base.api.container.jsbDependency.IContainerUIDepend
                public final void setPageNaviStyle(IPageNaviStyle pageNaviStyle) {
                    Context context;
                    Intrinsics.checkNotNullParameter(pageNaviStyle, "pageNaviStyle");
                    XCoreBridgeMethod xCoreBridgeMethod = (XCoreBridgeMethod) this.b.LIZ(XCoreBridgeMethod.class);
                    if (xCoreBridgeMethod != null) {
                        context = (Context) xCoreBridgeMethod.provideContext(Context.class);
                    } else {
                        context = null;
                    }
                    IHostStyleUIDepend iHostStyleUIDepend = this.a;
                    if (iHostStyleUIDepend != null && (context instanceof Activity)) {
                        iHostStyleUIDepend.setPageNaviStyle(null, (Activity) context, new PageTitleBar(pageNaviStyle.getTitle(), null, null, null));
                    }
                }

                {
                    XBaseRuntime.INSTANCE.getClass();
                    this.a = XBaseRuntime.LJI;
                }
            };
        }

        @Override // com.bytedance.caijing.sdk.infra.base.api.container.IBulletHelper
        public final IEvent getEvent() {
            return new IEvent() { // from class: com.bytedance.caijing.sdk.infra.base.impl.container.BulletServiceImpl$getBulletHelper$1$getEvent$1
                @Override // com.bytedance.caijing.sdk.infra.base.api.container.jsbDependency.IEvent
                public final void publishEvent(String eventName, Object obj) {
                    ContextProviderFactory contextProviderFactory;
                    IBulletContainer iBulletContainer;
                    IKitViewService kitView;
                    Intrinsics.checkNotNullParameter(eventName, "eventName");
                    XCoreBridgeMethod xCoreBridgeMethod = (XCoreBridgeMethod) this.a.LIZ(XCoreBridgeMethod.class);
                    if (xCoreBridgeMethod != null && (contextProviderFactory = (ContextProviderFactory) xCoreBridgeMethod.provideContext(ContextProviderFactory.class)) != null && (iBulletContainer = (IBulletContainer) contextProviderFactory.provideInstance(IBulletContainer.class)) != null && (kitView = iBulletContainer.getKitView()) != null) {
                        kitView.sendEvent(eventName, obj);
                    }
                }
            };
        }

        @Override // com.bytedance.caijing.sdk.infra.base.api.container.IBulletHelper
        public final IWebView getWebView() {
            return new IWebView(this) { // from class: com.bytedance.caijing.sdk.infra.base.impl.container.BulletServiceImpl$getBulletHelper$1$getWebView$1
                public final WebView a;

                @Override // com.bytedance.caijing.sdk.infra.base.api.container.jsbDependency.webview.IWebView
                public final boolean canGoBack() {
                    Boolean boolValueOf;
                    WebView webView = this.a;
                    if (webView != null && (boolValueOf = Boolean.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_canGoBack_com_bytedance_ies_security_lancet_web_SecLinkLancet_canGoBack(webView))) != null) {
                        return boolValueOf.booleanValue();
                    }
                    return false;
                }

                @Override // com.bytedance.caijing.sdk.infra.base.api.container.jsbDependency.webview.IWebView
                public final void goBack() {
                    Boolean boolValueOf;
                    WebView webView;
                    WebView webView2 = this.a;
                    if (webView2 != null && (boolValueOf = Boolean.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_canGoBack_com_bytedance_ies_security_lancet_web_SecLinkLancet_canGoBack(webView2))) != null && boolValueOf.booleanValue() && (webView = this.a) != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_goBack_com_bytedance_ies_security_lancet_web_SecLinkLancet_goBack(webView);
                    }
                }

                {
                    WebView webView;
                    ContextProviderFactory contextProviderFactory;
                    XCoreBridgeMethod xCoreBridgeMethod = (XCoreBridgeMethod) this.LIZ(XCoreBridgeMethod.class);
                    if (xCoreBridgeMethod != null && (contextProviderFactory = (ContextProviderFactory) xCoreBridgeMethod.provideContext(ContextProviderFactory.class)) != null) {
                        webView = (WebView) contextProviderFactory.provideInstance(WebView.class);
                    } else {
                        webView = null;
                    }
                    this.a = webView;
                }
            };
        }

        @Override // com.bytedance.caijing.sdk.infra.base.api.container.IBulletHelper
        public final ICJAnnieContext getCJAnnieContext() {
            ContextProviderFactory contextProviderFactory;
            XCoreBridgeMethod xCoreBridgeMethod = (XCoreBridgeMethod) LIZ(XCoreBridgeMethod.class);
            if (xCoreBridgeMethod != null && (contextProviderFactory = (ContextProviderFactory) xCoreBridgeMethod.provideContext(ContextProviderFactory.class)) != null) {
                return (ICJAnnieContext) contextProviderFactory.provideInstance(ICJAnnieContext.class);
            }
            return null;
        }

        @Override // com.bytedance.caijing.sdk.infra.base.api.container.IBulletHelper
        public final ICJContextProvider getCJContextProvider() {
            ContextProviderFactory contextProviderFactory;
            XCoreBridgeMethod xCoreBridgeMethod = (XCoreBridgeMethod) LIZ(XCoreBridgeMethod.class);
            if (xCoreBridgeMethod != null && (contextProviderFactory = (ContextProviderFactory) xCoreBridgeMethod.provideContext(ContextProviderFactory.class)) != null) {
                return (ICJContextProvider) contextProviderFactory.provideInstance(ICJContextProvider.class);
            }
            return null;
        }

        @Override // com.bytedance.caijing.sdk.infra.base.api.container.IBulletHelper
        public final IPageConfig getPageConfig() {
            ContextProviderFactory contextProviderFactory;
            XCoreBridgeMethod xCoreBridgeMethod = (XCoreBridgeMethod) LIZ(XCoreBridgeMethod.class);
            if (xCoreBridgeMethod != null && (contextProviderFactory = (ContextProviderFactory) xCoreBridgeMethod.provideContext(ContextProviderFactory.class)) != null) {
                return (IPageConfig) contextProviderFactory.provideInstance(IPageConfig.class);
            }
            return null;
        }

        @Override // com.bytedance.caijing.sdk.infra.base.api.container.IBulletHelper
        public final Context provideContext() {
            ContextProviderFactory contextProviderFactory;
            IContextProvider provider;
            XCoreBridgeMethod xCoreBridgeMethod = (XCoreBridgeMethod) LIZ(XCoreBridgeMethod.class);
            if (xCoreBridgeMethod != null && (contextProviderFactory = (ContextProviderFactory) xCoreBridgeMethod.provideContext(ContextProviderFactory.class)) != null && (provider = contextProviderFactory.getProvider(Context.class)) != null) {
                return (Context) provider.provideInstance();
            }
            return null;
        }

        @Override // com.bytedance.caijing.sdk.infra.base.api.container.IBulletHelper
        public final String getCurPageUrl() {
            IBulletContainer iBulletContainer;
            KitType kitType;
            int i;
            View viewRealView;
            WebView webView;
            IKitViewService kitView;
            BulletContext bulletContext;
            C1224980hsD uriIdentifier;
            BulletContext bulletContext2;
            C1224980hsD uriIdentifier2;
            IKitViewService kitView2;
            ContextProviderFactory contextProviderFactory;
            try {
                XCoreBridgeMethod xCoreBridgeMethod = (XCoreBridgeMethod) LIZ(XCoreBridgeMethod.class);
                if (xCoreBridgeMethod != null && (contextProviderFactory = (ContextProviderFactory) xCoreBridgeMethod.provideContext(ContextProviderFactory.class)) != null) {
                    iBulletContainer = (IBulletContainer) contextProviderFactory.provideInstance(IBulletContainer.class);
                } else {
                    iBulletContainer = null;
                }
                if (iBulletContainer != null && (kitView2 = iBulletContainer.getKitView()) != null) {
                    kitType = kitView2.getKitType();
                } else {
                    kitType = null;
                }
                if (kitType == null) {
                    i = -1;
                } else {
                    i = WhenMappings.LIZ[kitType.ordinal()];
                }
                if (i != 1) {
                    if (i != 2) {
                        if (i != 3 || iBulletContainer == null || (bulletContext2 = iBulletContainer.getBulletContext()) == null || (uriIdentifier2 = bulletContext2.getUriIdentifier()) == null) {
                            return null;
                        }
                        return uriIdentifier2.LIZIZ();
                    }
                    if (iBulletContainer == null || (bulletContext = iBulletContainer.getBulletContext()) == null || (uriIdentifier = bulletContext.getUriIdentifier()) == null) {
                        return null;
                    }
                    return uriIdentifier.LIZIZ();
                }
                if (iBulletContainer == null || (kitView = iBulletContainer.getKitView()) == null) {
                    viewRealView = null;
                } else {
                    viewRealView = kitView.realView();
                }
                if (viewRealView instanceof WebView) {
                    webView = (WebView) viewRealView;
                } else {
                    webView = null;
                }
                if (webView == null) {
                    return null;
                }
                return webView.getUrl();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.cai.sd.inf1.ba.im.con.BulletServiceImpl$getBulletHelper$1", "gcur1pagur", "java/lang/Throwable", ProfileManager.VERSION);
                return null;
            }
        }

        public C2428291() {
        }

        public final <T> T LIZ(Class<T> cls) {
            T t2;
            InterfaceC1506530pCK<?> interfaceC1506530pCK = this.LIZ.get(cls);
            if (interfaceC1506530pCK == null || (t2 = (T) interfaceC1506530pCK.provideInstance()) == null || !cls.isAssignableFrom(t2.getClass())) {
                return null;
            }
            return t2;
        }

        @Override // com.bytedance.caijing.sdk.infra.base.api.container.IBulletHelper
        public final void finishActivity(boolean z) {
            IBulletContainer iBulletContainer;
            IBulletActivityWrapper activityWrapper;
            Activity activity;
            ContextProviderFactory contextProviderFactory;
            IBulletActivityWrapper activityWrapper2;
            XCoreBridgeMethod xCoreBridgeMethod = (XCoreBridgeMethod) LIZ(XCoreBridgeMethod.class);
            if (xCoreBridgeMethod != null && (contextProviderFactory = (ContextProviderFactory) xCoreBridgeMethod.provideContext(ContextProviderFactory.class)) != null) {
                iBulletContainer = (IBulletContainer) contextProviderFactory.provideInstance(IBulletContainer.class);
                if (iBulletContainer != null && (activityWrapper2 = iBulletContainer.getActivityWrapper()) != null) {
                    activityWrapper2.finish();
                }
            } else {
                iBulletContainer = null;
            }
            if (z && iBulletContainer != null && (activityWrapper = iBulletContainer.getActivityWrapper()) != null && (activity = activityWrapper.getActivity()) != null) {
                activity.overridePendingTransition(0, 0);
            }
        }

        @Override // com.bytedance.caijing.sdk.infra.base.api.container.IBulletHelper
        public final <T> void putDependency(Class<T> clazz, T t2) {
            Intrinsics.checkNotNullParameter(clazz, "clazz");
            if (t2 != null) {
                this.LIZ.put(clazz, new C1506540pCL(t2));
            } else {
                this.LIZ.put(clazz, new C1506540pCL(null));
            }
        }
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.container.IBulletService
    public final IAnnieXRouterHelper getAnnieXRouterHelper() {
        return new IAnnieXRouterHelper() { // from class: com.bytedance.caijing.sdk.infra.base.impl.container.BulletServiceImpl.getAnnieXRouterHelper.1
            @Override // com.bytedance.caijing.sdk.infra.base.api.container.IAnnieXRouterHelper
            public final boolean openAnnieXSchema(Context context, String schema, final ICJUILifecycleListener iCJUILifecycleListener) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(schema, "schema");
                Uri uri = Uri.parse(schema);
                BulletSdk bulletSdk = BulletSdk.INSTANCE;
                Intrinsics.checkNotNull(uri);
                RouterOpenConfig routerOpenConfig = new RouterOpenConfig();
                routerOpenConfig.setUiLifecycleListener(new IBulletUILifecycleListener() { // from class: com.bytedance.caijing.sdk.infra.base.impl.container.BulletServiceImpl$getAnnieXRouterHelper$1$openAnnieXSchema$1$1
                    @Override // com.bytedance.ies.bullet.service.base.api.IBulletUILifecycleListener
                    public final void onClose(IBulletUIComponent component) {
                        Intrinsics.checkNotNullParameter(component, "component");
                        ICJUILifecycleListener iCJUILifecycleListener2 = iCJUILifecycleListener;
                        if (iCJUILifecycleListener2 != null) {
                            iCJUILifecycleListener2.onClose();
                        }
                    }

                    @Override // com.bytedance.ies.bullet.service.base.api.IBulletUILifecycleListener
                    public final void onLoadSuccess(IBulletUIComponent component) {
                        Intrinsics.checkNotNullParameter(component, "component");
                        ICJUILifecycleListener iCJUILifecycleListener2 = iCJUILifecycleListener;
                        if (iCJUILifecycleListener2 != null) {
                            iCJUILifecycleListener2.onLoadSuccess();
                        }
                    }

                    @Override // com.bytedance.ies.bullet.service.base.api.IBulletUILifecycleListener
                    public final void onOpen(IBulletUIComponent component) {
                        Intrinsics.checkNotNullParameter(component, "component");
                        ICJUILifecycleListener iCJUILifecycleListener2 = iCJUILifecycleListener;
                        if (iCJUILifecycleListener2 != null) {
                            iCJUILifecycleListener2.onOpen();
                        }
                    }

                    @Override // com.bytedance.ies.bullet.service.base.api.IBulletUILifecycleListener
                    public final void onLoadFailed(IBulletUIComponent iBulletUIComponent, Throwable throwable) {
                        Intrinsics.checkNotNullParameter(throwable, "throwable");
                        ICJUILifecycleListener iCJUILifecycleListener2 = iCJUILifecycleListener;
                        if (iCJUILifecycleListener2 != null) {
                            iCJUILifecycleListener2.onLoadFailed(throwable);
                        }
                    }
                });
                return bulletSdk.open(context, uri, routerOpenConfig, "default_bid");
            }
        };
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.container.IBulletService
    public final IBulletHelper getBulletHelper() {
        return new C2428291();
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.container.IBulletService
    public final String anniexDispatchFlow(Application application, String bid, Uri schema) {
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(bid, "bid");
        Intrinsics.checkNotNullParameter(schema, "schema");
        AnnieX.INSTANCE.getClass();
        return AnnieX.LIZIZ(application, bid, schema, null);
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.container.IBulletService
    public final void preRender(String schema, Activity activity, long j, final IBulletService.IPreRenderCallback callback) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(callback, "callback");
        String queryParameter = CJSchemaExtensionKt.getQueryParameter(schema, "bid");
        String str = "default_bid";
        if (queryParameter != null) {
            if (StringsKt__StringsKt.isBlank(queryParameter)) {
                queryParameter = "default_bid";
            }
            str = queryParameter;
        }
        Uri uri = Uri.parse(schema);
        IPreRenderService iPreRenderService = (IPreRenderService) StandardServiceManager.INSTANCE.get(str, IPreRenderService.class);
        if (iPreRenderService != null) {
            Intrinsics.checkNotNull(uri);
            iPreRenderService.preRender(uri, activity, j, new IPreRenderCallback() { // from class: com.bytedance.caijing.sdk.infra.base.impl.container.BulletServiceImpl.preRender.1
                @Override // com.bytedance.ies.bullet.service.base.IPreRenderCallback
                public final void onSuccess(String sessionId) {
                    Intrinsics.checkNotNullParameter(sessionId, "sessionId");
                    callback.onSuccess();
                }

                @Override // com.bytedance.ies.bullet.service.base.IPreRenderCallback
                public final void onFailed(PoolResult result, String str2) {
                    Intrinsics.checkNotNullParameter(result, "result");
                    IBulletService.IPreRenderCallback iPreRenderCallback = callback;
                    if (str2 == null) {
                        str2 = "";
                    }
                    iPreRenderCallback.onFail(str2);
                }
            });
        }
    }
}
