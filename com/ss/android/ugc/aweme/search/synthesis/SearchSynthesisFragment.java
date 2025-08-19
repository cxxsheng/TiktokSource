package com.ss.android.ugc.aweme.search.synthesis;

import X.C0YWN;
import X.C0ZJ8;
import X.C1168140gOX;
import X.C1175790gas;
import X.C1176270gbe;
import X.C1778020wGD;
import X.C1894850zIe;
import X.C2065307wG;
import X.C2218291BlA;
import X.C437880GzX;
import X.C437900GzZ;
import X.C515180K2f;
import X.C532590Knu;
import X.C899580ZAr;
import X.InterfaceC373400Edj;
import X.InterfaceC437890GzY;
import Y.ACallableS121S0200000_26;
import Y.AContinuationS189S0300000_26;
import Y.AObjectS164S0100000_26;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.media.AudioManager;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelProviders;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.ies.bullet.core.IBulletLifeCycle;
import com.bytedance.ies.bullet.core.container.IBulletContainer;
import com.bytedance.ies.bullet.kit.web.SSWebView;
import com.bytedance.ies.bullet.kit.web.WebKitView;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate;
import com.bytedance.ies.bullet.service.schema.SchemaModelUnion;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.bullet.SearchBulletRegister;
import com.ss.android.ugc.aweme.bullet.transcode.SynthesisTranscodeViewModel;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.discover.model.SearchIntermediateViewModel;
import com.ss.android.ugc.aweme.discover.ui.SearchBaseFragment;
import com.ss.android.ugc.aweme.framework.ITabFeed;
import com.ss.android.ugc.aweme.framework.tab.TabFeedModel;
import com.ss.android.ugc.aweme.gold.newgold.SearchRefactorGoldHelper;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.search.filter.FilterOption;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.aweme.search.smart.api.IFeatureCenter;
import com.ss.android.ugc.aweme.simradar.lancet.AudioManagerLancet;
import com.ss.android.ugc.aweme.simradar.lancet.LocationManagerLancet;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import java.io.Serializable;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.ALambdaS910S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes20.dex */
public final class SearchSynthesisFragment extends SearchBaseFragment implements ITabFeed, IBulletLifeCycle, InterfaceC373400Edj, ByteXGenericLifecycleObserver {
    public ILynxClientDelegate B;
    public SearchEnterParam p;
    public BulletContainerView q;
    public IKitViewService s;

