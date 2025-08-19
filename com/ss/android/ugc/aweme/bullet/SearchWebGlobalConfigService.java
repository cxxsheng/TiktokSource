package com.ss.android.ugc.aweme.bullet;

import X.C0WN4;
import X.C1521190pZy;
import X.C1534680pvj;
import X.C1535650pxI;
import X.C1542610q8W;
import X.C2218011Bki;
import X.C2218071Bko;
import X.C2218271Bl8;
import X.C2218281Bl9;
import X.C2218291BlA;
import X.C2218321BlD;
import X.C2218351BlG;
import X.C2218381BlJ;
import X.C2218641Blj;
import X.C2218841Bm3;
import X.C2218981BmH;
import X.C2219021BmL;
import X.C703802i9;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.DialogInterface;
import android.content.MutableContextWrapper;
import android.net.Uri;
import android.view.View;
import android.webkit.WebSettings;
import android.webkit.WebView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import bolts.Continuation;
import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.util.JellyBeanMR1V17Compat;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.ies.bullet.core.BulletContext;
import com.bytedance.ies.bullet.core.IBulletLoadLifeCycle;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.kit.web.IWebSecureDelegate;
import com.bytedance.ies.bullet.kit.web.IWebViewLoadUrlInterceptorDelegate;
import com.bytedance.ies.bullet.kit.web.export.BulletWebChromeClient;
import com.bytedance.ies.bullet.kit.web.export.BulletWebViewClient;
import com.bytedance.ies.bullet.kit.web.jsbridge.IWebJsBridgeConfig;
import com.bytedance.ies.bullet.kit.web.service.BaseWebGlobalConfigService;
import com.bytedance.ies.bullet.secure.SccConfig;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.service.base.web.IWebKitViewService;
import com.bytedance.ies.bullet.service.base.web.IWebResourceError;
import com.bytedance.ies.bullet.service.base.web.IWebResourceRequest;
import com.bytedance.ies.bullet.service.schema.ISchemaData;
import com.bytedance.ies.bullet.service.schema.ISchemaModel;
import com.bytedance.ies.dmt.ui.widget.AutoRTLImageView;
import com.bytedance.ies.seclink.ISecLinkService;
import com.bytedance.ies.seclink.impl.SecLinkServiceImpl;
import com.bytedance.ies.security.SecurityServiceImpl;
import com.bytedance.lynx.webview.TTWebSdk;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.bullet.SearchSynthesisBulletActivity;
import com.ss.android.ugc.aweme.bullet.experiments.HostLancetType;
import com.ss.android.ugc.aweme.bullet.initialize.DefaultBulletWebChromeClient;
import com.ss.android.ugc.aweme.bullet.transcode.PageLoadStatus;
import com.ss.android.ugc.aweme.bullet.transcode.SynthesisTranscodeViewModel;
import com.ss.android.ugc.aweme.bullet.transcode.TranscodeDialog;
import com.ss.android.ugc.aweme.bullet.transcode.TranscodeScc;
import com.ss.android.ugc.aweme.bullet.transcode.ab.NovelTranscodeFromServer;
import com.ss.android.ugc.aweme.bullet.transcode.ab.TranscodeSccOptimize;
import com.ss.android.ugc.aweme.bullet.transcode.net.TranscodingApi;
import com.ss.android.ugc.aweme.bullet.utils.DefaultPathUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.lancet.network.CookieMonitor;
import com.ss.android.ugc.aweme.local_test.LocalTest;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchWebShowTitleBarTimingAB;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchWebTranscodingOptimizeEnableAB;
import com.ss.android.ugc.aweme.search.model.TranscodingResponse;
import com.ss.android.ugc.aweme.teen.api.TeenInnerServiceProxy;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.large_font_mode_api.enums.FontMode;
import com.ss.ugc.aweme.large_font_mode_api.service.ILargeFontModeService;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.internal.AFLambdaS342S0000000_44;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class SearchWebGlobalConfigService extends BaseWebGlobalConfigService {
    public static String l;

    /* renamed from: m, reason: collision with root package name */
    public static boolean f8776m;
    public final Float a;
    public final Lazy b;
    public DialogInterface c;
    public C2219021BmL d;
    public C2218981BmH e;
    public boolean f;
    public C2218271Bl8 g;
    public SynthesisTranscodeViewModel h;
    public int i;
    public int j;
    public String k;

    @Override // com.bytedance.ies.bullet.kit.web.service.BaseWebGlobalConfigService, com.bytedance.ies.bullet.service.base.ICommonConfigService
    public final Class<? extends ISchemaModel> getModelType() {
        return C1534680pvj.class;
    }

    public SearchWebGlobalConfigService() {
        Float fValueOf;
        ILargeFontModeService iLargeFontModeService;
        FontMode fontMode;
        ServiceManager serviceManager = ServiceManager.get();
        if (serviceManager != null && (iLargeFontModeService = (ILargeFontModeService) serviceManager.getService(ILargeFontModeService.class)) != null && (fontMode = iLargeFontModeService.getFontMode()) != null) {
            fValueOf = Float.valueOf(fontMode.getFontScale());
        } else {
            fValueOf = null;
        }
        this.a = fValueOf;
        this.b = LazyKt__LazyJVMKt.lazy(AFLambdaS342S0000000_44.get$arr$(236));
    }

    @Override // com.bytedance.ies.bullet.kit.web.service.BaseWebGlobalConfigService, com.bytedance.ies.bullet.core.kit.service.IBulletGlobalConfigService
    public final IBulletLoadLifeCycle createKitViewLifecycleDelegate(ContextProviderFactory providerFactory) {
        Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
        return new C2218841Bm3(this, providerFactory);
    }

    @Override // com.bytedance.ies.bullet.kit.web.service.BaseWebGlobalConfigService, com.bytedance.ies.bullet.kit.web.service.IWebGlobalConfigService
    public final IWebSecureDelegate createWebSecureDelegate(ContextProviderFactory providerFactory) {
        Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
        return new IWebSecureDelegate() { // from class: X.0ptE
            public final ISecLinkService LIZ = SecLinkServiceImpl.LJIIJJI();

            @Override // com.bytedance.ies.bullet.kit.web.IWebSecureDelegate
            public final boolean LIZIZ(WebView webView) {
                Intrinsics.checkNotNullParameter(webView, "webView");
                return this.LIZ.canGoBack(webView);
            }

            @Override // com.bytedance.ies.bullet.kit.web.IWebSecureDelegate
            public final boolean LIZJ(WebView webView) {
                Intrinsics.checkNotNullParameter(webView, "webView");
                return this.LIZ.goBack(webView);
            }

            @Override // com.bytedance.ies.bullet.kit.web.IWebSecureDelegate
            public final String LIZ(WebView webView, String str) {
                Intrinsics.checkNotNullParameter(webView, "webView");
                return this.LIZ.onLoadUrl(webView, str);
            }

            @Override // com.bytedance.ies.bullet.kit.web.IWebSecureDelegate
            public final boolean LJ(WebView webView, String str) {
                Intrinsics.checkNotNullParameter(webView, "webView");
                return this.LIZ.LJI(webView, str);
            }
        };
    }

    @Override // com.bytedance.ies.bullet.kit.web.service.BaseWebGlobalConfigService, com.bytedance.ies.bullet.kit.web.service.IWebGlobalConfigService
    public final BulletWebViewClient createWebViewClientDelegate(ContextProviderFactory providerFactory) {
        Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
        return new AnonymousClass1(providerFactory);
    }

    @Override // com.bytedance.ies.bullet.kit.web.service.BaseWebGlobalConfigService, com.bytedance.ies.bullet.kit.web.service.IWebGlobalConfigService
    public final IWebViewLoadUrlInterceptorDelegate createWebViewLoadUrlInterceptorDelegate(ContextProviderFactory providerFactory) {
        Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
        return LocalTest.get().getWebViewLoadUrlInterceptorDelegate();
    }

    @Override // com.bytedance.ies.bullet.kit.web.service.BaseWebGlobalConfigService, com.bytedance.ies.bullet.service.base.ICommonConfigService
    public final Map<String, Object> getConstants(ContextProviderFactory providerFactory) {
        Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
        C1542610q8W.LIZ.getClass();
        return C1542610q8W.LIZ(providerFactory);
    }

    @Override // com.bytedance.ies.bullet.kit.web.service.BaseWebGlobalConfigService, com.bytedance.ies.bullet.kit.web.service.IWebGlobalConfigService
    public final IWebJsBridgeConfig provideWebJsBridgeConfig(ContextProviderFactory contextProviderFactory) {
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
        return new C1521190pZy(contextProviderFactory);
    }

    @Override // com.bytedance.ies.bullet.kit.web.service.BaseWebGlobalConfigService, com.bytedance.ies.bullet.kit.web.service.IWebGlobalConfigService
    public final BulletWebChromeClient createWebChromeClientDelegate(ContextProviderFactory providerFactory) {
        Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
        if (((Boolean) SearchBulletFullScreenAB.LIZ.getValue()).booleanValue()) {
            return new DefaultBulletWebChromeClient(providerFactory, (BulletWebChromeClient) providerFactory.provideInstance(C1535650pxI.class));
        }
        return new DefaultBulletWebChromeClient(providerFactory, null);
    }

    public static FragmentActivity LJJLIIIJLLLLLLLZ(View view) {
        int i;
        FragmentActivity fragmentActivity;
        String simpleName = null;
        if (view == null) {
            return null;
        }
        Context context = view.getContext();
        if (context instanceof MutableContextWrapper) {
            Context baseContext = ((ContextWrapper) context).getBaseContext();
            if (baseContext instanceof FragmentActivity) {
                fragmentActivity = (FragmentActivity) baseContext;
                i = 1;
            } else {
                i = 2;
                fragmentActivity = null;
            }
        } else if (context instanceof FragmentActivity) {
            fragmentActivity = (FragmentActivity) context;
            i = 3;
        } else {
            i = 4;
            fragmentActivity = null;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("code", i);
        if (fragmentActivity != null) {
            simpleName = fragmentActivity.getClass().getSimpleName();
        }
        jSONObject.put("activity", simpleName);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("get_synthesis_activity_in_service", jSONObject, "com.ss.android.ugc.aweme.bullet.SearchWebGlobalConfigService", "com.ss.android.ugc.aweme.bullet.SearchWebGlobalConfigService", "getSynthesisActivityByView", "(Landroid/view/View;)Landroidx/fragment/app/FragmentActivity;", "0");
        return fragmentActivity;
    }

    /* renamed from: com.ss.android.ugc.aweme.bullet.SearchWebGlobalConfigService$createWebViewClientDelegate$1, reason: invalid class name */
    /* loaded from: classes43.dex */
    public static final class AnonymousClass1 extends BulletWebViewClient {
        public long b = -1;
        public boolean c;
        public final /* synthetic */ ContextProviderFactory e;

        /* JADX WARN: Removed duplicated region for block: B:20:0x0047  */
        /* JADX WARN: Removed duplicated region for block: B:35:0x00b3  */
        /* JADX WARN: Removed duplicated region for block: B:61:0x011f  */
        /* JADX WARN: Removed duplicated region for block: B:66:? A[RETURN, SYNTHETIC] */
        @Override // com.bytedance.ies.bullet.kit.web.export.BulletWebViewClient
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void LIZIZ(com.bytedance.ies.bullet.service.base.web.IWebKitViewService r14) {
            /*
                Method dump skipped, instructions count: 297
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.bullet.SearchWebGlobalConfigService.AnonymousClass1.LIZIZ(com.bytedance.ies.bullet.service.base.web.IWebKitViewService):void");
        }

        @Override // android.webkit.WebViewClient
        public final void onLoadResource(WebView webView, String str) {
            CookieMonitor.checkCookie(str);
        }

        public AnonymousClass1(ContextProviderFactory contextProviderFactory) {
            this.e = contextProviderFactory;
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
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.bul.SearchWebGlobalConfigService$createWebViewClientDelegate$1", "com_ss_android_ugc_aweme_bullet_SearchWebGlobalConfigService$createWebViewClientDelegate$1_com_ss_android_ugc_aweme_security_web_WebviewLancet_shouldOverrideUrlLoading", "java/lang/Throwable", ProfileManager.VERSION);
                return false;
            }
        }

        public final EventMapBuilder LJ(WebView webView, String str) {
            String queryParameter;
            String url;
            ISchemaData schemaData;
            Uri url2;
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            BulletContext bulletContext = (BulletContext) this.e.provideInstance(BulletContext.class);
            String title = null;
            if (bulletContext == null || (schemaData = bulletContext.getSchemaData()) == null || (url2 = schemaData.getUrl()) == null || (queryParameter = url2.getQueryParameter("track_duration_custom_params")) == null) {
                queryParameter = "";
            }
            try {
                JSONObject jSONObject = new JSONObject(queryParameter);
                eventMapBuilderNewBuilder.appendParam("doc_id", JSONObjectProtectorUtils.getString(jSONObject, "search_result_id"));
                eventMapBuilderNewBuilder.appendParam("search_id", JSONObjectProtectorUtils.getString(jSONObject, "search_id"));
                eventMapBuilderNewBuilder.appendParam("search_result_id", JSONObjectProtectorUtils.getString(jSONObject, "search_result_id"));
                if (jSONObject.has("search_type")) {
                    eventMapBuilderNewBuilder.appendParam("search_subtab_name", JSONObjectProtectorUtils.getString(jSONObject, "search_type"));
                } else {
                    eventMapBuilderNewBuilder.appendParam("search_subtab_name", JSONObjectProtectorUtils.getString(jSONObject, "search_subtab_name"));
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bul.SearchWebGlobalConfigService$createWebViewClientDelegate$1", "mobCommonParams", "java/lang/Exception", ProfileManager.VERSION);
            }
            if (webView != null) {
                url = webView.getUrl();
            } else {
                url = null;
            }
            eventMapBuilderNewBuilder.appendParam("url", url);
            if (webView != null) {
                title = webView.getTitle();
            }
            eventMapBuilderNewBuilder.appendParam("url_site_name", title);
            eventMapBuilderNewBuilder.appendParam("outbound_site", str);
            Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
            return eventMapBuilderNewBuilder;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:102:0x01e4  */
        /* JADX WARN: Removed duplicated region for block: B:170:0x031c  */
        /* JADX WARN: Type inference failed for: r0v47, types: [T, java.lang.Object, java.lang.String] */
        /* JADX WARN: Type inference failed for: r0v88, types: [T, java.lang.String] */
        /* JADX WARN: Type inference failed for: r0v94, types: [T, java.lang.String] */
        /* JADX WARN: Type inference failed for: r0v95, types: [T, java.lang.Object, java.lang.String] */
        /* JADX WARN: Type inference failed for: r13v3, types: [java.util.Map] */
        /* JADX WARN: Type inference failed for: r25v0 */
        /* JADX WARN: Type inference failed for: r25v1, types: [android.net.Uri] */
        /* JADX WARN: Type inference failed for: r25v3 */
        /* JADX WARN: Type inference failed for: r29v0, types: [T, java.lang.String] */
        /* JADX WARN: Type inference failed for: r4v31 */
        /* JADX WARN: Type inference failed for: r4v32, types: [android.content.Context] */
        /* JADX WARN: Type inference failed for: r4v48 */
        /* JADX WARN: Type inference failed for: r9v2 */
        /* JADX WARN: Type inference failed for: r9v3, types: [android.content.Context] */
        /* JADX WARN: Type inference failed for: r9v6 */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final boolean LIZJ(final android.webkit.WebView r28, final java.lang.String r29) {
            /*
                Method dump skipped, instructions count: 835
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.bullet.SearchWebGlobalConfigService.AnonymousClass1.LIZJ(android.webkit.WebView, java.lang.String):boolean");
        }

        @Override // android.webkit.WebViewClient
        public final void onPageFinished(WebView webView, final String str) {
            int height;
            int contentHeight;
            float scale;
            final SearchSynthesisBulletActivity searchSynthesisBulletActivity;
            final String str2;
            String str3;
            final Uri url;
            String strOptString;
            ISchemaData schemaData;
            String queryParameter;
            ISchemaData schemaData2;
            View viewRealView;
            C2218011Bki c2218011BkiLJ;
            String url2;
            SearchWebGlobalConfigService searchWebGlobalConfigService;
            C2218271Bl8 c2218271Bl8;
            SearchWebGlobalConfigService searchWebGlobalConfigService2 = SearchWebGlobalConfigService.this;
            C2218271Bl8 c2218271Bl82 = searchWebGlobalConfigService2.g;
            if (c2218271Bl82 != null) {
                c2218271Bl82.b = true;
            }
            if (webView != null) {
                height = webView.getHeight();
            } else {
                height = 0;
            }
            searchWebGlobalConfigService2.j = height;
            if (webView != null) {
                contentHeight = webView.getContentHeight();
            } else {
                contentHeight = 0;
            }
            float f = contentHeight;
            if (webView != null) {
                scale = webView.getScale();
            } else {
                scale = 0.0f;
            }
            float f2 = f * scale;
            if (f2 != 0.0f && (c2218271Bl8 = (searchWebGlobalConfigService = SearchWebGlobalConfigService.this).g) != null) {
                c2218271Bl8.a = searchWebGlobalConfigService.j / f2;
            }
            C2219021BmL c2219021BmL = SearchWebGlobalConfigService.this.d;
            String strOptString2 = null;
            SccConfig.SccLevel sccLevel = null;
            if (c2219021BmL != null && c2219021BmL.g) {
                WebView webView2 = c2219021BmL.h.get();
                if (webView2 == null || (url2 = webView2.getUrl()) == null) {
                    url2 = str;
                }
                c2219021BmL.LJIIIZ(url2);
            }
            SearchWebGlobalConfigService.this.getClass();
            FragmentActivity fragmentActivityLJJLIIIJLLLLLLLZ = SearchWebGlobalConfigService.LJJLIIIJLLLLLLLZ(webView);
            if ((fragmentActivityLJJLIIIJLLLLLLLZ instanceof SearchSynthesisBulletActivity) && (searchSynthesisBulletActivity = (SearchSynthesisBulletActivity) fragmentActivityLJJLIIIJLLLLLLLZ) != null) {
                final IWebKitViewService iWebKitViewService = this.a;
                if (iWebKitViewService != null && (viewRealView = iWebKitViewService.realView()) != null && (c2218011BkiLJ = C2218071Bko.LJ(viewRealView, false)) != null) {
                    str2 = c2218011BkiLJ.LIZ;
                } else {
                    str2 = null;
                }
                if (searchSynthesisBulletActivity.c.LIZ.isUnknown()) {
                    C2218351BlG.LIZJ(searchSynthesisBulletActivity.c, searchSynthesisBulletActivity.getBulletContext());
                }
                C2218321BlD c2218321BlD = SearchSynthesisBulletActivity.D;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("SearchSynthesisBulletActivity onPageFinished url=");
                sb.append(str);
                String strRelease = StringBuilderCache.release(sb);
                c2218321BlD.getClass();
                C2218321BlD.LIZ(strRelease, str2);
                if (TranscodeSccOptimize.LIZ()) {
                    TranscodeScc.LIZ.getClass();
                    if (str != null && TranscodeScc.LIZIZ.contains(str)) {
                        return;
                    }
                }
                C2218291BlA.LIZ.getClass();
                ((ConcurrentHashMap) C2218291BlA.LIZJ).put("page_finished_time", String.valueOf(System.currentTimeMillis() - C2218291BlA.LIZIZ));
                C2218281Bl9 c2218281Bl9 = searchSynthesisBulletActivity.d;
                PageLoadStatus pageLoadStatus = PageLoadStatus.ON_PAGE_FINISHED;
                c2218281Bl9.getClass();
                Intrinsics.checkNotNullParameter(pageLoadStatus, "<set-?>");
                c2218281Bl9.LJJII = pageLoadStatus;
                searchSynthesisBulletActivity.d.LJJIIZI = false;
                C2218291BlA c2218291BlA = searchSynthesisBulletActivity.e;
                C2218281Bl9 params = searchSynthesisBulletActivity.d;
                c2218291BlA.getClass();
                Intrinsics.checkNotNullParameter(params, "params");
                if (!params.LJII) {
                    params.LJII = true;
                    long jCurrentTimeMillis = System.currentTimeMillis() - params.LJJIII;
                    BulletContext bulletContext = params.LIZ;
                    if (bulletContext != null) {
                        schemaData2 = bulletContext.getSchemaData();
                    } else {
                        schemaData2 = null;
                    }
                    C2218291BlA.LJIILLIIL(c2218291BlA, jCurrentTimeMillis, schemaData2, null, params.LIZIZ.LIZ().getStr(), 4);
                }
                String[] strArr = C703802i9.LIZ;
                String str4 = "";
                if (str == null) {
                    str3 = "";
                } else {
                    str3 = str;
                }
                if (C703802i9.LIZ(str3)) {
                    searchSynthesisBulletActivity.hideLoadingView();
                    return;
                }
                int i = C2218381BlJ.LIZ[searchSynthesisBulletActivity.c.LIZ.ordinal()];
                if (i != 1) {
                    if (i != 2 && i != 3 && i != 4 && i != 5) {
                        throw new NoWhenBranchMatchedException();
                    }
                    if (SearchWebTranscodingOptimizeEnableAB.LIZ()) {
                        if (((Boolean) SearchWebShowTitleBarTimingAB.LIZIZ.getValue()).booleanValue()) {
                            if (iWebKitViewService != null) {
                                sccLevel = iWebKitViewService.getSccLevel();
                            }
                            if (str != null) {
                                str4 = str;
                            }
                            searchSynthesisBulletActivity.t5(sccLevel, str4);
                        }
                        if (TTWebSdk.isTTWebView() && !(!Intrinsics.areEqual(str, searchSynthesisBulletActivity.d.LIZLLL()))) {
                            return;
                        }
                        ALog.d(searchSynthesisBulletActivity.b, "onPageFinished: start transcoding");
                        C2218321BlD.LIZ("SearchSynthesisBulletActivity onPageFinished: handleNovelAndNormalTranscode", str2);
                        if (NovelTranscodeFromServer.LIZ()) {
                            searchSynthesisBulletActivity.r.post(new Runnable() { // from class: X.1Bl1
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    searchSynthesisBulletActivity.w4(iWebKitViewService, str, str2);
                                }
                            });
                            return;
                        } else {
                            searchSynthesisBulletActivity.w4(iWebKitViewService, str, str2);
                            return;
                        }
                    }
                    if (searchSynthesisBulletActivity.d.LJIIL) {
                        searchSynthesisBulletActivity.hideLoadingView();
                        C2218641Blj.LJIILLIIL(3015, "当前页面转码开关关闭，不走转码逻辑");
                        return;
                    }
                    searchSynthesisBulletActivity.showLoadingView();
                    BulletContext bulletContext2 = searchSynthesisBulletActivity.getBulletContext();
                    if (bulletContext2 != null && (schemaData = bulletContext2.getSchemaData()) != null) {
                        url = schemaData.getUrl();
                        if (url != null && (queryParameter = url.getQueryParameter("track_duration_custom_params")) != null) {
                            str4 = queryParameter;
                        }
                    } else {
                        url = null;
                    }
                    try {
                        searchSynthesisBulletActivity.d.LJIIIZ = new JSONObject(str4);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bul.sea11", "chifneestra12di", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    JSONObject jSONObject = searchSynthesisBulletActivity.d.LJIIIZ;
                    if (jSONObject != null && (strOptString = jSONObject.optString("ala_src")) != null) {
                        strOptString2 = strOptString;
                    } else {
                        JSONObject jSONObject2 = searchSynthesisBulletActivity.d.LJIIIZ;
                        if (jSONObject2 != null) {
                            strOptString2 = jSONObject2.optString("token_type");
                        }
                    }
                    TranscodingApi.LIZ.getClass();
                    TranscodingApi.Companion.LIZ().getTranscodingUrl(str, strOptString2).continueWithTask(new Continuation() { // from class: X.1Bl2
                        @Override // bolts.Continuation
                        public final Object then(final Task task) {
                            Object result;
                            TranscodingResponse transcodingResponse;
                            SccConfig.SccLevel sccLevel2;
                            SccConfig.SccLevel sccLevel3;
                            String queryParameter2;
                            String str5 = searchSynthesisBulletActivity.b;
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("request WebTranscode response: ");
                            WebView webView3 = null;
                            if (task != null) {
                                result = task.getResult();
                            } else {
                                result = null;
                            }
                            sb2.append(result);
                            ALog.d(str5, StringBuilderCache.release(sb2));
                            if (task.isCompleted() && (transcodingResponse = (TranscodingResponse) task.getResult()) != null && transcodingResponse.getCode() == 1000) {
                                String str6 = searchSynthesisBulletActivity.b;
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("checkIfNeedShowTranscodeDialog: schemaData uri: ");
                                sb3.append(url);
                                sb3.append(", scc level: ");
                                IKitViewService iKitViewService = iWebKitViewService;
                                if (iKitViewService != null) {
                                    sccLevel2 = iKitViewService.getSccLevel();
                                } else {
                                    sccLevel2 = null;
                                }
                                sb3.append(sccLevel2);
                                sb3.append(", webUrl: ");
                                sb3.append(str);
                                ALog.d(str6, StringBuilderCache.release(sb3));
                                IKitViewService iKitViewService2 = iWebKitViewService;
                                if (iKitViewService2 != null) {
                                    sccLevel3 = iKitViewService2.getSccLevel();
                                } else {
                                    sccLevel3 = null;
                                }
                                if (sccLevel3 == SccConfig.SccLevel.SAFE) {
                                    SearchSynthesisBulletActivity searchSynthesisBulletActivity2 = searchSynthesisBulletActivity;
                                    String str7 = str;
                                    searchSynthesisBulletActivity2.getClass();
                                    if (!SearchSynthesisBulletActivity.e5(str7)) {
                                        SearchSynthesisBulletActivity searchSynthesisBulletActivity3 = searchSynthesisBulletActivity;
                                        searchSynthesisBulletActivity3.d.LJJ = true;
                                        C2218301BlB c2218301BlB = searchSynthesisBulletActivity3.k;
                                        if (c2218301BlB != null) {
                                            c2218301BlB.setSearchBarVisible(true);
                                        }
                                        C2218641Blj.LJIILL();
                                    }
                                    Uri uri = url;
                                    if (uri == null || (queryParameter2 = uri.getQueryParameter("pd")) == null) {
                                        queryParameter2 = "";
                                    }
                                    SearchSynthesisBulletActivity searchSynthesisBulletActivity4 = searchSynthesisBulletActivity;
                                    String str8 = str;
                                    searchSynthesisBulletActivity4.getClass();
                                    if (SearchSynthesisBulletActivity.L4(queryParameter2, str8)) {
                                        View viewRealView2 = iWebKitViewService.realView();
                                        if (viewRealView2 instanceof WebView) {
                                            webView3 = (WebView) viewRealView2;
                                        }
                                        final SynthesisTranscodeViewModel synthesisTranscodeViewModel = (SynthesisTranscodeViewModel) ViewModelProviders.of(searchSynthesisBulletActivity).get(SynthesisTranscodeViewModel.class);
                                        String curUserId = searchSynthesisBulletActivity.r4().getCurUserId();
                                        Intrinsics.checkNotNullExpressionValue(curUserId, "getCurUserId(...)");
                                        if (C2218311BlC.LIZIZ(curUserId)) {
                                            searchSynthesisBulletActivity.showLoadingView();
                                            if (webView3 == null) {
                                                searchSynthesisBulletActivity.hideLoadingView();
                                                C2218641Blj.LJIILLIIL(3010, "webView 为空");
                                                return task;
                                            }
                                            SearchSynthesisBulletActivity searchSynthesisBulletActivity5 = searchSynthesisBulletActivity;
                                            synthesisTranscodeViewModel.al1(task, webView3, searchSynthesisBulletActivity5.d.LJIIIZ, searchSynthesisBulletActivity5.c);
                                            return task;
                                        }
                                        ALog.d("search_bullet", "SearchSynthesisBulletActivity.checkIfNeedShowTranscodeDialog: call shouldShowTranscodeDialog ");
                                        if (C2218311BlC.LJFF(searchSynthesisBulletActivity.r4(), true)) {
                                            TranscodeDialog transcodeDialog = TranscodeDialog.LIZ;
                                            SearchSynthesisBulletActivity searchSynthesisBulletActivity6 = searchSynthesisBulletActivity;
                                            JSONObject jSONObject3 = searchSynthesisBulletActivity6.d.LJIIIZ;
                                            IAccountUserService iAccountUserServiceR4 = searchSynthesisBulletActivity6.r4();
                                            final SearchSynthesisBulletActivity searchSynthesisBulletActivity7 = searchSynthesisBulletActivity;
                                            final String str9 = str;
                                            InterfaceC2218821Bm1 interfaceC2218821Bm1 = new InterfaceC2218821Bm1() { // from class: X.1Bl3
                                                @Override // X.InterfaceC2218821Bm1
                                                public final void LIZIZ() {
                                                    ALog.d("search_bullet", "SearchSynthesisBulletActivity.doNotTranscode: 547   tempTranscodeOff = true");
                                                    searchSynthesisBulletActivity7.d.LJIIL = true;
                                                    SearchSynthesisBulletActivity searchSynthesisBulletActivity8 = searchSynthesisBulletActivity7;
                                                    searchSynthesisBulletActivity8.d.LJIJJLI = true;
                                                    String curUserId2 = searchSynthesisBulletActivity8.r4().getCurUserId();
                                                    Intrinsics.checkNotNullExpressionValue(curUserId2, "getCurUserId(...)");
                                                    C2218311BlC.LJII(curUserId2, false);
                                                    TranscodeDialog transcodeDialog2 = TranscodeDialog.LIZ;
                                                    String curUserId3 = searchSynthesisBulletActivity7.r4().getCurUserId();
                                                    Intrinsics.checkNotNullExpressionValue(curUserId3, "getCurUserId(...)");
                                                    SearchSynthesisBulletActivity searchSynthesisBulletActivity9 = searchSynthesisBulletActivity7;
                                                    AutoRTLImageView autoRTLImageView = (AutoRTLImageView) searchSynthesisBulletActivity9.y.getValue();
                                                    transcodeDialog2.getClass();
                                                    TranscodeDialog.LJ(searchSynthesisBulletActivity9, autoRTLImageView, curUserId3);
                                                    searchSynthesisBulletActivity7.hideLoadingView();
                                                }

                                                @Override // X.InterfaceC2218821Bm1
                                                public final void LIZ(FragmentActivity fragmentActivity, WebView webView4, JSONObject jSONObject4) {
                                                    searchSynthesisBulletActivity7.d.LJIIL = false;
                                                    SearchSynthesisBulletActivity searchSynthesisBulletActivity8 = searchSynthesisBulletActivity7;
                                                    searchSynthesisBulletActivity8.d.LJIJJ = true;
                                                    searchSynthesisBulletActivity8.showLoadingView();
                                                    if (fragmentActivity == null) {
                                                        searchSynthesisBulletActivity7.hideLoadingView();
                                                        C2218641Blj.LJIILLIIL(3009, "activity 为空");
                                                        return;
                                                    }
                                                    if (webView4 == null) {
                                                        searchSynthesisBulletActivity7.hideLoadingView();
                                                        C2218641Blj.LJIILLIIL(3010, "webView 为空");
                                                        return;
                                                    }
                                                    String str10 = str9;
                                                    if (str10 != null && str10.length() != 0) {
                                                        synthesisTranscodeViewModel.al1(task, webView4, jSONObject4, searchSynthesisBulletActivity7.c);
                                                    } else {
                                                        searchSynthesisBulletActivity7.hideLoadingView();
                                                        C2218641Blj.LJIILLIIL(3005, "转码链接失效或为空");
                                                    }
                                                }
                                            };
                                            transcodeDialog.getClass();
                                            TranscodeDialog.LIZIZ(jSONObject3, searchSynthesisBulletActivity6, webView3, iAccountUserServiceR4, interfaceC2218821Bm1);
                                            return task;
                                        }
                                        String curUserId2 = searchSynthesisBulletActivity.r4().getCurUserId();
                                        Intrinsics.checkNotNullExpressionValue(curUserId2, "getCurUserId(...)");
                                        C2218311BlC.LJII(curUserId2, false);
                                        searchSynthesisBulletActivity.hideLoadingView();
                                        C2218641Blj.LJIILLIIL(3008, "未开转码开关，不走转码逻辑");
                                        return task;
                                    }
                                    searchSynthesisBulletActivity.k4(3016, "全网垂搜页面，不走转码逻辑");
                                    return task;
                                }
                                searchSynthesisBulletActivity.k4(3013, "scc 拦截，不走转码逻辑");
                                return task;
                            }
                            searchSynthesisBulletActivity.k4(3014, "transcode接口不通，不走转码逻辑");
                            return task;
                        }
                    }, Task.UI_THREAD_EXECUTOR);
                    return;
                }
                VideoTranscodeHelper videoTranscodeHelperT4 = searchSynthesisBulletActivity.t4();
                if (videoTranscodeHelperT4 == null) {
                    return;
                }
                videoTranscodeHelperT4.LJFF(iWebKitViewService, searchSynthesisBulletActivity.n, searchSynthesisBulletActivity, str, VideoTranscodeTiming.ON_PAGE_FINISHED);
            }
        }

        public static boolean LIZLLL(AnonymousClass1 anonymousClass1, WebView webView, String str) {
            if (C0WN4.LIZIZ(webView, HostLancetType.MultiPlatformLancet)) {
                return anonymousClass1.LIZJ(webView, str);
            }
            boolean zShouldOverrideUrlLoading = SecurityServiceImpl.LJIIIIZZ().businessMutiPlatformSafeCall().shouldOverrideUrlLoading(webView, str);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(anonymousClass1.getClass().getCanonicalName());
            sb.append("@");
            sb.append(anonymousClass1.hashCode());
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
            return anonymousClass1.LIZJ(webView, str);
        }

        @Override // com.bytedance.ies.bullet.service.base.web.WebViewClientDelegate
        public final void onReceivedError(WebView webView, IWebResourceRequest iWebResourceRequest, IWebResourceError iWebResourceError) {
            SearchSynthesisBulletActivity searchSynthesisBulletActivity;
            C2218281Bl9 c2218281Bl9;
            Uri url;
            Integer numValueOf;
            CharSequence description;
            final int iIntValue;
            super.onReceivedError(webView, iWebResourceRequest, iWebResourceError);
            SearchWebGlobalConfigService.this.getClass();
            FragmentActivity fragmentActivityLJJLIIIJLLLLLLLZ = SearchWebGlobalConfigService.LJJLIIIJLLLLLLLZ(webView);
            final ISchemaData schemaData = null;
            if ((fragmentActivityLJJLIIIJLLLLLLLZ instanceof SearchSynthesisBulletActivity) && (searchSynthesisBulletActivity = (SearchSynthesisBulletActivity) fragmentActivityLJJLIIIJLLLLLLLZ) != null && (c2218281Bl9 = searchSynthesisBulletActivity.d) != null) {
                C2218291BlA c2218291BlA = C2218291BlA.LIZ;
                if (iWebResourceRequest != null) {
                    url = iWebResourceRequest.getUrl();
                } else {
                    url = null;
                }
                final String strValueOf = String.valueOf(url);
                if (iWebResourceError != null) {
                    numValueOf = Integer.valueOf(iWebResourceError.getErrorCode());
                    description = iWebResourceError.getDescription();
                } else {
                    numValueOf = null;
                    description = null;
                }
                final String strValueOf2 = String.valueOf(description);
                c2218291BlA.getClass();
                c2218281Bl9.LJIIJ = numValueOf;
                c2218281Bl9.LJIIJJI = strValueOf2;
                final long jCurrentTimeMillis = System.currentTimeMillis() - c2218281Bl9.LJJIII;
                if (numValueOf != null) {
                    iIntValue = numValueOf.intValue();
                } else {
                    iIntValue = -1;
                }
                BulletContext bulletContext = c2218281Bl9.LIZ;
                if (bulletContext != null) {
                    schemaData = bulletContext.getSchemaData();
                }
                final String str = c2218281Bl9.LIZIZ.LIZ().getStr();
                Task.call(new Callable() { // from class: X.0gqY
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                        C2218291BlA c2218291BlA2 = C2218291BlA.LIZ;
                        ISchemaData iSchemaData = schemaData;
                        Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
                        c2218291BlA2.getClass();
                        C2218291BlA.LIZLLL(iSchemaData, eventMapBuilderNewBuilder);
                        eventMapBuilderNewBuilder.appendParam("err_no", iIntValue);
                        eventMapBuilderNewBuilder.appendParam("err_msg", strValueOf2);
                        eventMapBuilderNewBuilder.appendParam("duration", jCurrentTimeMillis);
                        eventMapBuilderNewBuilder.appendParam("page_type", str);
                        if (DefaultPathUtils.INSTANCE.isNotNullOrEmpty(strValueOf)) {
                            eventMapBuilderNewBuilder.appendParam("url", strValueOf);
                        }
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("search_web_load_fail", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.bullet.utils.SearchSynthesisMobHelper", "com.ss.android.ugc.aweme.bullet.utils.SearchSynthesisMobHelper$mobSearchWebLoadFailInner$1", "call", "()V", "0");
                        return Unit.INSTANCE;
                    }
                }, ThreadPoolHelper.getBackgroundExecutor());
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:103:0x021a  */
        /* JADX WARN: Removed duplicated region for block: B:150:? A[RETURN, SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:68:0x0142  */
        /* JADX WARN: Removed duplicated region for block: B:89:0x01c3  */
        @Override // android.webkit.WebViewClient
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void onPageStarted(android.webkit.WebView r30, java.lang.String r31, android.graphics.Bitmap r32) throws java.lang.Throwable {
            /*
                Method dump skipped, instructions count: 844
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.bullet.SearchWebGlobalConfigService.AnonymousClass1.onPageStarted(android.webkit.WebView, java.lang.String, android.graphics.Bitmap):void");
        }
    }

    public static void LJJLIL(int i, long j) {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("error_code", i);
        jSONObject.put("time", j);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("search_web_porn_classify_helper_init_fail", jSONObject, "com.ss.android.ugc.aweme.bullet.SearchWebGlobalConfigService", "com.ss.android.ugc.aweme.bullet.SearchWebGlobalConfigService", "mobPornClassifyHelperInitFail", "(IJ)V", "0");
    }

    public final String LJJLIIJ(Context context, WebView webView) {
        String userAgentString;
        WebSettings settings;
        if (webView != null && (settings = webView.getSettings()) != null) {
            userAgentString = settings.getUserAgentString();
        } else {
            userAgentString = null;
        }
        if (!StringUtils.isEmpty(userAgentString)) {
            l = userAgentString;
            return userAgentString;
        }
        if (!StringUtils.isEmpty(l)) {
            return l;
        }
        String webViewDefaultUserAgent = JellyBeanMR1V17Compat.getWebViewDefaultUserAgent(context);
        l = webViewDefaultUserAgent;
        if (!StringUtils.isEmpty(webViewDefaultUserAgent)) {
            return l;
        }
        if (!f8776m && webView == null && context != null && (context instanceof Activity)) {
            f8776m = true;
            try {
                WebView webView2 = new WebView(context);
                l = webView2.getSettings().getUserAgentString();
                webView2.destroy();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.bul.sea30", "gwevdefusag", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        return l;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0173 A[LOOP:1: B:46:0x016d->B:48:0x0173, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x01a7  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x01b4  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x01bd  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x01d0  */
    @Override // com.bytedance.ies.bullet.kit.web.service.BaseWebGlobalConfigService, com.bytedance.ies.bullet.kit.web.service.IWebGlobalConfigService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void applySettings(android.webkit.WebSettings r26, android.webkit.WebView r27, com.bytedance.ies.bullet.core.model.context.ContextProviderFactory r28) {
        /*
            Method dump skipped, instructions count: 772
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.bullet.SearchWebGlobalConfigService.applySettings(android.webkit.WebSettings, android.webkit.WebView, com.bytedance.ies.bullet.core.model.context.ContextProviderFactory):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LJJLJ(android.content.Context r11, java.lang.String r12, java.lang.String r13, java.lang.String r14, java.util.Map r15, android.net.Uri r16) {
        /*
            java.lang.String r1 = "token_type"
            com.bytedance.bpea.cert.token.TokenCert$Companion r0 = com.bytedance.bpea.cert.token.TokenCert.Companion
            r2 = r14
            com.bytedance.bpea.cert.token.TokenCert r8 = r0.with(r2)
            java.util.LinkedHashMap r5 = new java.util.LinkedHashMap
            r5.<init>()
            r6 = r13
            boolean r0 = android.text.TextUtils.isEmpty(r6)
            if (r0 != 0) goto L1a
            java.lang.String r0 = "__CONTAINER_LOAD_URL__"
            r5.put(r0, r6)
        L1a:
            r0 = r16
            if (r0 == 0) goto L1f
            goto L21
        L1f:
            r0 = 0
            goto L2c
        L21:
            java.lang.String r0 = r0.getQueryParameter(r1)     // Catch: java.lang.Throwable -> L30
            if (r0 == 0) goto L1f
            r5.put(r1, r0)     // Catch: java.lang.Throwable -> L30
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L30
        L2c:
            kotlin.Result.m1866constructorimpl(r0)     // Catch: java.lang.Throwable -> L30
            goto L43
        L30:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.bul.sea30"
            java.lang.String r2 = "startAppActivityByBpea"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r0)
        L43:
            r0 = r15
            if (r0 == 0) goto L49
            r5.putAll(r0)
        L49:
            r8.attachCustomInfo(r5)
            r7 = 0
            r9 = 1
            r10 = 0
            r5 = r12
            r4 = r11
            boolean r0 = com.ss.android.newmedia.data.AppBaseUtils.startAdsAppActivity(r4, r5, r6, r7, r8, r9, r10)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.bullet.SearchWebGlobalConfigService.LJJLJ(android.content.Context, java.lang.String, java.lang.String, java.lang.String, java.util.Map, android.net.Uri):boolean");
    }
}
