package com.ss.android.ugc.aweme.bullet;

import X.C09DR;
import X.C101Z;
import X.C1181120gjT;
import X.C1217340hft;
import X.C1532150pre;
import X.C1549980qKP;
import X.C1549990qKQ;
import X.C1684790tpq;
import X.C1684800tpr;
import X.C1684810tps;
import X.C2177391A3i;
import X.C2217731BkG;
import X.C2218001Bkh;
import X.C2218011Bki;
import X.C2218071Bko;
import X.C2218181Bkz;
import X.C2218281Bl9;
import X.C2218291BlA;
import X.InterfaceC1684230tow;
import X.RunnableC2217511Bju;
import Y.ACListenerS40S0100000_2;
import android.app.Dialog;
import android.content.Context;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.FrameLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.infopanel.DuxInfoPanelView;
import com.bytedance.dux.infopanel.action.DuxInfoPanelDoubleBtnActionView;
import com.bytedance.dux.panel.DuxBasePanelDialog;
import com.bytedance.dux.panel.DuxBasicPanel;
import com.bytedance.dux.panel.header.BasicPanelDefaultHeader;
import com.bytedance.dux.toast.DuxToastCenterLocation;
import com.bytedance.forest.model.RequestParams;
import com.bytedance.forest.model.Response;
import com.bytedance.ies.bullet.core.BulletContext;
import com.bytedance.ies.bullet.core.IBulletLifeCycle;
import com.bytedance.ies.bullet.service.base.BaseViewService;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.service.base.ILoadingView;
import com.bytedance.ies.bullet.service.schema.ISchemaData;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.bytedance.ies.security.SecurityServiceImpl;
import com.bytedance.ies.security.processor.IWebApiProcessorV2;
import com.bytedance.lynx.webview.extension.TTWebViewExtension;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.example.webviewclient_hook_library.WebViewClientUtils;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.bullet.SearchSynthesisBulletActivity;
import com.ss.android.ugc.aweme.bullet.VideoTranscodeHelper;
import com.ss.android.ugc.aweme.bullet.experiments.HostLancetType;
import com.ss.android.ugc.aweme.bullet.transcode.PageType;
import com.ss.android.ugc.aweme.bullet.transcode.SynthesisTranscodeViewModel;
import com.ss.android.ugc.aweme.bullet.transcode.TranscodeBlackList$Video;
import com.ss.android.ugc.aweme.bullet.transcode.TranscodeCommonLogicProcessor;
import com.ss.android.ugc.aweme.bullet.transcode.TranscodeLog;
import com.ss.android.ugc.aweme.bullet.transcode.ab.SearchWebMovieSiteUseNAPlayer;
import com.ss.android.ugc.aweme.bullet.transcode.ab.TranscodeSccOptimize;
import com.ss.android.ugc.aweme.bullet.transcode.ab.TranscodeSccOptimizeNotHideShowPage;
import com.ss.android.ugc.aweme.bullet.transcode.ab.VideoTranscodeGecko;
import com.ss.android.ugc.aweme.bullet.transcode.ab.VideoTranscodeNAPlayerGeckoMinVersion;
import com.ss.android.ugc.aweme.bullet.transcode.ab.VideoTranscodeRenderGecko;
import com.ss.android.ugc.aweme.bullet.transcode.ab.VideoTranscodeUseNativePlayer;
import com.ss.android.ugc.aweme.bullet.transcode.jsb.SearchTranscodeWebViewJSB;
import com.ss.android.ugc.aweme.bullet.transcode.video.player.VideoTranscodePlayer;
import com.ss.android.ugc.aweme.bullet.views.BulletLoadView;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.discover.api.SearchApi;
import com.ss.android.ugc.aweme.net.NetWorkMonitorGlobalConfig;
import com.ss.android.ugc.aweme.net.model.InterceptActionEnum;
import com.ss.android.ugc.aweme.net.model.InterceptContext;
import com.ss.android.ugc.aweme.net.monitor.NetWorkMonitorManager;
import com.ss.android.ugc.aweme.teen.api.TeenInnerServiceProxy;
import com.ss.android.ugc.aweme.utils.GeckoUtils;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.io.InputStream;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;
import kotlin.jvm.internal.ALambdaS104S1300000_47;
import kotlin.jvm.internal.ALambdaS171S1100000_47;
import kotlin.jvm.internal.ALambdaS171S1200000_47;
import kotlin.jvm.internal.ALambdaS221S1100000_47;
import kotlin.jvm.internal.ALambdaS517S0200000_44;
import kotlin.jvm.internal.ALambdaS878S0100000_47;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public final class VideoTranscodeHelper {
    public static final /* synthetic */ int LJJI = 0;
    public final BulletContainerView LIZ;
    public final ViewGroup LIZIZ;
    public final SearchSynthesisBulletActivity LIZJ;
    public final BulletContext LIZLLL;
    public final Lazy LJ;
    public final Map<String, Boolean> LJFF;
    public C2218001Bkh LJI;
    public boolean LJII;
    public volatile String LJIIIIZZ;
    public boolean LJIIIZ;
    public RunnableC2217511Bju LJIIJ;
    public volatile boolean LJIIJJI;
    public long LJIIL;
    public C1684800tpr LJIILIIL;
    public final C1549990qKQ LJIILJJIL;
    public final C1549980qKP LJIILL;
    public C2217731BkG LJIILLIIL;
    public final C1684810tps LJIIZILJ;
    public int LJIJ;
    public DuxBasicPanel LJIJI;
    public boolean LJIJJ;
    public BulletContainerView LJIJJLI;
    public boolean LJIL;
    public volatile boolean LJJ;

    public final boolean LIZIZ() {
        if (this.LJIILLIIL.LJFF && Intrinsics.areEqual(this.LJIILLIIL.LJII, "play")) {
            return true;
        }
        return false;
    }

    public final void LJIIL() {
        View viewRealView;
        ViewGroup viewGroup;
        WebView webView;
        IKitViewService kitView;
        C1684800tpr c1684800tpr = this.LJIILIIL;
        if (c1684800tpr != null) {
            c1684800tpr.LIZ();
        }
        this.LJJ = false;
        this.LIZ.setVisibility(0);
        BulletContainerView bulletContainerView = this.LJIJJLI;
        if (bulletContainerView != null && (kitView = bulletContainerView.getKitView()) != null) {
            viewRealView = kitView.realView();
        } else {
            viewRealView = null;
        }
        if ((viewRealView instanceof WebView) && (webView = (WebView) viewRealView) != null) {
            webView.destroy();
        }
        ViewParent parent = this.LIZ.getParent();
        if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, this.LJIJJLI);
        }
        this.LJIJJLI = null;
    }

    public final void LJIILIIL() {
        VideoTranscodePlayer videoTranscodePlayer;
        InterfaceC1684230tow interfaceC1684230towLIZJ;
        C09DR player;
        ViewGroup viewGroup;
        BulletContainerView bulletContainerView;
        WebView webViewLJI;
        C2218011Bki c2218011BkiLJ;
        if (TranscodeSccOptimize.LIZ() && ((Boolean) TranscodeSccOptimizeNotHideShowPage.LIZ.getValue()).booleanValue() && (bulletContainerView = this.LJIJJLI) != null && (webViewLJI = C2218071Bko.LJI(bulletContainerView)) != null && (c2218011BkiLJ = C2218071Bko.LJ(webViewLJI, false)) != null && c2218011BkiLJ.LIZLLL) {
            LJIIL();
        }
        this.LIZ.setVisibility(8);
        Context context = this.LIZ.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        BulletContainerView bulletContainerView2 = new BulletContainerView(context, null, 0);
        bulletContainerView2.setId(R.id.xif);
        SceneContextHookUtil.setViewInvokePoint(bulletContainerView2, "com.ss.android.ugc.aweme.bullet.VideoTranscodeHelper.showTranscodePage()");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(bulletContainerView2, new ViewGroup.LayoutParams(-1, -1));
        bulletContainerView2.setBackgroundColor(-1);
        this.LJIJJLI = bulletContainerView2;
        ViewParent parent = this.LIZ.getParent();
        if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
            viewGroup.addView(this.LJIJJLI);
        }
        C1684790tpq c1684790tpq = this.LJIIZILJ.LIZIZ;
        if (c1684790tpq != null && (videoTranscodePlayer = c1684790tpq.LJ) != null && (interfaceC1684230towLIZJ = videoTranscodePlayer.LIZJ()) != null && (player = interfaceC1684230towLIZJ.getPlayer()) != null) {
            player.pause();
        }
    }

    public static void LIZ(final Function0 function0) {
        Task.call(new Callable() { // from class: X.01mV
            @Override // java.util.concurrent.Callable
            public final Object call() {
                function0.invoke();
                return Unit.INSTANCE;
            }
        }, Task.UI_THREAD_EXECUTOR);
    }

    public final void LJII(String clickType) {
        JSONObject jSONObjectLIZLLL;
        Intrinsics.checkNotNullParameter(clickType, "clickType");
        if (!LIZIZ() || (jSONObjectLIZLLL = LIZLLL(null)) == null) {
            return;
        }
        jSONObjectLIZLLL.put("button_type", clickType);
        jSONObjectLIZLLL.put("layer_name", "choose_more");
        jSONObjectLIZLLL.put("page_name", "film_play");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("search_film_layer_click", jSONObjectLIZLLL, "com.ss.android.ugc.aweme.bullet.VideoTranscodeHelper", "com.ss.android.ugc.aweme.bullet.VideoTranscodeHelper", "onLayerClick", "(Ljava/lang/String;)V", "0");
    }

    public final void LJIIIIZZ(String clickType) throws JSONException {
        JSONObject jSONObjectLIZLLL;
        Intrinsics.checkNotNullParameter(clickType, "clickType");
        if (!LIZIZ() || (jSONObjectLIZLLL = LIZLLL(null)) == null) {
            return;
        }
        jSONObjectLIZLLL.put("button_type", clickType);
        jSONObjectLIZLLL.put("page_name", "film_play");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("search_film_page_click", jSONObjectLIZLLL, "com.ss.android.ugc.aweme.bullet.VideoTranscodeHelper", "com.ss.android.ugc.aweme.bullet.VideoTranscodeHelper", "onPageClick", "(Ljava/lang/String;)V", "0");
    }

    public final void LJIIIZ(String params) {
        Intrinsics.checkNotNullParameter(params, "params");
        String strOptString = new JSONObject(params).optString("url");
        C2218291BlA c2218291BlA = C2218291BlA.LIZ;
        C2218281Bl9 c2218281Bl9 = this.LIZJ.d;
        Intrinsics.checkNotNull(strOptString);
        c2218291BlA.getClass();
        C2218291BlA.LJIIIIZZ(c2218281Bl9, strOptString, "switch_episode");
        LIZ(new ALambdaS221S1100000_47(this, strOptString, 15));
    }

    public final boolean LJIILJJIL(String str) {
        if (this.LIZJ.c.LIZ.getNotVideo()) {
            return false;
        }
        if (StringExtKt.isNotNullOrEmpty(str)) {
            Lazy lazy = TranscodeBlackList$Video.LIZ;
            if (str != null && TranscodeBlackList$Video.LIZIZ().contains(str)) {
                return false;
            }
        }
        Boolean bool = (Boolean) ((LinkedHashMap) this.LJFF).get(str);
        if (bool == null) {
            return true;
        }
        return bool.booleanValue();
    }

    public final JSONObject LIZLLL(String str) throws JSONException {
        ISchemaData schemaData;
        Map<String, String> queryItems;
        String str2;
        View viewRealView;
        WebView webView;
        BulletContext bulletContext = this.LIZLLL;
        if (bulletContext == null || (schemaData = bulletContext.getSchemaData()) == null || (queryItems = schemaData.getQueryItems()) == null || (str2 = queryItems.get("track_duration_custom_params")) == null) {
            return null;
        }
        JSONObject jSONObject = new JSONObject(str2);
        if (str == null) {
            IKitViewService kitView = this.LIZ.getKitView();
            if (kitView != null) {
                viewRealView = kitView.realView();
            } else {
                viewRealView = null;
            }
            if ((viewRealView instanceof WebView) && (webView = (WebView) viewRealView) != null) {
                str = webView.getUrl();
            } else {
                str = null;
            }
        }
        jSONObject.put("origin_url", str);
        jSONObject.put("url", str);
        return jSONObject;
    }

    public final void LJIILL(boolean z) {
        C2217731BkG c2217731BkG = new C2217731BkG();
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        c2217731BkG.LIZLLL = string;
        c2217731BkG.LJIIIIZZ = this.LJIILLIIL.LJIIIIZZ;
        if (z && this.LJIILLIIL.LIZIZ.length() > 0) {
            String str = this.LJIILLIIL.LIZIZ;
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            c2217731BkG.LIZIZ = str;
            c2217731BkG.LIZ(1);
        }
        this.LJIILLIIL = c2217731BkG;
        c2217731BkG.LJFF = false;
        C1684810tps c1684810tps = this.LJIIZILJ;
        C2217731BkG latch = this.LJIILLIIL;
        c1684810tps.getClass();
        Intrinsics.checkNotNullParameter(latch, "latch");
        c1684810tps.LIZJ = latch;
        C1684790tpq c1684790tpq = c1684810tps.LIZIZ;
        if (c1684790tpq != null) {
            c1684790tpq.LIZJ = latch;
        }
    }

    public final void LJ(final String str, final SynthesisTranscodeViewModel synthesisTranscodeViewModel) throws Throwable {
        Lazy lazy = TranscodeBlackList$Video.LIZ;
        if (str != null && TranscodeBlackList$Video.LIZJ().contains(str)) {
            C2218291BlA.LIZ.getClass();
            C2218291BlA.LJIJJ(0, 100014, str, "当前页面由于上次加载原网页失败，或上次转码流程中超出一定时限未拿到原网页的实时转码数据，被加入黑名单，本次转码流程中不从服务端请求转码数据");
            return;
        }
        final JSONObject jSONObject = new JSONObject();
        jSONObject.put("origin_url", str);
        final long jCurrentTimeMillis = System.currentTimeMillis();
        String strLIZIZ = C2177391A3i.LIZIZ(str);
        C2218291BlA.LIZ.getClass();
        C2218291BlA.LJJ(0, str, "server_data_request", true);
        Single.fromObservable(SearchApi.LJIIIIZZ(0, strLIZIZ)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SingleObserver<C101Z>() { // from class: X.1BkD
            @Override // io.reactivex.SingleObserver
            public final void onSubscribe(Disposable d) {
                Intrinsics.checkNotNullParameter(d, "d");
            }

            @Override // io.reactivex.SingleObserver
            public final void onError(Throwable e) throws JSONException {
                Intrinsics.checkNotNullParameter(e, "e");
                LIZ(0);
                C2218291BlA c2218291BlA = C2218291BlA.LIZ;
                String str2 = str;
                c2218291BlA.getClass();
                C2218291BlA.LJIJJ(0, 100017, str2, "影视/小说站点related_detail接口请求失败");
            }

            public final void LIZ(int i) throws JSONException {
                jSONObject.put("result", i);
                jSONObject.put("cost", System.currentTimeMillis() - jCurrentTimeMillis);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("search_video_transcode_get_server_data_cost", jSONObject, "com.ss.android.ugc.aweme.bullet.VideoTranscodeHelper", "com.ss.android.ugc.aweme.bullet.VideoTranscodeHelper$getServerData$1", "mobResult", "(I)V", "0");
            }

            @Override // io.reactivex.SingleObserver
            public final void onSuccess(C101Z c101z) throws JSONException {
                final C101Z t2 = c101z;
                Intrinsics.checkNotNullParameter(t2, "t");
                C2218291BlA c2218291BlA = C2218291BlA.LIZ;
                String str2 = str;
                c2218291BlA.getClass();
                C2218291BlA.LJJ(0, str2, "server_data_request", false);
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                String strLIZ = t2.LIZ();
                if (strLIZ != null) {
                    final VideoTranscodeHelper videoTranscodeHelper = this;
                    final String str3 = str;
                    JSONObject jSONObject2 = jSONObject;
                    long j = jCurrentTimeMillis;
                    final SynthesisTranscodeViewModel synthesisTranscodeViewModel2 = synthesisTranscodeViewModel;
                    if (strLIZ.length() == 0) {
                        LIZ(2);
                        return;
                    }
                    if (videoTranscodeHelper.LJIIJJI) {
                        Lazy lazy2 = TranscodeBlackList$Video.LIZ;
                        if (str3 != null) {
                            Set<String> mutableSet = CollectionsKt___CollectionsKt.toMutableSet(TranscodeBlackList$Video.LIZJ());
                            mutableSet.add(str3);
                            TranscodeBlackList$Video.LIZ().storeStringSet("server_transcode_black_list_video", mutableSet);
                        }
                        LIZ(3);
                        return;
                    }
                    final String strLIZ2 = C2177391A3i.LIZ(strLIZ);
                    jSONObject2.put("decrypt_cost", System.currentTimeMillis() - jCurrentTimeMillis2);
                    jSONObject2.put("request_cost", jCurrentTimeMillis2 - j);
                    LIZ(1);
                    VideoTranscodeHelper.LIZ(new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.bullet.VideoTranscodeHelper$getServerData$1$onSuccess$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Unit invoke() throws JSONException {
                            VideoTranscodeHelper videoTranscodeHelper2 = videoTranscodeHelper;
                            String str4 = str3;
                            SynthesisTranscodeViewModel synthesisTranscodeViewModel3 = synthesisTranscodeViewModel2;
                            String strLIZIZ2 = t2.LIZIZ();
                            if (strLIZIZ2 == null) {
                                strLIZIZ2 = "detail";
                            }
                            VideoTranscodeHelper.LJIIJ(videoTranscodeHelper2, str4, synthesisTranscodeViewModel3, strLIZIZ2, strLIZ2, null, 1, 16);
                            return Unit.INSTANCE;
                        }
                    });
                    String str4 = videoTranscodeHelper.LJIIIIZZ;
                    String strLIZIZ2 = t2.LIZIZ();
                    if (strLIZIZ2 == null) {
                        strLIZIZ2 = "detail";
                    }
                    C2218291BlA.LJJIII(0, str4, strLIZIZ2);
                }
            }
        });
    }

    public final void LIZJ(boolean z, final boolean z2, final boolean z3) {
        final WebView webView;
        View viewRealView;
        WebView webView2;
        IKitViewService kitView;
        View viewRealView2 = null;
        if (z) {
            BulletContainerView bulletContainerView = this.LJIJJLI;
            if (bulletContainerView != null && (kitView = bulletContainerView.getKitView()) != null) {
                viewRealView = kitView.realView();
            } else {
                viewRealView = null;
            }
            if ((viewRealView instanceof WebView) && (webView2 = (WebView) viewRealView) != null) {
                webView2.evaluateJavascript("window.__transcode_exit_page()", null);
            }
        }
        IKitViewService kitView2 = this.LIZ.getKitView();
        if (kitView2 != null) {
            viewRealView2 = kitView2.realView();
        }
        if ((viewRealView2 instanceof WebView) && (webView = (WebView) viewRealView2) != null) {
            LIZ(new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.bullet.VideoTranscodeHelper$exitTranscode$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    if (z2) {
                        VideoTranscodeHelper videoTranscodeHelper = this;
                        ALambdaS878S0100000_47 aLambdaS878S0100000_47 = new ALambdaS878S0100000_47(videoTranscodeHelper, 170);
                        final VideoTranscodeHelper videoTranscodeHelper2 = this;
                        final boolean z4 = z3;
                        final WebView webView3 = webView;
                        Function0<Unit> function0 = new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.bullet.VideoTranscodeHelper$exitTranscode$1$1.2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            public /* bridge */ /* synthetic */ Unit invoke() {
                                WebView webView4;
                                DuxBasicPanel duxBasicPanel = videoTranscodeHelper2.LJIJI;
                                if (duxBasicPanel != null) {
                                    duxBasicPanel.dismiss();
                                }
                                if (z4) {
                                    Lazy lazy = TranscodeBlackList$Video.LIZ;
                                    String url = webView3.getUrl();
                                    if (url != null) {
                                        Set<String> mutableSet = CollectionsKt___CollectionsKt.toMutableSet(TranscodeBlackList$Video.LIZIZ());
                                        mutableSet.add(url);
                                        TranscodeBlackList$Video.LIZ().storeStringSet("local_transcode_black_list_video", mutableSet);
                                    }
                                }
                                videoTranscodeHelper2.LJIIL();
                                if (VideoTranscodeUseNativePlayer.LIZ() && SearchWebMovieSiteUseNAPlayer.LIZ()) {
                                    IKitViewService kitView3 = videoTranscodeHelper2.LIZ.getKitView();
                                    View viewRealView3 = null;
                                    if (kitView3 != null) {
                                        viewRealView3 = kitView3.realView();
                                    }
                                    if ((viewRealView3 instanceof WebView) && (webView4 = (WebView) viewRealView3) != null) {
                                        webView4.reload();
                                    }
                                    videoTranscodeHelper2.LIZJ.showLoadingView();
                                }
                                return Unit.INSTANCE;
                            }
                        };
                        videoTranscodeHelper.getClass();
                        DuxBasicPanel.Builder builder = new DuxBasicPanel.Builder(0, false, false, null, null, false, false, false, null, false, null, null, false, false, null, false, false, null, false, 524287, null);
                        DuxInfoPanelView duxInfoPanelView = new DuxInfoPanelView(videoTranscodeHelper.LIZJ, 0);
                        DuxInfoPanelDoubleBtnActionView duxInfoPanelDoubleBtnActionView = new DuxInfoPanelDoubleBtnActionView(videoTranscodeHelper.LIZJ, DuxInfoPanelDoubleBtnActionView.Style.PRIMARY_SECONDARY, false, 12);
                        duxInfoPanelDoubleBtnActionView.configLeftBtn("坚持退出", new ACListenerS40S0100000_2(function0, 1511));
                        duxInfoPanelDoubleBtnActionView.configRightBtn("暂不退出", new ACListenerS40S0100000_2(aLambdaS878S0100000_47, 1512));
                        duxInfoPanelView.setBottomActionView(duxInfoPanelDoubleBtnActionView, true);
                        duxInfoPanelView.getTopBannerView().setVisibility(8);
                        duxInfoPanelView.setTitle("退出清爽模式");
                        duxInfoPanelView.setDesc("清爽模式无广告，给你更加纯净清爽的体验");
                        builder.content(duxInfoPanelView);
                        builder.allowHeaderFloating(true);
                        BasicPanelDefaultHeader basicPanelDefaultHeader = new BasicPanelDefaultHeader(videoTranscodeHelper.LIZJ, null, null, false, false, 30, null);
                        basicPanelDefaultHeader.setOnCloseClickListener(new ACListenerS40S0100000_2(videoTranscodeHelper, 1513));
                        builder.header(basicPanelDefaultHeader);
                        DuxBasicPanel duxBasicPanelBuild = builder.build();
                        duxBasicPanelBuild.showNow(videoTranscodeHelper.LIZJ.getSupportFragmentManager(), "");
                        Dialog dialog = duxBasicPanelBuild.getDialog();
                        Intrinsics.checkNotNull(dialog, "null cannot be cast to non-null type com.bytedance.dux.panel.DuxBasePanelDialog");
                        ((DuxBasePanelDialog) dialog).removeMinHeight();
                        videoTranscodeHelper.LJIJI = duxBasicPanelBuild;
                    } else {
                        if (z3) {
                            Lazy lazy = TranscodeBlackList$Video.LIZ;
                            String url = webView.getUrl();
                            if (url != null) {
                                Set<String> mutableSet = CollectionsKt___CollectionsKt.toMutableSet(TranscodeBlackList$Video.LIZIZ());
                                mutableSet.add(url);
                                TranscodeBlackList$Video.LIZ().storeStringSet("local_transcode_black_list_video", mutableSet);
                            }
                        }
                        this.LJIIL();
                    }
                    return Unit.INSTANCE;
                }
            });
        }
    }

    /* JADX WARN: Type inference failed for: r0v11, types: [X.0qKQ] */
    /* JADX WARN: Type inference failed for: r0v12, types: [X.0qKP] */
    public VideoTranscodeHelper(BulletContainerView originPage, ViewGroup viewGroup, SearchSynthesisBulletActivity activity, BulletContext bulletContext) {
        Intrinsics.checkNotNullParameter(originPage, "originPage");
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.LIZ = originPage;
        this.LIZIZ = viewGroup;
        this.LIZJ = activity;
        this.LIZLLL = bulletContext;
        this.LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(169));
        this.LJFF = new LinkedHashMap();
        this.LJI = new C2218001Bkh(1, 0, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L);
        this.LJII = true;
        this.LJIIIIZZ = "";
        this.LJIILJJIL = new BaseViewService() { // from class: X.0qKQ
            @Override // com.bytedance.ies.bullet.service.base.BaseViewService, com.bytedance.ies.bullet.service.base.IViewService
            public final FrameLayout.LayoutParams getErrorViewLayoutParams(String type) {
                Intrinsics.checkNotNullParameter(type, "type");
                return new FrameLayout.LayoutParams(-1, -1);
            }

            @Override // com.bytedance.ies.bullet.service.base.BaseViewService, com.bytedance.ies.bullet.service.base.IViewService
            public final FrameLayout.LayoutParams getLoadingViewLayoutParams(String type) {
                Intrinsics.checkNotNullParameter(type, "type");
                return new FrameLayout.LayoutParams(-1, -1);
            }

            @Override // com.bytedance.ies.bullet.service.base.BaseViewService, com.bytedance.ies.bullet.service.base.IViewService
            public final ILoadingView createLoadingView(Context context, String type) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(type, "type");
                BulletLoadView bulletLoadView = new BulletLoadView(context, null, 6, 0);
                bulletLoadView.getView();
                bulletLoadView.setBackgroundResource(R.color.white);
                return bulletLoadView;
            }
        };
        this.LJIILL = new BaseViewService() { // from class: X.0qKP
            @Override // com.bytedance.ies.bullet.service.base.BaseViewService, com.bytedance.ies.bullet.service.base.IViewService
            public final FrameLayout.LayoutParams getErrorViewLayoutParams(String type) {
                Intrinsics.checkNotNullParameter(type, "type");
                return new FrameLayout.LayoutParams(-1, -1);
            }

            @Override // com.bytedance.ies.bullet.service.base.BaseViewService, com.bytedance.ies.bullet.service.base.IViewService
            public final FrameLayout.LayoutParams getLoadingViewLayoutParams(String type) {
                Intrinsics.checkNotNullParameter(type, "type");
                return new FrameLayout.LayoutParams(-1, -1);
            }

            @Override // com.bytedance.ies.bullet.service.base.BaseViewService, com.bytedance.ies.bullet.service.base.IViewService
            public final ILoadingView createLoadingView(Context context, String type) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(type, "type");
                BulletLoadView bulletLoadView = new BulletLoadView(context, null, 6, 0);
                bulletLoadView.getView();
                bulletLoadView.setAlpha(0.0f);
                return bulletLoadView;
            }
        };
        this.LJIILLIIL = new C2217731BkG();
        this.LJIIZILJ = new C1684810tps(activity);
        activity.getLifecycle().addObserver(new ByteXGenericLifecycleObserver() { // from class: X.0tpu
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) throws JSONException {
                if (event == Lifecycle.Event.ON_DESTROY) {
                    onDestroy();
                } else if (event == Lifecycle.Event.ON_PAUSE) {
                    onPause();
                } else if (event == Lifecycle.Event.ON_RESUME) {
                    onResume();
                }
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
            public final void onDestroy() throws JSONException {
                this.a.LJIIZILJ.LIZ();
                C1684800tpr c1684800tpr = this.a.LJIILIIL;
                if (c1684800tpr != null) {
                    c1684800tpr.LIZ();
                }
                VideoTranscodeHelper videoTranscodeHelper = this.a;
                if (videoTranscodeHelper.LJIJJ) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_setRequestedOrientation(videoTranscodeHelper.LIZJ, 1);
                    C853520XTn.LJIIJJI(this.a.LIZJ, true);
                }
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
            public final void onPause() {
                VideoTranscodePlayer videoTranscodePlayer;
                InterfaceC1684230tow interfaceC1684230towLIZJ;
                C09DR player;
                C1684780tpp c1684780tpp;
                VideoTranscodePlayer videoTranscodePlayer2;
                InterfaceC1684230tow interfaceC1684230towLIZJ2;
                C09DR player2;
                if (this.a.LJJ) {
                    C1684800tpr c1684800tpr = this.a.LJIILIIL;
                    if (c1684800tpr != null && (c1684780tpp = c1684800tpr.LJFF) != null && (videoTranscodePlayer2 = c1684780tpp.LIZLLL) != null && (interfaceC1684230towLIZJ2 = videoTranscodePlayer2.LIZJ()) != null && (player2 = interfaceC1684230towLIZJ2.getPlayer()) != null) {
                        player2.pause();
                        return;
                    }
                    return;
                }
                C1684790tpq c1684790tpq = this.a.LJIIZILJ.LIZIZ;
                if (c1684790tpq == null || (videoTranscodePlayer = c1684790tpq.LJ) == null || (interfaceC1684230towLIZJ = videoTranscodePlayer.LIZJ()) == null || (player = interfaceC1684230towLIZJ.getPlayer()) == null) {
                    return;
                }
                player.pause();
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
            public final void onResume() {
                VideoTranscodePlayer videoTranscodePlayer;
                InterfaceC1684230tow interfaceC1684230towLIZJ;
                C09DR player;
                C1684780tpp c1684780tpp;
                VideoTranscodePlayer videoTranscodePlayer2;
                InterfaceC1684230tow interfaceC1684230towLIZJ2;
                C09DR player2;
                if (this.a.LJJ) {
                    C1684800tpr c1684800tpr = this.a.LJIILIIL;
                    if (c1684800tpr != null && (c1684780tpp = c1684800tpr.LJFF) != null && (videoTranscodePlayer2 = c1684780tpp.LIZLLL) != null && (interfaceC1684230towLIZJ2 = videoTranscodePlayer2.LIZJ()) != null && (player2 = interfaceC1684230towLIZJ2.getPlayer()) != null) {
                        player2.resume();
                        return;
                    }
                    return;
                }
                C1684790tpq c1684790tpq = this.a.LJIIZILJ.LIZIZ;
                if (c1684790tpq == null || (videoTranscodePlayer = c1684790tpq.LJ) == null || (interfaceC1684230towLIZJ = videoTranscodePlayer.LIZJ()) == null || (player = interfaceC1684230towLIZJ.getPlayer()) == null) {
                    return;
                }
                player.resume();
            }
        });
    }

    public final void LJFF(IKitViewService iKitViewService, SynthesisTranscodeViewModel synthesisTranscodeViewModel, SearchSynthesisBulletActivity activity, String str, VideoTranscodeTiming timing) {
        String str2;
        WebView webView;
        WebView webView2;
        ISchemaData schemaData;
        Map<String, String> queryItems;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(timing, "timing");
        if (iKitViewService == null || str == null) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handle video transcode, web_movie_transcode=");
        BulletContext bulletContext = this.LIZLLL;
        String host = null;
        if (bulletContext != null && (schemaData = bulletContext.getSchemaData()) != null && (queryItems = schemaData.getQueryItems()) != null) {
            str2 = queryItems.get("web_movie_transcode");
        } else {
            str2 = null;
        }
        sb.append(str2);
        StringBuilderCache.release(sb);
        if (!LJIILJJIL(str) || this.LJIILLIIL.LJFF) {
            return;
        }
        View viewRealView = iKitViewService.realView();
        if ((viewRealView instanceof WebView) && viewRealView != null) {
            View viewRealView2 = iKitViewService.realView();
            if ((viewRealView2 instanceof WebView) && (webView2 = (WebView) viewRealView2) != null) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("window.__douyinSearchVideoTranscodeMark='");
                sb2.append(this.LJIILLIIL.LIZLLL);
                sb2.append('\'');
                webView2.evaluateJavascript(StringBuilderCache.release(sb2), null);
                JSONObject jSONObjectLIZLLL = LIZLLL(str);
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("window.__douyinSearchParams=");
                sb3.append(jSONObjectLIZLLL);
                webView2.evaluateJavascript(StringBuilderCache.release(sb3), null);
            }
        }
        C2218291BlA.LIZ.getClass();
        C2218291BlA.LJJ(0, str, "original_website_load", false);
        String strLIZ = C2218181Bkz.LIZ();
        String strLIZIZ = VideoTranscodeGecko.LIZIZ();
        String strLIZ2 = VideoTranscodeGecko.LIZ();
        View viewRealView3 = iKitViewService.realView();
        if (viewRealView3 instanceof WebView) {
            webView = (WebView) viewRealView3;
        } else {
            webView = null;
        }
        LJI(strLIZ, strLIZIZ, strLIZ2, webView, synthesisTranscodeViewModel, new ALambdaS517S0200000_44(iKitViewService, timing, 8));
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("url", str);
        Uri uri = Uri.parse(str);
        if (uri != null) {
            host = uri.getHost();
        }
        jSONObject.put("host", host);
        jSONObject.put("is_pre_transcode", 0);
        C2217731BkG c2217731BkG = this.LJIILLIIL;
        c2217731BkG.LIZIZ(c2217731BkG.LIZLLL, new ALambdaS104S1300000_47(this, str, synthesisTranscodeViewModel, activity, 8), new ALambdaS171S1200000_47(activity, this, str, 10), new ALambdaS171S1200000_47(this, jSONObject, str, 11));
    }

    public final void LJI(final String str, final String str2, final String str3, final WebView webView, SynthesisTranscodeViewModel synthesisTranscodeViewModel, final Function1<? super Boolean, Unit> function1) {
        final long jCurrentTimeMillis = System.currentTimeMillis();
        if (synthesisTranscodeViewModel != null) {
            RequestParams requestParams = new RequestParams(null, 1, null);
            requestParams.setChannel(str2);
            requestParams.setBundle(str3);
            synthesisTranscodeViewModel.Zk1(str, requestParams, new Function1<Response, Unit>() { // from class: com.ss.android.ugc.aweme.bullet.VideoTranscodeHelper$injectJavaScript$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Response response) throws JSONException {
                    String strLIZ;
                    Response response2 = response;
                    Intrinsics.checkNotNullParameter(response2, "response");
                    JSONObject jSONObject = new JSONObject();
                    String str4 = str2;
                    String str5 = str3;
                    String str6 = str;
                    jSONObject.put("channel", str4);
                    jSONObject.put("bundle", str5);
                    jSONObject.put("url", str6);
                    jSONObject.put("result", response2.isSucceed() ? 1 : 0);
                    if (response2.isSucceed()) {
                        InputStream inputStreamProvideInputStream = response2.provideInputStream();
                        if (inputStreamProvideInputStream != null) {
                            strLIZ = C1217340hft.LIZ(inputStreamProvideInputStream);
                        } else {
                            strLIZ = null;
                        }
                        jSONObject.put("source_version", response2.getVersion());
                        jSONObject.put("source_from", response2.getFrom());
                        jSONObject.put("origin_from", response2.getOriginFrom());
                        jSONObject.put("is_cache", response2.isCache() ? 1 : 0);
                        jSONObject.put("is_online", !C1532150pre.LJII() ? 1 : 0);
                        if (strLIZ != null) {
                            try {
                                jSONObject.put("js", strLIZ.subSequence(0, 50));
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.bul.VideoTranscodeHelper$injectJavaScript$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                            }
                            if (this.LJI.LIZIZ() == 0) {
                                this.LJI.LJIIJ(System.currentTimeMillis());
                            }
                            if (Intrinsics.areEqual(str, C2218181Bkz.LIZ())) {
                                C2218291BlA c2218291BlA = C2218291BlA.LIZ;
                                String str7 = this.LJIIIIZZ;
                                c2218291BlA.getClass();
                                C2218291BlA.LJJ(0, str7, "fe_script_transcode", true);
                            } else {
                                C2218291BlA c2218291BlA2 = C2218291BlA.LIZ;
                                String str8 = this.LJIIIIZZ;
                                c2218291BlA2.getClass();
                                C2218291BlA.LJJ(0, str8, "transcode_page_render", true);
                            }
                            WebView webView2 = webView;
                            if (webView2 != null) {
                                webView2.evaluateJavascript(strLIZ, null);
                            }
                        } else {
                            jSONObject.put("js", "null");
                            C1181120gjT.LIZLLL("VideoTranscodeHelper", "channel=" + str2 + " bundle=" + str3 + " js fetch succeed, but js is null");
                            C2218291BlA c2218291BlA3 = C2218291BlA.LIZ;
                            String str9 = str;
                            c2218291BlA3.getClass();
                            C2218291BlA.LJIJJ(0, 6, str9, "转码脚本下载失败，转码失败");
                        }
                    } else {
                        C1181120gjT.LIZLLL("VideoTranscodeHelper", "channel=" + str2 + " bundle=" + str3 + " js fetch failed, errorInfo=" + response2.getErrorInfo());
                        C2218291BlA c2218291BlA4 = C2218291BlA.LIZ;
                        String str10 = str;
                        c2218291BlA4.getClass();
                        C2218291BlA.LJIJJ(0, 6, str10, "转码脚本下载失败，转码失败");
                    }
                    Function1<Boolean, Unit> function12 = function1;
                    if (function12 != null) {
                        function12.invoke(Boolean.valueOf(response2.isSucceed()));
                    }
                    jSONObject.put("inject_time", System.currentTimeMillis() - jCurrentTimeMillis);
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("search_video_transcode_js_fetch_result", jSONObject, "com.ss.android.ugc.aweme.bullet.VideoTranscodeHelper", "com.ss.android.ugc.aweme.bullet.VideoTranscodeHelper$injectJavaScript$2", "invoke", "(Lcom/bytedance/forest/model/Response;)V", "0");
                    return Unit.INSTANCE;
                }
            });
        }
    }

    public static boolean LJIIJJI(VideoTranscodeHelper videoTranscodeHelper, String str, int i, String str2, Integer num, int i2) {
        View viewRealView;
        WebView webView;
        IKitViewService kitView;
        if ((i2 & 4) != 0) {
            str2 = "";
        }
        if ((i2 & 8) != 0) {
            num = 0;
        }
        if (!Intrinsics.areEqual(str, videoTranscodeHelper.LJIIIIZZ) || !videoTranscodeHelper.LJJ) {
            return false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("window.__sj_open_page_fail_event({'error_type': ");
        sb.append(i);
        sb.append(", 'error_msg': '");
        sb.append(str2);
        sb.append("', 'error_code': ");
        sb.append(num);
        sb.append("})");
        String strRelease = StringBuilderCache.release(sb);
        BulletContainerView bulletContainerView = videoTranscodeHelper.LJIJJLI;
        if (bulletContainerView != null && (kitView = bulletContainerView.getKitView()) != null) {
            viewRealView = kitView.realView();
        } else {
            viewRealView = null;
        }
        if ((viewRealView instanceof WebView) && (webView = (WebView) viewRealView) != null) {
            webView.evaluateJavascript(strRelease, null);
        }
        return true;
    }

    public static void LJIIJ(final VideoTranscodeHelper videoTranscodeHelper, final String str, final SynthesisTranscodeViewModel synthesisTranscodeViewModel, final String str2, String str3, String str4, int i, int i2) throws JSONException {
        long jLongValue;
        ISchemaData schemaData;
        Map<String, String> queryItems;
        String str5;
        Long longOrNull;
        final int i3 = i;
        final String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = str3;
        final String str6 = str4;
        if ((i2 & 16) != 0) {
            str6 = "";
        }
        if ((i2 & 32) != 0) {
            i3 = 0;
        }
        if (Intrinsics.areEqual(str, videoTranscodeHelper.LJIIIIZZ)) {
            if (!videoTranscodeHelper.LJJ) {
                videoTranscodeHelper.LJIIL = System.currentTimeMillis();
                videoTranscodeHelper.LJJ = true;
                videoTranscodeHelper.LJI.LJI(System.currentTimeMillis());
                C2218001Bkh c2218001Bkh = videoTranscodeHelper.LJI;
                BulletContext bulletContext = videoTranscodeHelper.LIZLLL;
                if (bulletContext != null && (schemaData = bulletContext.getSchemaData()) != null && (queryItems = schemaData.getQueryItems()) != null && (str5 = queryItems.get("click_time")) != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(str5)) != null) {
                    jLongValue = longOrNull.longValue();
                } else {
                    jLongValue = 0;
                }
                c2218001Bkh.LJ(jLongValue);
                final Uri uri = Uri.parse(str);
                BulletContainerView bulletContainerView = videoTranscodeHelper.LJIJJLI;
                if (bulletContainerView != null) {
                    Intrinsics.checkNotNull(uri);
                    bulletContainerView.loadUri(uri, null, null, new IBulletLifeCycle.Base() { // from class: X.1Bkc
                        @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
                        public final void onLoadUriSuccess(Uri uri2, IKitViewService iKitViewService) {
                            Intrinsics.checkNotNullParameter(uri2, "uri");
                            super.onLoadUriSuccess(uri2, iKitViewService);
                            BulletContainerView bulletContainerView2 = videoTranscodeHelper.LJIJJLI;
                            if (bulletContainerView2 != null) {
                                bulletContainerView2.removeLifeCycleListener(this);
                            }
                        }

                        @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
                        public final void onLoadFail(Uri uri2, Throwable e) {
                            Intrinsics.checkNotNullParameter(uri2, "uri");
                            Intrinsics.checkNotNullParameter(e, "e");
                            super.onLoadFail(uri2, e);
                            BulletContainerView bulletContainerView2 = videoTranscodeHelper.LJIJJLI;
                            if (bulletContainerView2 != null) {
                                bulletContainerView2.removeLifeCycleListener(this);
                            }
                            C2218291BlA c2218291BlA = C2218291BlA.LIZ;
                            String str7 = videoTranscodeHelper.LJIIIIZZ;
                            c2218291BlA.getClass();
                            C2218291BlA.LJIJJ(0, 100012, str7, "转码页加载失败");
                        }

                        @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
                        public final void onKitViewCreate(Uri uri2, IKitViewService iKitViewService) throws JSONException {
                            View viewRealView;
                            WebView webView;
                            long jLIZJ;
                            WebView webView2;
                            Intrinsics.checkNotNullParameter(uri2, "uri");
                            super.onKitViewCreate(uri2, iKitViewService);
                            SearchTranscodeWebViewJSB searchTranscodeWebViewJSB = new SearchTranscodeWebViewJSB(videoTranscodeHelper.LIZJ, PageType.VIDEO, "14", null, false, null);
                            searchTranscodeWebViewJSB.setCommonLogicProcessor(new TranscodeCommonLogicProcessor(searchTranscodeWebViewJSB));
                            Map<String, TranscodeCommonLogicProcessor> map = videoTranscodeHelper.LIZJ.z;
                            if (map != null) {
                                ((ConcurrentHashMap) map).put(str, searchTranscodeWebViewJSB.getCommonLogicProcessor());
                            }
                            View viewRealView2 = null;
                            if (iKitViewService != null) {
                                viewRealView = iKitViewService.realView();
                            } else {
                                viewRealView = null;
                            }
                            if ((viewRealView instanceof WebView) && (webView2 = (WebView) viewRealView) != null) {
                                webView2.addJavascriptInterface(searchTranscodeWebViewJSB, "WebTranscodeJSBridge");
                            }
                            if (iKitViewService != null) {
                                viewRealView2 = iKitViewService.realView();
                            }
                            if ((viewRealView2 instanceof WebView) && (webView = (WebView) viewRealView2) != null) {
                                final VideoTranscodeHelper videoTranscodeHelper2 = videoTranscodeHelper;
                                final String str7 = strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
                                final String str8 = str;
                                final Uri uri3 = uri;
                                final SynthesisTranscodeViewModel synthesisTranscodeViewModel2 = synthesisTranscodeViewModel;
                                final String str9 = str2;
                                final String str10 = str6;
                                final int i4 = i3;
                                C2218011Bki c2218011BkiLJ = C2218071Bko.LJ(webView, true);
                                if (c2218011BkiLJ != null) {
                                    c2218011BkiLJ.LIZ = "14";
                                }
                                videoTranscodeHelper2.getClass();
                                boolean zLIZ = VideoTranscodeUseNativePlayer.LIZ();
                                C1919700zwj c1919700zwj = VideoTranscodeNAPlayerGeckoMinVersion.LIZ;
                                if (C1532150pre.LJII()) {
                                    jLIZJ = ((C1919700zwj) VideoTranscodeNAPlayerGeckoMinVersion.LIZIZ.getValue()).LIZIZ();
                                } else {
                                    jLIZJ = ((C1919700zwj) VideoTranscodeNAPlayerGeckoMinVersion.LIZIZ.getValue()).LIZJ();
                                }
                                C1532150pre c1532150pre = C1532150pre.LJ;
                                c1532150pre.getClass();
                                Long latestChannelVersion = GeckoUtils.getLatestChannelVersion("offlineX", c1532150pre.LIZ(), VideoTranscodeRenderGecko.LIZIZ());
                                if (zLIZ && (latestChannelVersion == null || latestChannelVersion.longValue() >= jLIZJ)) {
                                    TTWebViewExtension tTWebViewExtension = new TTWebViewExtension(webView);
                                    if (tTWebViewExtension.enableFeature("ttmp", true)) {
                                        C1684800tpr c1684800tpr = new C1684800tpr(videoTranscodeHelper2.LIZJ, webView, str7, videoTranscodeHelper2.LIZLLL(str8), videoTranscodeHelper2.LJI);
                                        videoTranscodeHelper2.LJIILIIL = c1684800tpr;
                                        tTWebViewExtension.addPluginFactory(c1684800tpr);
                                        webView.setOverScrollMode(2);
                                    }
                                }
                                ViewGroup viewGroup = videoTranscodeHelper2.LIZIZ;
                                Intrinsics.checkNotNull(viewGroup);
                                webView.setWebChromeClient(new WebChromeClient(viewGroup) { // from class: X.0q0b
                                    public final View LIZ;
                                    public View LIZIZ;

                                    @Override // android.webkit.WebChromeClient
                                    public final void onHideCustomView() {
                                        ViewGroup viewGroup2 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZ, R.id.root_layout);
                                        if (viewGroup2 != null) {
                                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup2, this.LIZIZ);
                                        }
                                        this.LIZIZ = null;
                                    }

                                    {
                                        Intrinsics.checkNotNullParameter(viewGroup, "rootView");
                                        this.LIZ = viewGroup;
                                    }

                                    @Override // android.webkit.WebChromeClient
                                    public final void onShowCustomView(View view, WebChromeClient.CustomViewCallback customViewCallback) {
                                        this.LIZIZ = view;
                                        ViewParent parent = null;
                                        if (view != null && view.getParent() != null) {
                                            View view2 = this.LIZIZ;
                                            if (view2 != null) {
                                                parent = view2.getParent();
                                            }
                                            Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.ViewGroup");
                                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((ViewGroup) parent, this.LIZIZ);
                                        }
                                        ViewGroup viewGroup2 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZ, R.id.root_layout);
                                        if (viewGroup2 != null) {
                                            viewGroup2.addView(this.LIZIZ);
                                        }
                                    }
                                });
                                GlobalProxyLancet.com_ss_android_ugc_aweme_bullet_lancet_SSWebViewLancet_setNoNullWebViewClient_com_bytedance_ies_security_lancet_web_WebViewCSRFLancet_setWebViewClient(webView, new WebViewClient() { // from class: X.19rS
                                    @Override // android.webkit.WebViewClient
                                    public final boolean onRenderProcessGone(WebView webView3, RenderProcessGoneDetail renderProcessGoneDetail) {
                                        return WebViewClientUtils.insertActionInMethod(webView3, renderProcessGoneDetail);
                                    }

                                    /* JADX WARN: Removed duplicated region for block: B:15:0x0031  */
                                    /*
                                        Code decompiled incorrectly, please refer to instructions dump.
                                        To view partially-correct add '--show-bad-code' argument
                                    */
                                    public final android.webkit.WebResourceResponse LIZ(android.webkit.WebResourceRequest r5) {
                                        /*
                                            r4 = this;
                                            r3 = 0
                                            if (r5 == 0) goto L68
                                            android.net.Uri r0 = r5.getUrl()
                                            if (r0 == 0) goto L68
                                            java.lang.String r1 = r0.getHost()
                                        Ld:
                                            android.net.Uri r0 = r2
                                            java.lang.String r0 = r0.getHost()
                                            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                                            if (r0 == 0) goto L31
                                            if (r5 == 0) goto L66
                                            android.net.Uri r0 = r5.getUrl()
                                            if (r0 == 0) goto L66
                                            java.lang.String r1 = r0.getPath()
                                        L25:
                                            android.net.Uri r0 = r2
                                            java.lang.String r0 = r0.getPath()
                                            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                                            if (r0 != 0) goto L3a
                                        L31:
                                            if (r5 == 0) goto L65
                                            boolean r1 = r5.isForMainFrame()
                                            r0 = 1
                                            if (r1 != r0) goto L65
                                        L3a:
                                            android.webkit.WebResourceResponse r3 = new android.webkit.WebResourceResponse
                                            java.io.ByteArrayInputStream r2 = new java.io.ByteArrayInputStream
                                            com.ss.android.ugc.aweme.bullet.VideoTranscodeHelper r0 = r3
                                            r0.getClass()
                                            kotlin.Lazy r0 = com.ss.android.ugc.aweme.bullet.transcode.ab.VideoTranscodeTemplate.LIZ
                                            java.lang.Object r1 = r0.getValue()
                                            java.lang.String r1 = (java.lang.String) r1
                                            java.lang.String r0 = "<get-value>(...)"
                                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
                                            java.nio.charset.Charset r0 = kotlin.text.Charsets.UTF_8
                                            byte[] r1 = r1.getBytes(r0)
                                            java.lang.String r0 = "getBytes(...)"
                                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
                                            r2.<init>(r1)
                                            java.lang.String r1 = "text/html"
                                            java.lang.String r0 = "UTF-8"
                                            r3.<init>(r1, r0, r2)
                                        L65:
                                            return r3
                                        L66:
                                            r1 = r3
                                            goto L25
                                        L68:
                                            r1 = r3
                                            goto Ld
                                        */
                                        throw new UnsupportedOperationException("Method not decompiled: X.C21712319rS.LIZ(android.webkit.WebResourceRequest):android.webkit.WebResourceResponse");
                                    }

                                    @Override // android.webkit.WebViewClient
                                    public final WebResourceResponse shouldInterceptRequest(WebView webView3, WebResourceRequest webResourceRequest) {
                                        if (!NetWorkMonitorGlobalConfig.isReady()) {
                                            return LIZ(webResourceRequest);
                                        }
                                        InterceptContext<WebResourceRequest, WebResourceResponse> interceptContextOnShouldInterceptRequest = NetWorkMonitorManager.instance.onShouldInterceptRequest(new InterceptContext<>(webResourceRequest, null, webView3, null, null, InterceptActionEnum.CONTINUE));
                                        if (interceptContextOnShouldInterceptRequest.getAction() == InterceptActionEnum.INTERCEPT && interceptContextOnShouldInterceptRequest.getResponse() != null) {
                                            return interceptContextOnShouldInterceptRequest.getResponse();
                                        }
                                        if (interceptContextOnShouldInterceptRequest.getAction() == InterceptActionEnum.EXCEPTION && interceptContextOnShouldInterceptRequest.getException() != null) {
                                            throw interceptContextOnShouldInterceptRequest.getException();
                                        }
                                        interceptContextOnShouldInterceptRequest.getWebView();
                                        return LIZ(interceptContextOnShouldInterceptRequest.getRequest());
                                    }

                                    @Override // android.webkit.WebViewClient
                                    public final boolean shouldOverrideUrlLoading(WebView webView3, WebResourceRequest webResourceRequest) {
                                        String string;
                                        if (!C0WN4.LIZIZ(webView3, HostLancetType.MultiPlatformLancet)) {
                                            IWebApiProcessorV2 iWebApiProcessorV2BusinessMutiPlatformSafeCall = SecurityServiceImpl.LJIIIIZZ().businessMutiPlatformSafeCall();
                                            Uri url = webResourceRequest.getUrl();
                                            if (url != null) {
                                                string = url.toString();
                                            } else {
                                                string = null;
                                            }
                                            boolean zShouldOverrideUrlLoading = iWebApiProcessorV2BusinessMutiPlatformSafeCall.shouldOverrideUrlLoading(webView3, string);
                                            StringBuilder sb = StringBuilderCache.get();
                                            sb.append(C21712319rS.class.getCanonicalName());
                                            sb.append("@");
                                            sb.append(hashCode());
                                            StringBuilderCache.release(sb);
                                            StringBuilder sb2 = StringBuilderCache.get();
                                            sb2.append("MultiPlatformSecurityLancet.shouldOverrideUrlLoading: permit=");
                                            sb2.append(!zShouldOverrideUrlLoading);
                                            sb2.append(" originUrl: ");
                                            sb2.append(url);
                                            StringBuilderCache.release(sb2);
                                            if (!zShouldOverrideUrlLoading && url != null) {
                                                TeenInnerServiceProxy.INSTANCE.shouldOverrideUrlLoading(webView3, url.toString());
                                                return true;
                                            }
                                            return true;
                                        }
                                        return true;
                                    }

                                    @Override // android.webkit.WebViewClient
                                    public final void onPageFinished(WebView webView3, String str11) throws JSONException {
                                        String str12;
                                        super.onPageFinished(webView3, str11);
                                        if (webView3 != null) {
                                            GlobalProxyLancet.com_ss_android_ugc_aweme_security_web_WebviewLancet_loadUrl_com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_loadUrl_com_ss_android_ugc_aweme_lancet_H5UrlCheckLancet_loadUrl_com_bytedance_ies_security_lancet_web_WebViewLancet_loadUrl_com_bytedance_ies_security_lancet_web_SecLinkLancet_loadUrl(webView3, "javascript:(function () {})();");
                                        }
                                        videoTranscodeHelper2.LJI.LJIIL(System.currentTimeMillis());
                                        VideoTranscodeHelper videoTranscodeHelper3 = videoTranscodeHelper2;
                                        String str13 = str8;
                                        SynthesisTranscodeViewModel synthesisTranscodeViewModel3 = synthesisTranscodeViewModel2;
                                        String str14 = str9;
                                        String str15 = str7;
                                        String str16 = str10;
                                        int i5 = i4;
                                        videoTranscodeHelper3.LJI.LJIILIIL(System.currentTimeMillis());
                                        if (webView3 != null) {
                                            StringBuilder sb = StringBuilderCache.get();
                                            sb.append("window.__douyinVideoData=");
                                            sb.append(str15);
                                            webView3.evaluateJavascript(StringBuilderCache.release(sb), null);
                                            StringBuilder sb2 = StringBuilderCache.get();
                                            sb2.append("window.__douyinVideoAddressData={'url': '");
                                            sb2.append(str16);
                                            sb2.append("'}");
                                            webView3.evaluateJavascript(StringBuilderCache.release(sb2), null);
                                            StringBuilder sb3 = StringBuilderCache.get();
                                            sb3.append("window.__videoTranscodeCostParams=");
                                            sb3.append(videoTranscodeHelper3.LJI);
                                            webView3.evaluateJavascript(StringBuilderCache.release(sb3), null);
                                            JSONObject jSONObjectLIZLLL = videoTranscodeHelper3.LIZLLL(str13);
                                            StringBuilder sb4 = StringBuilderCache.get();
                                            sb4.append("window.__douyinSearchParams=");
                                            sb4.append(jSONObjectLIZLLL);
                                            webView3.evaluateJavascript(StringBuilderCache.release(sb4), null);
                                            StringBuilder sb5 = StringBuilderCache.get();
                                            sb5.append("window.__enable_optimize_player__=");
                                            sb5.append(((Number) VideoTranscodeUseNativePlayer.LIZ.getValue()).intValue());
                                            webView3.evaluateJavascript(StringBuilderCache.release(sb5), null);
                                            if (i5 == 1) {
                                                C2218291BlA.LIZ.getClass();
                                                C2218291BlA.LJJIFFI(0, 1, str13);
                                            }
                                            Lazy lazy = TranscodeLog.LIZ;
                                            SearchSynthesisBulletActivity searchSynthesisBulletActivity = videoTranscodeHelper3.LIZJ;
                                            if (i5 == 1) {
                                                str12 = "服务端存储渲染";
                                            } else {
                                                str12 = "实时转码渲染";
                                            }
                                            TranscodeLog.LIZIZ(searchSynthesisBulletActivity, str12, new DuxToastCenterLocation(0, 0));
                                            videoTranscodeHelper3.LJI(C2218181Bkz.LIZIZ(), VideoTranscodeRenderGecko.LIZIZ(), VideoTranscodeRenderGecko.LIZ(), webView3, synthesisTranscodeViewModel3, new ALambdaS171S1100000_47(videoTranscodeHelper3, str14, 1));
                                        }
                                    }
                                });
                            }
                        }
                    });
                    return;
                }
                return;
            }
            if (i3 != 1) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("data", new JSONObject(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString).optJSONObject("data"));
                jSONObject.put("play_url", str6);
                jSONObject.put("url", str);
                jSONObject.put("data_type", 0);
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                Intrinsics.checkNotNull(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            }
            RunnableC2217511Bju runnableC2217511Bju = new RunnableC2217511Bju(videoTranscodeHelper, i3, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, str2);
            videoTranscodeHelper.LJIIJ = runnableC2217511Bju;
            if (!videoTranscodeHelper.LJIIIZ) {
                return;
            }
            runnableC2217511Bju.run();
            videoTranscodeHelper.LJIIJ = null;
        }
    }
}
