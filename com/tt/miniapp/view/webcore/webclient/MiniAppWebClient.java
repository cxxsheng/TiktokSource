package com.tt.miniapp.view.webcore.webclient;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.bytedance.bdp.app.miniapp.business.launch.contextservice.LaunchScheduler;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppFileDao;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.appbase.network.BdpNetResponse;
import com.bytedance.bdp.appbase.strategy.sensitive.NetInfoCollector;
import com.bytedance.bdp.serviceapi.defaults.network.BdpResponseBody;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.unisus.uniservice.base_bundle.BaseBundleModel;
import com.example.webviewclient_hook_library.WebViewClientUtils;
import com.ss.android.ugc.aweme.net.NetWorkMonitorGlobalConfig;
import com.ss.android.ugc.aweme.net.model.InterceptActionEnum;
import com.ss.android.ugc.aweme.net.model.InterceptContext;
import com.ss.android.ugc.aweme.net.monitor.NetWorkMonitorManager;
import com.tt.miniapp.jsworker.preload.WebImageCachePool;
import com.tt.miniapp.secure.HttpSecureControlResult;
import com.tt.miniapp.secure.HttpSecureController;
import com.tt.miniapp.view.webcore.BaseWebView;
import com.tt.miniapp.view.webcore.NestWebView;
import com.tt.miniapp.view.webcore.webclient.WebResourceInterceptHelper;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes4.dex */
public class MiniAppWebClient extends WebViewClient {
    public final String TAG;
    public BaseBundleInfo bundleInfo;
    public final Context context;
    public BdpAppContext mAppContext;
    public String mPagePath;
    public List<BaseWebInterceptor> mRequestInterceptors;

