package com.bytedance.ies.bullet.service.base.web;

import X.C0JSF;
import X.C0WN4;
import android.net.Uri;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.bytedance.ies.bullet.service.base.YieldError;
import com.bytedance.ies.security.SecurityServiceImpl;
import com.bytedance.ies.security.processor.IWebApiProcessorV2;
import com.bytedance.memoryx.StringBuilderCache;
import com.example.webviewclient_hook_library.WebViewClientUtils;
import com.ss.android.ugc.aweme.bullet.experiments.HostLancetType;
import com.ss.android.ugc.aweme.net.NetWorkMonitorGlobalConfig;
import com.ss.android.ugc.aweme.net.model.InterceptActionEnum;
import com.ss.android.ugc.aweme.net.model.InterceptContext;
import com.ss.android.ugc.aweme.net.monitor.NetWorkMonitorManager;
import com.ss.android.ugc.aweme.teen.api.TeenInnerServiceProxy;

/* loaded from: classes14.dex */
public class WebViewClientDelegate extends WebViewClient {
    public void onReceivedError(WebView webView, IWebResourceRequest iWebResourceRequest, IWebResourceError iWebResourceError) {
    }

    public void onReceivedHttpError(WebView webView, IWebResourceRequest iWebResourceRequest, WebResourceResponse webResourceResponse) {
    }

    public boolean onRenderProcessGone(WebView webView, IRenderProcessGoneDetail iRenderProcessGoneDetail) {
        throw new YieldError("An operation is not implemented");
    }

    public WebResourceResponse shouldInterceptRequest(WebView webView, IWebResourceRequest iWebResourceRequest) {
        throw new YieldError("An operation is not implemented");
    }

    public boolean shouldOverrideUrlLoading(WebView webView, IWebResourceRequest iWebResourceRequest) {
        throw new YieldError("An operation is not implemented");
    }

    @Override // android.webkit.WebViewClient
    public boolean onRenderProcessGone(WebView webView, final RenderProcessGoneDetail renderProcessGoneDetail) {
        IRenderProcessGoneDetail iRenderProcessGoneDetail;
        if (renderProcessGoneDetail != null) {
            iRenderProcessGoneDetail = new IRenderProcessGoneDetail() { // from class: X.0W85
                @Override // com.bytedance.ies.bullet.service.base.web.IRenderProcessGoneDetail
                public final boolean didCrash() {
                    return renderProcessGoneDetail.didCrash();
                }

                @Override // com.bytedance.ies.bullet.service.base.web.IRenderProcessGoneDetail
                public final int rendererPriorityAtExit() {
                    return renderProcessGoneDetail.rendererPriorityAtExit();
                }
            };
        } else {
            iRenderProcessGoneDetail = null;
        }
        onRenderProcessGone(webView, iRenderProcessGoneDetail);
        return WebViewClientUtils.insertActionInMethod(webView, renderProcessGoneDetail);
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView webView, String str) {
        if (C0WN4.LIZIZ(webView, HostLancetType.WebViewLancet)) {
            LIZ(this, webView, str);
            return true;
        }
        LIZ(this, webView, str);
        return true;
    }