    /* renamed from: t, reason: collision with root package name */
    public Uri f12148t;
    public C437900GzZ u;
    public C532590Knu v;
    public String w;
    public long z;
    public Map<Integer, View> o = new LinkedHashMap();
    public boolean r = true;
    public String x = "";
    public String y = "";
    public final Lazy A = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 999));

    @Override // X.InterfaceC1176160gbT
    public final void Cy() {
    }

    @Override // com.ss.android.ugc.aweme.framework.ITabFeed
    public final TabFeedModel Ig() {
        return null;
    }

    @Override // X.InterfaceC1176160gbT
    public final void LJJJJI() {
    }

    @Override // X.InterfaceC1176160gbT
    public final void ae() {
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.SearchBaseFragment, X.InterfaceC897950Z4k
    public final void d3() {
        this.r = true;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.SearchBaseFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/search/synthesis/SearchSynthesisFragment";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.SearchBaseFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "SearchSynthesisFragment";
    }

    @Override // com.ss.android.ugc.aweme.framework.ITabFeed
    public final boolean mD() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.framework.ITabFeed
    public final void n() {
    }

    @Override // X.InterfaceC1176160gbT
    public final String o2() {
        return "synthesis";
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle
    public final void onBulletViewCreate() {
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle
    public final void onBulletViewRelease() {
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle
    public final void onClose() {
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public final void onFallback(Uri uri, Throwable e) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(e, "e");
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public final void onKitViewDestroy(Uri uri, IKitViewService iKitViewService, Throwable th) {
        Intrinsics.checkNotNullParameter(uri, "uri");
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public final void onLoadStart(Uri uri, IBulletContainer iBulletContainer) {
        Intrinsics.checkNotNullParameter(uri, "uri");
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle
    public final void onOpen() {
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public final void onRuntimeReady(Uri uri, IKitViewService iKitViewService) {
        Intrinsics.checkNotNullParameter(uri, "uri");
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public final ILynxClientDelegate getLynxClient() {
        return this.B;
    }

    @Override // X.InterfaceC373400Edj
    public final Map<String, Object> OD() {
        return new LinkedHashMap();
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        this.o.clear();
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        GV();
        super.onDestroy();
        BulletContainerView bulletContainerView = this.q;
        if (bulletContainerView != null) {
            bulletContainerView.release();
        }
        C437900GzZ c437900GzZ = this.u;
        if (c437900GzZ != null) {
            C437880GzX c437880GzX = c437900GzZ.LIZJ;
            if (c437880GzX != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_unregisterReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_unregisterReceiver(c437900GzZ.LIZ, c437880GzX);
            }
            c437900GzZ.LIZIZ = null;
        }
        this.s = null;
        ((LinkedHashMap) C2065307wG.LIZ).clear();
        EventBusWrapper.unregister(this);
    }

    public final void GV() {
        View viewRealView;
        WebView webView;
        String str;
        long jCurrentTimeMillis = System.currentTimeMillis() - this.z;
        IKitViewService iKitViewService = this.s;
        String queryParameter = null;
        if (iKitViewService != null) {
            viewRealView = iKitViewService.realView();
        } else {
            viewRealView = null;
        }
        if (viewRealView instanceof WebView) {
            webView = (WebView) viewRealView;
        } else {
            webView = null;
        }
        boolean zLIZ = C1778020wGD.LIZ(webView);
        C2218291BlA c2218291BlA = C2218291BlA.LIZ;
        if (zLIZ) {
            str = "web_blank";
        } else {
            str = "";
        }
        Uri uri = this.f12148t;
        if (uri != null) {
            queryParameter = uri.getQueryParameter("url");
        }
        C2218291BlA.LJIILL(c2218291BlA, jCurrentTimeMillis, zLIZ ? 1 : 0, str, null, "synthesis_tab", queryParameter, -1, null, null, null, null, null, null, null, 8192);
    }

    public final void IV() {
        SearchResultParam searchResultParam;
        String keyword;
        if (isViewValid() && getUserVisibleHint()) {
            if (this.r) {
                if (C1176270gbe.LIZJ) {
                    SearchResultParam searchResultParam2 = this.c;
                    if (searchResultParam2 != null && !searchResultParam2.isDirectJump()) {
                        this.h = "click_more_general_list";
                        SearchResultParam searchResultParam3 = this.c;
                        if (searchResultParam3 != null) {
                            searchResultParam3.setEnterMethod("click_more_general_list");
                        }
                        SearchResultParam searchResultParam4 = this.c;
                        if (searchResultParam4 != null) {
                            searchResultParam4.setSearchFrom("click_more_general_list");
                        }
                    }
                } else if (C1176270gbe.LJIIJ && C1176270gbe.LJIIL != this.l && (searchResultParam = this.c) != null && !searchResultParam.isDirectJump()) {
                    this.h = "switch_tab";
                    SearchResultParam searchResultParam5 = this.c;
                    if (searchResultParam5 != null) {
                        searchResultParam5.setEnterMethod("switch_tab");
                    }
                    SearchResultParam searchResultParam6 = this.c;
                    if (searchResultParam6 != null) {
                        searchResultParam6.setSearchFrom("switch_tab");
                    }
                }
                SearchResultParam searchResultParam7 = this.c;
                if (searchResultParam7 == null || (keyword = searchResultParam7.getKeyword()) == null) {
                    keyword = "";
                }
                AV().LIZ(new C899580ZAr(zV(), "", keyword));
                this.d = this.c;
                BulletContainerView bulletContainerView = this.q;
                if (bulletContainerView != null) {
                    Ref.ObjectRef objectRef = new Ref.ObjectRef();
                    Task.callInBackground(new ACallableS121S0200000_26(this, objectRef, 9)).continueWith(new AContinuationS189S0300000_26(bulletContainerView, objectRef, this, 5), Task.UI_THREAD_EXECUTOR);
                }
                this.r = false;
                return;
            }
            C1176270gbe.LJIIIZ = this.l;
        }
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public final void setLynxClient(ILynxClientDelegate iLynxClientDelegate) {
        this.B = iLynxClientDelegate;
    }

    @Override // com.ss.android.ugc.aweme.framework.ITabFeed, com.ss.android.ugc.aweme.search.smart.api.ITabFeatureCenterProvider
    public final IFeatureCenter getTabFeatureCenter(String str) {
        return ITabFeed.DefaultImpls.getTabFeatureCenter(this, str);
    }

    @Override // com.ss.android.ugc.aweme.framework.ITabFeed
    public final void z5(TabFeedModel tabFeedModel) {
        Intrinsics.checkNotNullParameter(tabFeedModel, "tabFeedModel");
    }

    @Subscribe
    public final void onEvent(C1175790gas event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (Intrinsics.areEqual(this.y, "synthesis") && !Intrinsics.areEqual(event.LIZ, "synthesis")) {
            GV();
        }
        this.y = event.LIZ;
    }

    public final void HV(SearchResultParam searchResultParam) {
        String searchFrom;
        int iHashCode;
        SearchResultParam searchResultParamCopy = searchResultParam.copy();
        this.c = searchResultParamCopy;
        if (searchResultParamCopy != null) {
            searchResultParamCopy.setIndex(this.l);
            searchResultParamCopy.tabName = "synthesis";
            FragmentActivity activity = getActivity();
            if (activity != null) {
                iHashCode = activity.hashCode();
            } else {
                iHashCode = 0;
            }
            searchResultParamCopy.activityCode = iHashCode;
        }
        String searchFrom2 = searchResultParam.getSearchFrom();
        Intrinsics.checkNotNullExpressionValue(searchFrom2, "getSearchFrom(...)");
        aS(searchFrom2);
        String enterMethod = searchResultParam.getEnterMethod();
        if (enterMethod != null && enterMethod.length() != 0) {
            searchFrom = searchResultParam.getEnterMethod();
        } else {
            searchFrom = searchResultParam.getSearchFrom();
        }
        Intrinsics.checkNotNull(searchFrom);
        FM(searchFrom);
        if (!Intrinsics.areEqual(this.g, "hot_search_section_search") && !Intrinsics.areEqual(this.g, "default_search_keyword")) {
            if (Intrinsics.areEqual(this.g, "search_sug")) {
                searchResultParam.getSugType();
            }
        } else {
            String keyword = searchResultParam.getKeyword();
            Intrinsics.checkNotNullExpressionValue(keyword, "getKeyword(...)");
            this.e = keyword;
        }
    }

    /* JADX WARN: Type inference failed for: r1v5, types: [X.0GzX, android.content.BroadcastReceiver] */
    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        SearchResultParam searchResultParam;
        super.onCreate(bundle);
        SearchBulletRegister.LIZJ();
        BtmSDK.INSTANCE.registerPageInstance(this, "a1128.b5684", true);
        this.p = C1168140gOX.LJIJJLI(getActivity());
        Bundle arguments = getArguments();
        Serializable serializable = null;
        if (arguments != null) {
            serializable = arguments.getSerializable("search_key");
        }
        if ((serializable instanceof SearchResultParam) && (searchResultParam = (SearchResultParam) serializable) != null) {
            HV(searchResultParam);
        }
        Context context = getContext();
        if (context != null) {
            this.u = new C437900GzZ(context);
        }
        final C437900GzZ c437900GzZ = this.u;
        if (c437900GzZ != null) {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.media.VOLUME_CHANGED_ACTION");
            ?? r1 = new BroadcastReceiver(c437900GzZ) { // from class: X.0GzX
                public final WeakReference<C437900GzZ> LIZ;
                public AsyncContext _async_context;

                @Override // android.content.BroadcastReceiver
                public final void onReceive(Context context2, Intent intent) {
                    boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                    try {
                        LIZ(context2, intent);
                    } finally {
                        CallbackContextCarrier.restore(zReplay);
                    }
                }

                {
                    Intrinsics.checkNotNullParameter(c437900GzZ, "helper");
                    this.LIZ = new WeakReference<>(c437900GzZ);
                }

                public final void LIZ(Context context2, Intent intent) {
                    C437900GzZ c437900GzZ2;
                    int iCom_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamVolume;
                    int iCom_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamMaxVolume;
                    AudioManagerLancet.dealWithVolumeChangedActionReceive(intent);
                    LocationManagerLancet.dealWithLocationEnableChanged(intent);
                    if (!AppMonitor.INSTANCE.isAppBackground() && intent != null && !JatoBoostLancet.ignoreActionList.contains(intent.getAction()) && JatoBoostLancet.isEnable("onBroadcastReceiverReceive")) {
                        PlayerJatoHelper.onReceiverReceive();
                    }
                    Intrinsics.checkNotNullParameter(context2, "context");
                    Intrinsics.checkNotNullParameter(intent, "intent");
                    WeakReference<C437900GzZ> weakReference = this.LIZ;
                    if (weakReference != null && (c437900GzZ2 = weakReference.get()) != null && intent.getAction() != null && Intrinsics.areEqual(intent.getAction(), "android.media.VOLUME_CHANGED_ACTION") && intent.getIntExtra("android.media.EXTRA_VOLUME_STREAM_TYPE", -1) == 3) {
                        InterfaceC437890GzY interfaceC437890GzY = c437900GzZ2.LIZIZ;
                        AudioManager audioManager = c437900GzZ2.LIZLLL;
                        if (audioManager != null) {
                            iCom_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamVolume = GlobalProxyLancet.com_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamVolume(audioManager, 3);
                        } else {
                            iCom_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamVolume = 0;
                        }
                        AudioManager audioManager2 = c437900GzZ2.LIZLLL;
                        if (audioManager2 != null && (iCom_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamMaxVolume = GlobalProxyLancet.com_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamMaxVolume(audioManager2, 3)) > 0) {
                            float f = (iCom_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamVolume * 1.0f) / iCom_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamMaxVolume;
                            if (interfaceC437890GzY != null) {
                                interfaceC437890GzY.LIZ(f);
                            }
                        }
                    }
                }
            };
            c437900GzZ.LIZJ = r1;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(c437900GzZ.LIZ, r1, intentFilter);
        }
        C437900GzZ c437900GzZ2 = this.u;
        if (c437900GzZ2 != null) {
            c437900GzZ2.LIZIZ = new InterfaceC437890GzY() { // from class: X.0gpS
                @Override // X.InterfaceC437890GzY
                public final void LIZ(float f) throws JSONException {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("code", 1);
                    jSONObject.put("data", new JSONObject().put("volume", Float.valueOf(f)));
                    IKitViewService iKitViewService = this.LIZ.s;
                    if (iKitViewService != null) {
                        iKitViewService.sendEvent("onPhysicalVolumeChange", jSONObject);
                    }
                }
            };
        }
        EventBusWrapper.register(this);
        this.y = "synthesis";
        this.z = System.currentTimeMillis();
    }

    @Override // androidx.fragment.app.Fragment, X.InterfaceC275220Ajl
    public final void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        IV();
        if (z) {
            C1176270gbe.LJIIL = this.l;
            C1176270gbe.LJI(false);
            if (!Intrinsics.areEqual("viewAppeared", this.x)) {
                this.x = "viewAppeared";
                IKitViewService iKitViewService = this.s;
                if (iKitViewService != null) {
                    iKitViewService.sendEvent("viewAppeared", new JSONObject());
                    return;
                }
                return;
            }
            return;
        }
        if (!isActive() || Intrinsics.areEqual("viewDisappeared", this.x)) {
            return;
        }
        this.x = "viewDisappeared";
        IKitViewService iKitViewService2 = this.s;
        if (iKitViewService2 == null) {
            return;
        }
        iKitViewService2.sendEvent("viewDisappeared", new JSONObject());
    }

    @Override // com.ss.android.ugc.aweme.framework.ITabFeed, com.ss.android.ugc.aweme.search.smart.api.ITabFeatureCenterProvider
    public final void createTabFeatureCenter(String str, FragmentActivity fragmentActivity) {
        ITabFeed.DefaultImpls.createTabFeatureCenter(this, str, fragmentActivity);
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public final void onLoadFail(Uri uri, Throwable e) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(e, "e");
        C1894850zIe c1894850zIe = SearchRefactorGoldHelper.LIZ;
        SearchRefactorGoldHelper.LJI((C0ZJ8) this.A.getValue(), this.c);
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public final void onKitViewCreate(Uri uri, IKitViewService iKitViewService) {
        WebKitView webKitView;
        SSWebView sSWebView;
        Intrinsics.checkNotNullParameter(uri, "uri");
        C2065307wG.LIZIZ(System.currentTimeMillis(), "load_start");
        this.s = iKitViewService;
        if ((iKitViewService instanceof WebKitView) && (webKitView = (WebKitView) iKitViewService) != null && (sSWebView = webKitView.h) != null) {
            sSWebView.setCanTouch(false);
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.SearchBaseFragment, X.InterfaceC1163690gHM
    public final void uu(SearchResultParam searchResultParam, FilterOption filterOption) {
        Intrinsics.checkNotNullParameter(searchResultParam, "searchResultParam");
        this.r = true;
        if (!isViewValid()) {
            Bundle arguments = getArguments();
            if (arguments != null) {
                arguments.putSerializable("search_key", searchResultParam);
                return;
            }
            return;
        }
        HV(searchResultParam);
        FragmentActivity activity = getActivity();
        if (activity != null) {
            C0YWN.LIZIZ(activity, searchResultParam);
        }
        IV();
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public final void onLoadUriSuccess(Uri uri, IKitViewService iKitViewService) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        C2065307wG.LIZIZ(System.currentTimeMillis(), "load_end");
        long jLIZ = C2065307wG.LIZ("start_search");
        long jLIZ2 = C2065307wG.LIZ("init_webview");
        long jLIZ3 = C2065307wG.LIZ("load_start");
        long jLIZ4 = C2065307wG.LIZ("fe_first_screen");
        long jLIZ5 = C2065307wG.LIZ("load_end");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("click_to_init", jLIZ2 - jLIZ);
        eventMapBuilderNewBuilder.appendParam("init_to_start_load", jLIZ3 - jLIZ2);
        eventMapBuilderNewBuilder.appendParam("start_load_to_first_screen", jLIZ4 - jLIZ3);
        eventMapBuilderNewBuilder.appendParam("first_screen_to_load_finish", jLIZ5 - jLIZ4);
        eventMapBuilderNewBuilder.appendParam("total_time", jLIZ5 - jLIZ);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("search_total_success", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.search.synthesis.SearchSynthesisFragment", "com.ss.android.ugc.aweme.search.synthesis.SearchSynthesisFragment", "reportPerformance", "()V", "0");
        ((LinkedHashMap) C2065307wG.LIZ).clear();
        this.f12148t = uri;
        C2218291BlA.LJIILLIIL(C2218291BlA.LIZ, System.currentTimeMillis() - this.z, null, uri.toString(), null, 8);
        C1894850zIe c1894850zIe = SearchRefactorGoldHelper.LIZ;
        SearchRefactorGoldHelper.LJI((C0ZJ8) this.A.getValue(), this.c);
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        NextLiveData<Integer> nextLiveDataYl1;
        com.bytedance.ies.sdk.widgets.NextLiveData<Boolean> nextLiveData;
        com.bytedance.ies.sdk.widgets.NextLiveData<Map<String, Object>> nextLiveData2;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        if (this.o == null) {
            this.o = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = (View) ((LinkedHashMap) this.o).get(Integer.valueOf(R.id.cr__res_0x7f0a166d));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view2 = getView();
            if (view2 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.cr__res_0x7f0a166d)) != null) {
                this.o.put(Integer.valueOf(R.id.cr__res_0x7f0a166d), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
            }
        }
        this.q = (BulletContainerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        SearchResultParam searchResultParam = this.c;
        if (searchResultParam != null) {
            uu(searchResultParam, null);
        }
        FragmentActivity activity = getActivity();
        if (activity != null) {
            C532590Knu c532590Knu = (C532590Knu) ViewModelProviders.of(activity).get(C532590Knu.class);
            this.v = c532590Knu;
            if (c532590Knu != null && (nextLiveData2 = c532590Knu.a) != null) {
                nextLiveData2.observe(activity, new AObjectS164S0100000_26(this, 171));
            }
            C532590Knu c532590Knu2 = this.v;
            if (c532590Knu2 != null && (nextLiveData = c532590Knu2.b) != null) {
                nextLiveData.observe(activity, new AObjectS164S0100000_26(this, 172));
            }
            SearchIntermediateViewModel.Companion.getClass();
            SearchIntermediateViewModel searchIntermediateViewModelLIZIZ = SearchIntermediateViewModel.Companion.LIZIZ(activity);
            if (searchIntermediateViewModelLIZIZ != null && (nextLiveDataYl1 = searchIntermediateViewModelLIZIZ.yl1()) != null) {
                nextLiveDataYl1.observe(activity, new AObjectS164S0100000_26(this, 173));
            }
            SynthesisTranscodeViewModel synthesisTranscodeViewModel = (SynthesisTranscodeViewModel) ViewModelProviders.of(activity).get(SynthesisTranscodeViewModel.class);
            if (synthesisTranscodeViewModel != null) {
                synthesisTranscodeViewModel.d.observe(activity, new C515180K2f(new ALambdaS910S0100000_26(this, 545)));
            }
        }
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d300c, viewGroup, false);
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public final void onLoadModelSuccess(Uri uri, IKitViewService iKitViewService, SchemaModelUnion schemaModelUnion) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(schemaModelUnion, "schemaModelUnion");
        C2065307wG.LIZIZ(System.currentTimeMillis(), "init_webview");
    }
}