    @Override // android.webkit.WebViewClient
    public WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
        return com_tt_miniapp_view_webcore_webclient_MiniAppWebClient_com_ss_android_ugc_aweme_net_lancet_WebLancet_shouldInterceptRequest(this, webView, webResourceRequest);
    }

    public final BaseBundleInfo getBundleInfo() {
        return this.bundleInfo;
    }

    public final Context getContext() {
        return this.context;
    }

    public final void bindMiniAppFileDao(MiniAppFileDao fileDao) {
        Intrinsics.checkNotNullParameter(fileDao, "fileDao");
        ArrayList arrayList = new ArrayList();
        arrayList.add(new JsSdkInterceptor(this.bundleInfo));
        arrayList.add(new PkgSourceInterceptor(this.bundleInfo, fileDao));
        arrayList.add(new TTFileInterceptor(fileDao.LIZ, fileDao.metaInfo));
        arrayList.add(new OfflineScriptInterceptor(this.context));
        synchronized (this) {
            this.mRequestInterceptors = arrayList;
        }
    }

    public final void bindAppContext(BdpAppContext appContext, String path) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(path, "path");
        this.mAppContext = appContext;
        this.mPagePath = path;
    }

    public MiniAppWebClient(BaseBundleModel baseBundle, Context context) {
        Intrinsics.checkNotNullParameter(baseBundle, "baseBundle");
        this.context = context;
        this.TAG = "MiniAppWebClient";
        this.mRequestInterceptors = new ArrayList();
        BaseBundleInfo baseBundleInfo = new BaseBundleInfo(baseBundle);
        this.bundleInfo = baseBundleInfo;
        this.mPagePath = "";
        this.mRequestInterceptors.add(new JsSdkInterceptor(baseBundleInfo));
        this.mRequestInterceptors.add(new OfflineScriptInterceptor(context));
    }

    @Override // android.webkit.WebViewClient
    public void onPageFinished(WebView webView, String str) {
        BaseWebView baseWebView;
        super.onPageFinished(webView, str);
        if ((webView instanceof BaseWebView) && (baseWebView = (BaseWebView) webView) != null) {
            String str2 = this.TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onPageFinished url:");
            sb.append(str);
            sb.append('}');
            baseWebView.logInfo(str2, StringBuilderCache.release(sb));
        }
    }

    @Override // android.webkit.WebViewClient
    public boolean onRenderProcessGone(final WebView webView, final RenderProcessGoneDetail renderProcessGoneDetail) {
        Integer numValueOf;
        StringBuilder sb = new StringBuilder("onRenderProcessGone(web:");
        if (webView != null) {
            numValueOf = Integer.valueOf(webView.hashCode());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append("):");
        sb.append(renderProcessGoneDetail);
        BdpPool.directRun(sb.toString(), new Callable() { // from class: com.tt.miniapp.view.webcore.webclient.MiniAppWebClient.onRenderProcessGone.1
            @Override // java.util.concurrent.Callable
            public final Unit call() throws JSONException {
                Boolean boolValueOf;
                LaunchScheduler launchScheduler;
                RenderProcessGoneDetail renderProcessGoneDetail2;
                WebView webView2 = webView;
                if (webView2 instanceof BaseWebView) {
                    ((BaseWebView) webView2).logError(this.TAG, "onRenderProcessGone");
                } else {
                    BdpLogger.e(this.TAG, "onRenderProcessGone");
                }
                if (Build.VERSION.SDK_INT >= 26 && (renderProcessGoneDetail2 = renderProcessGoneDetail) != null) {
                    boolValueOf = Boolean.valueOf(renderProcessGoneDetail2.didCrash());
                } else {
                    boolValueOf = null;
                }
                WebView webView3 = webView;
                if (webView3 instanceof NestWebView) {
                    ((NestWebView) webView3).renderGone();
                }
                BdpAppContext bdpAppContext = this.mAppContext;
                if (bdpAppContext == null || (launchScheduler = (LaunchScheduler) bdpAppContext.getService(LaunchScheduler.class)) == null) {
                    return null;
                }
                launchScheduler.onRenderProcessGone(boolValueOf);
                return Unit.INSTANCE;
            }
        });
        return WebViewClientUtils.insertActionInMethod(webView, renderProcessGoneDetail);
    }

    public WebResourceResponse com_tt_miniapp_view_webcore_webclient_MiniAppWebClient__shouldInterceptRequest$___twin___(final WebView webView, final WebResourceRequest webResourceRequest) {
        final BaseWebView baseWebView;
        Integer numValueOf;
        Uri url;
        WebResourceInterceptHelper webResourceInterceptHelper = WebResourceInterceptHelper.INSTANCE;
        if (webResourceInterceptHelper.getInterceptEnable()) {
            webResourceRequest = webResourceInterceptHelper.parseRealRequest(webResourceRequest, this.mAppContext);
        }
        String string = null;
        if (webView instanceof BaseWebView) {
            baseWebView = (BaseWebView) webView;
        } else {
            baseWebView = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("shouldInterceptRequest(webId:");
        if (baseWebView != null) {
            numValueOf = Integer.valueOf(baseWebView.webviewId);
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(") url:");
        if (webResourceRequest != null && (url = webResourceRequest.getUrl()) != null) {
            string = url.toString();
        }
        sb.append(string);
        return (WebResourceResponse) BdpPool.directRun(StringBuilderCache.release(sb), new Callable() { // from class: com.tt.miniapp.view.webcore.webclient.MiniAppWebClient.shouldInterceptRequest.1
            @Override // java.util.concurrent.Callable
            public final WebResourceResponse call() {
                WebResourceRequest webResourceRequest2;
                String string2;
                InterceptorResult interceptorResultIntercept;
                WebResourceResponse webResourceResponseShouldInterceptHttpRequest;
                WebView webView2 = webView;
                if (webView2 != null && (webResourceRequest2 = webResourceRequest) != null) {
                    Uri url2 = webResourceRequest2.getUrl();
                    if (url2 != null && (string2 = url2.toString()) != null) {
                        if (DebugUtil.DEBUGLOG) {
                            BdpLogger.d(this.TAG, "shouldInterceptRequest url ", string2);
                        }
                        Iterator<BaseWebInterceptor> it = this.mRequestInterceptors.iterator();
                        while (it.hasNext()) {
                            InterceptorResult interceptorResultHandleRequest = it.next().handleRequest(webView, string2);
                            if (interceptorResultHandleRequest != null) {
                                String str = interceptorResultHandleRequest.errMsg;
                                BaseWebView baseWebView2 = baseWebView;
                                if (baseWebView2 != null) {
                                    String str2 = this.TAG;
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append("#shouldInterceptRequest errMsg=");
                                    sb2.append(str);
                                    baseWebView2.logInfo(str2, StringBuilderCache.release(sb2));
                                }
                                return interceptorResultHandleRequest.result;
                            }
                        }
                        String str3 = NetInfoCollector.LIZ;
                        NetInfoCollector.LIZ(NetInfoCollector.NetType.IMAGE, string2, GeckoXAdapter.INVALID_BUCKET_ID);
                        MiniAppWebClient miniAppWebClient = this;
                        WebResourceResponse webImageCacheResp = WebImageCachePool.getWebImageCacheResp(miniAppWebClient.mAppContext, webResourceRequest, miniAppWebClient.mPagePath, true);
                        if (webImageCacheResp != null) {
                            return webImageCacheResp;
                        }
                        if (HttpSecureController.INSTANCE.isHttpScheme(string2) && (webResourceResponseShouldInterceptHttpRequest = this.shouldInterceptHttpRequest(webView, webResourceRequest)) != null) {
                            return webResourceResponseShouldInterceptHttpRequest;
                        }
                        if (WebResourceInterceptHelper.INSTANCE.getInterceptEnable()) {
                            WebResourceRequest webResourceRequest3 = webResourceRequest;
                            if ((webResourceRequest3 instanceof WebResourceInterceptHelper.MediaWebResourceRequest) && ((WebResourceInterceptHelper.MediaWebResourceRequest) webResourceRequest3).shouldAddReferer() && (interceptorResultIntercept = NetLibInterceptor.intercept(this.mAppContext, webResourceRequest.getUrl(), webResourceRequest)) != null) {
                                return interceptorResultIntercept.result;
                            }
                        }
                        return MiniAppWebClient.super.shouldInterceptRequest(webView, webResourceRequest);
                    }
                    BaseWebView baseWebView3 = baseWebView;
                    if (baseWebView3 != null) {
                        baseWebView3.logInfo(this.TAG, "shouldInterceptRequest url is null");
                    }
                    return MiniAppWebClient.super.shouldInterceptRequest(webView, webResourceRequest);
                }
                return MiniAppWebClient.super.shouldInterceptRequest(webView2, webResourceRequest);
            }
        });
    }

    public final WebResourceResponse shouldInterceptHttpRequest(WebView webView, WebResourceRequest webResourceRequest) {
        BaseWebView baseWebView;
        InputStream realStream = null;
        if (webResourceRequest == null) {
            return null;
        }
        if (webView instanceof BaseWebView) {
            baseWebView = (BaseWebView) webView;
        } else {
            baseWebView = null;
        }
        String string = webResourceRequest.getUrl().toString();
        Intrinsics.checkNotNullExpressionValue(string, "request.url.toString()");
        HttpSecureController httpSecureController = HttpSecureController.INSTANCE;
        if (httpSecureController.isHttpScheme(string)) {
            HttpSecureControlResult httpSecureControlResultExecSecureControl = httpSecureController.execSecureControl(this.mAppContext, string, webResourceRequest.getRequestHeaders(), "web-view");
            if (httpSecureControlResultExecSecureControl != null) {
                if (httpSecureControlResultExecSecureControl.shouldIntercept()) {
                    if (baseWebView != null) {
                        String str = this.TAG;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("http resource load not allowed , block it, url = ");
                        sb.append(string);
                        baseWebView.logInfo(str, StringBuilderCache.release(sb));
                    }
                    return new WebResourceResponse("", "", null);
                }
                if (httpSecureControlResultExecSecureControl.needAutoUpgradeHttps()) {
                    String autoUpgradedUrl = httpSecureControlResultExecSecureControl.getAutoUpgradedUrl();
                    BdpNetResponse autoUpgradeResponse = httpSecureControlResultExecSecureControl.getAutoUpgradeResponse();
                    if (autoUpgradeResponse != null) {
                        if (baseWebView != null) {
                            String str2 = this.TAG;
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("force auto upgrade http success, contentType = ");
                            sb2.append(autoUpgradeResponse.contentType());
                            sb2.append(" url = ");
                            sb2.append(autoUpgradedUrl);
                            baseWebView.logInfo(str2, StringBuilderCache.release(sb2));
                        }
                        String strContentType = autoUpgradeResponse.contentType();
                        BdpResponseBody body = autoUpgradeResponse.getBody();
                        if (body != null) {
                            realStream = body.getRealStream();
                        }
                        return new WebResourceResponse(strContentType, "utf-8", realStream);
                    }
                }
            }
        }
        return null;
    }

    @Override // android.webkit.WebViewClient
    public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        BaseWebView baseWebView;
        super.onPageStarted(webView, str, bitmap);
        if ((webView instanceof BaseWebView) && (baseWebView = (BaseWebView) webView) != null) {
            String str2 = this.TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onPageStarted url:");
            sb.append(str);
            baseWebView.logInfo(str2, StringBuilderCache.release(sb));
        }
    }

    public static WebResourceResponse com_tt_miniapp_view_webcore_webclient_MiniAppWebClient_com_ss_android_ugc_aweme_net_lancet_WebLancet_shouldInterceptRequest(MiniAppWebClient miniAppWebClient, WebView webView, WebResourceRequest webResourceRequest) {
        if (!NetWorkMonitorGlobalConfig.isReady()) {
            return miniAppWebClient.com_tt_miniapp_view_webcore_webclient_MiniAppWebClient__shouldInterceptRequest$___twin___(webView, webResourceRequest);
        }
        InterceptContext<WebResourceRequest, WebResourceResponse> interceptContextOnShouldInterceptRequest = NetWorkMonitorManager.instance.onShouldInterceptRequest(new InterceptContext<>(webResourceRequest, null, webView, null, null, InterceptActionEnum.CONTINUE));
        if (interceptContextOnShouldInterceptRequest.getAction() == InterceptActionEnum.INTERCEPT && interceptContextOnShouldInterceptRequest.getResponse() != null) {
            return interceptContextOnShouldInterceptRequest.getResponse();
        }
        if (interceptContextOnShouldInterceptRequest.getAction() == InterceptActionEnum.EXCEPTION && interceptContextOnShouldInterceptRequest.getException() != null) {
            throw interceptContextOnShouldInterceptRequest.getException();
        }
        return miniAppWebClient.com_tt_miniapp_view_webcore_webclient_MiniAppWebClient__shouldInterceptRequest$___twin___(interceptContextOnShouldInterceptRequest.getWebView(), interceptContextOnShouldInterceptRequest.getRequest());
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        BaseWebView baseWebView;
        Integer numValueOf;
        CharSequence description;
        super.onReceivedError(webView, webResourceRequest, webResourceError);
        Uri url = null;
        if ((webView instanceof BaseWebView) && (baseWebView = (BaseWebView) webView) != null) {
            String str = this.TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onReceivedError errorCode:");
            if (webResourceError != null) {
                numValueOf = Integer.valueOf(webResourceError.getErrorCode());
            } else {
                numValueOf = null;
            }
            sb.append(numValueOf);
            sb.append(" description:");
            if (webResourceError != null) {
                description = webResourceError.getDescription();
            } else {
                description = null;
            }
            sb.append((Object) description);
            sb.append("} requestUrl:");
            if (webResourceRequest != null) {
                url = webResourceRequest.getUrl();
            }
            sb.append(url);
            baseWebView.logInfo(str, StringBuilderCache.release(sb));
        }
    }
}
