package com.ss.android.ugc.aweme.bullet.transcode.jsb;

import O.O;
import X.C1181120gjT;
import X.C19840112dA;
import X.C2177391A3i;
import X.C2217721BkF;
import X.C2217731BkG;
import X.C2218071Bko;
import X.C2218281Bl9;
import X.C2218291BlA;
import X.C2218311BlC;
import X.C2218321BlD;
import X.C2218351BlG;
import X.C2218481BlT;
import X.C2218591Ble;
import X.C2218641Blj;
import X.C228500ng;
import X.InterfaceC2217671BkA;
import X.InterfaceC2217741BkH;
import android.net.Uri;
import android.util.Log;
import android.view.KeyEvent;
import android.view.ViewGroup;
import android.webkit.JavascriptInterface;
import android.webkit.WebView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.android.ad.sdk.utils.ExtensionsKt;
import com.bytedance.android.ec.hybrid.card.util.UriUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToastCenterLocation;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.service.schema.ISchemaData;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.bytedance.ies.dmt.ui.widget.AutoRTLImageView;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.bullet.SearchDisableTranscodingBlankViewAB;
import com.ss.android.ugc.aweme.bullet.SearchNovelReaderAB;
import com.ss.android.ugc.aweme.bullet.SearchSynthesisBulletActivity;
import com.ss.android.ugc.aweme.bullet.SearchTranscodingConfirmAB;
import com.ss.android.ugc.aweme.bullet.VideoTranscodeHelper;
import com.ss.android.ugc.aweme.bullet.novel.SearchNovelHelper;
import com.ss.android.ugc.aweme.bullet.reader.NovelMenuLayout;
import com.ss.android.ugc.aweme.bullet.transcode.NovelTranscodeResult;
import com.ss.android.ugc.aweme.bullet.transcode.PageType;
import com.ss.android.ugc.aweme.bullet.transcode.SynthesisTranscodeViewModel;
import com.ss.android.ugc.aweme.bullet.transcode.TranscodeBlackList$Novel;
import com.ss.android.ugc.aweme.bullet.transcode.TranscodeBlackList$Video;
import com.ss.android.ugc.aweme.bullet.transcode.TranscodeCommonLogicProcessor;
import com.ss.android.ugc.aweme.bullet.transcode.TranscodeDialog;
import com.ss.android.ugc.aweme.bullet.transcode.TranscodeLog;
import com.ss.android.ugc.aweme.bullet.transcode.ab.NovelTranscodeDialogAtFirst;
import com.ss.android.ugc.aweme.bullet.transcode.ab.NovelTranscodeFromServer;
import com.ss.android.ugc.aweme.bullet.transcode.ab.ServerStoreTranscodeData;
import com.ss.android.ugc.aweme.bullet.transcode.ab.VideoTranscodeDialogAtFirst;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.discover.absettings.SearchTranscodeDialogSettings;
import com.ss.android.ugc.aweme.discover.api.SearchApi;
import com.ss.android.ugc.aweme.feed.utils.ThreadUtilsKt;
import com.ss.android.ugc.aweme.search.abtest.experiment.NovelTranscodeDefaultEnable;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchTranscodeFetchUrlSettingsConfig;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchWebTranscodingOptimizeEnableAB;
import com.ss.android.ugc.aweme.search.abtest.experiment.TranscodeFe;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Observable;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS189S0101000_47;
import kotlin.jvm.internal.ALambdaS572S0200000_47;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public final class SearchTranscodeWebViewJSB {
    public static final C2218591Ble Companion = new Object() { // from class: X.1Ble
    };
    public static final C2218321BlD logger = C2218321BlD.LIZ;
    public final FragmentActivity activity;
    public WeakReference<FragmentActivity> activityRef;
    public TranscodeCommonLogicProcessor commonLogicProcessor;
    public final boolean isPreTranscode;
    public final InterfaceC2217741BkH latch;
    public final InterfaceC2217671BkA lifeCycleListener;
    public final PageType pageTypeWhenCreate;
    public final String srcWebViewType;

    @JavascriptInterface
    public final void log(String params) {
        Intrinsics.checkNotNullParameter(params, "params");
    }

    public final FragmentActivity getActivity() {
        return this.activity;
    }

    public final InterfaceC2217741BkH getLatch() {
        return this.latch;
    }

    public final InterfaceC2217671BkA getLifeCycleListener() {
        return this.lifeCycleListener;
    }

    public final PageType getPageTypeWhenCreate() {
        return this.pageTypeWhenCreate;
    }

    public final String getSrcWebViewType() {
        return this.srcWebViewType;
    }

    public final boolean isPreTranscode() {
        return this.isPreTranscode;
    }

    public final TranscodeCommonLogicProcessor getCommonLogicProcessor() {
        TranscodeCommonLogicProcessor transcodeCommonLogicProcessor = this.commonLogicProcessor;
        if (transcodeCommonLogicProcessor != null) {
            return transcodeCommonLogicProcessor;
        }
        Intrinsics.throwUninitializedPropertyAccessException("commonLogicProcessor");
        return null;
    }

    private final PageType getSrcPageType() {
        SearchSynthesisBulletActivity searchSynthesisBulletActivity;
        C2218351BlG c2218351BlG;
        PageType pageType;
        FragmentActivity fragmentActivity = this.activity;
        if (!(fragmentActivity instanceof SearchSynthesisBulletActivity) || (searchSynthesisBulletActivity = (SearchSynthesisBulletActivity) fragmentActivity) == null || (c2218351BlG = searchSynthesisBulletActivity.c) == null || (pageType = c2218351BlG.LIZ) == null) {
            return this.pageTypeWhenCreate;
        }
        return pageType;
    }

    @JavascriptInterface
    public final void tryShowTranscodingDialog() {
        SearchSynthesisBulletActivity searchSynthesisBulletActivity;
        C2218281Bl9 c2218281Bl9;
        SearchSynthesisBulletActivity searchSynthesisBulletActivity2;
        SearchSynthesisBulletActivity searchSynthesisBulletActivity3;
        C2218281Bl9 c2218281Bl92;
        C2218281Bl9 c2218281Bl93;
        C2218281Bl9 c2218281Bl94;
        logger.getClass();
        final FragmentActivity fragmentActivity = null;
        C2218321BlD.LIZ("SearchTranscodeWebViewJSB tryShowTranscodingDialog", null);
        ALog.d("search_bullet", "SearchTranscodeWebViewJSB.tryShowTranscodingDialog: 260 ");
        if (!((Boolean) SearchTranscodingConfirmAB.LIZ.getValue()).booleanValue()) {
            return;
        }
        WeakReference<FragmentActivity> weakReference = this.activityRef;
        if (weakReference != null) {
            fragmentActivity = weakReference.get();
        }
        if (fragmentActivity != null) {
            boolean z = fragmentActivity instanceof SearchSynthesisBulletActivity;
            if (z) {
                SearchSynthesisBulletActivity searchSynthesisBulletActivity4 = (SearchSynthesisBulletActivity) fragmentActivity;
                if (searchSynthesisBulletActivity4 != null && (c2218281Bl94 = searchSynthesisBulletActivity4.d) != null) {
                    c2218281Bl94.LJIILLIIL = 2;
                }
                if (z) {
                    SearchSynthesisBulletActivity searchSynthesisBulletActivity5 = (SearchSynthesisBulletActivity) fragmentActivity;
                    if (searchSynthesisBulletActivity5 != null && (c2218281Bl93 = searchSynthesisBulletActivity5.d) != null) {
                        c2218281Bl93.LJIL = true;
                    }
                    if (z && (searchSynthesisBulletActivity3 = (SearchSynthesisBulletActivity) fragmentActivity) != null && (c2218281Bl92 = searchSynthesisBulletActivity3.d) != null) {
                        c2218281Bl92.LJIILIIL = 1;
                    }
                }
            }
            ALog.d("search_bullet", "SearchTranscodeWebViewJSB.tryShowTranscodingDialog: call checkTransCodeCondition ");
            if (z && (searchSynthesisBulletActivity2 = (SearchSynthesisBulletActivity) fragmentActivity) != null && !searchSynthesisBulletActivity2.X3() && NovelTranscodeDefaultEnable.LIZ()) {
                ALog.d("search_bullet", "SearchTranscodeWebViewJSB.tryShowTranscodingDialog: false ");
                return;
            }
        }
        String curUserId = AccountProxyService.userService().getCurUserId();
        Intrinsics.checkNotNullExpressionValue(curUserId, "getCurUserId(...)");
        if (!C2218311BlC.LIZIZ(curUserId)) {
            ALog.d("search_bullet", "SearchTranscodeWebViewJSB.tryShowTranscodingDialog: 280 ");
            ExtensionsKt.runOnUiThread(new Runnable() { // from class: X.1Bl6
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    final SearchSynthesisBulletActivity searchSynthesisBulletActivity6;
                    KeyEvent.Callback callbackRealView;
                    IKitViewService kitView;
                    FragmentActivity fragmentActivity2 = fragmentActivity;
                    if (fragmentActivity2 != null) {
                        WebView webView = null;
                        if ((fragmentActivity2 instanceof SearchSynthesisBulletActivity) && (searchSynthesisBulletActivity6 = (SearchSynthesisBulletActivity) fragmentActivity2) != null) {
                            ALog.d("search_bullet", "SearchSynthesisBulletActivity.tryShowTranscodeDialogOpt: 801 ");
                            if (!((Boolean) SearchTranscodingConfirmAB.LIZ.getValue()).booleanValue()) {
                                ALog.d(searchSynthesisBulletActivity6.b, "SearchSynthesisBulletActivity.tryShowTranscodeDialogOpt: SearchTranscodingConfirmAB is false ");
                                return;
                            }
                            BulletContainerView bulletContainerView = searchSynthesisBulletActivity6.getBulletContainerView();
                            if (bulletContainerView != null && (kitView = bulletContainerView.getKitView()) != null) {
                                callbackRealView = kitView.realView();
                            } else {
                                callbackRealView = null;
                            }
                            if (callbackRealView instanceof WebView) {
                                webView = (WebView) callbackRealView;
                            }
                            ALog.d("search_bullet", "SearchSynthesisBulletActivity.tryShowTranscodeDialogOpt: call shouldShowTranscodeDialog ");
                            if (C2218311BlC.LJFF(searchSynthesisBulletActivity6.r4(), true)) {
                                TranscodeDialog transcodeDialog = TranscodeDialog.LIZ;
                                JSONObject jSONObject = searchSynthesisBulletActivity6.d.LJIIIZ;
                                IAccountUserService iAccountUserServiceR4 = searchSynthesisBulletActivity6.r4();
                                InterfaceC2218821Bm1 interfaceC2218821Bm1 = new InterfaceC2218821Bm1() { // from class: X.1Bl5
                                    @Override // X.InterfaceC2218821Bm1
                                    public final void LIZIZ() {
                                        ALog.d("search_bullet", "SearchSynthesisBulletActivity.doNotTranscode: 847  tempTranscodeOff = true");
                                        searchSynthesisBulletActivity6.d.LJIIL = true;
                                        SearchSynthesisBulletActivity searchSynthesisBulletActivity7 = searchSynthesisBulletActivity6;
                                        C2218281Bl9 c2218281Bl95 = searchSynthesisBulletActivity7.d;
                                        c2218281Bl95.LJIILL = false;
                                        c2218281Bl95.LJIJJLI = true;
                                        String curUserId2 = searchSynthesisBulletActivity7.r4().getCurUserId();
                                        Intrinsics.checkNotNullExpressionValue(curUserId2, "getCurUserId(...)");
                                        C2218311BlC.LJII(curUserId2, false);
                                        TranscodeDialog transcodeDialog2 = TranscodeDialog.LIZ;
                                        String curUserId3 = searchSynthesisBulletActivity6.r4().getCurUserId();
                                        Intrinsics.checkNotNullExpressionValue(curUserId3, "getCurUserId(...)");
                                        SearchSynthesisBulletActivity searchSynthesisBulletActivity8 = searchSynthesisBulletActivity6;
                                        AutoRTLImageView autoRTLImageView = (AutoRTLImageView) searchSynthesisBulletActivity8.y.getValue();
                                        transcodeDialog2.getClass();
                                        TranscodeDialog.LJ(searchSynthesisBulletActivity8, autoRTLImageView, curUserId3);
                                    }

                                    @Override // X.InterfaceC2218821Bm1
                                    public final void LIZ(FragmentActivity fragmentActivity3, WebView webView2, JSONObject jSONObject2) {
                                        String str;
                                        NextLiveData<Boolean> nextLiveData;
                                        searchSynthesisBulletActivity6.d.LJIIL = false;
                                        SearchSynthesisBulletActivity searchSynthesisBulletActivity7 = searchSynthesisBulletActivity6;
                                        searchSynthesisBulletActivity7.d.LJIJJ = true;
                                        if (fragmentActivity3 == null) {
                                            searchSynthesisBulletActivity7.l4(3009, "activity 为空", false);
                                            return;
                                        }
                                        if (webView2 == null) {
                                            searchSynthesisBulletActivity7.l4(3010, "webView 为空", false);
                                            return;
                                        }
                                        SynthesisTranscodeViewModel synthesisTranscodeViewModel = searchSynthesisBulletActivity7.n;
                                        if (synthesisTranscodeViewModel != null && (str = synthesisTranscodeViewModel.i) != null && str.length() != 0) {
                                            searchSynthesisBulletActivity6.W3(webView2, false);
                                            SynthesisTranscodeViewModel synthesisTranscodeViewModel2 = searchSynthesisBulletActivity6.n;
                                            if (synthesisTranscodeViewModel2 != null && (nextLiveData = synthesisTranscodeViewModel2.g) != null) {
                                                nextLiveData.postValue(Boolean.TRUE);
                                                return;
                                            }
                                            return;
                                        }
                                        searchSynthesisBulletActivity6.l4(3005, "转码链接失效或为空", false);
                                    }
                                };
                                transcodeDialog.getClass();
                                TranscodeDialog.LIZIZ(jSONObject, searchSynthesisBulletActivity6, webView, iAccountUserServiceR4, interfaceC2218821Bm1);
                                return;
                            }
                            ALog.d("search_bullet", "SearchSynthesisBulletActivity.tryShowTranscodeDialogOpt: 848 ");
                            String curUserId2 = searchSynthesisBulletActivity6.r4().getCurUserId();
                            Intrinsics.checkNotNullExpressionValue(curUserId2, "getCurUserId(...)");
                            if (C2218311BlC.LIZIZ(curUserId2)) {
                                searchSynthesisBulletActivity6.W3(webView, false);
                                searchSynthesisBulletActivity6.d.LJIILJJIL = true;
                                searchSynthesisBulletActivity6.hideLoadingView();
                                if (!SearchDisableTranscodingBlankViewAB.LIZ()) {
                                    return;
                                }
                                searchSynthesisBulletActivity6.h5(true);
                                return;
                            }
                            ALog.d("search_bullet", "SearchSynthesisBulletActivity.tryShowTranscodeDialogOpt: 862 ");
                            searchSynthesisBulletActivity6.d.LJIIL = true;
                            C2218281Bl9 c2218281Bl95 = searchSynthesisBulletActivity6.d;
                            c2218281Bl95.LJIILL = false;
                            c2218281Bl95.LJIJJLI = true;
                        }
                    }
                }
            });
            return;
        }
        ALog.d("search_bullet", "SearchTranscodeWebViewJSB.tryShowTranscodingDialog: 287 ");
        if (fragmentActivity == null) {
            return;
        }
        if ((fragmentActivity instanceof SearchSynthesisBulletActivity) && (searchSynthesisBulletActivity = (SearchSynthesisBulletActivity) fragmentActivity) != null && (c2218281Bl9 = searchSynthesisBulletActivity.d) != null) {
            c2218281Bl9.LJIILJJIL = true;
        }
        delayHideLoadingViewOpt(fragmentActivity, false, null);
    }

    public final void setCommonLogicProcessor(TranscodeCommonLogicProcessor transcodeCommonLogicProcessor) {
        Intrinsics.checkNotNullParameter(transcodeCommonLogicProcessor, "<set-?>");
        this.commonLogicProcessor = transcodeCommonLogicProcessor;
    }

    @JavascriptInterface
    public final void setTranscodeResult(String params) {
        Intrinsics.checkNotNullParameter(params, "params");
        setTranscodeResult(new NovelTranscodeResult(params, false));
    }

    @JavascriptInterface
    public final String getAbTestFields(String params) {
        Intrinsics.checkNotNullParameter(params, "params");
        Map<String, Object> map = TranscodeFe.LIZ;
        Map map2 = (Map) TranscodeFe.LIZIZ.getValue();
        FormatExtensionKtKt.LIZ(map2);
        return FormatExtensionKtKt.toJSONString(map2);
    }

    private final String parseTranscodeWebViewType(String str) {
        boolean z;
        if (str != null && !StringsKt__StringsKt.isBlank(str)) {
            z = false;
        } else {
            z = true;
        }
        String strOptString = null;
        if (z) {
            return null;
        }
        try {
            JSONObject jSONObjectOptJSONObject = new JSONObject(str).optJSONObject("data");
            if (jSONObjectOptJSONObject != null) {
                strOptString = jSONObjectOptJSONObject.optString("webviewType");
                return strOptString;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bul.tra3.js.sea26", "patra12wevty", "java/lang/Exception", ProfileManager.VERSION);
            C2218641Blj.LJIILLIIL(3205, "小说转码, setTranscodeResult参数解析错误");
        }
        return strOptString;
    }

    @JavascriptInterface
    public final void changeMenuBarStatus(String params) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (!SearchNovelReaderAB.LIZ()) {
            return;
        }
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "SearchTranscodeWebViewJSB_changeMenuBarStatus");
        transmitHandler.post(new Runnable() { // from class: X.1BjW
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                SearchSynthesisBulletActivity searchSynthesisBulletActivity;
                SearchNovelHelper searchNovelHelperO4;
                WeakReference<FragmentActivity> weakReference = this.a.activityRef;
                FragmentActivity fragmentActivity = null;
                if (weakReference != null) {
                    fragmentActivity = weakReference.get();
                }
                if ((fragmentActivity instanceof SearchSynthesisBulletActivity) && (searchSynthesisBulletActivity = (SearchSynthesisBulletActivity) fragmentActivity) != null && (searchNovelHelperO4 = searchSynthesisBulletActivity.o4()) != null) {
                    searchNovelHelperO4.LJIILJJIL();
                }
            }
        });
    }

    @JavascriptInterface
    public final void novelTranscodeExit(String params) {
        Intrinsics.checkNotNullParameter(params, "params");
        logger.getClass();
        FragmentActivity fragmentActivity = null;
        C2218321BlD.LIZ("SearchNovelHelper.kt SearchNovelHelper onNovelTranscodeExit", null);
        Lazy lazy = TranscodeLog.LIZ;
        WeakReference<FragmentActivity> weakReference = this.activityRef;
        if (weakReference != null) {
            fragmentActivity = weakReference.get();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("退出转码页");
        sb.append(this.srcWebViewType);
        TranscodeLog.LIZIZ(fragmentActivity, StringBuilderCache.release(sb), new C19840112dA());
        ExtensionsKt.runOnUiThread(new Runnable() { // from class: X.1Bkp
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                SearchSynthesisBulletActivity searchSynthesisBulletActivityLIZLLL;
                WeakReference<FragmentActivity> weakReference2 = this.a.activityRef;
                if (weakReference2 != null && (searchSynthesisBulletActivityLIZLLL = C2218071Bko.LIZLLL(weakReference2)) != null) {
                    searchSynthesisBulletActivityLIZLLL.l5();
                }
            }
        });
    }

    @JavascriptInterface
    public final void videoTranscodeExit(String params) {
        SearchSynthesisBulletActivity searchSynthesisBulletActivity;
        VideoTranscodeHelper videoTranscodeHelperT4;
        Intrinsics.checkNotNullParameter(params, "params");
        WeakReference<FragmentActivity> weakReference = this.activityRef;
        FragmentActivity fragmentActivity = null;
        if (weakReference != null) {
            fragmentActivity = weakReference.get();
        }
        if ((fragmentActivity instanceof SearchSynthesisBulletActivity) && (searchSynthesisBulletActivity = (SearchSynthesisBulletActivity) fragmentActivity) != null && (videoTranscodeHelperT4 = searchSynthesisBulletActivity.t4()) != null) {
            videoTranscodeHelperT4.LIZJ(false, new JSONObject(params).optBoolean("needDialog", true), true);
        }
    }

    @JavascriptInterface
    public final void videoTranscodeJumpNewVideoPage(String params) {
        SearchSynthesisBulletActivity searchSynthesisBulletActivity;
        VideoTranscodeHelper videoTranscodeHelperT4;
        Intrinsics.checkNotNullParameter(params, "params");
        WeakReference<FragmentActivity> weakReference = this.activityRef;
        FragmentActivity fragmentActivity = null;
        if (weakReference != null) {
            fragmentActivity = weakReference.get();
        }
        if ((fragmentActivity instanceof SearchSynthesisBulletActivity) && (searchSynthesisBulletActivity = (SearchSynthesisBulletActivity) fragmentActivity) != null && (videoTranscodeHelperT4 = searchSynthesisBulletActivity.t4()) != null) {
            videoTranscodeHelperT4.LJIIIZ(params);
        }
    }

    @JavascriptInterface
    public final void loadMoreChapter(String params) {
        FragmentActivity fragmentActivity;
        Intrinsics.checkNotNullParameter(params, "params");
        Lazy lazy = TranscodeLog.LIZ;
        WeakReference<FragmentActivity> weakReference = this.activityRef;
        if (weakReference != null) {
            fragmentActivity = weakReference.get();
        } else {
            fragmentActivity = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("拉取章节");
        sb.append(this.srcWebViewType);
        TranscodeLog.LIZIZ(fragmentActivity, StringBuilderCache.release(sb), new C19840112dA());
        C2218321BlD c2218321BlD = logger;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("SearchTranscodeWebViewJSB.kt SearchTranscodeWebViewJSB loadMoreChapter time=");
        sb2.append(System.currentTimeMillis());
        String strRelease = StringBuilderCache.release(sb2);
        String str = this.srcWebViewType;
        c2218321BlD.getClass();
        C2218321BlD.LIZ(strRelease, str);
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "SearchTranscodeWebViewJSB_loadMoreChapter");
        transmitHandler.post(new Runnable() { // from class: X.1BjX
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                FragmentActivity fragmentActivity2;
                SearchSynthesisBulletActivity searchSynthesisBulletActivity;
                final SearchNovelHelper searchNovelHelperO4;
                WeakReference<FragmentActivity> weakReference2 = this.a.activityRef;
                if (weakReference2 != null) {
                    fragmentActivity2 = weakReference2.get();
                } else {
                    fragmentActivity2 = null;
                }
                if ((fragmentActivity2 instanceof SearchSynthesisBulletActivity) && (searchSynthesisBulletActivity = (SearchSynthesisBulletActivity) fragmentActivity2) != null && (searchNovelHelperO4 = searchSynthesisBulletActivity.o4()) != null) {
                    SearchNovelHelper.LJJIFFI.getClass();
                    C2218321BlD.LIZ("SearchNovelHelper.kt SearchNovelHelper loadMoreChapter", null);
                    if (searchNovelHelperO4.LJIJJ) {
                        searchNovelHelperO4.LJIJI = System.currentTimeMillis();
                        NovelMenuLayout novelMenuLayout = searchNovelHelperO4.LIZLLL;
                        if (novelMenuLayout != null) {
                            novelMenuLayout.LIZLLL(new C2217651Bk8() { // from class: com.ss.android.ugc.aweme.bullet.novel.SearchNovelHelper$loadMoreChapter$1
                                @Override // X.C2217651Bk8, X.InterfaceC2217671BkA
                                public final void LIZIZ(FragmentActivity fragmentActivity3) {
                                    NovelMenuLayout novelMenuLayout2 = searchNovelHelperO4.LIZLLL;
                                    if (novelMenuLayout2 != null) {
                                        long loadCatalogStartTime = novelMenuLayout2.getLoadCatalogStartTime();
                                        SearchNovelHelper searchNovelHelper = searchNovelHelperO4;
                                        C2218291BlA c2218291BlA = C2218291BlA.LIZ;
                                        ISchemaData iSchemaData = searchNovelHelper.LJIIJ;
                                        String strValueOf = String.valueOf(System.currentTimeMillis() - loadCatalogStartTime);
                                        c2218291BlA.getClass();
                                        C2218291BlA.LJIILJJIL(iSchemaData, strValueOf, "catalog_load_more", "3");
                                    }
                                    SearchNovelHelper.LJJIFFI.getClass();
                                    C2218321BlD.LIZ("SearchNovelHelper.kt SearchNovelHelper loadMoreChapter: onLoadFail", "6");
                                    ThreadUtilsKt.runOnMainThread(new ALambdaS572S0200000_47(fragmentActivity3, searchNovelHelperO4, 37));
                                }

                                @Override // X.C2217651Bk8, X.InterfaceC2217671BkA
                                public final void LIZLLL(int i) {
                                    if (i == 2001) {
                                        C2218291BlA c2218291BlA = C2218291BlA.LIZ;
                                        ISchemaData iSchemaData = searchNovelHelperO4.LJIIJ;
                                        String strValueOf = String.valueOf(System.currentTimeMillis() - searchNovelHelperO4.LJIJI);
                                        c2218291BlA.getClass();
                                        C2218291BlA.LJIILJJIL(iSchemaData, strValueOf, "catalog_load_more", "5");
                                    }
                                }

                                @Override // X.C2217651Bk8, X.InterfaceC2217671BkA
                                public final void LIZ(FragmentActivity fragmentActivity3) {
                                    NovelMenuLayout novelMenuLayout2 = searchNovelHelperO4.LIZLLL;
                                    if (novelMenuLayout2 != null) {
                                        long loadCatalogStartTime = novelMenuLayout2.getLoadCatalogStartTime();
                                        SearchNovelHelper searchNovelHelper = searchNovelHelperO4;
                                        C2218291BlA c2218291BlA = C2218291BlA.LIZ;
                                        ISchemaData iSchemaData = searchNovelHelper.LJIIJ;
                                        String strValueOf = String.valueOf(System.currentTimeMillis() - loadCatalogStartTime);
                                        c2218291BlA.getClass();
                                        C2218291BlA.LJIILJJIL(iSchemaData, strValueOf, "catalog_load_more", "2");
                                    }
                                    C2218321BlD c2218321BlD2 = SearchNovelHelper.LJJIFFI;
                                    StringBuilder sb3 = StringBuilderCache.get();
                                    sb3.append("SearchNovelHelper.kt SearchNovelHelper loadMoreChapter: onTimeout time=");
                                    sb3.append(System.currentTimeMillis());
                                    String strRelease2 = StringBuilderCache.release(sb3);
                                    c2218321BlD2.getClass();
                                    C2218321BlD.LIZ(strRelease2, "6");
                                    ThreadUtilsKt.runOnMainThread(new ALambdaS572S0200000_47(fragmentActivity3, searchNovelHelperO4, 38));
                                }
                            });
                        }
                    }
                }
            }
        });
    }

    @JavascriptInterface
    public final void notifyWebsiteType(String params) {
        SearchSynthesisBulletActivity searchSynthesisBulletActivityLIZLLL;
        C2218351BlG c2218351BlG;
        Intrinsics.checkNotNullParameter(params, "params");
        C2218321BlD c2218321BlD = logger;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SearchTranscodeWebViewJSB.kt SearchTranscodeWebViewJSB notifyWebsiteType: params=");
        sb.append(params);
        String strRelease = StringBuilderCache.release(sb);
        c2218321BlD.getClass();
        C2218321BlD.LIZ(strRelease, null);
        if (NovelTranscodeFromServer.LIZ() && (getSrcPageType().isVideo() || Intrinsics.areEqual(this.srcWebViewType, "4"))) {
            return;
        }
        try {
            WeakReference<FragmentActivity> weakReference = this.activityRef;
            String strOptString = null;
            if (weakReference != null && (searchSynthesisBulletActivityLIZLLL = C2218071Bko.LIZLLL(weakReference)) != null && (c2218351BlG = searchSynthesisBulletActivityLIZLLL.c) != null) {
                JSONObject jSONObjectOptJSONObject = new JSONObject(params).optJSONObject("data");
                if (jSONObjectOptJSONObject != null) {
                    strOptString = jSONObjectOptJSONObject.optString("type");
                }
                c2218351BlG.LIZIZ(strOptString, searchSynthesisBulletActivityLIZLLL.f);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bul.tra3.js.sea26", "noweb2ty", "java/lang/Exception", ProfileManager.VERSION);
            ALog.e("search_bullet", "小说转码, notifyWebsiteType参数解析错误");
        }
    }

    @JavascriptInterface
    public final void openChapter(String params) {
        String strOptString;
        String strOptString2;
        SearchSynthesisBulletActivity searchSynthesisBulletActivity;
        Intrinsics.checkNotNullParameter(params, "params");
        logger.getClass();
        FragmentActivity fragmentActivity = null;
        C2218321BlD.LIZ("SearchTranscodeWebViewJSB openChapter", null);
        try {
            JSONObject jSONObjectOptJSONObject = new JSONObject(params).optJSONObject("data");
            if (jSONObjectOptJSONObject != null) {
                strOptString = jSONObjectOptJSONObject.optString("url");
            } else {
                strOptString = null;
            }
            JSONObject jSONObjectOptJSONObject2 = new JSONObject(params).optJSONObject("data");
            if (jSONObjectOptJSONObject2 != null) {
                strOptString2 = jSONObjectOptJSONObject2.optString("click_source");
            } else {
                strOptString2 = null;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("openChapter: ");
            sb.append(strOptString);
            ALog.d("SearchTranscodeWebViewJSB", StringBuilderCache.release(sb));
            WeakReference<FragmentActivity> weakReference = this.activityRef;
            if (weakReference != null) {
                fragmentActivity = weakReference.get();
            }
            if ((fragmentActivity instanceof SearchSynthesisBulletActivity) && (searchSynthesisBulletActivity = (SearchSynthesisBulletActivity) fragmentActivity) != null) {
                searchSynthesisBulletActivity.Y4(strOptString, strOptString2);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bul.tra3.js.sea26", "opcha5", "java/lang/Exception", ProfileManager.VERSION);
            C2218641Blj.LJIILLIIL(3206, "小说转码, openChapter参数解析错误");
        }
    }

    @JavascriptInterface
    public final void sendLogV5(String params) {
        Intrinsics.checkNotNullParameter(params, "params");
        C2218321BlD c2218321BlD = logger;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SearchTranscodeWebViewJSB.kt SearchTranscodeWebViewJSB sendLogV5 params:");
        sb.append(params);
        String strRelease = StringBuilderCache.release(sb);
        String str = this.srcWebViewType;
        c2218321BlD.getClass();
        C2218321BlD.LIZ(strRelease, str);
        String strOptString = new JSONObject(params).optString("url");
        int i = C2218481BlT.LIZ[getSrcPageType().ordinal()];
        if (i != 1) {
            if (i == 2) {
                Lazy lazy = TranscodeBlackList$Video.LIZ;
                if (strOptString != null) {
                    Set<String> mutableSet = CollectionsKt___CollectionsKt.toMutableSet(TranscodeBlackList$Video.LIZJ());
                    mutableSet.add(strOptString);
                    TranscodeBlackList$Video.LIZ().storeStringSet("server_transcode_black_list_video", mutableSet);
                    return;
                }
                return;
            }
            return;
        }
        Lazy lazy2 = TranscodeBlackList$Novel.LIZ;
        if (strOptString == null) {
            return;
        }
        Set<String> mutableSet2 = CollectionsKt___CollectionsKt.toMutableSet(TranscodeBlackList$Novel.LIZ());
        mutableSet2.add(strOptString);
        ((Keva) TranscodeBlackList$Novel.LIZ.getValue()).storeStringSet("server_transcode_black_list_novel", mutableSet2);
    }

    @JavascriptInterface
    public final void videoTranscodeDataResult(String params) {
        SearchSynthesisBulletActivity searchSynthesisBulletActivity;
        VideoTranscodeHelper videoTranscodeHelperT4;
        InterfaceC2217741BkH interfaceC2217741BkH;
        Intrinsics.checkNotNullParameter(params, "params");
        try {
            FragmentActivity fragmentActivity = null;
            if (this.isPreTranscode && (interfaceC2217741BkH = this.latch) != null && (interfaceC2217741BkH instanceof C2217731BkG)) {
                C2217721BkF.LIZ((C2217731BkG) interfaceC2217741BkH, params, null);
                return;
            }
            WeakReference<FragmentActivity> weakReference = this.activityRef;
            if (weakReference != null) {
                fragmentActivity = weakReference.get();
            }
            if ((fragmentActivity instanceof SearchSynthesisBulletActivity) && (searchSynthesisBulletActivity = (SearchSynthesisBulletActivity) fragmentActivity) != null && (videoTranscodeHelperT4 = searchSynthesisBulletActivity.t4()) != null) {
                C2217721BkF.LIZ(videoTranscodeHelperT4.LJIILLIIL, params, videoTranscodeHelperT4.LJI);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bul.tra3.js.sea26", "vitra12dres", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("videoTranscodeDataResult: ");
            sb.append(e);
            ALog.d("SearchTranscodeWebViewJSB", StringBuilderCache.release(sb));
        }
    }

    @JavascriptInterface
    public final void videoTranscodeFullscreen(String params) {
        SearchSynthesisBulletActivity searchSynthesisBulletActivity;
        final VideoTranscodeHelper videoTranscodeHelperT4;
        Intrinsics.checkNotNullParameter(params, "params");
        int iOptInt = new JSONObject(params).optInt("isFullscreen");
        WeakReference<FragmentActivity> weakReference = this.activityRef;
        FragmentActivity fragmentActivity = null;
        if (weakReference != null) {
            fragmentActivity = weakReference.get();
        }
        if ((fragmentActivity instanceof SearchSynthesisBulletActivity) && (searchSynthesisBulletActivity = (SearchSynthesisBulletActivity) fragmentActivity) != null && (videoTranscodeHelperT4 = searchSynthesisBulletActivity.t4()) != null) {
            final boolean z = true;
            if (iOptInt != 1) {
                z = false;
            }
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "VideoTranscodeHelper_onFullScreen");
            transmitHandler.post(new Runnable() { // from class: X.0tpx
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    VideoTranscodeHelper videoTranscodeHelper = videoTranscodeHelperT4;
                    boolean z2 = z;
                    videoTranscodeHelper.LJIJJ = z2;
                    if (z2) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_setRequestedOrientation(videoTranscodeHelper.LIZJ, 0);
                        C853520XTn.LJIIJJI(videoTranscodeHelper.LIZJ, false);
                        VideoTranscodeHelper videoTranscodeHelper2 = videoTranscodeHelperT4;
                        ViewGroup viewGroup = videoTranscodeHelper2.LIZIZ;
                        if (viewGroup != null) {
                            videoTranscodeHelper2.LJIJ = viewGroup.getPaddingTop();
                            viewGroup.setPadding(viewGroup.getPaddingLeft(), 0, viewGroup.getPaddingRight(), viewGroup.getPaddingBottom());
                            return;
                        }
                        return;
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_setRequestedOrientation(videoTranscodeHelper.LIZJ, 1);
                    C853520XTn.LJIIJJI(videoTranscodeHelper.LIZJ, true);
                    VideoTranscodeHelper videoTranscodeHelper3 = videoTranscodeHelperT4;
                    ViewGroup viewGroup2 = videoTranscodeHelper3.LIZIZ;
                    if (viewGroup2 == null) {
                        return;
                    }
                    viewGroup2.setPadding(viewGroup2.getPaddingLeft(), videoTranscodeHelper3.LJIJ, viewGroup2.getPaddingRight(), viewGroup2.getPaddingBottom());
                }
            });
        }
    }

    @JavascriptInterface
    public final void renderTranscodePageFinished(String params) {
        final SearchSynthesisBulletActivity searchSynthesisBulletActivityLIZLLL;
        C2218281Bl9 c2218281Bl9;
        String str;
        Intrinsics.checkNotNullParameter(params, "params");
        C2218321BlD c2218321BlD = logger;
        String str2 = this.srcWebViewType;
        c2218321BlD.getClass();
        C2218321BlD.LIZ("SearchTranscodeWebViewJSB.kt SearchTranscodeWebViewJSB renderTranscodePageFinished", str2);
        WeakReference<FragmentActivity> weakReference = this.activityRef;
        if (weakReference != null) {
            searchSynthesisBulletActivityLIZLLL = C2218071Bko.LIZLLL(weakReference);
            if (searchSynthesisBulletActivityLIZLLL != null && (c2218281Bl9 = searchSynthesisBulletActivityLIZLLL.d) != null && (str = c2218281Bl9.LJ) != null) {
                C2218291BlA.LIZ.getClass();
                C2218291BlA.LJJ(0, str, "transcode_page_render", false);
                C2218291BlA.LJJ(0, str, "transcode_process_total", false);
                C2218291BlA.LJIJ(0, str);
                C2218291BlA.LJIIZILJ(0, str);
                C2218291BlA.LJJI(0, str);
            }
        } else {
            searchSynthesisBulletActivityLIZLLL = null;
        }
        if (((Boolean) VideoTranscodeDialogAtFirst.LIZ.getValue()).booleanValue() && getSrcPageType().isVideo()) {
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "SearchTranscodeWebViewJSB_renderTranscodePageFinished");
            transmitHandler.post(new Runnable() { // from class: X.1Blb
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    SearchSynthesisBulletActivity searchSynthesisBulletActivity = searchSynthesisBulletActivityLIZLLL;
                    if (searchSynthesisBulletActivity != null) {
                        searchSynthesisBulletActivity.r5();
                    }
                }
            });
        }
        if (NovelTranscodeDialogAtFirst.LIZ() && getSrcPageType().isNovel()) {
            TransmitHandler transmitHandler2 = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler2, "SearchTranscodeWebViewJSB_renderTranscodePageFinished");
            transmitHandler2.post(new Runnable() { // from class: X.1Blc
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    SearchSynthesisBulletActivity searchSynthesisBulletActivity = searchSynthesisBulletActivityLIZLLL;
                    if (searchSynthesisBulletActivity != null) {
                        searchSynthesisBulletActivity.h5(true);
                    }
                }
            });
        }
    }

    @JavascriptInterface
    public final void sendSearchLog(String params) {
        FragmentActivity fragmentActivity;
        Intrinsics.checkNotNullParameter(params, "params");
        if (!((Boolean) ServerStoreTranscodeData.LIZ.getValue()).booleanValue() && !NovelTranscodeFromServer.LIZ()) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(params);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            String strOptString = jSONObject.optString("event");
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("params");
            if (jSONObjectOptJSONObject != null) {
                JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("data1");
                if (jSONObjectOptJSONObject2 != null) {
                    Iterator<String> itKeys = jSONObjectOptJSONObject2.keys();
                    Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        String strOptString2 = jSONObjectOptJSONObject2.optString(next);
                        Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
                        linkedHashMap.put(next, C2177391A3i.LIZIZ(strOptString2));
                    }
                }
                JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject.optJSONObject("data2");
                if (jSONObjectOptJSONObject3 != null) {
                    Iterator<String> itKeys2 = jSONObjectOptJSONObject3.keys();
                    Intrinsics.checkNotNullExpressionValue(itKeys2, "keys(...)");
                    while (itKeys2.hasNext()) {
                        String next2 = itKeys2.next();
                        linkedHashMap.put(next2, jSONObjectOptJSONObject3.optString(next2));
                    }
                }
            }
            Lazy lazy = TranscodeLog.LIZ;
            WeakReference<FragmentActivity> weakReference = this.activityRef;
            if (weakReference != null) {
                fragmentActivity = weakReference.get();
            } else {
                fragmentActivity = null;
            }
            new StringBuilder();
            String str = this.srcWebViewType;
            if (str == null) {
                str = "0";
            }
            TranscodeLog.LIZIZ(fragmentActivity, O.C("上传数据", str), new DuxToastCenterLocation(0, 0));
            TrackerAttributionWrapper.LIZJ(strOptString, "com.ss.android.ugc.aweme.bullet.transcode.jsb.SearchTranscodeWebViewJSB", "com.ss.android.ugc.aweme.bullet.transcode.jsb.SearchTranscodeWebViewJSB", "sendSearchLog", "(Ljava/lang/String;)V", "0", linkedHashMap);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bul.tra3.js.sea26", "senseal", "java/lang/Exception", ProfileManager.VERSION);
            C2218641Blj.LJIILLIIL(3011, "log param parsing error");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @JavascriptInterface
    public final String transcodeFetchUrl(String params) throws Throwable {
        Intrinsics.checkNotNullParameter(params, "params");
        try {
            JSONObject jSONObjectOptJSONObject = new JSONObject(params).optJSONObject("data");
            if (jSONObjectOptJSONObject == null) {
                return "";
            }
            String strOptString = jSONObjectOptJSONObject.optString("token");
            String strOptString2 = jSONObjectOptJSONObject.optString("url");
            Map<String, Object> map = SearchTranscodeFetchUrlSettingsConfig.LIZ;
            Map map2 = (Map) SearchTranscodeFetchUrlSettingsConfig.LIZIZ.getValue();
            if (Intrinsics.areEqual(map2.get("search_transcode_enable_fetch_url"), Boolean.FALSE) || !Intrinsics.areEqual(map2.get("search_transcode_fetch_url_check_token"), strOptString)) {
                return "";
            }
            Uri uri = Uri.parse(strOptString2);
            String scheme = uri.getScheme();
            String host = uri.getHost();
            String path = uri.getPath();
            Intrinsics.checkNotNull(uri);
            HashMap<String, String> params2 = UriUtilKt.getQueryMap(uri);
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            objectRef.element = "";
            StringBuilder sb = StringBuilderCache.get();
            sb.append(scheme);
            sb.append("://");
            sb.append(host);
            sb.append(path);
            String url = StringBuilderCache.release(sb);
            String str = SearchApi.LIZ;
            Intrinsics.checkNotNullParameter(url, "url");
            Intrinsics.checkNotNullParameter(params2, "params");
            Observable<Object> observableSendGetRequest = SearchApi.LIZ().sendGetRequest(url, params2);
            final CountDownLatch countDownLatch = new CountDownLatch(1);
            Single.fromObservable(observableSendGetRequest).subscribeOn(Schedulers.io()).observeOn(Schedulers.newThread()).subscribe(new SingleObserver<Object>() { // from class: X.0IIy
                @Override // io.reactivex.SingleObserver
                public final void onSubscribe(Disposable d) {
                    Intrinsics.checkNotNullParameter(d, "d");
                }

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Removed duplicated region for block: B:6:0x0012  */
                @Override // io.reactivex.SingleObserver
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void onSuccess(java.lang.Object r3) {
                    /*
                        r2 = this;
                        java.lang.String r0 = "t"
                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
                        kotlin.jvm.internal.Ref$ObjectRef<java.lang.String> r1 = r1
                        boolean r0 = r3 instanceof java.util.Map
                        if (r0 == 0) goto L12
                        java.lang.String r0 = com.ss.android.ugc.aweme.utils.FormatExtensionKtKt.toJSONString(r3)
                        if (r0 != 0) goto L14
                    L12:
                        java.lang.String r0 = ""
                    L14:
                        r1.element = r0
                        java.util.concurrent.CountDownLatch r0 = r2
                        r0.countDown()
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C468570IIy.onSuccess(java.lang.Object):void");
                }

                @Override // io.reactivex.SingleObserver
                public final void onError(Throwable e) {
                    Intrinsics.checkNotNullParameter(e, "e");
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("transcodeFetchUrl get request on error: ");
                    sb2.append(e.getMessage());
                    C1181120gjT.LIZJ("SearchTranscodeWebViewJSB", StringBuilderCache.release(sb2), null);
                    countDownLatch.countDown();
                }
            });
            if (!countDownLatch.await(C228500ng.LIZ, TimeUnit.MILLISECONDS)) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("transcodeFetchUrl get request timeout!: ");
                sb2.append(Log.getStackTraceString(new Throwable()));
                C1181120gjT.LIZJ("SearchTranscodeWebViewJSB", StringBuilderCache.release(sb2), null);
            }
            return (String) objectRef.element;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bul.tra3.js.sea26", "transcodeFetchUrl", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("transcodeFetchUrl run time error: ");
            sb3.append(e.getMessage());
            C1181120gjT.LIZJ("SearchTranscodeWebViewJSB", StringBuilderCache.release(sb3), null);
            return "";
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x002e A[Catch: Exception -> 0x0103, TryCatch #0 {Exception -> 0x0103, blocks: (B:3:0x0007, B:10:0x0024, B:11:0x0028, B:13:0x002e, B:14:0x0032, B:17:0x003a, B:18:0x0043, B:20:0x0049, B:21:0x005a, B:24:0x0075, B:26:0x0083, B:28:0x008b, B:30:0x0099, B:38:0x00ba, B:31:0x00a3, B:33:0x00ab, B:35:0x00b3, B:52:0x00ea, B:54:0x00f4, B:56:0x00f8, B:57:0x00fe, B:40:0x00c5, B:42:0x00d0, B:44:0x00d6, B:46:0x00da, B:47:0x00dc, B:8:0x001a), top: B:63:0x0007 }] */
    @android.webkit.JavascriptInterface
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void sendLogV3(java.lang.String r16) {
        /*
            Method dump skipped, instructions count: 279
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.bullet.transcode.jsb.SearchTranscodeWebViewJSB.sendLogV3(java.lang.String):void");
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00a5 A[Catch: Exception -> 0x00d4, TryCatch #1 {Exception -> 0x00d4, blocks: (B:16:0x0056, B:18:0x0061, B:20:0x0067, B:22:0x006b, B:25:0x0073, B:26:0x0077, B:28:0x007b, B:30:0x0081, B:32:0x0088, B:34:0x008c, B:40:0x009e, B:42:0x00a5, B:37:0x0095, B:44:0x00a9, B:50:0x00b7, B:52:0x00bd, B:54:0x00c1, B:55:0x00c4, B:57:0x00cb, B:47:0x00b0, B:60:0x00d0), top: B:95:0x0056 }] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00cb A[Catch: Exception -> 0x00d4, TryCatch #1 {Exception -> 0x00d4, blocks: (B:16:0x0056, B:18:0x0061, B:20:0x0067, B:22:0x006b, B:25:0x0073, B:26:0x0077, B:28:0x007b, B:30:0x0081, B:32:0x0088, B:34:0x008c, B:40:0x009e, B:42:0x00a5, B:37:0x0095, B:44:0x00a9, B:50:0x00b7, B:52:0x00bd, B:54:0x00c1, B:55:0x00c4, B:57:0x00cb, B:47:0x00b0, B:60:0x00d0), top: B:95:0x0056 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void setTranscodeResult(com.ss.android.ugc.aweme.bullet.transcode.NovelTranscodeResult r18) {
        /*
            Method dump skipped, instructions count: 342
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.bullet.transcode.jsb.SearchTranscodeWebViewJSB.setTranscodeResult(com.ss.android.ugc.aweme.bullet.transcode.NovelTranscodeResult):void");
    }

    @JavascriptInterface
    public final void notification(final int i) {
        SearchSynthesisBulletActivity searchSynthesisBulletActivity;
        C2218281Bl9 c2218281Bl9;
        SearchSynthesisBulletActivity searchSynthesisBulletActivity2;
        SearchSynthesisBulletActivity searchSynthesisBulletActivity3;
        C2218281Bl9 c2218281Bl92;
        C2218281Bl9 c2218281Bl93;
        C2218281Bl9 c2218281Bl94;
        SearchSynthesisBulletActivity searchSynthesisBulletActivity4;
        C2218281Bl9 c2218281Bl95;
        C2218281Bl9 c2218281Bl96;
        C2218281Bl9 c2218281Bl97;
        C2218281Bl9 c2218281Bl98;
        C2218281Bl9 c2218281Bl99;
        SearchSynthesisBulletActivity searchSynthesisBulletActivity5;
        C2218281Bl9 c2218281Bl910;
        SearchSynthesisBulletActivity searchSynthesisBulletActivity6;
        C2218281Bl9 c2218281Bl911;
        SearchSynthesisBulletActivity searchSynthesisBulletActivity7;
        final SearchSynthesisBulletActivity searchSynthesisBulletActivity8;
        final SearchSynthesisBulletActivity searchSynthesisBulletActivity9;
        int maxDelayTranscodeHideLoading;
        SearchSynthesisBulletActivity searchSynthesisBulletActivity10;
        if (this.commonLogicProcessor != null) {
            getCommonLogicProcessor().LIZIZ(i);
            return;
        }
        C2218321BlD c2218321BlD = logger;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SearchTranscodeWebViewJSB.kt SearchTranscodeWebViewJSB notification: statusCode=");
        sb.append(i);
        String strRelease = StringBuilderCache.release(sb);
        String str = this.srcWebViewType;
        c2218321BlD.getClass();
        C2218321BlD.LIZ(strRelease, str);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("SearchTranscodeWebViewJSB.notification: statusCode=");
        sb2.append(i);
        sb2.append(' ');
        ALog.d("search_bullet", StringBuilderCache.release(sb2));
        C2218641Blj.LJIILLIIL(i, "");
        InterfaceC2217671BkA interfaceC2217671BkA = this.lifeCycleListener;
        if (interfaceC2217671BkA != null) {
            interfaceC2217671BkA.LIZLLL(i);
        }
        WeakReference<FragmentActivity> weakReference = this.activityRef;
        final FragmentActivity fragmentActivity = null;
        if (weakReference != null) {
            fragmentActivity = weakReference.get();
        }
        if (!SearchWebTranscodingOptimizeEnableAB.LIZ()) {
            ALog.d("search_bullet", "SearchTranscodeWebViewJSB.notification:  call checkTransCodeCondition ");
            if ((fragmentActivity instanceof SearchSynthesisBulletActivity) && (searchSynthesisBulletActivity10 = (SearchSynthesisBulletActivity) fragmentActivity) != null && !searchSynthesisBulletActivity10.X3() && NovelTranscodeDefaultEnable.LIZ()) {
                return;
            }
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "SearchTranscodeWebViewJSB_notification");
            Runnable runnable = new Runnable() { // from class: X.1Bk2
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    FragmentActivity fragmentActivity2;
                    SearchSynthesisBulletActivity searchSynthesisBulletActivity11;
                    WeakReference<FragmentActivity> weakReference2 = this.a.activityRef;
                    if (weakReference2 != null && (fragmentActivity2 = weakReference2.get()) != null) {
                        int i2 = i;
                        if ((fragmentActivity2 instanceof SearchSynthesisBulletActivity) && (searchSynthesisBulletActivity11 = (SearchSynthesisBulletActivity) fragmentActivity2) != null) {
                            searchSynthesisBulletActivity11.k5(i2);
                        }
                        SynthesisTranscodeViewModel synthesisTranscodeViewModel = (SynthesisTranscodeViewModel) ViewModelProviders.of(fragmentActivity2).get(SynthesisTranscodeViewModel.class);
                        if (synthesisTranscodeViewModel != null) {
                            synthesisTranscodeViewModel.bl1();
                        }
                    }
                }
            };
            SearchTranscodeDialogSettings.TranscodeDialogConfig transcodeDialogConfigLIZ = SearchTranscodeDialogSettings.LIZ();
            if (transcodeDialogConfigLIZ != null) {
                maxDelayTranscodeHideLoading = transcodeDialogConfigLIZ.getMaxDelayTranscodeHideLoading();
            } else {
                maxDelayTranscodeHideLoading = 300;
            }
            transmitHandler.postDelayed(runnable, maxDelayTranscodeHideLoading);
            return;
        }
        if (i != 2000) {
            if (i != 2001) {
                if (i != 2003) {
                    if (i != 2200) {
                        if (i == 2201 && (fragmentActivity instanceof SearchSynthesisBulletActivity) && (searchSynthesisBulletActivity9 = (SearchSynthesisBulletActivity) fragmentActivity) != null) {
                            Lazy lazy = TranscodeLog.LIZ;
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("小说转码失败");
                            sb3.append(this.srcWebViewType);
                            TranscodeLog.LIZIZ(searchSynthesisBulletActivity9, StringBuilderCache.release(sb3), new C19840112dA());
                            TransmitHandler transmitHandler2 = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                            QmiHandler.setName2(transmitHandler2, "SearchTranscodeWebViewJSB_notification");
                            transmitHandler2.post(new Runnable() { // from class: X.1BlX
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    searchSynthesisBulletActivity9.V4(this.getSrcWebViewType());
                                }
                            });
                            return;
                        }
                        return;
                    }
                    ALog.d("search_bullet", "SearchTranscodeWebViewJSB.notification: CODE_NOVEL_TRANSCODE_SUCCESS ");
                    if (!(fragmentActivity instanceof SearchSynthesisBulletActivity) || (searchSynthesisBulletActivity8 = (SearchSynthesisBulletActivity) fragmentActivity) == null) {
                        return;
                    }
                    Lazy lazy2 = TranscodeLog.LIZ;
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("小说转码成功");
                    sb4.append(this.srcWebViewType);
                    TranscodeLog.LIZIZ(searchSynthesisBulletActivity8, StringBuilderCache.release(sb4), new C19840112dA());
                    C2218281Bl9 c2218281Bl912 = searchSynthesisBulletActivity8.d;
                    c2218281Bl912.LJIILLIIL = 1;
                    c2218281Bl912.LJIL = true;
                    c2218281Bl912.LJIILIIL = 1;
                    String curUserId = AccountProxyService.userService().getCurUserId();
                    Intrinsics.checkNotNullExpressionValue(curUserId, "getCurUserId(...)");
                    if (!C2218311BlC.LIZ(curUserId)) {
                        ExtensionsKt.runOnUiThread(new Runnable() { // from class: X.1BlW
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                TranscodeDialog.LIZ.getClass();
                                if (!TranscodeDialog.LJ) {
                                    searchSynthesisBulletActivity8.u5(true);
                                }
                            }
                        });
                        return;
                    } else {
                        searchSynthesisBulletActivity8.d.LJIILJJIL = true;
                        delayHideLoadingView(searchSynthesisBulletActivity8, true, new ALambdaS189S0101000_47(searchSynthesisBulletActivity8, i, 3));
                        return;
                    }
                }
                ALog.d("search_bullet", "SearchTranscodeWebViewJSB.notification: TRANSCODE_HIDE_LOADING_VIEW ");
                if (fragmentActivity == null) {
                    return;
                }
                ALog.d("search_bullet", "SearchTranscodeWebViewJSB.notification: call checkTransCodeCondition ");
                if ((fragmentActivity instanceof SearchSynthesisBulletActivity) && (searchSynthesisBulletActivity7 = (SearchSynthesisBulletActivity) fragmentActivity) != null && !searchSynthesisBulletActivity7.X3() && NovelTranscodeDefaultEnable.LIZ()) {
                    ALog.d("search_bullet", "SearchTranscodeWebViewJSB.notification: false ");
                    return;
                } else {
                    ((SynthesisTranscodeViewModel) ViewModelProviders.of(fragmentActivity).get(SynthesisTranscodeViewModel.class)).bl1();
                    return;
                }
            }
            ALog.d("search_bullet", "SearchTranscodeWebViewJSB.notification: TRANSCODE_FAILED ");
            if (fragmentActivity == null) {
                return;
            }
            Lazy lazy3 = TranscodeLog.LIZ;
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("普通转码失败");
            sb5.append(this.srcWebViewType);
            TranscodeLog.LIZIZ(fragmentActivity, StringBuilderCache.release(sb5), new C19840112dA());
            boolean z = fragmentActivity instanceof SearchSynthesisBulletActivity;
            if (z && (searchSynthesisBulletActivity6 = (SearchSynthesisBulletActivity) fragmentActivity) != null && (c2218281Bl911 = searchSynthesisBulletActivity6.d) != null) {
                c2218281Bl911.LJIILLIIL = 0;
            }
            ALog.d("search_bullet", "SearchTranscodeWebViewJSB.notification: call checkTransCodeCondition ");
            if (z) {
                SearchSynthesisBulletActivity searchSynthesisBulletActivity11 = (SearchSynthesisBulletActivity) fragmentActivity;
                if (searchSynthesisBulletActivity11 != null && !searchSynthesisBulletActivity11.X3() && NovelTranscodeDefaultEnable.LIZ()) {
                    ALog.d("search_bullet", "SearchTranscodeWebViewJSB.notification: false ");
                    if (z && (searchSynthesisBulletActivity5 = (SearchSynthesisBulletActivity) fragmentActivity) != null && (c2218281Bl910 = searchSynthesisBulletActivity5.d) != null) {
                        c2218281Bl910.LJFF();
                        return;
                    }
                    return;
                }
                if (z) {
                    SearchSynthesisBulletActivity searchSynthesisBulletActivity12 = (SearchSynthesisBulletActivity) fragmentActivity;
                    if (searchSynthesisBulletActivity12 != null && (c2218281Bl99 = searchSynthesisBulletActivity12.d) != null) {
                        c2218281Bl99.LJIL = false;
                    }
                    if (z) {
                        SearchSynthesisBulletActivity searchSynthesisBulletActivity13 = (SearchSynthesisBulletActivity) fragmentActivity;
                        if (searchSynthesisBulletActivity13 != null && (c2218281Bl98 = searchSynthesisBulletActivity13.d) != null) {
                            c2218281Bl98.LJIIL = true;
                        }
                        if (z) {
                            SearchSynthesisBulletActivity searchSynthesisBulletActivity14 = (SearchSynthesisBulletActivity) fragmentActivity;
                            if (searchSynthesisBulletActivity14 != null && (c2218281Bl97 = searchSynthesisBulletActivity14.d) != null) {
                                c2218281Bl97.LJIJJLI = true;
                            }
                            if (z) {
                                SearchSynthesisBulletActivity searchSynthesisBulletActivity15 = (SearchSynthesisBulletActivity) fragmentActivity;
                                if (searchSynthesisBulletActivity15 != null && (c2218281Bl96 = searchSynthesisBulletActivity15.d) != null) {
                                    c2218281Bl96.LJFF();
                                }
                                if (z) {
                                    SearchSynthesisBulletActivity searchSynthesisBulletActivity16 = (SearchSynthesisBulletActivity) fragmentActivity;
                                    if (searchSynthesisBulletActivity16 != null && (c2218281Bl95 = searchSynthesisBulletActivity16.d) != null) {
                                        c2218281Bl95.LJIILJJIL = false;
                                    }
                                    if (z && (searchSynthesisBulletActivity4 = (SearchSynthesisBulletActivity) fragmentActivity) != null) {
                                        searchSynthesisBulletActivity4.X4();
                                    }
                                }
                            }
                        }
                    }
                }
            }
            SynthesisTranscodeViewModel synthesisTranscodeViewModel = (SynthesisTranscodeViewModel) ViewModelProviders.of(fragmentActivity).get(SynthesisTranscodeViewModel.class);
            if (synthesisTranscodeViewModel == null) {
                return;
            }
            synthesisTranscodeViewModel.bl1();
            return;
        }
        ALog.d("search_bullet", "SearchTranscodeWebViewJSB.notification: TRANSCODE_SUCCESS ");
        Lazy lazy4 = TranscodeLog.LIZ;
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append("普通转码成功");
        sb6.append(this.srcWebViewType);
        TranscodeLog.LIZIZ(fragmentActivity, StringBuilderCache.release(sb6), new C19840112dA());
        boolean z2 = fragmentActivity instanceof SearchSynthesisBulletActivity;
        if (z2) {
            SearchSynthesisBulletActivity searchSynthesisBulletActivity17 = (SearchSynthesisBulletActivity) fragmentActivity;
            if (searchSynthesisBulletActivity17 != null && (c2218281Bl94 = searchSynthesisBulletActivity17.d) != null) {
                c2218281Bl94.LJIILLIIL = 2;
            }
            if (z2) {
                SearchSynthesisBulletActivity searchSynthesisBulletActivity18 = (SearchSynthesisBulletActivity) fragmentActivity;
                if (searchSynthesisBulletActivity18 != null && (c2218281Bl93 = searchSynthesisBulletActivity18.d) != null) {
                    c2218281Bl93.LJIL = true;
                }
                if (z2 && (searchSynthesisBulletActivity3 = (SearchSynthesisBulletActivity) fragmentActivity) != null && (c2218281Bl92 = searchSynthesisBulletActivity3.d) != null) {
                    c2218281Bl92.LJIILIIL = 1;
                }
            }
        }
        ALog.d("search_bullet", "SearchTranscodeWebViewJSB.notification: call checkTransCodeCondition ");
        if (z2 && (searchSynthesisBulletActivity2 = (SearchSynthesisBulletActivity) fragmentActivity) != null && !searchSynthesisBulletActivity2.X3() && NovelTranscodeDefaultEnable.LIZ()) {
            return;
        }
        String curUserId2 = AccountProxyService.userService().getCurUserId();
        Intrinsics.checkNotNullExpressionValue(curUserId2, "getCurUserId(...)");
        if (!C2218311BlC.LIZIZ(curUserId2)) {
            ExtensionsKt.runOnUiThread(new Runnable() { // from class: X.1Bla
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    SearchSynthesisBulletActivity searchSynthesisBulletActivity19;
                    FragmentActivity fragmentActivity2 = fragmentActivity;
                    if (fragmentActivity2 != null && (fragmentActivity2 instanceof SearchSynthesisBulletActivity) && (searchSynthesisBulletActivity19 = (SearchSynthesisBulletActivity) fragmentActivity2) != null) {
                        searchSynthesisBulletActivity19.u5(false);
                    }
                }
            });
            return;
        }
        if (fragmentActivity == null) {
            return;
        }
        if ((fragmentActivity instanceof SearchSynthesisBulletActivity) && (searchSynthesisBulletActivity = (SearchSynthesisBulletActivity) fragmentActivity) != null && (c2218281Bl9 = searchSynthesisBulletActivity.d) != null) {
            c2218281Bl9.LJIILJJIL = true;
        }
        delayHideLoadingView(fragmentActivity, false, null);
    }

    private final void delayHideLoadingView(final FragmentActivity fragmentActivity, final boolean z, final Function0<Unit> function0) {
        int maxDelayTranscodeHideLoading;
        logger.getClass();
        C2218321BlD.LIZ("SearchTranscodeWebViewJSB delayHideLoadingView", null);
        if (NovelTranscodeFromServer.LIZ()) {
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "SearchTranscodeWebViewJSB_delayHideLoadingView");
            transmitHandler.post(new Runnable() { // from class: X.1BlP
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    SearchSynthesisBulletActivity searchSynthesisBulletActivity;
                    SearchSynthesisBulletActivity searchSynthesisBulletActivity2;
                    if (SearchDisableTranscodingBlankViewAB.LIZ()) {
                        if (NovelTranscodeDialogAtFirst.LIZ()) {
                            boolean z2 = z;
                            if (!z2) {
                                FragmentActivity fragmentActivity2 = fragmentActivity;
                                if ((fragmentActivity2 instanceof SearchSynthesisBulletActivity) && (searchSynthesisBulletActivity2 = (SearchSynthesisBulletActivity) fragmentActivity2) != null) {
                                    searchSynthesisBulletActivity2.h5(z2);
                                }
                            }
                        } else {
                            FragmentActivity fragmentActivity3 = fragmentActivity;
                            if ((fragmentActivity3 instanceof SearchSynthesisBulletActivity) && (searchSynthesisBulletActivity = (SearchSynthesisBulletActivity) fragmentActivity3) != null) {
                                searchSynthesisBulletActivity.h5(z);
                            }
                        }
                    }
                    Function0<Unit> function02 = function0;
                    if (function02 != null) {
                        function02.invoke();
                    }
                    SynthesisTranscodeViewModel synthesisTranscodeViewModel = (SynthesisTranscodeViewModel) ViewModelProviders.of(fragmentActivity).get(SynthesisTranscodeViewModel.class);
                    if (synthesisTranscodeViewModel != null) {
                        synthesisTranscodeViewModel.bl1();
                    }
                }
            });
            return;
        }
        TransmitHandler transmitHandler2 = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler2, "SearchTranscodeWebViewJSB_delayHideLoadingView");
        Runnable runnable = new Runnable() { // from class: X.1BlQ
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                SearchSynthesisBulletActivity searchSynthesisBulletActivity;
                SearchSynthesisBulletActivity searchSynthesisBulletActivity2;
                if (SearchDisableTranscodingBlankViewAB.LIZ()) {
                    if (NovelTranscodeDialogAtFirst.LIZ()) {
                        boolean z2 = z;
                        if (!z2) {
                            FragmentActivity fragmentActivity2 = fragmentActivity;
                            if ((fragmentActivity2 instanceof SearchSynthesisBulletActivity) && (searchSynthesisBulletActivity2 = (SearchSynthesisBulletActivity) fragmentActivity2) != null) {
                                searchSynthesisBulletActivity2.h5(z2);
                            }
                        }
                    } else {
                        FragmentActivity fragmentActivity3 = fragmentActivity;
                        if ((fragmentActivity3 instanceof SearchSynthesisBulletActivity) && (searchSynthesisBulletActivity = (SearchSynthesisBulletActivity) fragmentActivity3) != null) {
                            searchSynthesisBulletActivity.h5(z);
                        }
                    }
                }
                Function0<Unit> function02 = function0;
                if (function02 != null) {
                    function02.invoke();
                }
                SynthesisTranscodeViewModel synthesisTranscodeViewModel = (SynthesisTranscodeViewModel) ViewModelProviders.of(fragmentActivity).get(SynthesisTranscodeViewModel.class);
                if (synthesisTranscodeViewModel != null) {
                    synthesisTranscodeViewModel.bl1();
                }
            }
        };
        SearchTranscodeDialogSettings.TranscodeDialogConfig transcodeDialogConfigLIZ = SearchTranscodeDialogSettings.LIZ();
        if (transcodeDialogConfigLIZ != null) {
            maxDelayTranscodeHideLoading = transcodeDialogConfigLIZ.getMaxDelayTranscodeHideLoading();
        } else {
            maxDelayTranscodeHideLoading = 300;
        }
        transmitHandler2.postDelayed(runnable, maxDelayTranscodeHideLoading);
    }

    private final void delayHideLoadingViewOpt(final FragmentActivity fragmentActivity, final boolean z, final Function0<Unit> function0) {
        int maxDelayTranscodeHideLoadingOpt;
        logger.getClass();
        C2218321BlD.LIZ("SearchTranscodeWebViewJSB delayHideLoadingViewOpt", null);
        if (NovelTranscodeFromServer.LIZ()) {
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "SearchTranscodeWebViewJSB_delayHideLoadingViewOpt");
            transmitHandler.post(new Runnable() { // from class: X.1BlK
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    SearchSynthesisBulletActivity searchSynthesisBulletActivity;
                    SearchSynthesisBulletActivity searchSynthesisBulletActivity2;
                    SearchSynthesisBulletActivity searchSynthesisBulletActivity3;
                    if (SearchDisableTranscodingBlankViewAB.LIZ()) {
                        if (NovelTranscodeDialogAtFirst.LIZ()) {
                            boolean z2 = z;
                            if (!z2) {
                                FragmentActivity fragmentActivity2 = fragmentActivity;
                                if ((fragmentActivity2 instanceof SearchSynthesisBulletActivity) && (searchSynthesisBulletActivity3 = (SearchSynthesisBulletActivity) fragmentActivity2) != null) {
                                    searchSynthesisBulletActivity3.h5(z2);
                                }
                            }
                        } else {
                            FragmentActivity fragmentActivity3 = fragmentActivity;
                            if ((fragmentActivity3 instanceof SearchSynthesisBulletActivity) && (searchSynthesisBulletActivity2 = (SearchSynthesisBulletActivity) fragmentActivity3) != null) {
                                searchSynthesisBulletActivity2.h5(z);
                            }
                        }
                    }
                    FragmentActivity fragmentActivity4 = fragmentActivity;
                    if ((fragmentActivity4 instanceof SearchSynthesisBulletActivity) && (searchSynthesisBulletActivity = (SearchSynthesisBulletActivity) fragmentActivity4) != null) {
                        searchSynthesisBulletActivity.W3(null, true);
                    }
                    Function0<Unit> function02 = function0;
                    if (function02 != null) {
                        function02.invoke();
                    }
                    SynthesisTranscodeViewModel synthesisTranscodeViewModel = (SynthesisTranscodeViewModel) ViewModelProviders.of(fragmentActivity).get(SynthesisTranscodeViewModel.class);
                    if (synthesisTranscodeViewModel != null) {
                        synthesisTranscodeViewModel.bl1();
                    }
                }
            });
            return;
        }
        TransmitHandler transmitHandler2 = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler2, "SearchTranscodeWebViewJSB_delayHideLoadingViewOpt");
        Runnable runnable = new Runnable() { // from class: X.1BlL
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                SearchSynthesisBulletActivity searchSynthesisBulletActivity;
                SearchSynthesisBulletActivity searchSynthesisBulletActivity2;
                SearchSynthesisBulletActivity searchSynthesisBulletActivity3;
                if (SearchDisableTranscodingBlankViewAB.LIZ()) {
                    if (NovelTranscodeDialogAtFirst.LIZ()) {
                        boolean z2 = z;
                        if (!z2) {
                            FragmentActivity fragmentActivity2 = fragmentActivity;
                            if ((fragmentActivity2 instanceof SearchSynthesisBulletActivity) && (searchSynthesisBulletActivity3 = (SearchSynthesisBulletActivity) fragmentActivity2) != null) {
                                searchSynthesisBulletActivity3.h5(z2);
                            }
                        }
                    } else {
                        FragmentActivity fragmentActivity3 = fragmentActivity;
                        if ((fragmentActivity3 instanceof SearchSynthesisBulletActivity) && (searchSynthesisBulletActivity2 = (SearchSynthesisBulletActivity) fragmentActivity3) != null) {
                            searchSynthesisBulletActivity2.h5(z);
                        }
                    }
                }
                FragmentActivity fragmentActivity4 = fragmentActivity;
                if ((fragmentActivity4 instanceof SearchSynthesisBulletActivity) && (searchSynthesisBulletActivity = (SearchSynthesisBulletActivity) fragmentActivity4) != null) {
                    searchSynthesisBulletActivity.W3(null, true);
                }
                Function0<Unit> function02 = function0;
                if (function02 != null) {
                    function02.invoke();
                }
                SynthesisTranscodeViewModel synthesisTranscodeViewModel = (SynthesisTranscodeViewModel) ViewModelProviders.of(fragmentActivity).get(SynthesisTranscodeViewModel.class);
                if (synthesisTranscodeViewModel != null) {
                    synthesisTranscodeViewModel.bl1();
                }
            }
        };
        SearchTranscodeDialogSettings.TranscodeDialogConfig transcodeDialogConfigLIZ = SearchTranscodeDialogSettings.LIZ();
        if (transcodeDialogConfigLIZ != null) {
            maxDelayTranscodeHideLoadingOpt = transcodeDialogConfigLIZ.getMaxDelayTranscodeHideLoadingOpt();
        } else {
            maxDelayTranscodeHideLoadingOpt = 0;
        }
        transmitHandler2.postDelayed(runnable, maxDelayTranscodeHideLoadingOpt);
    }

    public SearchTranscodeWebViewJSB(FragmentActivity fragmentActivity, PageType pageTypeWhenCreate, String str, InterfaceC2217741BkH interfaceC2217741BkH, boolean z, InterfaceC2217671BkA interfaceC2217671BkA) {
        Intrinsics.checkNotNullParameter(pageTypeWhenCreate, "pageTypeWhenCreate");
        this.activity = fragmentActivity;
        this.pageTypeWhenCreate = pageTypeWhenCreate;
        this.srcWebViewType = str;
        this.latch = interfaceC2217741BkH;
        this.isPreTranscode = z;
        this.lifeCycleListener = interfaceC2217671BkA;
        this.activityRef = new WeakReference<>(this.activity);
    }
}
