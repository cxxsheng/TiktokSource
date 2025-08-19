package kotlin.jvm.internal;

import X.C1523870peI;
import X.C1524030peY;
import X.C1524050pea;
import X.C1524190peo;
import X.C1524950pg2;
import X.C822390W7u;
import android.graphics.Bitmap;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.argus.api.ArgusWebDelegate;
import com.bytedance.ies.argus.bean.ArgusCommonVerifyReason;
import com.bytedance.ies.argus.bean.AspectContext;
import com.bytedance.ies.argus.plugin.SecLinkPluginHandler;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.bpea.hybrid.WebViewPageContextProvider;
import com.ss.android.ugc.aweme.bullet.SearchSynthesisBulletActivity;
import com.ss.android.ugc.aweme.bullet.experiments.HostLancetType;
import com.ss.android.ugc.aweme.bullet.transcode.NovelTranscodeResult;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.net.NetWorkMonitorGlobalConfig;
import com.ss.android.ugc.aweme.net.model.InterceptActionEnum;
import com.ss.android.ugc.aweme.net.model.InterceptContext;
import com.ss.android.ugc.aweme.net.monitor.NetWorkMonitorManager;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes26.dex */
public class ALambdaS8S1310000_31 extends Lambda implements Function0 {
    public final int $t;
    public Object l1;
    public Object l2;
    public Object l3;
    public String s0;
    public boolean z4;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS8S1310000_31 aLambdaS8S1310000_31) {
        final String str = aLambdaS8S1310000_31.s0;
        final Ref.ObjectRef objectRef = (Ref.ObjectRef) aLambdaS8S1310000_31.l1;
        final boolean z = aLambdaS8S1310000_31.z4;
        final SearchSynthesisBulletActivity searchSynthesisBulletActivity = (SearchSynthesisBulletActivity) aLambdaS8S1310000_31.l3;
        final NovelTranscodeResult novelTranscodeResult = (NovelTranscodeResult) aLambdaS8S1310000_31.l2;
        return new C822390W7u() { // from class: X.0qrl
            /* JADX WARN: Removed duplicated region for block: B:6:0x000a  */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final android.webkit.WebResourceResponse LIZLLL(android.webkit.WebResourceRequest r10) throws org.json.JSONException {
                /*
                    r9 = this;
                    if (r10 == 0) goto La
                    boolean r1 = r10.isForMainFrame()     // Catch: java.lang.Exception -> L58
                    r0 = 1
                    if (r1 != r0) goto La
                    goto Lb
                La:
                    r0 = 0
                Lb:
                    if (r0 == 0) goto L64
                    X.1BlD r2 = com.ss.android.ugc.aweme.bullet.SearchSynthesisBulletActivity.D     // Catch: java.lang.Exception -> L58
                    java.lang.String r1 = "SearchSynthesisBulletActivity shouldInterceptRequest: hit"
                    java.lang.String r0 = r1     // Catch: java.lang.Exception -> L58
                    r2.getClass()     // Catch: java.lang.Exception -> L58
                    X.C2218321BlD.LIZ(r1, r0)     // Catch: java.lang.Exception -> L58
                    java.lang.String r2 = "search_novel_transcode_show_page_intercept"
                    org.json.JSONObject r3 = new org.json.JSONObject     // Catch: java.lang.Exception -> L58
                    r3.<init>()     // Catch: java.lang.Exception -> L58
                    kotlin.jvm.internal.Ref$ObjectRef<java.lang.String> r0 = r2     // Catch: java.lang.Exception -> L58
                    java.lang.String r1 = "origin_url"
                    T r0 = r0.element     // Catch: java.lang.Exception -> L58
                    r3.put(r1, r0)     // Catch: java.lang.Exception -> L58
                    java.lang.String r4 = "com.ss.android.ugc.aweme.bullet.SearchSynthesisBulletActivity"
                    java.lang.String r5 = "com.ss.android.ugc.aweme.bullet.SearchSynthesisBulletActivity$containerLoadUrl$2$1$1$1"
                    java.lang.String r6 = "com_ss_android_ugc_aweme_bullet_SearchSynthesisBulletActivity$containerLoadUrl$2$1$1$1__shouldInterceptRequest$___twin___"
                    java.lang.String r7 = "(Landroid/webkit/WebView;Landroid/webkit/WebResourceRequest;)Landroid/webkit/WebResourceResponse;"
                    java.lang.String r8 = "0"
                    com.ss.android.ugc.aweme.common.TrackerAttributionWrapper.mobClickHelperOnEventV3(r2, r3, r4, r5, r6, r7, r8)     // Catch: java.lang.Exception -> L58
                    android.webkit.WebResourceResponse r5 = new android.webkit.WebResourceResponse     // Catch: java.lang.Exception -> L58
                    java.lang.String r4 = "text/html"
                    java.lang.String r3 = "UTF-8"
                    java.io.ByteArrayInputStream r2 = new java.io.ByteArrayInputStream     // Catch: java.lang.Exception -> L58
                    kotlin.Lazy r0 = com.ss.android.ugc.aweme.bullet.transcode.ab.NovelTranscodeTemplate.LIZ     // Catch: java.lang.Exception -> L58
                    java.lang.Object r1 = r0.getValue()     // Catch: java.lang.Exception -> L58
                    java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Exception -> L58
                    java.nio.charset.Charset r0 = kotlin.text.Charsets.UTF_8     // Catch: java.lang.Exception -> L58
                    byte[] r1 = r1.getBytes(r0)     // Catch: java.lang.Exception -> L58
                    java.lang.String r0 = "getBytes(...)"
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)     // Catch: java.lang.Exception -> L58
                    r2.<init>(r1)     // Catch: java.lang.Exception -> L58
                    r5.<init>(r4, r3, r2)     // Catch: java.lang.Exception -> L58
                    return r5
                L58:
                    r4 = move-exception
                    java.lang.String r3 = "c.s.a.u.aw.bul.SearchSynthesisBulletActivity$containerLoadUrl$2$1$1$1"
                    java.lang.String r2 = "com_ss_android_ugc_aweme_bullet_SearchSynthesisBulletActivity$containerLoadUrl$2$1$1$1__shouldInterceptRequest$___twin___"
                    java.lang.String r1 = "java/lang/Exception"
                    java.lang.String r0 = "1"
                    com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
                L64:
                    r0 = 0
                    return r0
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1570660qrl.LIZLLL(android.webkit.WebResourceRequest):android.webkit.WebResourceResponse");
            }

            @Override // android.webkit.WebViewClient
            public final void onPageCommitVisible(WebView webView, String str2) {
                super.onPageCommitVisible(webView, str2);
                C2218291BlA c2218291BlA = C2218291BlA.LIZ;
                c2218291BlA.getClass();
                Map<String, String> map = C2218291BlA.LIZJ;
                long jCurrentTimeMillis = System.currentTimeMillis();
                c2218291BlA.getClass();
                ((ConcurrentHashMap) map).put("show_page_pcv_time", String.valueOf(jCurrentTimeMillis - C2218291BlA.LIZIZ));
            }

            @Override // android.webkit.WebViewClient
            public final void onPageFinished(WebView webView, String str2) {
                if (C0WN4.LIZIZ(webView, HostLancetType.WebViewClientLancet)) {
                    super.onPageFinished(webView, str2);
                } else {
                    WebViewPageContextProvider.INSTANCE.getAndAddPageContainer(webView).loadNewUrl(str2);
                    super.onPageFinished(webView, str2);
                }
                NovelTranscodeResult novelTranscodeResult2 = novelTranscodeResult;
                if (novelTranscodeResult2 != null && novelTranscodeResult2.LIZIZ) {
                    C2218291BlA c2218291BlA = C2218291BlA.LIZ;
                    c2218291BlA.getClass();
                    Map<String, String> map = C2218291BlA.LIZJ;
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    c2218291BlA.getClass();
                    ((ConcurrentHashMap) map).put("show_page_finished_time", String.valueOf(jCurrentTimeMillis - C2218291BlA.LIZIZ));
                    C2218291BlA c2218291BlA2 = searchSynthesisBulletActivity.e;
                    if (str2 == null) {
                        str2 = "";
                    }
                    c2218291BlA2.getClass();
                    if (C2218291BlA.LIZIZ != -1) {
                        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) map;
                        concurrentHashMap.put("url", str2);
                        concurrentHashMap.put("activity_create_time", String.valueOf(C2218291BlA.LIZIZ));
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("search_novel_transcode_from_server", map, "com.ss.android.ugc.aweme.bullet.utils.SearchSynthesisMobHelper", "com.ss.android.ugc.aweme.bullet.utils.SearchSynthesisMobHelper", "mobNovelTranscodeFromServer", "(Ljava/lang/String;)V", "0");
                        C2218291BlA.LIZIZ = -1L;
                    }
                }
            }

            @Override // com.bytedance.ies.bullet.service.base.web.WebViewClientDelegate, android.webkit.WebViewClient
            public final WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
                if (!NetWorkMonitorGlobalConfig.isReady()) {
                    return LIZLLL(webResourceRequest);
                }
                InterceptContext<WebResourceRequest, WebResourceResponse> interceptContextOnShouldInterceptRequest = NetWorkMonitorManager.instance.onShouldInterceptRequest(new InterceptContext<>(webResourceRequest, null, webView, null, null, InterceptActionEnum.CONTINUE));
                if (interceptContextOnShouldInterceptRequest.getAction() == InterceptActionEnum.INTERCEPT && interceptContextOnShouldInterceptRequest.getResponse() != null) {
                    return interceptContextOnShouldInterceptRequest.getResponse();
                }
                if (interceptContextOnShouldInterceptRequest.getAction() == InterceptActionEnum.EXCEPTION && interceptContextOnShouldInterceptRequest.getException() != null) {
                    throw interceptContextOnShouldInterceptRequest.getException();
                }
                interceptContextOnShouldInterceptRequest.getWebView();
                return LIZLLL(interceptContextOnShouldInterceptRequest.getRequest());
            }

            /* JADX WARN: Type inference failed for: r0v20, types: [T, java.lang.Object, java.lang.String] */
            @Override // android.webkit.WebViewClient
            public final void onPageStarted(WebView webView, String str2, Bitmap bitmap) {
                String originalUrl;
                if (C0WN4.LIZIZ(webView, HostLancetType.WebViewClientLancet)) {
                    super.onPageStarted(webView, str2, bitmap);
                } else {
                    WebViewPageContextProvider.INSTANCE.getAndAddPageContainer(webView).loadNewUrl(str2);
                    super.onPageStarted(webView, str2, bitmap);
                }
                if (z) {
                    String str3 = objectRef.element;
                    if (webView != null) {
                        originalUrl = webView.getOriginalUrl();
                    } else {
                        originalUrl = null;
                    }
                    if (Intrinsics.areEqual(str3, originalUrl) && !Intrinsics.areEqual(webView.getOriginalUrl(), webView.getUrl()) && webView.getUrl() != null) {
                        C2218291BlA c2218291BlA = searchSynthesisBulletActivity.e;
                        String str4 = objectRef.element;
                        String url = webView.getUrl();
                        Intrinsics.checkNotNull(url);
                        c2218291BlA.getClass();
                        C2218291BlA.LJJIIJ(2, str4, url);
                        SearchSynthesisBulletActivity searchSynthesisBulletActivity2 = searchSynthesisBulletActivity;
                        String str5 = objectRef.element;
                        String url2 = webView.getUrl();
                        Intrinsics.checkNotNull(url2);
                        searchSynthesisBulletActivity2.z5(str5, url2);
                        Ref.ObjectRef<String> objectRef2 = objectRef;
                        ?? url3 = webView.getUrl();
                        Intrinsics.checkNotNull(url3);
                        objectRef2.element = url3;
                    }
                }
                C2218291BlA.LIZ.getClass();
                ((ConcurrentHashMap) C2218291BlA.LIZJ).put("show_page_started_time", String.valueOf(System.currentTimeMillis() - C2218291BlA.LIZIZ));
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS8S1310000_31 aLambdaS8S1310000_31) {
        String str;
        boolean z;
        AspectContext<C1523870peI, C1524050pea>.a aVar = new AspectContext.a((AspectContext) aLambdaS8S1310000_31.l1, (C1524190peo) aLambdaS8S1310000_31.l3);
        AspectContext.Companion.TraceType traceType = AspectContext.Companion.TraceType.PLUGIN_VERIFY;
        SecLinkPluginHandler secLinkPluginHandlerLJI = ((ArgusWebDelegate) aLambdaS8S1310000_31.l2).LJI();
        if (secLinkPluginHandlerLJI == null || (str = secLinkPluginHandlerLJI.LIZ) == null) {
            str = "";
        }
        ArgusWebDelegate argusWebDelegate = (ArgusWebDelegate) aLambdaS8S1310000_31.l2;
        boolean z2 = aLambdaS8S1310000_31.z4;
        String str2 = aLambdaS8S1310000_31.s0;
        aVar.LIZJ.LIZJ(traceType, AspectContext.Companion.TraceStage.START, str);
        String strLIZIZ = null;
        try {
            try {
                SecLinkPluginHandler secLinkPluginHandlerLJI2 = argusWebDelegate.LJI();
                if (secLinkPluginHandlerLJI2 != null) {
                    strLIZIZ = secLinkPluginHandlerLJI2.LIZIZ(z2, str2, argusWebDelegate.LIZIZ, aVar);
                }
                aVar.LIZJ.LIZLLL(str, aVar.LIZIZ.toString(), aVar.LIZ);
                if (aVar.LIZIZ.LIZJ()) {
                    if (aVar.LIZIZ.LJ != ArgusCommonVerifyReason.UN_SET.getCode()) {
                        z = false;
                    } else {
                        z = true;
                    }
                    if (z) {
                        C1524030peY<REWRITE_PAYLOAD> c1524030peY = aVar.LIZIZ;
                        ArgusCommonVerifyReason argusCommonVerifyReason = ArgusCommonVerifyReason.PASS_STRATEGY_CALCULATE;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("strategyKey=");
                        sb.append(str);
                        C1524030peY.LJFF(c1524030peY, argusCommonVerifyReason, StringBuilderCache.release(sb), 4);
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.ar.aspect.ArgusWebDefaultDelegateKt$usePluginVerifyLoadUrl$verifyBlock$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                C1524950pg2.LIZIZ("AspectContext", "trace ", e, 4);
                C1524030peY.LJ(aVar.LIZIZ, ArgusCommonVerifyReason.TRY_CATCH_ERROR, e.toString(), 4);
            }
            return strLIZIZ;
        } finally {
            aVar.LIZJ.LIZJ(traceType, AspectContext.Companion.TraceStage.END, str);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS8S1310000_31(AspectContext aspectContext, AspectContext<C1523870peI, C1524050pea> aspectContext2, C1524190peo c1524190peo, ArgusWebDelegate argusWebDelegate, boolean z, String str) {
        super(0);
        this.$t = str;
        this.l1 = aspectContext;
        this.l3 = aspectContext2;
        this.l2 = c1524190peo;
        this.z4 = argusWebDelegate;
        this.s0 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS8S1310000_31(String str, String str2, Ref.ObjectRef<String> objectRef, boolean z, SearchSynthesisBulletActivity searchSynthesisBulletActivity, NovelTranscodeResult novelTranscodeResult) {
        super(0);
        this.$t = novelTranscodeResult;
        this.s0 = str;
        this.l1 = str2;
        this.z4 = objectRef;
        this.l3 = z;
        this.l2 = searchSynthesisBulletActivity;
    }
}
