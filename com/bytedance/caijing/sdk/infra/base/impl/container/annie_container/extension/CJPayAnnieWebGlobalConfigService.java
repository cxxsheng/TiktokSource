package com.bytedance.caijing.sdk.infra.base.impl.container.annie_container.extension;

import X.C0WN4;
import X.C1237220iBx;
import X.C779690UbU;
import X.InterfaceC1520660pZ7;
import X.InterfaceC1520760pZH;
import android.net.Uri;
import android.webkit.ValueCallback;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import com.GlobalProxyLancet;
import com.android.ttcjpaysdk.base.ktextension.ICJTag;
import com.android.ttcjpaysdk.base.ktextension.ICJTagKt;
import com.android.ttcjpaysdk.base.ktextension.KtSafeMethodExtensionKt;
import com.android.ttcjpaysdk.ktextension.CJSchemaExtensionKt;
import com.bytedance.android.anniex.base.container.IContainer;
import com.bytedance.caijing.sdk.infra.base.api.container.ContainerService;
import com.bytedance.caijing.sdk.infra.base.api.container.IHostBulletHelper;
import com.bytedance.caijing.sdk.infra.base.api.container.IHostContainerInfo;
import com.bytedance.caijing.sdk.infra.base.api.container.annieXCard.context.ICJCardDefaultContext;
import com.bytedance.caijing.sdk.infra.base.api.container.dependency.ICJContextProvider;
import com.bytedance.caijing.sdk.infra.base.api.container.event.CJEvent;
import com.bytedance.caijing.sdk.infra.base.api.container.openplatform.ICJBidJSBBlock;
import com.bytedance.caijing.sdk.infra.base.api.env.CJHostService;
import com.bytedance.caijing.sdk.infra.base.api.plugin.PluginService;
import com.bytedance.caijing.sdk.infra.base.api.plugin.gecko.IPluginGecko;
import com.bytedance.caijing.sdk.infra.base.api.plugin.settings.IPluginSettingsService;
import com.bytedance.caijing.sdk.infra.base.core.di.CJServiceManager;
import com.bytedance.caijing.sdk.infra.base.core.di.CJServiceManagerKt;
import com.bytedance.caijing.sdk.infra.base.impl.container.annie_container.base.ICJPayAnnieExtension;
import com.bytedance.caijing.sdk.infra.base.impl.container.annie_container.util.TimeoutManager;
import com.bytedance.caijing.sdk.infra.base.impl.container.event.CJContainerEventCenter;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.BulletContext;
import com.bytedance.ies.bullet.core.IBulletLifeCycleV2;
import com.bytedance.ies.bullet.core.IBulletLoadLifeCycle;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.kit.web.CustomWebSettings;
import com.bytedance.ies.bullet.kit.web.IJavascriptInterfaceDelegate;
import com.bytedance.ies.bullet.kit.web.IWebSecureDelegate;
import com.bytedance.ies.bullet.kit.web.IWebViewLoadUrlInterceptorDelegate;
import com.bytedance.ies.bullet.kit.web.export.BaseWebJsBridgeConfig;
import com.bytedance.ies.bullet.kit.web.export.BulletWebChromeClient;
import com.bytedance.ies.bullet.kit.web.export.BulletWebViewClient;
import com.bytedance.ies.bullet.kit.web.jsbridge.IWebJsBridgeConfig;
import com.bytedance.ies.bullet.kit.web.service.BaseWebGlobalConfigService;
import com.bytedance.ies.bullet.kit.web.service.IWebGlobalConfigService;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.service.base.web.IWebResourceRequest;
import com.bytedance.ies.bullet.service.schema.ISchemaData;
import com.bytedance.ies.bullet.service.schema.ISchemaModel;
import com.bytedance.ies.bullet.service.sdk.param.BooleanParam;
import com.bytedance.ies.bullet.ui.common.BulletCardView;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.bytedance.ies.security.SecurityServiceImpl;
import com.bytedance.ies.web.jsbridge2.IBridgePermissionConfigurator;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.protocol.auth.AuthPriority;
import com.bytedance.sdk.xbridge.cn.protocol.auth.Authenticator;
import com.bytedance.sdk.xbridge.cn.protocol.entity.BaseBridgeCall;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.timon.bpea.hybrid.WebViewPageContextProvider;
import com.ss.android.ugc.aweme.bullet.experiments.HostLancetType;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.ALambdaS254S0300000_31;
import kotlin.jvm.internal.ALambdaS862S0100000_31;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class CJPayAnnieWebGlobalConfigService extends BaseWebGlobalConfigService implements ICJTag, ICJPayAnnieExtension {
    public final PluginService a;
    public final CJHostService b;

    static {
        new Companion(0);
    }

    @Override // com.android.ttcjpaysdk.base.ktextension.ICJTag
    public final String CJTag() {
        return "CJPayAnnieWebGlobalConfigService";
    }

    @Override // com.bytedance.ies.bullet.kit.web.service.BaseWebGlobalConfigService, com.bytedance.ies.bullet.kit.web.service.IWebGlobalConfigService
    public final boolean enableThirdPartyWebLogic() {
        return false;
    }

    public static final class Companion {
        public /* synthetic */ Companion(int i) {
            this();
        }

        public Companion() {
        }
    }

    @Override // com.bytedance.ies.bullet.kit.web.service.BaseWebGlobalConfigService, com.bytedance.ies.bullet.service.base.ICommonConfigService
    public final List<Class<? extends ISchemaModel>> getExtraModelType() {
        return super.getExtraModelType();
    }

    @Override // com.bytedance.ies.bullet.kit.web.service.BaseWebGlobalConfigService, com.bytedance.ies.bullet.service.base.ICommonConfigService
    public final Class<? extends ISchemaModel> getModelType() {
        return super.getModelType();
    }

    public CJPayAnnieWebGlobalConfigService() {
        CJServiceManager cJServiceManager = CJServiceManager.INSTANCE;
        this.a = (PluginService) cJServiceManager.getService(PluginService.class);
        this.b = (CJHostService) cJServiceManager.getService(CJHostService.class);
    }

    @Override // com.bytedance.ies.bullet.kit.web.service.BaseWebGlobalConfigService, com.bytedance.ies.bullet.kit.web.service.IWebGlobalConfigService
    public final CustomWebSettings createCustomSettings(ContextProviderFactory providerFactory) {
        Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
        return super.createCustomSettings(providerFactory);
    }

    @Override // com.bytedance.ies.bullet.kit.web.service.BaseWebGlobalConfigService, com.bytedance.ies.bullet.kit.web.service.IWebGlobalConfigService
    public final IJavascriptInterfaceDelegate createJavascriptInterfaceDelegate(ContextProviderFactory providerFactory) {
        Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
        return super.createJavascriptInterfaceDelegate(providerFactory);
    }

    @Override // com.bytedance.ies.bullet.kit.web.service.BaseWebGlobalConfigService, com.bytedance.ies.bullet.core.kit.service.IBulletGlobalConfigService
    public final IBulletLoadLifeCycle createKitViewLifecycleDelegate(ContextProviderFactory providerFactory) {
        Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
        return new IBulletLifeCycleV2.Base(providerFactory) { // from class: com.bytedance.caijing.sdk.infra.base.impl.container.annie_container.extension.CJPayAnnieWebGlobalConfigService.createKitViewLifecycleDelegate.1
            public boolean a = true;
            public final Function1<JSONObject, Unit> b;
            public final /* synthetic */ ContextProviderFactory d;

            @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLifeCycle
            public final void onClose() {
                super.onClose();
                IHostContainerInfo iHostContainerInfo = (IHostContainerInfo) CJServiceManagerKt.getCJService(IHostContainerInfo.class);
                if (iHostContainerInfo != null) {
                    iHostContainerInfo.unregisterSpecificEventListener("TTWebViewSslError", this.b);
                }
            }

            @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLifeCycle
            public final void onOpen() {
                super.onOpen();
                IHostContainerInfo iHostContainerInfo = (IHostContainerInfo) CJServiceManagerKt.getCJService(IHostContainerInfo.class);
                if (iHostContainerInfo != null) {
                    iHostContainerInfo.registerSpecificEventListener("TTWebViewSslError", this.b);
                }
            }

            public final void LJJIIZI(IKitViewService iKitViewService) {
                if (iKitViewService != null) {
                    iKitViewService.sendEvent("ttcjpay.invisible", null);
                }
                CJContainerEventCenter cJContainerEventCenter = CJContainerEventCenter.LIZ;
                JSONObject jSONObject = new JSONObject();
                CJPayAnnieWebGlobalConfigService cJPayAnnieWebGlobalConfigService = CJPayAnnieWebGlobalConfigService.this;
                ContextProviderFactory contextProviderFactory = this.d;
                cJPayAnnieWebGlobalConfigService.getClass();
                for (Map.Entry<String, Object> entry : ICJPayAnnieExtension.DefaultImpls.LIZIZ(cJPayAnnieWebGlobalConfigService, contextProviderFactory, null).entrySet()) {
                    KtSafeMethodExtensionKt.safePut(jSONObject, entry.getKey(), entry.getValue());
                }
                cJContainerEventCenter.publishEvent(new CJEvent("ttcjpay.invisible", jSONObject, System.currentTimeMillis()));
            }

            {
                this.d = providerFactory;
                this.b = new ALambdaS254S0300000_31(this, CJPayAnnieWebGlobalConfigService.this, providerFactory, 2);
            }

            @Override // com.bytedance.ies.bullet.core.IBulletLifeCycleV2.Base, com.bytedance.ies.bullet.core.IBulletLifeCycleV2
            public final void onEnterBackground(Uri uri, IKitViewService iKitViewService) {
                BulletContext bulletContext;
                if (C0WN4.LIZ()) {
                    LJJIIZI(iKitViewService);
                    return;
                }
                if (iKitViewService == null) {
                    bulletContext = null;
                } else {
                    try {
                        bulletContext = (BulletContext) iKitViewService.getContext().getDependency(BulletContext.class);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.cai.sd.inf1.ba.im.con.ann10.ext1.CJPayAnnieWebGlobalConfigService$createKitViewLifecycleDelegate$1", "com_bytedance_caijing_sdk_infra_base_impl_container_annie_container_extension_CJPayAnnieWebGlobalConfigService$createKitViewLifecycleDelegate$1_com_ss_android_ugc_aweme_security_web_WebviewLancet_onEnterBackground", "java/lang/Throwable", ProfileManager.VERSION);
                    }
                }
                SecurityServiceImpl.LJIIIIZZ().LIZJ();
                C1237220iBx.LIZ.LIZIZ(uri, "bullet_hide", bulletContext);
                LJJIIZI(iKitViewService);
            }

            @Override // com.bytedance.ies.bullet.core.IBulletLifeCycleV2.Base, com.bytedance.ies.bullet.core.IBulletLifeCycleV2
            public final void onEnterForeground(Uri uri, IKitViewService iKitViewService) {
                BulletContext bulletContext;
                if (C0WN4.LIZ()) {
                    LJJIJ(uri, iKitViewService);
                    return;
                }
                if (iKitViewService == null) {
                    bulletContext = null;
                } else {
                    try {
                        bulletContext = (BulletContext) iKitViewService.getContext().getDependency(BulletContext.class);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.cai.sd.inf1.ba.im.con.ann10.ext1.CJPayAnnieWebGlobalConfigService$createKitViewLifecycleDelegate$1", "com_bytedance_caijing_sdk_infra_base_impl_container_annie_container_extension_CJPayAnnieWebGlobalConfigService$createKitViewLifecycleDelegate$1_com_ss_android_ugc_aweme_security_web_WebviewLancet_onEnterForeground", "java/lang/Throwable", ProfileManager.VERSION);
                    }
                }
                SecurityServiceImpl.LJIIIIZZ().LIZJ();
                C1237220iBx.LIZ.LIZIZ(uri, "bullet_show", bulletContext);
                LJJIJ(uri, iKitViewService);
            }

            public final void LJJIJ(Uri uri, IKitViewService iKitViewService) {
                String queryParameter;
                CJContainerEventCenter cJContainerEventCenter = CJContainerEventCenter.LIZ;
                JSONObject jSONObject = new JSONObject();
                CJPayAnnieWebGlobalConfigService cJPayAnnieWebGlobalConfigService = CJPayAnnieWebGlobalConfigService.this;
                ContextProviderFactory contextProviderFactory = this.d;
                if (uri == null || (queryParameter = uri.getQueryParameter("url")) == null) {
                    queryParameter = "";
                }
                KtSafeMethodExtensionKt.safePut(jSONObject, "url", queryParameter);
                KtSafeMethodExtensionKt.safePut(jSONObject, "isFirstAppear", KtSafeMethodExtensionKt.tf(this.a, ProfileManager.VERSION, "0"));
                cJPayAnnieWebGlobalConfigService.getClass();
                for (Map.Entry<String, Object> entry : ICJPayAnnieExtension.DefaultImpls.LIZIZ(cJPayAnnieWebGlobalConfigService, contextProviderFactory, null).entrySet()) {
                    KtSafeMethodExtensionKt.safePut(jSONObject, entry.getKey(), entry.getValue());
                }
                cJContainerEventCenter.publishEvent(new CJEvent("ttcjpay.visible", jSONObject, System.currentTimeMillis()));
                if (this.a) {
                    this.a = false;
                } else {
                    if (iKitViewService == null) {
                        return;
                    }
                    iKitViewService.sendEvent("ttcjpay.visible", null);
                }
            }
        };
    }

    @Override // com.bytedance.ies.bullet.kit.web.service.BaseWebGlobalConfigService, com.bytedance.ies.bullet.kit.web.service.IWebGlobalConfigService
    public final BulletWebChromeClient createWebChromeClientDelegate(final ContextProviderFactory providerFactory) {
        Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
        return new BulletWebChromeClient() { // from class: com.bytedance.caijing.sdk.infra.base.impl.container.annie_container.extension.CJPayAnnieWebGlobalConfigService.createWebChromeClientDelegate.1
            @Override // android.webkit.WebChromeClient
            public final void onReceivedTitle(WebView webView, String str) {
                ISchemaData schemaData;
                Boolean value;
                super.onReceivedTitle(webView, str);
                BulletContext bulletContext = (BulletContext) providerFactory.provideInstance(BulletContext.class);
                if (bulletContext != null && (schemaData = bulletContext.getSchemaData()) != null && (value = new BooleanParam(schemaData, "broadcast_dom_content_loaded", null).getValue()) != null && value.booleanValue() && webView != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_security_web_WebviewLancet_loadUrl_com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_loadUrl_com_ss_android_ugc_aweme_lancet_H5UrlCheckLancet_loadUrl_com_bytedance_ies_security_lancet_web_WebViewLancet_loadUrl_com_bytedance_ies_security_lancet_web_SecLinkLancet_loadUrl(webView, "javascript:window.addEventListener('DOMContentLoaded', function() { if (window.CJJSInterface && window.CJJSInterface.onCJEvent) { window.CJJSInterface.onCJEvent('cjevent://cj_DOMContentLoaded?time=' + new Date().getTime());}})");
                }
            }
        };
    }

    @Override // com.bytedance.ies.bullet.kit.web.service.BaseWebGlobalConfigService, com.bytedance.ies.bullet.kit.web.service.IWebGlobalConfigService
    public final IWebSecureDelegate createWebSecureDelegate(ContextProviderFactory providerFactory) {
        Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
        return super.createWebSecureDelegate(providerFactory);
    }

    @Override // com.bytedance.ies.bullet.kit.web.service.BaseWebGlobalConfigService, com.bytedance.ies.bullet.kit.web.service.IWebGlobalConfigService
    public final BulletWebViewClient createWebViewClientDelegate(ContextProviderFactory providerFactory) {
        Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
        return new BulletWebViewClient(this, providerFactory) { // from class: com.bytedance.caijing.sdk.infra.base.impl.container.annie_container.extension.CJPayAnnieWebGlobalConfigService.createWebViewClientDelegate.1
            public final boolean b;
            public final boolean c;
            public final boolean d;
            public final /* synthetic */ ContextProviderFactory e;
            public final /* synthetic */ CJPayAnnieWebGlobalConfigService f;

            @Override // android.webkit.WebViewClient
            public final void onPageFinished(WebView webView, final String str) {
                ISchemaData schemaData;
                Boolean value;
                if (C0WN4.LIZIZ(webView, HostLancetType.WebViewClientLancet)) {
                    super.onPageFinished(webView, str);
                } else {
                    WebViewPageContextProvider.INSTANCE.getAndAddPageContainer(webView).loadNewUrl(str);
                    super.onPageFinished(webView, str);
                }
                BulletContext bulletContext = (BulletContext) this.e.provideInstance(BulletContext.class);
                if (bulletContext != null && (schemaData = bulletContext.getSchemaData()) != null && (value = new BooleanParam(schemaData, "broadcast_webview_performance", null).getValue()) != null && value.booleanValue()) {
                    final CJPayAnnieWebGlobalConfigService cJPayAnnieWebGlobalConfigService = this.f;
                    final ContextProviderFactory contextProviderFactory = this.e;
                    if (webView != null) {
                        webView.evaluateJavascript("(function() {var performance = window.performance;var timing = performance.timing;var resources = performance.getEntriesByType('resource');var data = {'timing': timing,'resources': resources.map(function(resource) {return {'name': resource.name,'type': resource.initiatorType,'duration': resource.duration,'responseEnd': resource.responseEnd};})};return JSON.stringify(data);})()", new ValueCallback(this) { // from class: com.bytedance.caijing.sdk.infra.base.impl.container.annie_container.extension.CJPayAnnieWebGlobalConfigService$createWebViewClientDelegate$1$onPageFinished$2$1
                            @Override // android.webkit.ValueCallback
                            public final void onReceiveValue(Object obj) {
                                String str2;
                                String str3 = (String) obj;
                                CJPayAnnieWebGlobalConfigService cJPayAnnieWebGlobalConfigService2 = cJPayAnnieWebGlobalConfigService;
                                String str4 = str;
                                ContextProviderFactory contextProviderFactory2 = contextProviderFactory;
                                try {
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("cj_performance: ");
                                    if (str3 == null) {
                                        str2 = "";
                                    } else {
                                        str2 = str3;
                                    }
                                    sb.append(str2);
                                    ICJTagKt.i(cJPayAnnieWebGlobalConfigService2, StringBuilderCache.release(sb));
                                    JSONObject jSONObject = new JSONObject();
                                    KtSafeMethodExtensionKt.safePut(jSONObject, "url", str4);
                                    KtSafeMethodExtensionKt.safePut(jSONObject, "event_name", "cj_performance");
                                    if (str3 == null) {
                                        str3 = "";
                                    }
                                    KtSafeMethodExtensionKt.safePut(jSONObject, "performance", str3);
                                    cJPayAnnieWebGlobalConfigService2.getClass();
                                    for (Map.Entry<String, Object> entry : ICJPayAnnieExtension.DefaultImpls.LIZIZ(cJPayAnnieWebGlobalConfigService2, contextProviderFactory2, null).entrySet()) {
                                        KtSafeMethodExtensionKt.safePut(jSONObject, entry.getKey(), entry.getValue());
                                    }
                                    CJContainerEventCenter.LIZ.publishEvent(new CJEvent("cjpay_webview_performance_event", jSONObject, System.currentTimeMillis()));
                                    Result.m1866constructorimpl(Unit.INSTANCE);
                                } catch (Throwable th) {
                                    CatcherTrace.reportThrowable(th, "c.b.cai.sd.inf1.ba.im.con.ann10.ext1.CJPayAnnieWebGlobalConfigService$createWebViewClientDelegate$1$onPageFinished$2$1", "orec1va", "java/lang/Throwable", ProfileManager.VERSION);
                                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                                }
                            }
                        });
                    }
                }
            }

            {
                Boolean value;
                boolean zBooleanValue;
                boolean zBooleanValue2;
                ISchemaData schemaData;
                Boolean value2;
                ISchemaData schemaData2;
                Boolean value3;
                String shema;
                String queryParameter;
                String shema2;
                String queryParameter2;
                ISchemaData schemaData3;
                this.e = providerFactory;
                this.f = this;
                BulletContext bulletContext = (BulletContext) providerFactory.provideInstance(BulletContext.class);
                if (bulletContext != null && (schemaData3 = bulletContext.getSchemaData()) != null) {
                    value = new BooleanParam(schemaData3, "bank_sign", null).getValue();
                } else {
                    value = null;
                }
                boolean zBooleanValue3 = false;
                if (value != null) {
                    zBooleanValue = value.booleanValue();
                } else {
                    zBooleanValue = false;
                }
                this.b = zBooleanValue;
                ICJCardDefaultContext iCJCardDefaultContext = (ICJCardDefaultContext) providerFactory.provideInstance(ICJCardDefaultContext.class);
                if (iCJCardDefaultContext != null && (shema2 = iCJCardDefaultContext.getShema()) != null && (queryParameter2 = CJSchemaExtensionKt.getQueryParameter(shema2, "use_cj_res_prefetch")) != null) {
                    zBooleanValue2 = Intrinsics.areEqual(queryParameter2, ProfileManager.VERSION);
                } else {
                    BulletContext bulletContext2 = (BulletContext) providerFactory.provideInstance(BulletContext.class);
                    if (bulletContext2 != null && (schemaData = bulletContext2.getSchemaData()) != null && (value2 = new BooleanParam(schemaData, "use_cj_res_prefetch", null).getValue()) != null) {
                        zBooleanValue2 = value2.booleanValue();
                    } else {
                        zBooleanValue2 = false;
                    }
                }
                this.c = zBooleanValue2;
                ICJCardDefaultContext iCJCardDefaultContext2 = (ICJCardDefaultContext) providerFactory.provideInstance(ICJCardDefaultContext.class);
                if (iCJCardDefaultContext2 != null && (shema = iCJCardDefaultContext2.getShema()) != null && (queryParameter = CJSchemaExtensionKt.getQueryParameter(shema, "use_cj_custom_gecko")) != null) {
                    zBooleanValue3 = Intrinsics.areEqual(queryParameter, ProfileManager.VERSION);
                } else {
                    BulletContext bulletContext3 = (BulletContext) providerFactory.provideInstance(BulletContext.class);
                    if (bulletContext3 != null && (schemaData2 = bulletContext3.getSchemaData()) != null && (value3 = new BooleanParam(schemaData2, "use_cj_custom_gecko", null).getValue()) != null) {
                        zBooleanValue3 = value3.booleanValue();
                    }
                }
                this.d = zBooleanValue3;
            }

            @Override // com.bytedance.ies.bullet.service.base.web.WebViewClientDelegate
            public final WebResourceResponse shouldInterceptRequest(WebView webView, IWebResourceRequest iWebResourceRequest) {
                Uri url;
                WebResourceResponse xPayPrefetchResWebResourceResponse;
                Uri url2;
                String string;
                Uri url3;
                CJPayAnnieWebGlobalConfigService cJPayAnnieWebGlobalConfigService = this.f;
                try {
                    Uri url4 = null;
                    Uri url5 = null;
                    string = null;
                    String string2 = null;
                    if (this.b || this.c) {
                        if (iWebResourceRequest == null) {
                            url = null;
                        } else {
                            url = iWebResourceRequest.getUrl();
                        }
                        ICJTagKt.i(cJPayAnnieWebGlobalConfigService, "getXPayPrefetchResWebResourceResponse, url: " + url);
                        ContainerService containerService = (ContainerService) CJServiceManagerKt.getCJService(ContainerService.class);
                        if (containerService != null && (xPayPrefetchResWebResourceResponse = containerService.getXPayPrefetchResWebResourceResponse(String.valueOf(url))) != null) {
                            StringBuilder sb = new StringBuilder("hit prefetch res success, url: ");
                            if (iWebResourceRequest != null) {
                                url4 = iWebResourceRequest.getUrl();
                            }
                            sb.append(url4);
                            ICJTagKt.i(cJPayAnnieWebGlobalConfigService, sb.toString());
                            return xPayPrefetchResWebResourceResponse;
                        }
                    }
                    if (this.d) {
                        ICJTagKt.i(cJPayAnnieWebGlobalConfigService, "loadCustomRes");
                        IPluginGecko iPluginGecko = (IPluginGecko) CJServiceManagerKt.getCJService(IPluginGecko.class);
                        if (iPluginGecko != null) {
                            if (iWebResourceRequest == null || (url3 = iWebResourceRequest.getUrl()) == null) {
                                string = null;
                            } else {
                                string = url3.toString();
                            }
                            WebResourceResponse webResourceResponseLoadCustomRes = iPluginGecko.loadCustomRes(string);
                            if (webResourceResponseLoadCustomRes != null) {
                                StringBuilder sb2 = new StringBuilder("hit GECKO res success, url: ");
                                if (iWebResourceRequest != null) {
                                    url5 = iWebResourceRequest.getUrl();
                                }
                                sb2.append(url5);
                                ICJTagKt.i(cJPayAnnieWebGlobalConfigService, sb2.toString());
                                return webResourceResponseLoadCustomRes;
                            }
                        }
                    }
                    StringBuilder sb3 = new StringBuilder("shouldInterceptRequest: url: ");
                    if (iWebResourceRequest != null && (url2 = iWebResourceRequest.getUrl()) != null) {
                        string2 = url2.toString();
                    }
                    sb3.append(string2);
                    ICJTagKt.i(cJPayAnnieWebGlobalConfigService, sb3.toString());
                    Result.m1866constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.cai.sd.inf1.ba.im.con.ann10.ext1.CJPayAnnieWebGlobalConfigService$createWebViewClientDelegate$1", "shointre", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
                return super.shouldInterceptRequest(webView, iWebResourceRequest);
            }

            @Override // com.bytedance.ies.bullet.service.base.web.WebViewClientDelegate
            public final boolean shouldOverrideUrlLoading(WebView webView, IWebResourceRequest iWebResourceRequest) {
                String queryParameter;
                boolean zBooleanValue;
                TimeoutManager timeoutManager;
                ISchemaData schemaData;
                Uri originUrl;
                String queryParameter2;
                String string;
                Uri url;
                Uri url2;
                Uri url3;
                String string2;
                Boolean boolValueOf;
                ISchemaData schemaData2;
                Uri originUrl2;
                BulletContext bulletContext = (BulletContext) this.e.provideInstance(BulletContext.class);
                String string3 = null;
                if (bulletContext != null && (schemaData2 = bulletContext.getSchemaData()) != null && (originUrl2 = schemaData2.getOriginUrl()) != null) {
                    queryParameter = originUrl2.getQueryParameter("return_url");
                } else {
                    queryParameter = null;
                }
                String str = "";
                if (queryParameter == null) {
                    queryParameter = "";
                }
                if (iWebResourceRequest != null && (url3 = iWebResourceRequest.getUrl()) != null && (string2 = url3.toString()) != null && (boolValueOf = Boolean.valueOf(StringsKt__StringsJVMKt.startsWith$default(string2, "https://onekeysigncard/cardbind/quickbind/notify", false, 2, null))) != null) {
                    zBooleanValue = boolValueOf.booleanValue();
                } else {
                    zBooleanValue = false;
                }
                if (!zBooleanValue) {
                    if (iWebResourceRequest != null && (url2 = iWebResourceRequest.getUrl()) != null) {
                        string = url2.toString();
                    } else {
                        string = null;
                    }
                    if (!Intrinsics.areEqual(string, queryParameter) || !(!StringsKt__StringsKt.isBlank(queryParameter))) {
                        IHostContainerInfo iHostContainerInfo = (IHostContainerInfo) CJServiceManager.INSTANCE.getService(IHostContainerInfo.class);
                        if (iHostContainerInfo != null) {
                            if (iWebResourceRequest != null && (url = iWebResourceRequest.getUrl()) != null) {
                                string3 = url.toString();
                            }
                            Boolean boolValueOf2 = Boolean.valueOf(iHostContainerInfo.shouldOverrideUrlLoading(webView, string3, new ALambdaS862S0100000_31(this.e, 77)));
                            if (boolValueOf2 != null && boolValueOf2.booleanValue()) {
                                return true;
                            }
                        }
                        return super.shouldOverrideUrlLoading(webView, iWebResourceRequest);
                    }
                }
                CJContainerEventCenter cJContainerEventCenter = CJContainerEventCenter.LIZ;
                JSONObject jSONObject = new JSONObject();
                CJPayAnnieWebGlobalConfigService cJPayAnnieWebGlobalConfigService = this.f;
                ContextProviderFactory contextProviderFactory = this.e;
                KtSafeMethodExtensionKt.safePut(jSONObject, "event_name", "cj_intercept_return_url_success");
                cJPayAnnieWebGlobalConfigService.getClass();
                for (Map.Entry<String, Object> entry : ICJPayAnnieExtension.DefaultImpls.LIZIZ(cJPayAnnieWebGlobalConfigService, contextProviderFactory, null).entrySet()) {
                    KtSafeMethodExtensionKt.safePut(jSONObject, entry.getKey(), entry.getValue());
                }
                cJContainerEventCenter.publishEvent(new CJEvent("cjpay_event_native2fe", jSONObject, System.currentTimeMillis()));
                BulletContext bulletContext2 = (BulletContext) this.e.provideInstance(BulletContext.class);
                if (bulletContext2 != null && (schemaData = bulletContext2.getSchemaData()) != null && (originUrl = schemaData.getOriginUrl()) != null && (queryParameter2 = originUrl.getQueryParameter("cj_session_id")) != null) {
                    str = queryParameter2;
                }
                TimeoutManager.l.getClass();
                Map map = (Map) TimeoutManager.Companion.LIZ().get(1);
                if (map != null && (timeoutManager = (TimeoutManager) map.get(str)) != null) {
                    timeoutManager.LIZLLL();
                }
                return true;
            }
        };
    }

    @Override // com.bytedance.ies.bullet.kit.web.service.BaseWebGlobalConfigService, com.bytedance.ies.bullet.kit.web.service.IWebGlobalConfigService
    public final IWebViewLoadUrlInterceptorDelegate createWebViewLoadUrlInterceptorDelegate(ContextProviderFactory providerFactory) {
        Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
        return new IWebViewLoadUrlInterceptorDelegate() { // from class: com.bytedance.caijing.sdk.infra.base.impl.container.annie_container.extension.CJPayAnnieWebGlobalConfigService.createWebViewLoadUrlInterceptorDelegate.1
            @Override // com.bytedance.ies.bullet.kit.web.IWebViewLoadUrlInterceptorDelegate
            public final Function4<WebView, String, Map<String, String>, Function2<? super String, ? super Map<String, String>, Unit>, Unit> provideWebViewLoadUrlInterceptor() {
                return (CJPayAnnieWebGlobalConfigService$createWebViewLoadUrlInterceptorDelegate$1$provideWebViewLoadUrlInterceptor$1) new Function4<WebView, String, Map<String, String>, Function2<? super String, ? super Map<String, String>, ? extends Unit>, Unit>() { // from class: com.bytedance.caijing.sdk.infra.base.impl.container.annie_container.extension.CJPayAnnieWebGlobalConfigService$createWebViewLoadUrlInterceptorDelegate$1$provideWebViewLoadUrlInterceptor$1
                    @Override // kotlin.jvm.functions.Function4
                    public /* bridge */ /* synthetic */ Unit invoke(WebView webView, String str, Map<String, String> map, Function2<? super String, ? super Map<String, String>, ? extends Unit> function2) {
                        String str2 = str;
                        Map<String, String> map2 = map;
                        Function2<? super String, ? super Map<String, String>, ? extends Unit> resolve = function2;
                        Intrinsics.checkNotNullParameter(webView, "<this>");
                        Intrinsics.checkNotNullParameter(resolve, "resolve");
                        if (str2 == null) {
                            str2 = null;
                        }
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        CJPayEnvHelper.LIZ.getClass();
                        linkedHashMap.putAll(CJPayEnvHelper.LIZ());
                        if (map2 != null) {
                            linkedHashMap.putAll(map2);
                        }
                        resolve.invoke(str2, linkedHashMap);
                        return Unit.INSTANCE;
                    }
                };
            }
        };
    }

    @Override // com.bytedance.ies.bullet.kit.web.service.BaseWebGlobalConfigService, com.bytedance.ies.bullet.kit.web.service.IWebGlobalConfigService
    public final IWebJsBridgeConfig provideWebJsBridgeConfig(ContextProviderFactory providerFactory) {
        Boolean boolValueOf;
        Object defaultWebGlobalConfigService;
        IWebGlobalConfigService iWebGlobalConfigService;
        IHostBulletHelper bulletHelper;
        Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
        IPluginSettingsService iPluginSettingsService = (IPluginSettingsService) CJServiceManagerKt.getCJService(IPluginSettingsService.class);
        final IWebJsBridgeConfig iWebJsBridgeConfigProvideWebJsBridgeConfig = null;
        if (iPluginSettingsService != null && (boolValueOf = Boolean.valueOf(iPluginSettingsService.enableDefaultWebGlobalConfig())) != null && boolValueOf.booleanValue()) {
            IHostContainerInfo iHostContainerInfo = (IHostContainerInfo) CJServiceManagerKt.getCJService(IHostContainerInfo.class);
            if (iHostContainerInfo != null && (bulletHelper = iHostContainerInfo.getBulletHelper()) != null) {
                defaultWebGlobalConfigService = bulletHelper.getDefaultWebGlobalConfigService();
            } else {
                defaultWebGlobalConfigService = null;
            }
            if ((defaultWebGlobalConfigService instanceof IWebGlobalConfigService) && (iWebGlobalConfigService = (IWebGlobalConfigService) defaultWebGlobalConfigService) != null) {
                iWebJsBridgeConfigProvideWebJsBridgeConfig = iWebGlobalConfigService.provideWebJsBridgeConfig(providerFactory);
            }
            return new BaseWebJsBridgeConfig() { // from class: com.bytedance.caijing.sdk.infra.base.impl.container.annie_container.extension.CJPayAnnieWebGlobalConfigService.provideWebJsBridgeConfig.1
                @Override // com.bytedance.ies.bullet.kit.web.export.BaseWebJsBridgeConfig, com.bytedance.ies.bullet.kit.web.jsbridge.IWebJsBridgeConfig
                public final InterfaceC1520760pZH getShouldBlockJsbCallListener() {
                    final CJPayAnnieWebGlobalConfigService cJPayAnnieWebGlobalConfigService = this;
                    return new InterfaceC1520760pZH() { // from class: com.bytedance.caijing.sdk.infra.base.impl.container.annie_container.extension.CJPayAnnieWebGlobalConfigService$provideWebJsBridgeConfig$1$getShouldBlockJsbCallListener$1
                        @Override // X.InterfaceC1520760pZH
                        public final void name() {
                        }

                        @Override // X.InterfaceC1520760pZH
                        public final C779690UbU LIZ(BaseBridgeCall<?> call, IDLXBridgeMethod method, ContextProviderFactory providerFactory2) {
                            ContextProviderFactory providerFactory3;
                            Intrinsics.checkNotNullParameter(call, "call");
                            Intrinsics.checkNotNullParameter(method, "method");
                            Intrinsics.checkNotNullParameter(providerFactory2, "providerFactory");
                            cJPayAnnieWebGlobalConfigService.getClass();
                            ICJBidJSBBlock iCJBidJSBBlock = (ICJBidJSBBlock) CJServiceManagerKt.getOrNull(ICJBidJSBBlock.class);
                            ICJContextProvider iCJContextProvider = (ICJContextProvider) providerFactory2.provideInstance(ICJContextProvider.class);
                            if (iCJContextProvider == null) {
                                BulletCardView bulletCardView = (BulletCardView) providerFactory2.provideInstance(BulletContainerView.class);
                                if (bulletCardView != null && (providerFactory3 = bulletCardView.getProviderFactory()) != null) {
                                    iCJContextProvider = (ICJContextProvider) providerFactory3.provideInstance(ICJContextProvider.class);
                                } else {
                                    iCJContextProvider = null;
                                }
                            }
                            if (iCJBidJSBBlock != null && iCJBidJSBBlock.shouldBlock(call.getMethodName(), call.LIZLLL(), iCJContextProvider)) {
                                ICJBidJSBBlock.BlockJsbInvokeResult blockJsbInvokeResultIsBlock = iCJBidJSBBlock.isBlock(call.getMethodName(), call.LIZLLL(), iCJContextProvider);
                                return new C779690UbU(blockJsbInvokeResultIsBlock.getShouldBlock(), blockJsbInvokeResultIsBlock.getMsg());
                            }
                            return new C779690UbU(false, "");
                        }
                    };
                }

                @Override // com.bytedance.ies.bullet.kit.web.export.BaseWebJsBridgeConfig, com.bytedance.ies.bullet.kit.web.jsbridge.IWebJsBridgeConfig
                public final Map<Authenticator, AuthPriority> addCustomAuthenticator() {
                    IWebJsBridgeConfig iWebJsBridgeConfig = iWebJsBridgeConfigProvideWebJsBridgeConfig;
                    if (iWebJsBridgeConfig != null) {
                        return iWebJsBridgeConfig.addCustomAuthenticator();
                    }
                    return null;
                }

                @Override // com.bytedance.ies.bullet.kit.web.export.BaseWebJsBridgeConfig, com.bytedance.ies.bullet.kit.web.jsbridge.IWebJsBridgeConfig
                public final String bridgeScheme() {
                    IWebJsBridgeConfig iWebJsBridgeConfig = iWebJsBridgeConfigProvideWebJsBridgeConfig;
                    if (iWebJsBridgeConfig != null) {
                        return iWebJsBridgeConfig.bridgeScheme();
                    }
                    return null;
                }

                @Override // com.bytedance.ies.bullet.kit.web.export.BaseWebJsBridgeConfig, com.bytedance.ies.bullet.kit.web.jsbridge.IWebJsBridgeConfig
                public final List<String> getIgnoreGeckoSafeHost() {
                    IWebJsBridgeConfig iWebJsBridgeConfig = iWebJsBridgeConfigProvideWebJsBridgeConfig;
                    if (iWebJsBridgeConfig != null) {
                        return iWebJsBridgeConfig.getIgnoreGeckoSafeHost();
                    }
                    return null;
                }

                @Override // com.bytedance.ies.bullet.kit.web.export.BaseWebJsBridgeConfig, com.bytedance.ies.bullet.kit.web.jsbridge.IWebJsBridgeConfig
                public final List<String> getProtectedFunc() {
                    IWebJsBridgeConfig iWebJsBridgeConfig = iWebJsBridgeConfigProvideWebJsBridgeConfig;
                    if (iWebJsBridgeConfig != null) {
                        return iWebJsBridgeConfig.getProtectedFunc();
                    }
                    return null;
                }

                @Override // com.bytedance.ies.bullet.kit.web.export.BaseWebJsBridgeConfig, com.bytedance.ies.bullet.kit.web.jsbridge.IWebJsBridgeConfig
                public final List<String> getPublicFunc() {
                    IWebJsBridgeConfig iWebJsBridgeConfig = iWebJsBridgeConfigProvideWebJsBridgeConfig;
                    if (iWebJsBridgeConfig != null) {
                        return iWebJsBridgeConfig.getPublicFunc();
                    }
                    return null;
                }

                @Override // com.bytedance.ies.bullet.kit.web.export.BaseWebJsBridgeConfig, com.bytedance.ies.bullet.kit.web.jsbridge.IWebJsBridgeConfig
                public final List<String> getSafeHost() {
                    IWebJsBridgeConfig iWebJsBridgeConfig = iWebJsBridgeConfigProvideWebJsBridgeConfig;
                    if (iWebJsBridgeConfig != null) {
                        return iWebJsBridgeConfig.getSafeHost();
                    }
                    return null;
                }

                @Override // com.bytedance.ies.bullet.kit.web.export.BaseWebJsBridgeConfig, com.bytedance.ies.bullet.kit.web.jsbridge.IWebJsBridgeConfig
                public final Boolean jsBridgeDebug() {
                    IWebJsBridgeConfig iWebJsBridgeConfig = iWebJsBridgeConfigProvideWebJsBridgeConfig;
                    if (iWebJsBridgeConfig != null) {
                        return iWebJsBridgeConfig.jsBridgeDebug();
                    }
                    return null;
                }

                @Override // com.bytedance.ies.bullet.kit.web.export.BaseWebJsBridgeConfig, com.bytedance.ies.bullet.kit.web.jsbridge.IWebJsBridgeConfig
                public final String jsObjectName() {
                    IWebJsBridgeConfig iWebJsBridgeConfig = iWebJsBridgeConfigProvideWebJsBridgeConfig;
                    if (iWebJsBridgeConfig != null) {
                        return iWebJsBridgeConfig.jsObjectName();
                    }
                    return null;
                }

                @Override // com.bytedance.ies.bullet.kit.web.export.BaseWebJsBridgeConfig, com.bytedance.ies.bullet.kit.web.jsbridge.IWebJsBridgeConfig
                public final InterfaceC1520660pZ7 openJsbPermissionValidator() {
                    IWebJsBridgeConfig iWebJsBridgeConfig = iWebJsBridgeConfigProvideWebJsBridgeConfig;
                    if (iWebJsBridgeConfig != null) {
                        return iWebJsBridgeConfig.openJsbPermissionValidator();
                    }
                    return null;
                }

                @Override // com.bytedance.ies.bullet.kit.web.export.BaseWebJsBridgeConfig, com.bytedance.ies.bullet.kit.web.jsbridge.IWebJsBridgeConfig
                public final IBridgePermissionConfigurator.PermissionCheckingListener permissionCheckingListener() {
                    IWebJsBridgeConfig iWebJsBridgeConfig = iWebJsBridgeConfigProvideWebJsBridgeConfig;
                    if (iWebJsBridgeConfig != null) {
                        return iWebJsBridgeConfig.permissionCheckingListener();
                    }
                    return null;
                }

                @Override // com.bytedance.ies.bullet.kit.web.export.BaseWebJsBridgeConfig, com.bytedance.ies.bullet.kit.web.jsbridge.IWebJsBridgeConfig
                public final Boolean disableAllPermissionCheck(String str) {
                    IWebJsBridgeConfig iWebJsBridgeConfig = iWebJsBridgeConfigProvideWebJsBridgeConfig;
                    if (iWebJsBridgeConfig != null) {
                        return iWebJsBridgeConfig.disableAllPermissionCheck(str);
                    }
                    return null;
                }
            };
        }
        return super.provideWebJsBridgeConfig(providerFactory);
    }

    @Override // com.bytedance.caijing.sdk.infra.base.impl.container.annie_container.base.ICJPayAnnieExtension
    public final String getCJSessionId(ContextProviderFactory contextProviderFactory, IContainer iContainer) {
        return ICJPayAnnieExtension.DefaultImpls.LIZ(this, contextProviderFactory, iContainer);
    }

    @Override // com.bytedance.caijing.sdk.infra.base.impl.container.annie_container.base.ICJPayAnnieExtension
    public final ISchemaData getSchemaData(ContextProviderFactory contextProviderFactory, IContainer iContainer) {
        return ICJPayAnnieExtension.DefaultImpls.LIZJ(contextProviderFactory, iContainer);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(19:0|2|(17:4|(1:6)|7|(1:9)(1:51)|10|(1:50)(1:18)|19|(1:49)(1:23)|24|(1:48)(1:28)|29|(1:(3:32|(1:36)|37)(1:39))(1:(3:41|(1:45)|46)(1:47))|38|130|54|(21:58|(1:60)(1:66)|61|(1:68)|69|(1:77)(1:73)|74|(1:79)|80|(1:84)|85|(1:87)(1:91)|88|(1:93)|94|(1:98)|99|(1:103)|104|(1:114)(1:112)|113)|(1:134)(3:(1:127)|128|129))(1:52)|53|7|(0)(0)|10|(2:12|50)(0)|19|(2:21|49)(0)|24|(2:26|48)(0)|29|(0)(0)|38|130|54|(5:56|58|(0)(0)|61|(4:63|68|69|(4:71|77|74|(4:76|79|80|(6:82|84|85|(0)(0)|88|(4:90|93|94|(4:96|98|99|(4:101|103|104|(3:106|114|113)(0))(0))(0))(0))(0))(0))(0))(0))|(2:118|133)(1:132)) */
    /* JADX WARN: Code restructure failed: missing block: B:115:0x0232, code lost:
    
        r5 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:116:0x0233, code lost:
    
        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r5, "c.b.cai.sd.inf1.ba.im.con.ann10.ext1.cjp8", "secjusag", "java/lang/Throwable", com.bytedance.common.profilesdk.ProfileManager.VERSION);
        kotlin.Result.m1866constructorimpl(kotlin.ResultKt.createFailure(r5));
     */
    /* JADX WARN: Removed duplicated region for block: B:103:0x01c0 A[Catch: all -> 0x0232, TryCatch #0 {all -> 0x0232, blocks: (B:54:0x00f1, B:56:0x00fb, B:58:0x0101, B:60:0x010b, B:61:0x010f, B:63:0x0119, B:65:0x011f, B:69:0x0133, B:71:0x013d, B:73:0x0143, B:74:0x0150, B:76:0x0169, B:80:0x0174, B:82:0x017a, B:85:0x0182, B:87:0x0188, B:88:0x018c, B:90:0x0192, B:94:0x019e, B:96:0x01a8, B:99:0x01b0, B:101:0x01b6, B:104:0x01c4, B:106:0x01de, B:108:0x01e4, B:110:0x01ee, B:113:0x01f6, B:103:0x01c0), top: B:130:0x00f1 }] */
    /* JADX WARN: Removed duplicated region for block: B:114:0x022f  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x010b A[Catch: all -> 0x0232, TryCatch #0 {all -> 0x0232, blocks: (B:54:0x00f1, B:56:0x00fb, B:58:0x0101, B:60:0x010b, B:61:0x010f, B:63:0x0119, B:65:0x011f, B:69:0x0133, B:71:0x013d, B:73:0x0143, B:74:0x0150, B:76:0x0169, B:80:0x0174, B:82:0x017a, B:85:0x0182, B:87:0x0188, B:88:0x018c, B:90:0x0192, B:94:0x019e, B:96:0x01a8, B:99:0x01b0, B:101:0x01b6, B:104:0x01c4, B:106:0x01de, B:108:0x01e4, B:110:0x01ee, B:113:0x01f6, B:103:0x01c0), top: B:130:0x00f1 }] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0180  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0188 A[Catch: all -> 0x0232, TryCatch #0 {all -> 0x0232, blocks: (B:54:0x00f1, B:56:0x00fb, B:58:0x0101, B:60:0x010b, B:61:0x010f, B:63:0x0119, B:65:0x011f, B:69:0x0133, B:71:0x013d, B:73:0x0143, B:74:0x0150, B:76:0x0169, B:80:0x0174, B:82:0x017a, B:85:0x0182, B:87:0x0188, B:88:0x018c, B:90:0x0192, B:94:0x019e, B:96:0x01a8, B:99:0x01b0, B:101:0x01b6, B:104:0x01c4, B:106:0x01de, B:108:0x01e4, B:110:0x01ee, B:113:0x01f6, B:103:0x01c0), top: B:130:0x00f1 }] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0197  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x01ae  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x003d  */
    @Override // com.bytedance.ies.bullet.kit.web.service.BaseWebGlobalConfigService, com.bytedance.ies.bullet.kit.web.service.IWebGlobalConfigService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void applySettings(android.webkit.WebSettings r35, android.webkit.WebView r36, com.bytedance.ies.bullet.core.model.context.ContextProviderFactory r37) {
        /*
            Method dump skipped, instructions count: 628
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.caijing.sdk.infra.base.impl.container.annie_container.extension.CJPayAnnieWebGlobalConfigService.applySettings(android.webkit.WebSettings, android.webkit.WebView, com.bytedance.ies.bullet.core.model.context.ContextProviderFactory):void");
    }
}
