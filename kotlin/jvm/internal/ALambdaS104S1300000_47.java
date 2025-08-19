package kotlin.jvm.internal;

import X.C1919130zvo;
import X.C19840112dA;
import X.C1C63;
import X.C2217731BkG;
import X.C2217941Bkb;
import X.C2218291BlA;
import X.C492110JBm;
import X.C822390W7u;
import X.InterfaceC2222981Bsj;
import Y.ACallableS418S0100000_31;
import android.graphics.Bitmap;
import android.webkit.WebView;
import androidx.fragment.app.FragmentActivity;
import bolts.Task;
import com.bytedance.bdp.app.miniapp.reader.domain.compose.PageFactory;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.appbase.network.BdpNetworkEventHelper;
import com.bytedance.bdp.appbase.request.contextservice.entity.http.HttpRequestCallback;
import com.bytedance.bdp.appbase.request.contextservice.entity.http.HttpRequestResult;
import com.bytedance.bdp.appbase.request.contextservice.entity.http.HttpRequestTask;
import com.bytedance.bdp.bdpbase.util.NetUtil;
import com.bytedance.bdp.cpapi.impl.handler.net.CreateRequestTaskApiHandler;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.cpapi.impl.handler.entity.GamePanelModel;
import com.bytedance.timon.bpea.hybrid.WebViewPageContextProvider;
import com.minigame.merge.miniapp.business.route.RecommendMiniGameServiceImpl;
import com.minigame.merge.miniapp.net.contextservice.CpRequestServiceImpl;
import com.minigame.merge.miniapp.net.impl.CpRequestHelper;
import com.ss.android.ugc.aweme.bullet.SearchNativeReaderCatalogAB;
import com.ss.android.ugc.aweme.bullet.SearchSynthesisBulletActivity;
import com.ss.android.ugc.aweme.bullet.VideoTranscodeHelper;
import com.ss.android.ugc.aweme.bullet.experiments.HostLancetType;
import com.ss.android.ugc.aweme.bullet.transcode.SynthesisTranscodeViewModel;
import com.ss.android.ugc.aweme.bullet.transcode.TranscodeBlackList$Video;
import com.ss.android.ugc.aweme.bullet.transcode.TranscodeLog;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.tt.miniapp.net.NetBusFlavor;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public class ALambdaS104S1300000_47 extends Lambda implements Function0 {
    public final int $t;
    public Object l1;
    public Object l2;
    public Object l3;
    public String s0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS104S1300000_47(HttpRequestTask httpRequestTask, HttpRequestCallback httpRequestCallback, CpRequestServiceImpl cpRequestServiceImpl, String str, int i) {
        super(0);
        this.$t = i;
        this.l2 = httpRequestTask;
        this.l1 = httpRequestCallback;
        this.l3 = cpRequestServiceImpl;
        this.s0 = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            case 5:
                return invoke$5(this);
            case 6:
                return invoke$6(this);
            case 7:
                return invoke$7(this);
            case 8:
                return invoke$8(this);
            case 9:
                return invoke$9(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS104S1300000_47 aLambdaS104S1300000_47) {
        CreateRequestTaskApiHandler createRequestTaskApiHandler = (CreateRequestTaskApiHandler) aLambdaS104S1300000_47.l3;
        ApiInvokeInfo apiInvokeInfo = (ApiInvokeInfo) aLambdaS104S1300000_47.l1;
        HttpRequestTask requestTask = (HttpRequestTask) aLambdaS104S1300000_47.l2;
        Intrinsics.checkNotNullExpressionValue(requestTask, "requestTask");
        createRequestTaskApiHandler.LIZIZ(apiInvokeInfo, requestTask, aLambdaS104S1300000_47.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS104S1300000_47 aLambdaS104S1300000_47) {
        ((RecommendMiniGameServiceImpl) aLambdaS104S1300000_47.l3).loadDataToView((List) aLambdaS104S1300000_47.l1, aLambdaS104S1300000_47.s0);
        C1C63 c1c63 = (C1C63) aLambdaS104S1300000_47.l2;
        if (c1c63 != null) {
            c1c63.onSucceed();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS104S1300000_47 aLambdaS104S1300000_47) {
        ((RecommendMiniGameServiceImpl) aLambdaS104S1300000_47.l3).showRecommendGame(aLambdaS104S1300000_47.s0, (GamePanelModel) aLambdaS104S1300000_47.l2, (C1C63) aLambdaS104S1300000_47.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS104S1300000_47 aLambdaS104S1300000_47) {
        ((RecommendMiniGameServiceImpl) aLambdaS104S1300000_47.l3).showView((C1C63) aLambdaS104S1300000_47.l1, aLambdaS104S1300000_47.s0, (GamePanelModel) aLambdaS104S1300000_47.l2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS104S1300000_47 aLambdaS104S1300000_47) {
        VideoTranscodeHelper videoTranscodeHelper = (VideoTranscodeHelper) aLambdaS104S1300000_47.l3;
        ALambdaS104S1300000_47 aLambdaS104S1300000_472 = new ALambdaS104S1300000_47(videoTranscodeHelper, aLambdaS104S1300000_47.s0, (SynthesisTranscodeViewModel) aLambdaS104S1300000_47.l2, (FragmentActivity) aLambdaS104S1300000_47.l1, 7);
        videoTranscodeHelper.getClass();
        VideoTranscodeHelper.LIZ(aLambdaS104S1300000_472);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS104S1300000_47 aLambdaS104S1300000_47) {
        final Ref.ObjectRef objectRef = (Ref.ObjectRef) aLambdaS104S1300000_47.l1;
        final SearchSynthesisBulletActivity searchSynthesisBulletActivity = (SearchSynthesisBulletActivity) aLambdaS104S1300000_47.l2;
        final String str = aLambdaS104S1300000_47.s0;
        final C2217941Bkb c2217941Bkb = (C2217941Bkb) aLambdaS104S1300000_47.l3;
        return new C822390W7u() { // from class: X.1Bkj
            @Override // android.webkit.WebViewClient
            public final void onPageCommitVisible(WebView webView, String str2) {
                Function1<? super WebView, Unit> function1;
                super.onPageCommitVisible(webView, str2);
                C2218321BlD c2218321BlD = C2217941Bkb.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("CatalogLoadHelper.kt CatalogLoadHelper onKitViewCreate: onPageCommitVisible url=");
                sb.append(str2);
                String strRelease = StringBuilderCache.release(sb);
                String str3 = str;
                c2218321BlD.getClass();
                C2218321BlD.LIZ(strRelease, str3);
                if (SearchNativeReaderCatalogAB.LIZ() && (function1 = c2217941Bkb.LIZ) != null) {
                    function1.invoke(webView);
                    c2217941Bkb.LIZ = null;
                }
            }

            @Override // android.webkit.WebViewClient
            public final void onPageFinished(WebView webView, String str2) {
                if (C0WN4.LIZIZ(webView, HostLancetType.WebViewClientLancet)) {
                    super.onPageFinished(webView, str2);
                } else {
                    WebViewPageContextProvider.INSTANCE.getAndAddPageContainer(webView).loadNewUrl(str2);
                    super.onPageFinished(webView, str2);
                }
                C2218321BlD c2218321BlD = C2217941Bkb.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("CatalogLoadHelper.kt CatalogLoadHelper onKitViewCreate: onPageFinished url=");
                sb.append(str2);
                String strRelease = StringBuilderCache.release(sb);
                String str3 = str;
                c2218321BlD.getClass();
                C2218321BlD.LIZ(strRelease, str3);
                Function1<? super WebView, Unit> function1 = c2217941Bkb.LIZ;
                if (function1 != null) {
                    function1.invoke(webView);
                    c2217941Bkb.LIZ = null;
                }
            }

            /* JADX WARN: Type inference failed for: r0v15, types: [T, java.lang.Object, java.lang.String] */
            @Override // android.webkit.WebViewClient
            public final void onPageStarted(WebView webView, String str2, Bitmap bitmap) {
                String originalUrl;
                if (C0WN4.LIZIZ(webView, HostLancetType.WebViewClientLancet)) {
                    super.onPageStarted(webView, str2, bitmap);
                } else {
                    WebViewPageContextProvider.INSTANCE.getAndAddPageContainer(webView).loadNewUrl(str2);
                    super.onPageStarted(webView, str2, bitmap);
                }
                String str3 = objectRef.element;
                if (webView != null) {
                    originalUrl = webView.getOriginalUrl();
                } else {
                    originalUrl = null;
                }
                if (Intrinsics.areEqual(str3, originalUrl) && !Intrinsics.areEqual(webView.getOriginalUrl(), webView.getUrl()) && webView.getUrl() != null) {
                    C2218291BlA c2218291BlA = C2218291BlA.LIZ;
                    String str4 = objectRef.element;
                    String url = webView.getUrl();
                    Intrinsics.checkNotNull(url);
                    c2218291BlA.getClass();
                    C2218291BlA.LJJIIJ(2, str4, url);
                    SearchSynthesisBulletActivity searchSynthesisBulletActivity2 = searchSynthesisBulletActivity;
                    if (searchSynthesisBulletActivity2 != null) {
                        String str5 = objectRef.element;
                        String url2 = webView.getUrl();
                        Intrinsics.checkNotNull(url2);
                        searchSynthesisBulletActivity2.z5(str5, url2);
                    }
                    Ref.ObjectRef<String> objectRef2 = objectRef;
                    ?? url3 = webView.getUrl();
                    Intrinsics.checkNotNull(url3);
                    objectRef2.element = url3;
                }
                C2218291BlA c2218291BlA2 = C2218291BlA.LIZ;
                String str6 = objectRef.element;
                c2218291BlA2.getClass();
                C2218291BlA.LJJ(2, str6, "original_website_load", true);
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS104S1300000_47 aLambdaS104S1300000_47) throws JSONException {
        if (Intrinsics.areEqual(((C2217731BkG) aLambdaS104S1300000_47.l3).LJII, "detail") && ((C2217731BkG) aLambdaS104S1300000_47.l3).LIZIZ.length() > 0) {
            ((C2217731BkG) aLambdaS104S1300000_47.l3).LJI = 7;
        }
        ((JSONObject) aLambdaS104S1300000_47.l1).put("result", ((C2217731BkG) aLambdaS104S1300000_47.l3).LJFF ? 1 : 0);
        ((JSONObject) aLambdaS104S1300000_47.l1).put("error_code", ((C2217731BkG) aLambdaS104S1300000_47.l3).LJI);
        ((JSONObject) aLambdaS104S1300000_47.l1).put("timing", ((C2217731BkG) aLambdaS104S1300000_47.l3).LJIIIZ);
        ((JSONObject) aLambdaS104S1300000_47.l1).put("type", ((C2217731BkG) aLambdaS104S1300000_47.l3).LJII);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("search_video_transcode_result", (JSONObject) aLambdaS104S1300000_47.l1, "com.ss.android.ugc.aweme.bullet.VideoPreTranscodeHelper", "com.ss.android.ugc.aweme.bullet.VideoPreTranscodeHelper$handleVideoPreTranscode$4", "invoke", "()V", "0");
        Task.call(new ACallableS418S0100000_31((IKitViewService) aLambdaS104S1300000_47.l2, 14), Task.UI_THREAD_EXECUTOR);
        C2218291BlA c2218291BlA = C2218291BlA.LIZ;
        String str = aLambdaS104S1300000_47.s0;
        c2218291BlA.getClass();
        C2218291BlA.LJJ(1, str, "transcode_process_total", false);
        C2218291BlA.LJIJI(((C2217731BkG) aLambdaS104S1300000_47.l3).LJI, 1, aLambdaS104S1300000_47.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS104S1300000_47 aLambdaS104S1300000_47) throws JSONException {
        if (((VideoTranscodeHelper) aLambdaS104S1300000_47.l3).LJIILLIIL.LJFF) {
            Lazy lazy = TranscodeBlackList$Video.LIZ;
            String str = aLambdaS104S1300000_47.s0;
            if (str != null) {
                Set<String> mutableSet = CollectionsKt___CollectionsKt.toMutableSet(TranscodeBlackList$Video.LIZJ());
                mutableSet.remove(str);
                TranscodeBlackList$Video.LIZ().storeStringSet("server_transcode_black_list_video", mutableSet);
            }
            VideoTranscodeHelper videoTranscodeHelper = (VideoTranscodeHelper) aLambdaS104S1300000_47.l3;
            VideoTranscodeHelper.LJIIJ(videoTranscodeHelper, aLambdaS104S1300000_47.s0, (SynthesisTranscodeViewModel) aLambdaS104S1300000_47.l2, videoTranscodeHelper.LJIILLIIL.LJII, ((VideoTranscodeHelper) aLambdaS104S1300000_47.l3).LJIILLIIL.LIZJ, ((VideoTranscodeHelper) aLambdaS104S1300000_47.l3).LJIILLIIL.LIZIZ, 0, 32);
        } else {
            Lazy lazy2 = TranscodeLog.LIZ;
            FragmentActivity fragmentActivity = (FragmentActivity) aLambdaS104S1300000_47.l1;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("影视转码失败");
            sb.append(((VideoTranscodeHelper) aLambdaS104S1300000_47.l3).LJIILLIIL.LJI);
            TranscodeLog.LIZIZ(fragmentActivity, StringBuilderCache.release(sb), new C19840112dA());
            VideoTranscodeHelper videoTranscodeHelper2 = (VideoTranscodeHelper) aLambdaS104S1300000_47.l3;
            if (!VideoTranscodeHelper.LJIIJJI(videoTranscodeHelper2, aLambdaS104S1300000_47.s0, 1, null, Integer.valueOf(videoTranscodeHelper2.LJIILLIIL.LJI), 4)) {
                ((VideoTranscodeHelper) aLambdaS104S1300000_47.l3).LJIIL();
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS104S1300000_47 aLambdaS104S1300000_47) {
        try {
            if (((HttpRequestTask) aLambdaS104S1300000_47.l2).isCancel()) {
                HttpRequestCallback httpRequestCallback = (HttpRequestCallback) aLambdaS104S1300000_47.l1;
                if (httpRequestCallback != null) {
                    httpRequestCallback.onRequestAbort((HttpRequestTask) aLambdaS104S1300000_47.l2);
                }
            } else if (!((HttpRequestTask) aLambdaS104S1300000_47.l2).getExtraParam().isDeveloperRequest && NetUtil.checkDomain(((HttpRequestTask) aLambdaS104S1300000_47.l2).getUri(), (List<String>) CpRequestHelper.LIZ.getValue(), false) && NetUtil.checkInBlackPath(((HttpRequestTask) aLambdaS104S1300000_47.l2).getUri(), NetBusFlavor.getInnerBlackPathList())) {
                HttpRequestCallback httpRequestCallback2 = (HttpRequestCallback) aLambdaS104S1300000_47.l1;
                if (httpRequestCallback2 != null) {
                    httpRequestCallback2.onRequestAbort((HttpRequestTask) aLambdaS104S1300000_47.l2);
                }
                BdpNetworkEventHelper.INSTANCE.mpNetPathBlackMonitor((HttpRequestTask) aLambdaS104S1300000_47.l2, ((CpRequestServiceImpl) aLambdaS104S1300000_47.l3).getAppContext());
            } else {
                HttpRequestResult httpRequestResultExecute = ((CpRequestServiceImpl) aLambdaS104S1300000_47.l3).execute((HttpRequestTask) aLambdaS104S1300000_47.l2);
                if (!httpRequestResultExecute.isRequestSuccessful()) {
                    CpRequestServiceImpl cpRequestServiceImpl = (CpRequestServiceImpl) aLambdaS104S1300000_47.l3;
                    String str = aLambdaS104S1300000_47.s0;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("#asyncRequest (execute failed) taskId=");
                    sb.append(((HttpRequestTask) aLambdaS104S1300000_47.l2).taskId);
                    sb.append(" respMsg=");
                    sb.append(httpRequestResultExecute.message);
                    sb.append(" respBodyLen=");
                    sb.append(httpRequestResultExecute.contentLength);
                    cpRequestServiceImpl.logError(str, StringBuilderCache.release(sb), null);
                } else {
                    CpRequestServiceImpl cpRequestServiceImpl2 = (CpRequestServiceImpl) aLambdaS104S1300000_47.l3;
                    String str2 = aLambdaS104S1300000_47.s0;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("#asyncRequest (execute success) taskId=");
                    sb2.append(((HttpRequestTask) aLambdaS104S1300000_47.l2).taskId);
                    sb2.append(" respMsg=");
                    sb2.append(httpRequestResultExecute.message);
                    sb2.append(" respBodyLen=");
                    sb2.append(httpRequestResultExecute.contentLength);
                    cpRequestServiceImpl2.logInfo(str2, StringBuilderCache.release(sb2));
                }
                if (((HttpRequestTask) aLambdaS104S1300000_47.l2).isCancel()) {
                    HttpRequestCallback httpRequestCallback3 = (HttpRequestCallback) aLambdaS104S1300000_47.l1;
                    if (httpRequestCallback3 != null) {
                        httpRequestCallback3.onRequestAbort((HttpRequestTask) aLambdaS104S1300000_47.l2);
                    }
                } else {
                    ((HttpRequestTask) aLambdaS104S1300000_47.l2).finish();
                    HttpRequestCallback httpRequestCallback4 = (HttpRequestCallback) aLambdaS104S1300000_47.l1;
                    if (httpRequestCallback4 != null) {
                        httpRequestCallback4.onRequestFinish(httpRequestResultExecute);
                    }
                }
            }
        } finally {
            try {
                ((CpRequestServiceImpl) aLambdaS104S1300000_47.l3).mRequestTaskCache.remove(Integer.valueOf(((HttpRequestTask) aLambdaS104S1300000_47.l2).taskId));
                return Unit.INSTANCE;
            } catch (Throwable th) {
            }
        }
        ((CpRequestServiceImpl) aLambdaS104S1300000_47.l3).mRequestTaskCache.remove(Integer.valueOf(((HttpRequestTask) aLambdaS104S1300000_47.l2).taskId));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x0255  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x03cd  */
    /* JADX WARN: Type inference failed for: r1v30 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5, types: [boolean] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$0(kotlin.jvm.internal.ALambdaS104S1300000_47 r36) {
        /*
            Method dump skipped, instructions count: 1051
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS104S1300000_47.invoke$0(kotlin.jvm.internal.ALambdaS104S1300000_47):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS104S1300000_47(CreateRequestTaskApiHandler createRequestTaskApiHandler, ApiInvokeInfo apiInvokeInfo, HttpRequestTask httpRequestTask, String str, int i) {
        super(0);
        this.$t = i;
        this.l3 = createRequestTaskApiHandler;
        this.l1 = apiInvokeInfo;
        this.l2 = httpRequestTask;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS104S1300000_47(RecommendMiniGameServiceImpl recommendMiniGameServiceImpl, C1C63 c1c63, String str, GamePanelModel gamePanelModel, int i) {
        super(0);
        this.$t = i;
        this.l3 = recommendMiniGameServiceImpl;
        this.l1 = c1c63;
        this.s0 = str;
        this.l2 = gamePanelModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS104S1300000_47(RecommendMiniGameServiceImpl recommendMiniGameServiceImpl, String str, GamePanelModel gamePanelModel, C1C63 c1c63, int i) {
        super(0);
        this.$t = i;
        this.l3 = recommendMiniGameServiceImpl;
        this.s0 = str;
        this.l2 = gamePanelModel;
        this.l1 = c1c63;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS104S1300000_47(VideoTranscodeHelper videoTranscodeHelper, String str, SynthesisTranscodeViewModel synthesisTranscodeViewModel, FragmentActivity fragmentActivity, int i) {
        super(0);
        this.$t = i;
        this.l3 = videoTranscodeHelper;
        this.s0 = str;
        this.l2 = synthesisTranscodeViewModel;
        this.l1 = fragmentActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS104S1300000_47(RecommendMiniGameServiceImpl recommendMiniGameServiceImpl, RecommendMiniGameServiceImpl recommendMiniGameServiceImpl2, List<C492110JBm> list, String str, C1C63 c1c63) {
        super(0);
        this.$t = c1c63;
        this.l3 = recommendMiniGameServiceImpl;
        this.l1 = recommendMiniGameServiceImpl2;
        this.s0 = list;
        this.l2 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS104S1300000_47(C2217731BkG c2217731BkG, JSONObject jSONObject, String str, IKitViewService iKitViewService, int i) {
        super(0);
        this.$t = i;
        this.l3 = c2217731BkG;
        this.l1 = jSONObject;
        this.s0 = str;
        this.l2 = iKitViewService;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS104S1300000_47(String str, PageFactory pageFactory, InterfaceC2222981Bsj interfaceC2222981Bsj, C1919130zvo c1919130zvo, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.l3 = pageFactory;
        this.l1 = interfaceC2222981Bsj;
        this.l2 = c1919130zvo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS104S1300000_47(Ref.ObjectRef objectRef, Ref.ObjectRef<String> objectRef2, SearchSynthesisBulletActivity searchSynthesisBulletActivity, String str, C2217941Bkb c2217941Bkb) {
        super(0);
        this.$t = c2217941Bkb;
        this.l1 = objectRef;
        this.l2 = objectRef2;
        this.s0 = searchSynthesisBulletActivity;
        this.l3 = str;
    }
}
