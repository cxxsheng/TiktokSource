package com.ss.android.ugc.aweme.bullet;

import X.C1181120gjT;
import X.C1217340hft;
import X.C1490610ome;
import X.C1532150pre;
import X.C1684790tpq;
import X.C1684810tps;
import X.C2217731BkG;
import X.C2217821BkP;
import X.C2218291BlA;
import X.C850710XIs;
import android.app.Activity;
import android.graphics.Bitmap;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.Forest;
import com.bytedance.forest.model.RequestParams;
import com.bytedance.forest.model.Response;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.bullet.core.IBulletLifeCycle;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.lynx.webview.extension.TTWebViewExtension;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.example.webviewclient_hook_library.WebViewClientUtils;
import com.ss.android.ugc.aweme.bullet.VideoPreTranscodeHelper;
import com.ss.android.ugc.aweme.bullet.transcode.PageType;
import com.ss.android.ugc.aweme.bullet.transcode.TranscodeCommonLogicProcessor;
import com.ss.android.ugc.aweme.bullet.transcode.ab.VideoTranscodeGecko;
import com.ss.android.ugc.aweme.bullet.transcode.jsb.SearchTranscodeWebViewJSB;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import java.io.InputStream;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.Collection;
import java.util.Iterator;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS329S0000000_31;
import kotlin.jvm.internal.ALambdaS104S1300000_47;
import kotlin.jvm.internal.ALambdaS221S1100000_47;
import kotlin.jvm.internal.ALambdaS928S0100000_44;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public final class VideoPreTranscodeHelper {
    public static volatile boolean LIZLLL;
    public static final VideoPreTranscodeHelper LIZ = new VideoPreTranscodeHelper();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS329S0000000_31.get$arr$(260));
    public static final ConcurrentHashMap<String, C2217821BkP> LIZJ = new ConcurrentHashMap<>();
    public static final ConcurrentHashMap<String, WeakReference<IKitViewService>> LJ = new ConcurrentHashMap<>();
    public static final ConcurrentLinkedQueue<C1490610ome> LJFF = new ConcurrentLinkedQueue<>();

    public static void LIZ() {
        if (ABManager.getInstance().getIntValue(true, "keep_pre_transcode_data_when_exit_search_page", 31744, 0) != 1) {
            LIZJ.clear();
        }
        LIZLLL = false;
        Collection<WeakReference<IKitViewService>> collectionValues = LJ.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        Iterator<T> it = collectionValues.iterator();
        while (it.hasNext()) {
            IKitViewService iKitViewService = (IKitViewService) ((Reference) it.next()).get();
            if (iKitViewService != null) {
                IKitViewService.DefaultImpls.destroy$default(iKitViewService, false, 1, null);
            }
        }
        LJ.clear();
    }

    public final synchronized void LIZIZ(final long j, final String url, final String mobParams) {
        FragmentActivity fragmentActivity;
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(mobParams, "mobParams");
        System.currentTimeMillis();
        C2217821BkP c2217821BkP = LIZJ.get(url);
        if (c2217821BkP != null && System.currentTimeMillis() - c2217821BkP.LJ < c2217821BkP.LIZLLL) {
            return;
        }
        if (LIZLLL) {
            LJFF.add(new C1490610ome(url, j, mobParams));
            return;
        }
        LIZLLL = true;
        C2218291BlA c2218291BlA = C2218291BlA.LIZ;
        String str = PageType.VIDEO.getStr();
        c2218291BlA.getClass();
        C2218291BlA.LJII(url, str, mobParams);
        C2218291BlA.LJJ(1, url, "transcode_process_total", true);
        final C2217731BkG c2217731BkG = new C2217731BkG();
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        c2217731BkG.LIZLLL = string;
        final C1684810tps c1684810tps = new C1684810tps(null);
        c1684810tps.LIZJ = c2217731BkG;
        C1684790tpq c1684790tpq = c1684810tps.LIZIZ;
        if (c1684790tpq != null) {
            c1684790tpq.LIZJ = c2217731BkG;
        }
        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        if ((currentActivity instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) currentActivity) != null) {
            BulletContainerView bulletContainerView = new BulletContainerView(fragmentActivity, null, 0);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(bulletContainerView, new ViewGroup.LayoutParams((int) C850710XIs.LIZIZ(1), (int) C850710XIs.LIZIZ(1)));
            Uri uri = Uri.parse(url);
            Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
            bulletContainerView.loadUri(uri, null, null, new IBulletLifeCycle.Base() { // from class: X.1BkX
                public IKitViewService a;

                @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
                public final void onLoadFail(Uri uri2, Throwable e) {
                    Intrinsics.checkNotNullParameter(uri2, "uri");
                    Intrinsics.checkNotNullParameter(e, "e");
                    super.onLoadFail(uri2, e);
                    IKitViewService iKitViewService = this.a;
                    if (iKitViewService != null) {
                        IKitViewService.DefaultImpls.destroy$default(iKitViewService, false, 1, null);
                    }
                    VideoPreTranscodeHelper videoPreTranscodeHelper = VideoPreTranscodeHelper.LIZ;
                    VideoPreTranscodeHelper.LIZLLL = false;
                    C2218291BlA c2218291BlA2 = C2218291BlA.LIZ;
                    String str2 = url;
                    c2218291BlA2.getClass();
                    C2218291BlA.LJIJJ(1, 1, str2, "原网页死链，转码失败");
                }

                @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
                public final void onKitViewCreate(Uri uri2, final IKitViewService iKitViewService) throws JSONException {
                    WebView webView;
                    Intrinsics.checkNotNullParameter(uri2, "uri");
                    super.onKitViewCreate(uri2, iKitViewService);
                    this.a = iKitViewService;
                    VideoPreTranscodeHelper videoPreTranscodeHelper = VideoPreTranscodeHelper.LIZ;
                    final String str2 = url;
                    C1684810tps c1684810tps2 = c1684810tps;
                    final C2217731BkG c2217731BkG2 = c2217731BkG;
                    final long j2 = j;
                    final String str3 = mobParams;
                    View viewRealView = null;
                    if (iKitViewService != null) {
                        viewRealView = iKitViewService.realView();
                    }
                    if ((viewRealView instanceof WebView) && (webView = (WebView) viewRealView) != null) {
                        TTWebViewExtension tTWebViewExtension = new TTWebViewExtension(webView);
                        if (tTWebViewExtension.enableFeature("ttmp", true)) {
                            c2217731BkG2.LJIIIIZZ = true;
                            tTWebViewExtension.addPluginFactory(c1684810tps2);
                        }
                        SearchTranscodeWebViewJSB searchTranscodeWebViewJSB = new SearchTranscodeWebViewJSB(null, PageType.VIDEO, "11", c2217731BkG2, true, null);
                        searchTranscodeWebViewJSB.setCommonLogicProcessor(new TranscodeCommonLogicProcessor(searchTranscodeWebViewJSB));
                        webView.addJavascriptInterface(searchTranscodeWebViewJSB, "WebTranscodeJSBridge");
                        GlobalProxyLancet.com_ss_android_ugc_aweme_bullet_lancet_SSWebViewLancet_setNoNullWebViewClient_com_bytedance_ies_security_lancet_web_WebViewCSRFLancet_setWebViewClient(webView, new WebViewClient() { // from class: X.1BkZ
                            public boolean LIZ;

                            @Override // android.webkit.WebViewClient
                            public final boolean onRenderProcessGone(WebView webView2, RenderProcessGoneDetail renderProcessGoneDetail) {
                                return WebViewClientUtils.insertActionInMethod(webView2, renderProcessGoneDetail);
                            }

                            public final void LIZ() throws JSONException {
                                View viewRealView2;
                                final WebView webView2;
                                if (!this.LIZ) {
                                    this.LIZ = true;
                                    VideoPreTranscodeHelper videoPreTranscodeHelper2 = VideoPreTranscodeHelper.LIZ;
                                    IKitViewService iKitViewService2 = iKitViewService;
                                    final C2217731BkG c2217731BkG3 = c2217731BkG2;
                                    final String str4 = str2;
                                    final long j3 = j2;
                                    String str5 = str3;
                                    String host = null;
                                    if (iKitViewService2 != null) {
                                        viewRealView2 = iKitViewService2.realView();
                                    } else {
                                        viewRealView2 = null;
                                    }
                                    if (viewRealView2 instanceof WebView) {
                                        webView2 = (WebView) viewRealView2;
                                        if (webView2 != null) {
                                            StringBuilder sb = StringBuilderCache.get();
                                            sb.append("window.__douyinSearchParams=");
                                            sb.append(str5);
                                            webView2.evaluateJavascript(StringBuilderCache.release(sb), null);
                                            StringBuilder sb2 = StringBuilderCache.get();
                                            sb2.append("window.__douyinSearchVideoTranscodeMark='");
                                            sb2.append(c2217731BkG3.LIZLLL);
                                            sb2.append('\'');
                                            webView2.evaluateJavascript(StringBuilderCache.release(sb2), null);
                                        }
                                    } else {
                                        webView2 = null;
                                    }
                                    final String strLIZ = C2218181Bkz.LIZ();
                                    final String strLIZIZ = VideoTranscodeGecko.LIZIZ();
                                    final String strLIZ2 = VideoTranscodeGecko.LIZ();
                                    final ALambdaS928S0100000_44 aLambdaS928S0100000_44 = new ALambdaS928S0100000_44(webView2, 52);
                                    final long jCurrentTimeMillis = System.currentTimeMillis();
                                    Forest forest = (Forest) VideoPreTranscodeHelper.LIZIZ.getValue();
                                    RequestParams requestParams = new RequestParams(null, 1, null);
                                    requestParams.setChannel(strLIZIZ);
                                    requestParams.setBundle(strLIZ2);
                                    forest.fetchResourceAsync(strLIZ, requestParams, new Function1<Response, Unit>() { // from class: com.ss.android.ugc.aweme.bullet.VideoPreTranscodeHelper$injectJavaScript$2
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        /* JADX WARN: Multi-variable type inference failed */
                                        {
                                            super(1);
                                        }

                                        @Override // kotlin.jvm.functions.Function1
                                        public /* bridge */ /* synthetic */ Unit invoke(Response response) throws JSONException {
                                            String strLIZ3;
                                            Response response2 = response;
                                            Intrinsics.checkNotNullParameter(response2, "response");
                                            JSONObject jSONObject = new JSONObject();
                                            String str6 = strLIZIZ;
                                            String str7 = strLIZ2;
                                            String str8 = strLIZ;
                                            jSONObject.put("channel", str6);
                                            jSONObject.put("bundle", str7);
                                            jSONObject.put("url", str8);
                                            jSONObject.put("result", response2.isSucceed() ? 1 : 0);
                                            if (response2.isSucceed()) {
                                                jSONObject.put("source_version", response2.getVersion());
                                                jSONObject.put("source_from", response2.getFrom());
                                                jSONObject.put("origin_from", response2.getOriginFrom());
                                                jSONObject.put("is_cache", response2.isCache() ? 1 : 0);
                                                jSONObject.put("is_online", !C1532150pre.LJII() ? 1 : 0);
                                                InputStream inputStreamProvideInputStream = response2.provideInputStream();
                                                if (inputStreamProvideInputStream != null) {
                                                    strLIZ3 = C1217340hft.LIZ(inputStreamProvideInputStream);
                                                } else {
                                                    strLIZ3 = null;
                                                }
                                                if (strLIZ3 != null) {
                                                    try {
                                                        jSONObject.put("js", strLIZ3.subSequence(0, 50));
                                                    } catch (Throwable th) {
                                                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.bul.VideoPreTranscodeHelper$injectJavaScript$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                                                    }
                                                    C2218291BlA c2218291BlA2 = C2218291BlA.LIZ;
                                                    String str9 = str4;
                                                    c2218291BlA2.getClass();
                                                    C2218291BlA.LJJ(1, str9, "fe_script_transcode", true);
                                                    WebView webView3 = webView2;
                                                    if (webView3 != null) {
                                                        webView3.evaluateJavascript(strLIZ3, null);
                                                    }
                                                } else {
                                                    jSONObject.put("js", "null");
                                                    C1181120gjT.LIZLLL("VideoPreTranscodeHelper", "channel=" + strLIZIZ + " bundle=" + strLIZ2 + " js fetch succeed, but js is null");
                                                    C2218291BlA c2218291BlA3 = C2218291BlA.LIZ;
                                                    String str10 = str4;
                                                    c2218291BlA3.getClass();
                                                    C2218291BlA.LJIJJ(1, 6, str10, "转码脚本下载失败，转码失败");
                                                }
                                            } else {
                                                C1181120gjT.LIZLLL("VideoPreTranscodeHelper", "channel=" + strLIZIZ + " bundle=" + strLIZ2 + " js fetch failed, errorInfo=" + response2.getErrorInfo());
                                                C2218291BlA c2218291BlA4 = C2218291BlA.LIZ;
                                                String str11 = str4;
                                                c2218291BlA4.getClass();
                                                C2218291BlA.LJIJJ(1, 6, str11, "转码脚本下载失败，转码失败");
                                            }
                                            Function1<Boolean, Unit> function1 = aLambdaS928S0100000_44;
                                            if (function1 != null) {
                                                function1.invoke(Boolean.valueOf(response2.isSucceed()));
                                            }
                                            jSONObject.put("inject_time", System.currentTimeMillis() - jCurrentTimeMillis);
                                            TrackerAttributionWrapper.mobClickHelperOnEventV3("search_video_transcode_js_fetch_result", jSONObject, "com.ss.android.ugc.aweme.bullet.VideoPreTranscodeHelper", "com.ss.android.ugc.aweme.bullet.VideoPreTranscodeHelper$injectJavaScript$2", "invoke", "(Lcom/bytedance/forest/model/Response;)V", "0");
                                            return Unit.INSTANCE;
                                        }
                                    });
                                    JSONObject jSONObject = new JSONObject();
                                    jSONObject.put("url", str4);
                                    Uri uri3 = Uri.parse(str4);
                                    if (uri3 != null) {
                                        host = uri3.getHost();
                                    }
                                    jSONObject.put("host", host);
                                    jSONObject.put("is_pre_transcode", 1);
                                    c2217731BkG3.LIZIZ(c2217731BkG3.LIZLLL, new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.bullet.VideoPreTranscodeHelper$handleVideoPreTranscode$2
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(0);
                                        }

                                        @Override // kotlin.jvm.functions.Function0
                                        public /* bridge */ /* synthetic */ Unit invoke() {
                                            if (c2217731BkG3.LJFF) {
                                                VideoPreTranscodeHelper videoPreTranscodeHelper3 = VideoPreTranscodeHelper.LIZ;
                                                VideoPreTranscodeHelper.LIZJ.put(str4, new C2217821BkP(c2217731BkG3.LIZJ, c2217731BkG3.LIZIZ, j3, System.currentTimeMillis(), false, c2217731BkG3.LJII));
                                            }
                                            return Unit.INSTANCE;
                                        }
                                    }, new ALambdaS221S1100000_47(c2217731BkG3, str4, 13), new ALambdaS104S1300000_47(c2217731BkG3, jSONObject, str4, iKitViewService2, 6));
                                    C2218291BlA c2218291BlA2 = C2218291BlA.LIZ;
                                    String str6 = str2;
                                    c2218291BlA2.getClass();
                                    C2218291BlA.LJJ(1, str6, "original_website_load", false);
                                }
                            }

                            @Override // android.webkit.WebViewClient
                            public final void onPageCommitVisible(WebView webView2, String str4) throws JSONException {
                                super.onPageCommitVisible(webView2, str4);
                                LIZ();
                            }

                            @Override // android.webkit.WebViewClient
                            public final void onPageFinished(WebView webView2, String str4) throws JSONException {
                                super.onPageFinished(webView2, str4);
                                LIZ();
                            }

                            @Override // android.webkit.WebViewClient
                            public final void onPageStarted(WebView webView2, String str4, Bitmap bitmap) {
                                super.onPageStarted(webView2, str4, bitmap);
                                C2218291BlA c2218291BlA2 = C2218291BlA.LIZ;
                                String str5 = str2;
                                c2218291BlA2.getClass();
                                C2218291BlA.LJJ(1, str5, "original_website_load", true);
                            }
                        });
                    }
                    VideoPreTranscodeHelper.LJ.put(url, new WeakReference<>(iKitViewService));
                }

                @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
                public final void onKitViewDestroy(Uri uri2, IKitViewService iKitViewService, Throwable th) {
                    Intrinsics.checkNotNullParameter(uri2, "uri");
                    super.onKitViewDestroy(uri2, iKitViewService, th);
                    VideoPreTranscodeHelper videoPreTranscodeHelper = VideoPreTranscodeHelper.LIZ;
                    VideoPreTranscodeHelper.LIZLLL = false;
                    VideoPreTranscodeHelper.LJ.remove(url);
                }
            });
        }
    }
}