    @Override // android.webkit.WebViewClient
    public WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
        C0JSF c0jsf = null;
        if (!NetWorkMonitorGlobalConfig.isReady()) {
            if (webResourceRequest != null) {
                c0jsf = new C0JSF(webResourceRequest);
            }
            return shouldInterceptRequest(webView, c0jsf);
        }
        InterceptContext<WebResourceRequest, WebResourceResponse> interceptContextOnShouldInterceptRequest = NetWorkMonitorManager.instance.onShouldInterceptRequest(new InterceptContext<>(webResourceRequest, null, webView, null, null, InterceptActionEnum.CONTINUE));
        if (interceptContextOnShouldInterceptRequest.getAction() == InterceptActionEnum.INTERCEPT && interceptContextOnShouldInterceptRequest.getResponse() != null) {
            return interceptContextOnShouldInterceptRequest.getResponse();
        }
        if (interceptContextOnShouldInterceptRequest.getAction() == InterceptActionEnum.EXCEPTION && interceptContextOnShouldInterceptRequest.getException() != null) {
            throw interceptContextOnShouldInterceptRequest.getException();
        }
        WebView webView2 = interceptContextOnShouldInterceptRequest.getWebView();
        WebResourceRequest request = interceptContextOnShouldInterceptRequest.getRequest();
        if (request != null) {
            c0jsf = new C0JSF(request);
        }
        return shouldInterceptRequest(webView2, c0jsf);
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
        String string = null;
        C0JSF c0jsf = null;
        if (C0WN4.LIZIZ(webView, HostLancetType.MultiPlatformLancet)) {
            if (webResourceRequest != null) {
                c0jsf = new C0JSF(webResourceRequest);
            }
            return shouldOverrideUrlLoading(webView, c0jsf);
        }
        IWebApiProcessorV2 iWebApiProcessorV2BusinessMutiPlatformSafeCall = SecurityServiceImpl.LJIIIIZZ().businessMutiPlatformSafeCall();
        Uri url = webResourceRequest.getUrl();
        if (url != null) {
            string = url.toString();
        }
        boolean zShouldOverrideUrlLoading = iWebApiProcessorV2BusinessMutiPlatformSafeCall.shouldOverrideUrlLoading(webView, string);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(getClass().getCanonicalName());
        sb.append("@");
        sb.append(hashCode());
        StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("MultiPlatformSecurityLancet.shouldOverrideUrlLoading: permit=");
        sb2.append(!zShouldOverrideUrlLoading);
        sb2.append(" originUrl: ");
        sb2.append(url);
        StringBuilderCache.release(sb2);
        if (!zShouldOverrideUrlLoading) {
            if (url != null && TeenInnerServiceProxy.INSTANCE.shouldOverrideUrlLoading(webView, url.toString())) {
                return true;
            }
            return shouldOverrideUrlLoading(webView, new C0JSF(webResourceRequest));
        }
        return true;
    }

    @Override // android.webkit.WebViewClient
    public WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
        if (NetWorkMonitorGlobalConfig.isReady()) {
            InterceptContext<String, WebResourceResponse> interceptContextOnShouldInterceptRequestUrl = NetWorkMonitorManager.instance.onShouldInterceptRequestUrl(new InterceptContext<>(str, null, webView, null, null, InterceptActionEnum.CONTINUE));
            if (interceptContextOnShouldInterceptRequestUrl.getAction() == InterceptActionEnum.INTERCEPT && interceptContextOnShouldInterceptRequestUrl.getResponse() != null) {
                return interceptContextOnShouldInterceptRequestUrl.getResponse();
            }
            if (interceptContextOnShouldInterceptRequestUrl.getAction() == InterceptActionEnum.EXCEPTION && interceptContextOnShouldInterceptRequestUrl.getException() != null) {
                throw interceptContextOnShouldInterceptRequestUrl.getException();
            }
            interceptContextOnShouldInterceptRequestUrl.getWebView();
            interceptContextOnShouldInterceptRequestUrl.getRequest();
            throw new YieldError("An operation is not implemented");
        }
        throw new YieldError("An operation is not implemented");
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
        C0JSF c0jsf;
        if (webResourceRequest != null) {
            c0jsf = new C0JSF(webResourceRequest);
        } else {
            c0jsf = null;
        }
        onReceivedHttpError(webView, c0jsf, webResourceResponse);
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, final WebResourceError webResourceError) {
        C0JSF c0jsf;
        IWebResourceError iWebResourceError = null;
        if (webResourceRequest != null) {
            c0jsf = new C0JSF(webResourceRequest);
        } else {
            c0jsf = null;
        }
        if (webResourceError != null) {
            iWebResourceError = new IWebResourceError() { // from class: X.0W84
                @Override // com.bytedance.ies.bullet.service.base.web.IWebResourceError
                public final CharSequence getDescription() {
                    return webResourceError.getDescription();
                }

                @Override // com.bytedance.ies.bullet.service.base.web.IWebResourceError
                public final int getErrorCode() {
                    return webResourceError.getErrorCode();
                }
            };
        }
        onReceivedError(webView, c0jsf, iWebResourceError);
    }

    public static void LIZ(WebViewClientDelegate webViewClientDelegate, WebView webView, String str) {
        if (!C0WN4.LIZIZ(webView, HostLancetType.MultiPlatformLancet)) {
            boolean zShouldOverrideUrlLoading = SecurityServiceImpl.LJIIIIZZ().businessMutiPlatformSafeCall().shouldOverrideUrlLoading(webView, str);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(webViewClientDelegate.getClass().getCanonicalName());
            sb.append("@");
            sb.append(webViewClientDelegate.hashCode());
            StringBuilderCache.release(sb);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("MultiPlatformSecurityLancet.shouldOverrideUrlLoading: permit=");
            sb2.append(!zShouldOverrideUrlLoading);
            sb2.append(" url: ");
            sb2.append(str);
            StringBuilderCache.release(sb2);
            if (zShouldOverrideUrlLoading || TeenInnerServiceProxy.INSTANCE.shouldOverrideUrlLoading(webView, str)) {
                return;
            } else {
                throw new YieldError("An operation is not implemented");
            }
        }
        webViewClientDelegate.getClass();
        throw new YieldError("An operation is not implemented");
    }
}
