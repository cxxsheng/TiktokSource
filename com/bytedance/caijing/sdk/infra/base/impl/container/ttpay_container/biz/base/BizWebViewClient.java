package com.bytedance.caijing.sdk.infra.base.impl.container.ttpay_container.biz.base;

import X.C0WN4;
import android.net.Uri;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.android.ttcjpaysdk.base.ktextension.ICJTag;
import com.android.ttcjpaysdk.base.ktextension.ICJTagKt;
import com.bytedance.android.anniex.base.container.IContainer;
import com.bytedance.caijing.sdk.infra.base.api.plugin.container.biz.base.IBizExtension;
import com.bytedance.caijing.sdk.infra.base.impl.container.ttpay_container.common.base.ITTPayAnnieService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.kit.web.export.BulletWebViewClient;
import com.bytedance.ies.bullet.service.base.web.IWebResourceRequest;
import com.bytedance.ies.bullet.service.schema.ISchemaData;
import com.bytedance.ies.security.SecurityServiceImpl;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.bullet.experiments.HostLancetType;
import com.ss.android.ugc.aweme.teen.api.TeenInnerServiceProxy;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS862S0100000_31;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class BizWebViewClient extends BulletWebViewClient implements ICJTag, ITTPayAnnieService {
    public final ContextProviderFactory b;
    public final IBizExtension c;
    public final Lazy d;

    @Override // com.android.ttcjpaysdk.base.ktextension.ICJTag
    public final String CJTag() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("WebViewClient_");
        sb.append(this.c.getBizName());
        return StringBuilderCache.release(sb);
    }

    @Override // com.bytedance.caijing.sdk.infra.base.impl.container.ttpay_container.common.base.ITTPayAnnieService
    public final String getFromCJQuery(ISchemaData iSchemaData, String str) {
        return ITTPayAnnieService.DefaultImpls.LIZLLL(iSchemaData, "cj_biz");
    }

    @Override // com.bytedance.caijing.sdk.infra.base.impl.container.ttpay_container.common.base.ITTPayAnnieService
    public final ISchemaData getSchemaData(ContextProviderFactory contextProviderFactory, IContainer iContainer) {
        return ITTPayAnnieService.DefaultImpls.LJII(contextProviderFactory, iContainer);
    }

    public BizWebViewClient(ContextProviderFactory providerFactory, IBizExtension bizExtension) {
        Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
        Intrinsics.checkNotNullParameter(bizExtension, "bizExtension");
        this.b = providerFactory;
        this.c = bizExtension;
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS862S0100000_31(this, 86));
    }

    public final boolean LIZJ(WebView webView, String str) {
        if (this.d.getValue() == null) {
            ICJTagKt.e(this, "[shouldOverrideUrlLoading] bizWebViewClient is null", null);
            return super.shouldOverrideUrlLoading(webView, str);
        }
        WebViewClient webViewClient = (WebViewClient) this.d.getValue();
        if (webViewClient != null) {
            return webViewClient.shouldOverrideUrlLoading(webView, str);
        }
        return super.shouldOverrideUrlLoading(webView, str);
    }

    @Override // com.bytedance.ies.bullet.service.base.web.WebViewClientDelegate
    public final WebResourceResponse shouldInterceptRequest(WebView webView, final IWebResourceRequest iWebResourceRequest) {
        WebResourceResponse webResourceResponseShouldInterceptRequest;
        if (this.d.getValue() == null) {
            ICJTagKt.e(this, "[shouldInterceptRequest] bizWebViewClient is null", null);
            return super.shouldInterceptRequest(webView, iWebResourceRequest);
        }
        WebViewClient webViewClient = (WebViewClient) this.d.getValue();
        if (webViewClient == null || (webResourceResponseShouldInterceptRequest = webViewClient.shouldInterceptRequest(webView, new WebResourceRequest() { // from class: com.bytedance.caijing.sdk.infra.base.impl.container.ttpay_container.biz.base.BizWebViewClient.shouldInterceptRequest.1
            @Override // android.webkit.WebResourceRequest
            public final String getMethod() {
                CharSequence method;
                IWebResourceRequest iWebResourceRequest2 = iWebResourceRequest;
                if (iWebResourceRequest2 != null) {
                    method = iWebResourceRequest2.getMethod();
                } else {
                    method = null;
                }
                return String.valueOf(method);
            }

            @Override // android.webkit.WebResourceRequest
            public final Map<String, String> getRequestHeaders() {
                Map<String, String> requestHeaders;
                Map<String, String> mutableMap;
                IWebResourceRequest iWebResourceRequest2 = iWebResourceRequest;
                if (iWebResourceRequest2 == null || (requestHeaders = iWebResourceRequest2.getRequestHeaders()) == null || (mutableMap = MapsKt__MapsKt.toMutableMap(requestHeaders)) == null) {
                    return new LinkedHashMap();
                }
                return mutableMap;
            }

            @Override // android.webkit.WebResourceRequest
            public final Uri getUrl() {
                Uri url;
                IWebResourceRequest iWebResourceRequest2 = iWebResourceRequest;
                if (iWebResourceRequest2 == null || (url = iWebResourceRequest2.getUrl()) == null) {
                    Uri EMPTY = Uri.EMPTY;
                    Intrinsics.checkNotNullExpressionValue(EMPTY, "EMPTY");
                    return EMPTY;
                }
                return url;
            }

            @Override // android.webkit.WebResourceRequest
            public final boolean hasGesture() {
                Boolean boolValueOf;
                IWebResourceRequest iWebResourceRequest2 = iWebResourceRequest;
                if (iWebResourceRequest2 != null && (boolValueOf = Boolean.valueOf(iWebResourceRequest2.getHasGesture())) != null) {
                    return boolValueOf.booleanValue();
                }
                return false;
            }

            @Override // android.webkit.WebResourceRequest
            public final boolean isForMainFrame() {
                Boolean boolValueOf;
                IWebResourceRequest iWebResourceRequest2 = iWebResourceRequest;
                if (iWebResourceRequest2 != null && (boolValueOf = Boolean.valueOf(iWebResourceRequest2.isForMainFrame())) != null) {
                    return boolValueOf.booleanValue();
                }
                return false;
            }

            @Override // android.webkit.WebResourceRequest
            public final boolean isRedirect() {
                Boolean boolValueOf;
                IWebResourceRequest iWebResourceRequest2 = iWebResourceRequest;
                if (iWebResourceRequest2 != null && (boolValueOf = Boolean.valueOf(iWebResourceRequest2.isRedirect())) != null) {
                    return boolValueOf.booleanValue();
                }
                return false;
            }
        })) == null) {
            return super.shouldInterceptRequest(webView, iWebResourceRequest);
        }
        return webResourceResponseShouldInterceptRequest;
    }

    @Override // com.bytedance.ies.bullet.service.base.web.WebViewClientDelegate, android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, String str) {
        if (C0WN4.LIZIZ(webView, HostLancetType.WebViewLancet)) {
            return LIZLLL(this, webView, str);
        }
        if (LIZLLL(this, webView, str)) {
            return true;
        }
        try {
            return SecurityServiceImpl.LJIIIIZZ().businessLegacyMonitorProcessor().shouldOverrideUrlLoading(webView, str);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.cai.sd.inf1.ba.im.con.ttpay_container.biz.ba.BizWebViewClient", "com_bytedance_caijing_sdk_infra_base_impl_container_ttpay_container_biz_base_BizWebViewClient_com_ss_android_ugc_aweme_security_web_WebviewLancet_shouldOverrideUrlLoading", "java/lang/Throwable", ProfileManager.VERSION);
            return false;
        }
    }

    public static boolean LIZLLL(BizWebViewClient bizWebViewClient, WebView webView, String str) {
        if (C0WN4.LIZIZ(webView, HostLancetType.MultiPlatformLancet)) {
            return bizWebViewClient.LIZJ(webView, str);
        }
        boolean zShouldOverrideUrlLoading = SecurityServiceImpl.LJIIIIZZ().businessMutiPlatformSafeCall().shouldOverrideUrlLoading(webView, str);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(bizWebViewClient.getClass().getCanonicalName());
        sb.append("@");
        sb.append(bizWebViewClient.hashCode());
        StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("MultiPlatformSecurityLancet.shouldOverrideUrlLoading: permit=");
        sb2.append(!zShouldOverrideUrlLoading);
        sb2.append(" url: ");
        sb2.append(str);
        StringBuilderCache.release(sb2);
        if (zShouldOverrideUrlLoading || TeenInnerServiceProxy.INSTANCE.shouldOverrideUrlLoading(webView, str)) {
            return true;
        }
        return bizWebViewClient.LIZJ(webView, str);
    }
}
