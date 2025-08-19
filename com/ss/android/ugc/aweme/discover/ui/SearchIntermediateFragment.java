package com.ss.android.ugc.aweme.discover.ui;

import X.C000I;
import X.C0BCT;
import X.C0BCZ;
import X.C0PHQ;
import X.C0YDX;
import X.C0YWN;
import X.C0Z5W;
import X.C0Z5Z;
import X.C0Z83;
import X.C0ZDI;
import X.C0ZHI;
import X.C0ZHL;
import X.C1020100cXl;
import X.C1162590gFa;
import X.C1162650gFg;
import X.C1162840gFz;
import X.C1162890gG4;
import X.C1162970gGC;
import X.C1163250gGe;
import X.C1163270gGg;
import X.C1163810gHY;
import X.C1163990gHq;
import X.C1164420gIX;
import X.C1164630gIs;
import X.C1165070gJa;
import X.C1165130gJg;
import X.C1165150gJi;
import X.C1165590gKQ;
import X.C1165660gKX;
import X.C1165720gKd;
import X.C1165780gKj;
import X.C1165870gKs;
import X.C1165970gL2;
import X.C1166270gLW;
import X.C1166280gLX;
import X.C1166300gLZ;
import X.C1166380gLh;
import X.C1166410gLk;
import X.C1166910gMY;
import X.C1167060gMn;
import X.C1167180gMz;
import X.C1167600gNf;
import X.C1168060gOP;
import X.C1168140gOX;
import X.C1168380gOv;
import X.C1168440gP1;
import X.C1169800gRD;
import X.C1169910gRO;
import X.C1170870gSw;
import X.C1170960gT5;
import X.C1176270gbe;
import X.C1178660gfV;
import X.C1181120gjT;
import X.C1181130gjU;
import X.C1182980gmT;
import X.C161400cr;
import X.C176100fE;
import X.C1972707hK;
import X.C1IUN;
import X.C3194015p;
import X.C331701Ai;
import X.C882420Ycn;
import X.C888370YmO;
import X.C888730Ymy;
import X.C890450Ypk;
import X.C894310Yvy;
import X.C897930Z4i;
import X.C898810Z7s;
import X.InterfaceC1163760gHT;
import X.InterfaceC1164900gJJ;
import X.InterfaceC1165880gKt;
import X.InterfaceC1170510gSM;
import X.InterfaceC884460Yg5;
import Y.ACListenerS63S0100000_26;
import Y.ACallableS389S0100000_1;
import Y.AObjectS164S0100000_26;
import Y.AObjectS505S0100000_26;
import Y.ASListenerS7S0000000_26;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Looper;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.common.util.concurrent.ListenableFuture;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.brickinter.ISearchMonitorService;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.crossplatform.SearchMonitorServiceImplDelegate;
import com.ss.android.ugc.aweme.discover.absettings.SearchTemplateConfig;
import com.ss.android.ugc.aweme.discover.absettings.SearchTemplatePreloadConfigExperiment;
import com.ss.android.ugc.aweme.discover.adapter.SearchSquareAdapter;
import com.ss.android.ugc.aweme.discover.adapter.sug.SearchSugMeasuredSizeOpt;
import com.ss.android.ugc.aweme.discover.commodity.fragment.SearchIntermediateCommodityFragment;
import com.ss.android.ugc.aweme.discover.delegate.intermedaite.SearchHistoryLastDelegate;
import com.ss.android.ugc.aweme.discover.model.ISearchHistoryManager;
import com.ss.android.ugc.aweme.discover.model.SearchHistory;
import com.ss.android.ugc.aweme.discover.model.SearchHistoryManager;
import com.ss.android.ugc.aweme.discover.model.SearchIntermediateViewModel;
import com.ss.android.ugc.aweme.discover.model.SearchMiddlePageInfo;
import com.ss.android.ugc.aweme.discover.model.SearchStateViewModel;
import com.ss.android.ugc.aweme.discover.model.SearchSugEntity;
import com.ss.android.ugc.aweme.discover.model.SearchSugResponse;
import com.ss.android.ugc.aweme.discover.model.StayEnterSearchViewModel;
import com.ss.android.ugc.aweme.discover.model.request.SearchSugRequest;
import com.ss.android.ugc.aweme.discover.model.suggest.SugGoodsKt;
import com.ss.android.ugc.aweme.discover.model.suggest.SuggestViewModel;
import com.ss.android.ugc.aweme.discover.presenter.prefetch.SearchFeedPrefetcher;
import com.ss.android.ugc.aweme.discover.ui.SearchIntermediateFragment;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.TabSearchModuleFeedFragment;
import com.ss.android.ugc.aweme.discover.ui.intermediate.ContainerIntermediateFragment;
import com.ss.android.ugc.aweme.discover.ui.search.jsbridge.xbridge.idl_bridges.KeyboardOperationType;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.framework.tab.TabFeedModel;
import com.ss.android.ugc.aweme.framework.tabfeed.TabFeedManager;
import com.ss.android.ugc.aweme.helper.MiddlePageStatus;
import com.ss.android.ugc.aweme.helper.ambient.SearchTabStatusViewModel;
import com.ss.android.ugc.aweme.helper.ambient.TabInfo;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.keyword.ISearchKeywordContract$IKeywordPresenter;
import com.ss.android.ugc.aweme.lego.lazy.LazyFragmentPagerAdapter;
import com.ss.android.ugc.aweme.life.service.SearchLifeService;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.search.ISearchService;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchAutoKeyboardBlackListExperiment;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchBackGestureOptAB;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchBackGestureOptEdgeConfigAB;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchBackGestureOptimize;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchBackGestureOptimizeConfig;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchInputBarAiConfig;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchKeyboardStartupOptExperiment;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchStartupPerfOptExperiment;
import com.ss.android.ugc.aweme.search.activity.SearchResultActivity;
import com.ss.android.ugc.aweme.search.api.absettings.SearchWidgetMidPageUGGuideFixExperiment;
import com.ss.android.ugc.aweme.search.ecommerce.api.ECSearchHybridService;
import com.ss.android.ugc.aweme.search.life.api.LifeMallConfig;
import com.ss.android.ugc.aweme.search.life.api.SugConfig;
import com.ss.android.ugc.aweme.search.location.SearchLifeLocationRequest;
import com.ss.android.ugc.aweme.search.mob.LinkingWordMobEvent;
import com.ss.android.ugc.aweme.search.mob.SearchHistoryMobEvent;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.aweme.search.model.SugExtra;
import com.ss.android.ugc.aweme.search.optimize.SearchOptimizeConfig;
import com.ss.android.ugc.aweme.search.optimize.preload.forecast.PreloadForecastBeforeRefreshConfig;
import com.ss.android.ugc.aweme.search.optimize.preload.forecast.press.SearchPreloadForecastPressOpt;
import com.ss.android.ugc.aweme.search.performance.SearchPerformanceDegradationAB;
import com.ss.android.ugc.aweme.search.performance.SearchPerformanceHelper;
import com.ss.android.ugc.aweme.search.preload.AbstractPreloadForecastContext;
import com.ss.android.ugc.aweme.search.swipeback.DragScene;
import com.ss.android.ugc.aweme.search.swipeback.SearchSwipeBackViewModel;
import com.ss.android.ugc.aweme.search.swipeback.SearchSwipeBaseActivity;
import com.ss.android.ugc.aweme.search.swipeback.SearchSwipeBaseFragment;
import com.ss.android.ugc.aweme.search.swipeback.SwipeBackLayout;
import com.ss.android.ugc.aweme.search.tasks.When;
import com.ss.android.ugc.aweme.search.utils.SearchDynamicTools;
import com.ss.android.ugc.aweme.search.widget.SearchWidgetGuideHelper;
import com.ss.android.ugc.aweme.settings.SearchPageIndexSettings;
import com.ss.android.ugc.aweme.settings.SearchWidgetMidPageGuideEnableSetting;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.utils.SearchResultActivityStack;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import com.ss.ugc.android.cachalot.core.util.CachalotALog;
import com.xiaomi.mipush.sdk.MiPushMessage;
import defpackage.v2;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import kotlin.jvm.internal.ALambdaS10S3000000_26;
import kotlin.jvm.internal.ALambdaS499S0200000_26;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes20.dex */
public abstract class SearchIntermediateFragment<SuggestType> extends SearchSwipeBaseFragment implements C0BCT, InterfaceC1164900gJJ, InterfaceC1165880gKt, LazyFragmentPagerAdapter.Laziable {
    public C1165070gJa A;
    public String B;
    public String D;
    public RecyclerView e;
    public ViewGroup f;
    public TextView g;
    public SuggestViewModel j;
    public C1165870gKs o;
    public SearchIntermediateViewModel s;
    public int y;
    public Fragment z;
    public final boolean d = ComplianceServiceProvider.businessService().isGuestMode();
    public boolean h = true;
    public final Lazy k = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26((SearchIntermediateFragment) this, 130));
    public final Lazy l = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26((SearchIntermediateFragment) this, 132));

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f9491m = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26((SearchIntermediateFragment) this, 128));
    public final Lazy n = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(230));
    public final Lazy p = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26((SearchIntermediateFragment) this, 129));
    public final Lazy q = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26((SearchIntermediateFragment) this, 134));
    public final Lazy r = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS857S0100000_26((SearchIntermediateFragment) this, 133));

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f9492t = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26((SearchIntermediateFragment) this, 131));
    public final Lazy u = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26((SearchIntermediateFragment) this, 137));
    public final Lazy v = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26((SearchIntermediateFragment) this, 138));
    public final Lazy w = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26((SearchIntermediateFragment) this, 135));
    public final Lazy x = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26((SearchIntermediateFragment) this, 136));
    public String C = "0";

    public void KV(SearchSugResponse response) {
        Intrinsics.checkNotNullParameter(response, "response");
    }

    public void NV() {
    }

    public void OV(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
    }

    public boolean dW() {
        return !(this instanceof SearchIntermediateCommodityFragment);
    }

    public void eW() {
    }

    public abstract int getPageIndex();

    @Override // com.ss.android.ugc.aweme.search.swipeback.SearchSwipeBaseFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/discover/ui/SearchIntermediateFragment";
    }

    @Override // com.ss.android.ugc.aweme.search.swipeback.SearchSwipeBaseFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "SearchIntermediateFragment";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.aweme.base.api.IBindEventBus
    public final boolean isRegisterEventBus() {
        return true;
    }

    public void jQ(SearchSugEntity entity, String str, String str2, String str3, int i) {
        Intrinsics.checkNotNullParameter(entity, "entity");
    }

    public abstract String o2();

    public void xV() {
    }

    public final ViewGroup BV() {
        ViewGroup viewGroup = this.f;
        if (viewGroup != null) {
            return viewGroup;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mDefaultSugHintLayout");
        return null;
    }

    public final SearchIntermediateViewModel CV() {
        SearchIntermediateViewModel searchIntermediateViewModel = this.s;
        if (searchIntermediateViewModel != null) {
            return searchIntermediateViewModel;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mIntermediateViewModel");
        return null;
    }

    public final RecyclerView EV() {
        RecyclerView recyclerView = this.e;
        if (recyclerView != null) {
            return recyclerView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mListView");
        return null;
    }

    public final CopyOnWriteArrayList<SearchHistory> FV() {
        return (CopyOnWriteArrayList) this.n.getValue();
    }

    public C1165130gJg GV() {
        return (C1165130gJg) this.l.getValue();
    }

    @Override // X.InterfaceC1164900gJJ
    public final String JK() {
        return ((InterfaceC1163760gHT) this.q.getValue()).LIZ();
    }

    public SearchSquareAdapter<SuggestType> RV() {
        return new SearchSquareAdapter<>(this, new SearchHistoryLastDelegate(false));
    }

    @Override // com.ss.android.ugc.aweme.search.swipeback.SearchSwipeBaseFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        CV().Nl1(0);
    }

    public final SuggestViewModel HV() {
        SuggestViewModel suggestViewModel;
        if (this.j == null) {
            FragmentActivity activity = getActivity();
            if (activity != null) {
                suggestViewModel = (SuggestViewModel) ViewModelProviders.of(activity).get(SuggestViewModel.class);
            } else {
                suggestViewModel = null;
            }
            this.j = suggestViewModel;
        }
        return this.j;
    }

    public ISearchHistoryManager PV() {
        ISearchHistoryManager iSearchHistoryManagerLJ = SearchHistoryManager.LJ(C1168140gOX.LJIJI(getActivity()).a);
        Intrinsics.checkNotNullExpressionValue(iSearchHistoryManagerLJ, "inst(...)");
        return iSearchHistoryManagerLJ;
    }

    @Override // X.C0BCT
    public final void TR() {
        SearchHistoryMobEvent searchHistoryMobEvent = new SearchHistoryMobEvent();
        searchHistoryMobEvent.LJJJJI("clear_all");
        searchHistoryMobEvent.LJLJL();
        searchHistoryMobEvent.post();
        ((ISearchHistoryManager) this.f9491m.getValue()).LJIIIZ();
    }

    public final boolean TV() {
        String str = this.B;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("enterSearchFrom");
            str = null;
        }
        if (Intrinsics.areEqual(str, "homepage_hot")) {
            return true;
        }
        return false;
    }

    public final ContainerIntermediateFragment gW() {
        SearchResultActivity searchResultActivity;
        SearchResultFragment searchResultFragmentO4;
        FragmentActivity activity = getActivity();
        if (!(activity instanceof SearchResultActivity) || (searchResultActivity = (SearchResultActivity) activity) == null || (searchResultFragmentO4 = searchResultActivity.o4()) == null) {
            return null;
        }
        return searchResultFragmentO4.NW();
    }

    @Override // X.InterfaceC1164900gJJ
    public final String getSearchEnterFrom() {
        String enterSearchFrom;
        SearchEnterParam searchEnterParam = C1168140gOX.LJIJI(getActivity()).a;
        if (searchEnterParam == null || TextUtils.isEmpty(searchEnterParam.getEnterSearchFrom()) || (enterSearchFrom = searchEnterParam.getEnterSearchFrom()) == null) {
            return "";
        }
        return enterSearchFrom;
    }

    public void initPresenter() {
        C1165870gKs c1165870gKs = new C1165870gKs(this);
        this.o = c1165870gKs;
        c1165870gKs.LJJ(this);
        C1165870gKs c1165870gKs2 = this.o;
        if (c1165870gKs2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSugPresenter");
            c1165870gKs2 = null;
        }
        c1165870gKs2.g = getActivity();
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onPause() throws JSONException {
        super.onPause();
        C1170960gT5.LIZJ("intermediate");
        C1170960gT5.LIZJ("result");
        C1170960gT5.LIZJ("sug");
    }

    public void zV() {
        GV().LLLLL(this.C, null);
        GV().notifyDataSetChanged();
        xV();
    }

    @Override // X.InterfaceC1164900gJJ
    public final void B9() {
        if (!Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
            CV().gl1().postValue(Boolean.valueOf(!C1162840gFz.LIZJ));
        } else {
            CV().gl1().setValue(Boolean.valueOf(!C1162840gFz.LIZJ));
        }
    }

    @Override // X.InterfaceC1165880gKt
    public final void D1() {
        if (getActivity() != null) {
            FragmentActivity activity = getActivity();
            Intrinsics.checkNotNull(activity);
            if (!activity.isFinishing() && isViewValid() && (EV().getAdapter() instanceof C1165130gJg)) {
                GV().LLLLL(this.C, null);
                GV().notifyDataSetChanged();
                xV();
            }
        }
    }

    public final void cW() {
        C882420Ycn c882420Ycn = C1972707hK.LIZ;
        String str = GV().b;
        if (str == null) {
            str = "";
        }
        Task.callInBackground(new ACallableS389S0100000_1(new ALambdaS10S3000000_26(JK(), c882420Ycn.LIZIZ(str), o2(), 0), 5));
    }

    public void initAdapter() {
        SearchSquareAdapter searchSquareAdapter = (SearchSquareAdapter) this.k.getValue();
        searchSquareAdapter.getClass();
        C1165720gKd c1165720gKd = searchSquareAdapter.f;
        c1165720gKd.getClass();
        c1165720gKd.LIZ = this;
        C0BCZ c0bcz = searchSquareAdapter.e;
        c0bcz.getClass();
        c0bcz.LIZ = this;
        SearchHistoryLastDelegate searchHistoryLastDelegate = searchSquareAdapter.d;
        searchHistoryLastDelegate.getClass();
        searchHistoryLastDelegate.LIZIZ = this;
        GV().c = this;
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroy() throws JSONException {
        SuggestViewModel suggestViewModelHV;
        if (C1178660gfV.LIZ(C1168140gOX.LJIJI(getActivity()).a)) {
            C1178660gfV.LIZJ(MiddlePageStatus.DESTROY);
        }
        super.onDestroy();
        if (SearchSugMeasuredSizeOpt.LIZ() && (suggestViewModelHV = HV()) != null) {
            suggestViewModelHV.al1().LIZ();
        }
    }

    public final void AV() {
        FragmentTransaction fragmentTransactionBeginTransaction;
        CachalotALog.LJ("SearchIntermediateFragment", "SearchIntermediateFragment: 打开容器化中间页.");
        this.z = C1168060gOP.LIZ(getContext()).getContainerFragment();
        List<String> list = SearchBackGestureOptAB.LIZ;
        if (SearchBackGestureOptAB.LIZJ(getContext())) {
            FragmentTransaction fragmentTransactionBeginTransaction2 = getChildFragmentManager().beginTransaction();
            Intrinsics.checkNotNullExpressionValue(fragmentTransactionBeginTransaction2, "beginTransaction(...)");
            Fragment fragment = this.z;
            Intrinsics.checkNotNull(fragment);
            fragmentTransactionBeginTransaction2.replace(R.id.wel, fragment, "RNtag_intermediate");
            fragmentTransactionBeginTransaction2.commitAllowingStateLoss();
            return;
        }
        FragmentManager fragmentManager = getFragmentManager();
        if (fragmentManager == null || (fragmentTransactionBeginTransaction = fragmentManager.beginTransaction()) == null) {
            return;
        }
        Fragment fragment2 = this.z;
        Intrinsics.checkNotNull(fragment2);
        fragmentTransactionBeginTransaction.replace(R.id.wel, fragment2, "RNtag_intermediate");
        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
    }

    public String JV() {
        TabFeedModel tabFeedModelAl1;
        int pageIndex = getPageIndex();
        FragmentActivity activity = getActivity();
        if (pageIndex == C1165780gKj.LIZIZ) {
            return "general";
        }
        if (pageIndex == C1165780gKj.LIZJ) {
            return "aweme_video";
        }
        if (pageIndex == C1165780gKj.LIZLLL) {
            return "user";
        }
        if (pageIndex == C1165780gKj.LJFF) {
            return "music";
        }
        if (pageIndex == C1165780gKj.LJI) {
            return "challenge";
        }
        if (pageIndex == C1165780gKj.LJ) {
            return "poi";
        }
        if (pageIndex == C1165780gKj.LJII) {
            return "goods";
        }
        if (pageIndex == C1165780gKj.LJIIIIZZ) {
            return "live";
        }
        if (pageIndex == C1165780gKj.LJIIJ) {
            return "image";
        }
        if (pageIndex == C1165780gKj.LJIIIZ) {
            return "experience";
        }
        if (pageIndex == C1165780gKj.LJIIJJI) {
            return "synthesis";
        }
        if (pageIndex == C1165780gKj.LJIIL) {
            return "ai";
        }
        if (!((Boolean) SearchPageIndexSettings.LIZ.getValue()).booleanValue() || activity == null || (tabFeedModelAl1 = C1163990gHq.LIZ(activity).al1(pageIndex)) == null) {
            return null;
        }
        return tabFeedModelAl1.tabType;
    }

    public void WV() {
        Fragment fragmentFindFragmentByTag;
        FragmentTransaction fragmentTransactionBeginTransaction;
        List<String> list = SearchBackGestureOptAB.LIZ;
        if (SearchBackGestureOptAB.LIZJ(getContext())) {
            Fragment fragmentFindFragmentByTag2 = getChildFragmentManager().findFragmentByTag("RNtag_intermediate");
            this.z = fragmentFindFragmentByTag2;
            if (fragmentFindFragmentByTag2 == null) {
                SearchPerformanceDegradationAB.LIZJ(MiPushMessage.KEY_CONTENT, "start_to_net", new Runnable(this) { // from class: X.0gKN
                    public CallbackRunnable _d_p;
                    public final /* synthetic */ SearchIntermediateFragment<SuggestType> a;

                    {
                        this.a = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.AV();
                    }
                });
                return;
            }
            FragmentTransaction fragmentTransactionBeginTransaction2 = getChildFragmentManager().beginTransaction();
            Fragment fragment = this.z;
            Intrinsics.checkNotNull(fragment);
            fragmentTransactionBeginTransaction2.show(fragment);
            fragmentTransactionBeginTransaction2.commit();
            return;
        }
        FragmentManager fragmentManager = getFragmentManager();
        if (fragmentManager != null) {
            fragmentFindFragmentByTag = fragmentManager.findFragmentByTag("RNtag_intermediate");
        } else {
            fragmentFindFragmentByTag = null;
        }
        this.z = fragmentFindFragmentByTag;
        if (fragmentFindFragmentByTag == null) {
            SearchPerformanceDegradationAB.LIZJ(MiPushMessage.KEY_CONTENT, "start_to_net", new Runnable(this) { // from class: X.0gKO
                public CallbackRunnable _d_p;
                public final /* synthetic */ SearchIntermediateFragment<SuggestType> a;

                {
                    this.a = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.AV();
                }
            });
            return;
        }
        FragmentManager fragmentManager2 = getFragmentManager();
        if (fragmentManager2 == null || (fragmentTransactionBeginTransaction = fragmentManager2.beginTransaction()) == null) {
            return;
        }
        Fragment fragment2 = this.z;
        Intrinsics.checkNotNull(fragment2);
        fragmentTransactionBeginTransaction.show(fragment2);
        fragmentTransactionBeginTransaction.commit();
    }

    @Override // X.C0BCT
    public final void iT() {
        SearchHistoryMobEvent searchHistoryMobEvent = new SearchHistoryMobEvent();
        searchHistoryMobEvent.LJJJJI("show_all");
        searchHistoryMobEvent.LJLJL();
        searchHistoryMobEvent.post();
        SearchSquareAdapter searchSquareAdapter = (SearchSquareAdapter) this.k.getValue();
        CopyOnWriteArrayList<SearchHistory> rawHistoryList = FV();
        SearchHistoryLastDelegate.HistoryLast last = SearchHistoryLastDelegate.HistoryLast.TYPE_CLEAR_ALL;
        searchSquareAdapter.getClass();
        Intrinsics.checkNotNullParameter(rawHistoryList, "rawHistoryList");
        Intrinsics.checkNotNullParameter(last, "last");
        ArrayList<SearchHistory> arrayList = new ArrayList<>();
        searchSquareAdapter.d.LIZLLL(rawHistoryList, arrayList, last);
        searchSquareAdapter.LLLLJI().LIZIZ(arrayList);
        SearchSquareAdapter<SuggestType>.DataStore dataStoreLLLLJI = searchSquareAdapter.LLLLJI();
        dataStoreLLLLJI.getClass();
        dataStoreLLLLJI.LIZJ = last;
        dataStoreLLLLJI.LIZ();
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        if (this.y == 0) {
            return;
        }
        if ((EV().getAdapter() instanceof C1020100cXl) && FV().size() > 0) {
            SearchHistoryMobEvent searchHistoryMobEvent = new SearchHistoryMobEvent();
            searchHistoryMobEvent.LJJJJI("show");
            searchHistoryMobEvent.LJLJL();
            searchHistoryMobEvent.post();
        }
        if (EV().getAdapter() instanceof C1165130gJg) {
            RecyclerView.Adapter adapter = EV().getAdapter();
            Intrinsics.checkNotNull(adapter, "null cannot be cast to non-null type com.ss.android.ugc.aweme.discover.adapter.SearchSugAdapter");
            if (adapter.getItemCount() > 0) {
                cW();
            }
        }
    }

    public String IV() {
        TabFeedModel tabFeedModelAl1;
        Intrinsics.checkNotNullParameter(this, "fragment");
        if (C1IUN.LIZJ.LJLLJ(getActivity())) {
            int pageIndex = getPageIndex();
            FragmentActivity activity = getActivity();
            if (pageIndex == C1165780gKj.LIZIZ) {
                return "general";
            }
            if (pageIndex == C1165780gKj.LIZJ) {
                return UGCMonitor.TYPE_VIDEO;
            }
            if (pageIndex == C1165780gKj.LIZLLL) {
                return "user";
            }
            if (pageIndex == C1165780gKj.LJFF) {
                return "music";
            }
            if (pageIndex == C1165780gKj.LJI) {
                return "challenge";
            }
            if (pageIndex == C1165780gKj.LJ) {
                return "poi";
            }
            if (pageIndex == C1165780gKj.LJII) {
                return "goods";
            }
            if (pageIndex == C1165780gKj.LJIIIIZZ) {
                return "live";
            }
            if (pageIndex == C1165780gKj.LJIIIZ) {
                return "experience";
            }
            if (pageIndex == C1165780gKj.LJIIJJI) {
                return "synthesis";
            }
            if (pageIndex == C1165780gKj.LJIIL) {
                return "ai";
            }
            if (pageIndex == C1165780gKj.LJIIJ) {
                return "image";
            }
            if (((Boolean) SearchPageIndexSettings.LIZ.getValue()).booleanValue() && activity != null && (tabFeedModelAl1 = C1163990gHq.LIZ(activity).al1(pageIndex)) != null) {
                return tabFeedModelAl1.tabType;
            }
            return null;
        }
        return null;
    }

    public void VV() {
        SearchEnterParam searchEnterParam;
        InterfaceC884460Yg5 interfaceC884460Yg5;
        if (this.d) {
            return;
        }
        EV().setVisibility(8);
        NV();
        boolean z = SearchLifeLocationRequest.LIZ;
        WeakReference<InterfaceC884460Yg5> weakReference = SearchLifeLocationRequest.LIZLLL;
        if (weakReference != null && (interfaceC884460Yg5 = weakReference.get()) != null) {
            interfaceC884460Yg5.hide();
        }
        BV().setVisibility(8);
        boolean z2 = false;
        if (!this.h || !SearchStartupPerfOptExperiment.LIZJ || !SearchKeyboardStartupOptExperiment.INSTANCE.enable() || ((searchEnterParam = C1168140gOX.LJIJI(getActivity()).a) != null && searchEnterParam.isPassiveSearch())) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("openSearchSquare: 未命中实验: perfOpt: ");
            sb.append(SearchStartupPerfOptExperiment.LIZJ);
            sb.append(", kbOpt: ");
            sb.append(SearchKeyboardStartupOptExperiment.INSTANCE.enable());
            sb.append(", isPsv:");
            SearchEnterParam searchEnterParam2 = C1168140gOX.LJIJI(getActivity()).a;
            if (searchEnterParam2 != null && searchEnterParam2.isPassiveSearch()) {
                z2 = true;
            }
            sb.append(true ^ z2);
            C1181120gjT.LIZLLL("SearchIntermediateFragment", StringBuilderCache.release(sb));
            SV();
            return;
        }
        this.h = false;
        C1169800gRD c1169800gRDLIZ = C1169910gRO.LIZ(getActivity());
        C1164420gIX c1164420gIX = (C1164420gIX) c1169800gRDLIZ.LIZLLL(C1164420gIX.class);
        if (c1164420gIX != null) {
            C1181120gjT.LIZLLL("SearchIntermediateFragment", "openSearchSquare: viewCreateTask != null");
            c1164420gIX.e = new WeakReference<>(this);
            c1169800gRDLIZ.LIZJ(When.SEARCH_PAGE_BOOT_BULLET_VIEW_ON_CREATE, null);
        } else {
            C1181120gjT.LIZLLL("SearchIntermediateFragment", "openSearchSquare: viewCreateTask == null");
            SV();
        }
    }

    public final void SV() {
        Class<?> cls;
        HashMap<String, Long> map;
        Fragment containerFragment;
        String strCV;
        String previousPage;
        ContainerIntermediateFragment containerIntermediateFragment;
        CachalotALog.LJ("SearchIntermediateFragment", "loadIntermediatePage");
        ISearchMonitorService iSearchMonitorServiceLIZ = SearchMonitorServiceImplDelegate.LIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getMonitorStartMap return ");
        if (iSearchMonitorServiceLIZ != null) {
            cls = iSearchMonitorServiceLIZ.getClass();
        } else {
            cls = null;
        }
        sb.append(cls);
        StringBuilderCache.release(sb);
        if (iSearchMonitorServiceLIZ == null || (map = iSearchMonitorServiceLIZ.getMonitorStartMap()) == null) {
            map = new HashMap<>();
        }
        map.put("search_transfer", Long.valueOf(System.currentTimeMillis()));
        WV();
        SearchMonitorServiceImplDelegate.LIZ().onStartLoadIntermediatePage(true);
        int iIntValue = CV().ml1().getFirst().intValue();
        int iIntValue2 = CV().ml1().getSecond().intValue();
        if (SearchStartupPerfOptExperiment.LJ) {
            containerFragment = this.z;
        } else {
            containerFragment = C1168060gOP.LIZ(getContext()).getContainerFragment();
        }
        if ((containerFragment instanceof ContainerIntermediateFragment) && (containerIntermediateFragment = (ContainerIntermediateFragment) containerFragment) != null) {
            strCV = containerIntermediateFragment.CV();
        } else {
            strCV = null;
        }
        boolean zAreEqual = Intrinsics.areEqual(strCV, LiveAudienceAvatarConfig.DEFAULT);
        int i = SearchResultActivityStack.LIZJ;
        Object value = this.f9492t.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        Integer value2 = ((SearchStateViewModel) value).searchState.getValue();
        SearchEnterParam searchEnterParamLJIJJLI = C1168140gOX.LJIJJLI(getActivity());
        if (searchEnterParamLJIJJLI != null) {
            previousPage = searchEnterParamLJIJJLI.getPreviousPage();
        } else {
            previousPage = null;
        }
        if (zAreEqual && i <= 1 && ((value2 != null && value2.intValue() == 2) || (iIntValue != 0 ? !(iIntValue < 2 || iIntValue2 > 1) : !(iIntValue2 != 1 || !CV().ll1() || !((Boolean) SearchWidgetMidPageUGGuideFixExperiment.LIZ.getValue()).booleanValue() || !StringsKt__StringsJVMKt.equals$default(previousPage, "homepage_hot", false, 2, null) || !C176100fE.LIZ)))) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("search enter from: ");
            sb2.append(getSearchEnterFrom());
            C1181120gjT.LIZ("SearchWidgetLog", StringBuilderCache.release(sb2));
            if (C161400cr.LIZ && dW() && C3194015p.LIZ && ((Boolean) SearchWidgetMidPageGuideEnableSetting.LIZ.getValue()).booleanValue() && C176100fE.LIZ) {
                SearchWidgetGuideHelper.LIZIZ();
            }
        }
        this.y = 1;
        List<SearchTemplateConfig> generalSearch = SearchTemplatePreloadConfigExperiment.LIZ().getGeneralSearch();
        if (generalSearch != null) {
            SearchDynamicTools searchDynamicTools = SearchDynamicTools.LIZ;
            SearchDynamicTools.LJIILLIIL(generalSearch);
        }
        C1165870gKs c1165870gKs = this.o;
        if (c1165870gKs == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSugPresenter");
            c1165870gKs = null;
        }
        QmiHandler.removeCallbacks2(c1165870gKs.b, c1165870gKs.j);
        while (!c1165870gKs.f.isEmpty()) {
            C1166410gLk c1166410gLk = (C1166410gLk) ((LinkedList) c1165870gKs.f).pollFirst();
            if (c1166410gLk != null) {
                c1166410gLk.LIZJ = true;
                ListenableFuture<SearchSugResponse> listenableFuture = c1166410gLk.LIZIZ;
                if (listenableFuture != null) {
                    listenableFuture.cancel(true);
                }
            }
        }
        if (TV() && Intrinsics.areEqual(SearchPerformanceDegradationAB.LIZIZ().LIZIZ(), "sug")) {
            QmiHandler.removeCallbacksAndMessages2(C0PHQ.LIZ, null);
        }
        GV().LLLLL(this.C, null);
        GV().notifyDataSetChanged();
    }

    public void XV() throws JSONException {
        FragmentManager fragmentManager;
        FragmentTransaction fragmentTransactionBeginTransaction;
        boolean z;
        int i = 0;
        EV().setVisibility(0);
        eW();
        if (!Intrinsics.areEqual(EV().getAdapter(), GV())) {
            EV().setAdapter(GV());
        }
        C1165870gKs c1165870gKs = this.o;
        Fragment fragmentFindFragmentByTag = null;
        if (c1165870gKs == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSugPresenter");
            c1165870gKs = null;
        }
        c1165870gKs.k.LIZ = FV();
        String strJK = JK();
        SearchEnterParam searchEnterParam = C1168140gOX.LJIJI(getActivity()).a;
        fW(strJK);
        C1166280gLX c1166280gLX = C1166270gLW.LIZ;
        if (c1166280gLX != null) {
            if (!C1162650gFg.LIZ(getActivity()).c && !C1162650gFg.LIZ(getActivity()).d) {
                z = false;
            } else {
                z = true;
            }
            c1166280gLX.LJ(z);
        }
        aW(searchEnterParam, strJK);
        this.y = 2;
        List<String> list = SearchBackGestureOptAB.LIZ;
        if (SearchBackGestureOptAB.LIZJ(getContext())) {
            if (this.z == null) {
                this.z = getChildFragmentManager().findFragmentByTag("RNtag_intermediate");
            }
            if (this.z != null) {
                FragmentTransaction fragmentTransactionBeginTransaction2 = getChildFragmentManager().beginTransaction();
                Fragment fragment = this.z;
                Intrinsics.checkNotNull(fragment);
                fragmentTransactionBeginTransaction2.hide(fragment);
                fragmentTransactionBeginTransaction2.commit();
            }
        } else {
            if (this.z == null) {
                FragmentManager fragmentManager2 = getFragmentManager();
                if (fragmentManager2 != null) {
                    fragmentFindFragmentByTag = fragmentManager2.findFragmentByTag("RNtag_intermediate");
                }
                this.z = fragmentFindFragmentByTag;
            }
            if (this.z != null && (fragmentManager = getFragmentManager()) != null && (fragmentTransactionBeginTransaction = fragmentManager.beginTransaction()) != null) {
                Fragment fragment2 = this.z;
                Intrinsics.checkNotNull(fragment2);
                fragmentTransactionBeginTransaction.hide(fragment2);
                fragmentTransactionBeginTransaction.commit();
            }
        }
        if (!GV().j.booleanValue()) {
            GV().j = Boolean.TRUE;
            ArrayList arrayList = new ArrayList(10);
            do {
                arrayList.add(new C1165150gJi(1000000));
                i++;
            } while (i < 10);
            GV().LLLLL(this.C, arrayList);
            GV().notifyDataSetChanged();
        }
    }

    public boolean ZV() {
        String str;
        String sugHint;
        SearchEnterParam searchEnterParamLJIJJLI;
        String enterFromSecond;
        if (!isViewValid() || !getUserVisibleHint()) {
            return false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SearchIntermediateView: refreshIntermediate, intermediateState = ");
        Integer value = CV().yl1().getValue();
        TextView textView = null;
        if (value != null) {
            int iIntValue = value.intValue();
            if (iIntValue != 0) {
                if (iIntValue != 1) {
                    if (iIntValue != 2) {
                        str = "";
                    } else {
                        str = "SUG展示";
                    }
                } else {
                    str = "中间页展示";
                }
            } else {
                str = "中间页隐藏";
            }
        } else {
            str = null;
        }
        sb.append(str);
        C1181120gjT.LIZLLL("SearchLog", StringBuilderCache.release(sb));
        Integer value2 = CV().yl1().getValue();
        if (value2 == null) {
            return false;
        }
        if (value2.intValue() == 1) {
            VV();
        } else {
            if (value2.intValue() == 2) {
                XV();
                return true;
            }
            if (value2.intValue() == 3) {
                if (Intrinsics.areEqual(getSearchEnterFrom(), "ecom_billion_subsidy")) {
                    sugHint = (String) SettingsManager.getInstance().getValueSafely("ecom_billion_subsidy_sug_hint", String.class, "搜索相关商品");
                } else {
                    SearchEnterParam searchEnterParamLJIJJLI2 = C1168140gOX.LJIJJLI(getActivity());
                    if (searchEnterParamLJIJJLI2 != null) {
                        sugHint = searchEnterParamLJIJJLI2.getSugHint();
                    } else {
                        sugHint = null;
                    }
                    if (TextUtils.isEmpty(sugHint) && C1168140gOX.LJIILIIL(getContext()) && (searchEnterParamLJIJJLI = C1168140gOX.LJIJJLI(getActivity())) != null && Intrinsics.areEqual(searchEnterParamLJIJJLI.isLifeActivity(), Boolean.TRUE)) {
                        sugHint = C000I.LIZ;
                    }
                }
                String strLIZ = ((InterfaceC1163760gHT) this.q.getValue()).LIZ();
                if (strLIZ != null) {
                    BV().setVisibility(0);
                    TextView textView2 = this.g;
                    if (textView2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mDefaultSugHintText");
                        textView2 = null;
                    }
                    textView2.setText(sugHint);
                    LinkingWordMobEvent linkingWordMobEvent = new LinkingWordMobEvent("linking_words_show");
                    linkingWordMobEvent.LJJIJIIJI(getSearchEnterFrom());
                    linkingWordMobEvent.LJZ(strLIZ);
                    linkingWordMobEvent.LJZI(getSearchEnterFrom());
                    SearchEnterParam searchEnterParamLJIJJLI3 = C1168140gOX.LJIJJLI(getActivity());
                    if (searchEnterParamLJIJJLI3 != null) {
                        enterFromSecond = searchEnterParamLJIJJLI3.getEnterFromSecond();
                    } else {
                        enterFromSecond = null;
                    }
                    linkingWordMobEvent.LJJJLL(enterFromSecond);
                    linkingWordMobEvent.post();
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(BV(), new View.OnClickListener() { // from class: X.04ir
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            ViewEventTracker.onViewClick(view);
                            if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                                LIZ(this, view);
                            } else {
                                OperateMonitor.onClick(view, ViewOnClickListenerC1217804ir.class.getName());
                                LIZ(this, view);
                            }
                        }

                        public static void LIZ(ViewOnClickListenerC1217804ir viewOnClickListenerC1217804ir, View view) {
                            String simpleName;
                            viewOnClickListenerC1217804ir.getClass();
                            try {
                                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                    String strLIZ2 = v2.LIZ();
                                    StringBuilder sb2 = new StringBuilder();
                                    sb2.append(System.currentTimeMillis());
                                    sb2.append(",2,");
                                    sb2.append(viewOnClickListenerC1217804ir.toString());
                                    sb2.append(',');
                                    if (view == null) {
                                        simpleName = null;
                                    } else {
                                        simpleName = view.getClass().getSimpleName();
                                    }
                                    sb2.append(simpleName);
                                    sb2.append(',');
                                    sb2.append(strLIZ2);
                                    C0XNL.LIZJ.LIZ(sb2.toString());
                                }
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ui.SearchIntermediateFragment$showDefaultSugHint$1", "com_ss_android_ugc_aweme_discover_ui_SearchIntermediateFragment$showDefaultSugHint$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                            }
                        }
                    });
                    TextView textView3 = this.g;
                    if (textView3 != null) {
                        textView = textView3;
                    } else {
                        Intrinsics.throwUninitializedPropertyAccessException("mDefaultSugHintText");
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS63S0100000_26(this, 12));
                    return true;
                }
            } else if (value2.intValue() == 0) {
                this.y = 0;
                if (TV() && Intrinsics.areEqual(SearchPerformanceDegradationAB.LIZIZ().LIZIZ(), "sug")) {
                    QmiHandler.removeCallbacksAndMessages2(C0PHQ.LIZ, null);
                }
                zV();
                return true;
            }
        }
        return true;
    }

    public final void UV(SearchResultParam param) {
        Intrinsics.checkNotNullParameter(param, "param");
        CV().Hl1(param);
    }

    @Override // androidx.fragment.app.Fragment, X.InterfaceC275220Ajl
    public final void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        if (z) {
            ZV();
        }
    }

    public void fW(String sugKeyword) {
        Intrinsics.checkNotNullParameter(sugKeyword, "sugKeyword");
        long jCurrentTimeMillis = System.currentTimeMillis();
        C1167060gMn c1167060gMn = new C1167060gMn(sugKeyword);
        c1167060gMn.LIZIZ = jCurrentTimeMillis;
        ((HashMap) C1166910gMY.LIZ).put(sugKeyword, c1167060gMn);
    }

    @Override // X.InterfaceC1165880gKt
    public final void Ld1(final SearchSugResponse response) {
        Intrinsics.checkNotNullParameter(response, "response");
        try {
            if (TV()) {
                SearchPerformanceDegradationAB.LIZJ("sug", "net_to_end", new Runnable(this) { // from class: X.0gIy
                    public CallbackRunnable _d_p;
                    public final /* synthetic */ SearchIntermediateFragment<SuggestType> a;

                    {
                        this.a = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() throws JSONException {
                        this.a.YV(response);
                    }
                });
            } else {
                YV(response);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.d.ui.sea67", "ogseasuglisu", "java/lang/Throwable", ProfileManager.VERSION);
            C0Z5W c0z5wLIZ = C888730Ymy.LIZ(hashCode(), C888370YmO.class);
            c0z5wLIZ.LJFF();
            c0z5wLIZ.LJI(new C0Z5Z() { // from class: X.0Z5b
                @Override // X.C0Z5Y
                public final void LIZIZ(Throwable e) {
                    Intrinsics.checkNotNullParameter(e, "e");
                }
            });
            c0z5wLIZ.LIZLLL(th);
        }
    }

    @Subscribe(sticky = true)
    public final void onSearchHistoryChangedEvent(C1167180gMz event) {
        int i;
        Intrinsics.checkNotNullParameter(event, "event");
        FV().clear();
        CopyOnWriteArrayList<SearchHistory> copyOnWriteArrayListFV = FV();
        ISearchHistoryManager iSearchHistoryManager = (ISearchHistoryManager) this.f9491m.getValue();
        int pageIndex = getPageIndex();
        if (this instanceof C1165660gKX) {
            pageIndex = Integer.MIN_VALUE;
        }
        if (pageIndex == C1165590gKQ.LIZJ) {
            i = 16;
        } else if (pageIndex == C1165590gKQ.LIZLLL) {
            i = 17;
        } else if (pageIndex == C1165590gKQ.LJ) {
            i = 18;
        } else if (pageIndex == C1165590gKQ.LIZIZ) {
            i = 19;
        } else if (pageIndex == C1165590gKQ.LIZ) {
            i = 20;
        } else {
            i = 0;
        }
        List<SearchHistory> listLJIIJJI = iSearchHistoryManager.LJIIJJI(i);
        Intrinsics.checkNotNullExpressionValue(listLJIIJJI, "getSearchHistoryByType(...)");
        copyOnWriteArrayListFV.addAll(listLJIIJJI);
        if (isViewValid() && (EV().getAdapter() instanceof C1020100cXl)) {
            SearchSquareAdapter searchSquareAdapter = (SearchSquareAdapter) this.k.getValue();
            CopyOnWriteArrayList<SearchHistory> copyOnWriteArrayListFV2 = FV();
            searchSquareAdapter.getClass();
            ArrayList<SearchHistory> arrayList = new ArrayList<>();
            SearchHistoryLastDelegate.HistoryLast last = searchSquareAdapter.d.LIZLLL(copyOnWriteArrayListFV2, arrayList, searchSquareAdapter.LLLLJI().LIZJ);
            searchSquareAdapter.LLLLJI().LIZIZ(arrayList);
            SearchSquareAdapter<SuggestType>.DataStore dataStoreLLLLJI = searchSquareAdapter.LLLLJI();
            dataStoreLLLLJI.getClass();
            Intrinsics.checkNotNullParameter(last, "last");
            dataStoreLLLLJI.LIZJ = last;
            dataStoreLLLLJI.LIZ();
        }
    }

    @Override // com.ss.android.ugc.aweme.search.swipeback.SearchSwipeBaseFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) throws JSONException {
        boolean z;
        String enterSearchFrom;
        String searchSource;
        C1168380gOv c1168380gOv = C1168440gP1.LIZIZ;
        if (c1168380gOv != null) {
            c1168380gOv.LJIJJ = System.currentTimeMillis();
        }
        super.onCreate(bundle);
        Iterator<InterfaceC1170510gSM> it = C0Z83.LIZ.iterator();
        while (it.hasNext()) {
            InterfaceC1170510gSM next = it.next();
            if (next != null) {
                next.LJIL();
            }
        }
        ((C1163250gGe) this.w.getValue()).d = System.currentTimeMillis();
        SearchIntermediateViewModel.Companion companion = SearchIntermediateViewModel.Companion;
        FragmentActivity activity = getActivity();
        Intrinsics.checkNotNull(activity);
        companion.getClass();
        SearchIntermediateViewModel searchIntermediateViewModelLIZIZ = SearchIntermediateViewModel.Companion.LIZIZ(activity);
        Intrinsics.checkNotNullParameter(searchIntermediateViewModelLIZIZ, "<set-?>");
        this.s = searchIntermediateViewModelLIZIZ;
        CV().Pl1((ISearchKeywordContract$IKeywordPresenter) this.p.getValue());
        CV().Xl1((InterfaceC1163760gHT) this.q.getValue());
        CV().yl1().observe(this, new AObjectS164S0100000_26(this, 25));
        SearchEnterParam searchEnterParam = C1168140gOX.LJIJI(getActivity()).a;
        if (searchEnterParam != null && searchEnterParam.autoShowKeyboard()) {
            z = true;
        } else {
            z = false;
        }
        String enterSearchFrom2 = null;
        if (z && searchEnterParam.isPassiveSearch()) {
            FragmentActivity activity2 = getActivity();
            if (activity2 != null) {
                searchSource = C0YWN.LIZ(activity2).getSearchSource();
            } else {
                searchSource = null;
            }
            List list = (List) SearchAutoKeyboardBlackListExperiment.LIZIZ.getValue();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("passive search init intermediate source: ");
            sb.append(searchSource);
            C1163270gGg.LIZ(StringBuilderCache.release(sb));
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("passive search init intermediate blacklist: ");
            sb2.append(list);
            C1163270gGg.LIZ(StringBuilderCache.release(sb2));
            if (list == null || !CollectionsKt___CollectionsKt.contains(list, searchSource)) {
                EventBusWrapper.post(new C1162970gGC(KeyboardOperationType.SHOW, "init_intermediate"));
            }
        }
        if (C1178660gfV.LIZ(searchEnterParam)) {
            C1178660gfV.LIZJ(MiddlePageStatus.CREATED);
        }
        FragmentActivity activity3 = getActivity();
        if (activity3 != null) {
            this.A = (C1165070gJa) ViewModelProviders.of(activity3).get(C1165070gJa.class);
        }
        C1165070gJa c1165070gJa = this.A;
        if (c1165070gJa != null) {
            c1165070gJa.a = JK();
            SearchEnterParam searchEnterParam2 = C1168140gOX.LJIJI(getActivity()).a;
            c1165070gJa.e = searchEnterParam2;
            if (searchEnterParam2 != null) {
                enterSearchFrom = searchEnterParam2.getEnterSearchFrom();
            } else {
                enterSearchFrom = null;
            }
            c1165070gJa.b = enterSearchFrom;
            c1165070gJa.c = new AObjectS505S0100000_26(this, 4);
        }
        if (searchEnterParam != null) {
            enterSearchFrom2 = searchEnterParam.getEnterSearchFrom();
        }
        this.B = String.valueOf(enterSearchFrom2);
    }

    /* JADX WARN: Removed duplicated region for block: B:92:0x01b7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void YV(final com.ss.android.ugc.aweme.discover.model.SearchSugResponse r18) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 535
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.ui.SearchIntermediateFragment.YV(com.ss.android.ugc.aweme.discover.model.SearchSugResponse):void");
    }

    @Override // com.ss.android.ugc.aweme.search.swipeback.SearchSwipeBaseFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        initPresenter();
        ZV();
        ((StayEnterSearchViewModel) this.r.getValue()).bl1(System.currentTimeMillis());
    }

    @Override // X.C0BCT
    public final void ZR(SearchHistory history, int i) {
        Intrinsics.checkNotNullParameter(history, "history");
        if (i >= 0 && i < FV().size()) {
            SearchHistoryMobEvent searchHistoryMobEvent = new SearchHistoryMobEvent();
            searchHistoryMobEvent.LJJJJI("clear");
            searchHistoryMobEvent.LJJLIIIJLJLI(Integer.valueOf(i));
            searchHistoryMobEvent.LJJZ(history.LIZLLL());
            searchHistoryMobEvent.LJLJL();
            searchHistoryMobEvent.post();
            ((ISearchHistoryManager) this.f9491m.getValue()).LIZIZ(history);
        }
    }

    @Override // X.C0BCT
    public void Lg(SearchHistory history, int i) {
        Intrinsics.checkNotNullParameter(history, "history");
        SearchResultParam searchResultParam = new SearchResultParam();
        searchResultParam.setKeyword(history.LIZLLL());
        searchResultParam.setSearchFrom("search_history");
        searchResultParam.setOpenNewSearchContainer(false);
        C1182980gmT.LIZ.getClass();
        C1182980gmT.LJIIJJI(4, null, null, 0L);
        Intrinsics.checkNotNull(searchResultParam);
        UV(searchResultParam);
        SearchHistoryMobEvent searchHistoryMobEvent = new SearchHistoryMobEvent();
        searchHistoryMobEvent.LJJJJI("click");
        searchHistoryMobEvent.LJJLIIIJLJLI(Integer.valueOf(i));
        searchHistoryMobEvent.LJJZ(history.LIZLLL());
        searchHistoryMobEvent.LJLJL();
        searchHistoryMobEvent.post();
    }

    @Override // X.InterfaceC1164900gJJ
    public final void pv(SearchSugEntity entity, String predictId) {
        PreloadForecastBeforeRefreshConfig preloadForecastBeforeRefresh;
        Set<String> pressForecastSearchSourceSet;
        Intrinsics.checkNotNullParameter(entity, "entity");
        Intrinsics.checkNotNullParameter(predictId, "predictId");
        if (!((Boolean) SearchPreloadForecastPressOpt.LIZ.getValue()).booleanValue()) {
            return;
        }
        String strLIZ = entity.LIZ();
        new C898810Z7s(strLIZ, "search_sug", "general_search", "press", predictId);
        ConcurrentHashMap<String, AbstractPreloadForecastContext> concurrentHashMap = C1165970gL2.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("try predictPrefetch, keyword: ");
        sb.append(strLIZ);
        sb.append(", searchSource: ");
        sb.append("search_sug");
        sb.append(", prefetchType: ");
        sb.append("press");
        C1181130gjU.LIZJ("PreloadForecastManager", StringBuilderCache.release(sb));
        if (strLIZ != null && !StringsKt__StringsKt.isBlank(strLIZ)) {
            if (StringsKt__StringsKt.isBlank("search_sug")) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("skip predictPrefetch, searchSource is ");
                sb2.append("search_sug");
                C1181130gjU.LIZIZ("PreloadForecastManager", StringBuilderCache.release(sb2), new Throwable());
                return;
            }
            if (StringsKt__StringsKt.isBlank("general_search")) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("skip predictPrefetch, scene is ");
                sb3.append("general_search");
                C1181130gjU.LIZIZ("PreloadForecastManager", StringBuilderCache.release(sb3), new Throwable());
                return;
            }
            if (StringsKt__StringsKt.isBlank(predictId)) {
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("skip predictPrefetch, predictId is ");
                sb4.append(predictId);
                C1181130gjU.LIZIZ("PreloadForecastManager", StringBuilderCache.release(sb4), new Throwable());
                return;
            }
            if (!C1165970gL2.LIZIZ) {
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("skip predictPrefetch, settings not enable, keyword: ");
                sb5.append(strLIZ);
                C1181130gjU.LIZIZ("PreloadForecastManager", StringBuilderCache.release(sb5), null);
                return;
            }
            SearchOptimizeConfig searchOptimizeConfigLIZ = C894310Yvy.LIZ("general_search");
            if (searchOptimizeConfigLIZ != null && (preloadForecastBeforeRefresh = searchOptimizeConfigLIZ.getPreloadForecastBeforeRefresh()) != null && (pressForecastSearchSourceSet = preloadForecastBeforeRefresh.getPressForecastSearchSourceSet()) != null && pressForecastSearchSourceSet.contains("search_sug")) {
                String strLIZIZ = C1165970gL2.LIZIZ("general_search", strLIZ, "search_sug");
                ConcurrentHashMap<String, AbstractPreloadForecastContext> concurrentHashMap2 = C1165970gL2.LIZ;
                if (concurrentHashMap2.get(strLIZIZ) != null) {
                    C1181130gjU.LIZJ("PreloadForecastManager", "skip predictPrefetch, context of the same keyword and searchSource already exists");
                    return;
                }
                AbstractPreloadForecastContext abstractPreloadForecastContextLLLZZ = ISearchService.Companion.LIZ(ISearchService.LIZ).LLLZZ(strLIZ, "search_sug", "general_search", strLIZIZ, predictId);
                if (abstractPreloadForecastContextLLLZZ == null || abstractPreloadForecastContextLLLZZ.LIZ() == null) {
                    return;
                }
                concurrentHashMap2.put(strLIZIZ, abstractPreloadForecastContextLLLZZ);
                return;
            }
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append("skip predictPrefetch, config search source not enable, searchSource is ");
            sb6.append("search_sug");
            C1181130gjU.LIZIZ("PreloadForecastManager", StringBuilderCache.release(sb6), null);
            return;
        }
        StringBuilder sb7 = StringBuilderCache.get();
        sb7.append("skip predictPrefetch, keyword is ");
        sb7.append(strLIZ);
        C1181130gjU.LIZIZ("PreloadForecastManager", StringBuilderCache.release(sb7), new Throwable());
    }

    public void aW(SearchEnterParam searchEnterParam, String sugKeyword) throws JSONException {
        Integer value;
        String groupId;
        String enterSearchFrom;
        String enterFromSecond;
        String sugServerExtra;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        Boolean bool;
        List<C1166300gLZ> listLIZJ;
        Context context;
        FragmentActivity fragmentActivity;
        String sugServerExtra2;
        SugConfig sugConfig;
        Integer numValueOf;
        String sugServerExtra3;
        SugConfig sugConfig2;
        SugExtra sugExtra;
        long jCurrentTimeMillis;
        String str;
        NextLiveData<Long> nextLiveDataDl1;
        Long value2;
        NextLiveData<Integer> nextLiveDataBl1;
        Intrinsics.checkNotNullParameter(sugKeyword, "sugKeyword");
        SuggestViewModel suggestViewModelHV = HV();
        C1165870gKs c1165870gKs = null;
        if (suggestViewModelHV != null && (nextLiveDataBl1 = suggestViewModelHV.bl1()) != null) {
            value = nextLiveDataBl1.getValue();
        } else {
            value = null;
        }
        SearchSugRequest searchSugRequest = new SearchSugRequest();
        searchSugRequest.keyword = sugKeyword;
        searchSugRequest.source = JV();
        SearchEnterParam searchEnterParam2 = C1168140gOX.LJIJI(getActivity()).a;
        String str2 = "";
        if (searchEnterParam2 == null || (groupId = searchEnterParam2.getGroupId()) == null) {
            groupId = "";
        }
        searchSugRequest.gid = groupId;
        searchSugRequest.sessionInfoJson = GsonUtil.toJson(C1166270gLW.LIZ);
        SearchEnterParam searchEnterParam3 = C1168140gOX.LJIJI(getActivity()).a;
        if (searchEnterParam3 == null || (enterSearchFrom = searchEnterParam3.getEnterSearchFrom()) == null) {
            enterSearchFrom = "";
        }
        searchSugRequest.enterFrom = enterSearchFrom;
        SearchEnterParam searchEnterParam4 = C1168140gOX.LJIJI(getActivity()).a;
        if (searchEnterParam4 == null || (enterFromSecond = searchEnterParam4.getEnterFromSecond()) == null) {
            enterFromSecond = "";
        }
        searchSugRequest.enterFromSecond = enterFromSecond;
        if (C1168140gOX.LJIIJ(getContext())) {
            searchSugRequest.sugEnterType = value;
            SuggestViewModel suggestViewModelHV2 = HV();
            if (suggestViewModelHV2 != null && (nextLiveDataDl1 = suggestViewModelHV2.dl1()) != null && (value2 = nextLiveDataDl1.getValue()) != null) {
                jCurrentTimeMillis = System.currentTimeMillis() - value2.longValue();
            } else {
                jCurrentTimeMillis = 0;
            }
            searchSugRequest.sugGapTime = jCurrentTimeMillis;
            if (value == null || value.intValue() != 2) {
                str = "";
            } else {
                str = C1176270gbe.LJIL;
            }
            searchSugRequest.sugActiveSearchQuery = str;
        }
        SearchEnterParam searchEnterParam5 = C1168140gOX.LJIJI(getActivity()).a;
        if (searchEnterParam5 == null || (sugExtra = searchEnterParam5.getSugExtra()) == null || (sugServerExtra = sugExtra.getSugServerExtra()) == null) {
            sugServerExtra = "";
        }
        searchSugRequest.sugServerExtra = sugServerExtra;
        if (C1168140gOX.LJIILIIL(getContext())) {
            LifeMallConfig lifeMallConfigLIZ = SearchLifeService.LJIIJ().LIZ().LIZ(C1168140gOX.LJIJI(getActivity()).a);
            if (lifeMallConfigLIZ != null && (sugConfig2 = lifeMallConfigLIZ.getSugConfig()) != null) {
                sugServerExtra3 = sugConfig2.getSugServerExtra();
            } else {
                sugServerExtra3 = null;
            }
            searchSugRequest.sugServerExtra = sugServerExtra3;
        }
        String str3 = C1164630gIs.g;
        if (str3 == null) {
            str3 = "";
        }
        searchSugRequest.pitayaUploadInfo = str3;
        if (SearchInputBarAiConfig.LIZ().getEnable()) {
            JSONObject jSONObject = new JSONObject();
            if (Intrinsics.areEqual(CV().bl1().getValue(), Boolean.TRUE)) {
                TabInfo value3 = ((SearchTabStatusViewModel) this.u.getValue()).Zk1().getValue();
                if (value3 != null) {
                    numValueOf = Integer.valueOf(value3.LIZ);
                } else {
                    numValueOf = null;
                }
                int iZ80 = ((TabFeedManager) this.v.getValue()).z80("general");
                if (numValueOf == null || numValueOf.intValue() == iZ80) {
                    jSONObject.put("deep_think", 1);
                }
            }
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        } else {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
        }
        searchSugRequest.penetrateParams = strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        Map<String, C0ZDI> map = C1163810gHY.LIZ;
        if (C1162890gG4.LIZJ(getContext()) && (context = getContext()) != null && (context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null && C1162890gG4.LIZJ(context)) {
            SearchIntermediateViewModel.Companion.getClass();
            SearchIntermediateViewModel searchIntermediateViewModelLIZIZ = SearchIntermediateViewModel.Companion.LIZIZ(fragmentActivity);
            String strLIZIZ = C1162890gG4.LIZIZ(context);
            if (strLIZIZ != null) {
                str2 = strLIZIZ;
            }
            int iNl1 = searchIntermediateViewModelLIZIZ.nl1();
            if (iNl1 != 0) {
                if (iNl1 == 1) {
                    SearchMiddlePageInfo.Companion.getClass();
                    if (Intrinsics.areEqual(str2, SearchMiddlePageInfo.GOODS_TAB_SCENE)) {
                        searchSugRequest.source = "general_ecom_tab";
                    } else if (Intrinsics.areEqual(str2, SearchMiddlePageInfo.POI_TAB_SCENE)) {
                        LifeMallConfig lifeMallConfigLIZJ = SearchLifeService.LJIIJ().LIZ().LIZJ("homepage_life", null, null);
                        if (lifeMallConfigLIZJ != null && (sugConfig = lifeMallConfigLIZJ.getSugConfig()) != null) {
                            sugServerExtra2 = sugConfig.getSugServerExtra();
                        } else {
                            sugServerExtra2 = null;
                        }
                        searchSugRequest.sugServerExtra = sugServerExtra2;
                        searchSugRequest.source = "homepage_life";
                    }
                }
            } else {
                Integer value4 = searchIntermediateViewModelLIZIZ.tl1().getValue();
                int i = C1165780gKj.LJII;
                if (value4 != null && value4.intValue() == i) {
                    searchSugRequest.source = "general_ecom_tab";
                }
            }
        }
        this.D = sugKeyword;
        C1165870gKs c1165870gKs2 = this.o;
        if (c1165870gKs2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSugPresenter");
        } else {
            c1165870gKs = c1165870gKs2;
        }
        c1165870gKs.getClass();
        c1165870gKs.h = searchSugRequest.keyword;
        c1165870gKs.i = searchSugRequest;
        QmiHandler.removeCallbacks2(c1165870gKs.b, c1165870gKs.j);
        if (c1165870gKs.c.getEnterSearchFrom() == "homepage_hot") {
            bool = Boolean.TRUE;
        } else {
            bool = Boolean.FALSE;
        }
        if (bool.booleanValue() && SearchPerformanceDegradationAB.LIZ("sug", "start_to_net")) {
            c1165870gKs.b.postDelayed(c1165870gKs.j, SearchPerformanceDegradationAB.LIZIZ().LIZJ());
        } else {
            c1165870gKs.j.run();
        }
        C1166280gLX c1166280gLX = C1166270gLW.LIZ;
        if (c1166280gLX != null && (listLIZJ = c1166280gLX.LIZJ()) != null) {
            listLIZJ.add(new C1166300gLZ(sugKeyword, String.valueOf(System.currentTimeMillis())));
        }
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        View view;
        final SwipeBackLayout swipeBackLayoutVV;
        Integer numLIZ;
        SearchResultActivity searchResultActivity;
        SearchResultFragment searchResultFragmentO4;
        FragmentActivity fragmentActivity;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        if (C331701Ai.LIZ && viewGroup != null) {
            view = SearchPerformanceHelper.LIZJ(R.layout.__res_0x7f0d3009, viewGroup);
        } else {
            view = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3009, viewGroup, false);
        }
        Intrinsics.checkNotNull(view);
        Intrinsics.checkNotNullParameter(view, "view");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.recycler_view);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        RecyclerView recyclerView = (RecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        Intrinsics.checkNotNullParameter(recyclerView, "<set-?>");
        this.e = recyclerView;
        OV(view);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.fud);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        ViewGroup viewGroup2 = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        Intrinsics.checkNotNullParameter(viewGroup2, "<set-?>");
        this.f = viewGroup2;
        ViewGroup viewGroupBV = BV();
        ECSearchHybridService.LIZ.getClass();
        ECSearchHybridService eCSearchHybridServiceLIZ = C0YDX.LIZ();
        if (eCSearchHybridServiceLIZ != null) {
            Context context = getContext();
            if (context instanceof FragmentActivity) {
                fragmentActivity = (FragmentActivity) context;
            } else {
                fragmentActivity = null;
            }
            eCSearchHybridServiceLIZ.LJI(fragmentActivity);
        }
        Context context2 = BV().getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        int iIntValue = R.color.BGPrimary;
        Integer numLIZ2 = C1170870gSw.LIZ(0, R.color.BGPrimary, context2);
        if (numLIZ2 != null) {
            iIntValue = numLIZ2.intValue();
        }
        viewGroupBV.setBackgroundColor(iIntValue);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.fue);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        TextView textView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        Intrinsics.checkNotNullParameter(textView, "<set-?>");
        this.g = textView;
        EV().setLayoutManager(new LinearLayoutManager(getContext(), 1, false));
        RecyclerView recyclerViewEV = EV();
        final Drawable drawable = getResources().getDrawable(R.drawable.__res_0x7f0854cf);
        Intrinsics.checkNotNullExpressionValue(drawable, "getDrawable(...)");
        recyclerViewEV.addItemDecoration(new RecyclerView.ItemDecoration(drawable) { // from class: X.0BLH
            public final Drawable a;

            {
                Intrinsics.checkNotNullParameter(drawable, "drawable");
                this.a = drawable;
            }

            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public final void onDraw(Canvas c, RecyclerView parent, RecyclerView.State state) {
                int iFindFirstVisibleItemPosition;
                Intrinsics.checkNotNullParameter(c, "c");
                Intrinsics.checkNotNullParameter(parent, "parent");
                Intrinsics.checkNotNullParameter(state, "state");
                if (parent.getChildCount() < 2) {
                    return;
                }
                RecyclerView.LayoutManager layoutManager = parent.getLayoutManager();
                Intrinsics.checkNotNull(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
                RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = parent.findViewHolderForAdapterPosition(((LinearLayoutManager) layoutManager).findLastVisibleItemPosition());
                if ((!(viewHolderFindViewHolderForAdapterPosition instanceof C1320900kMv) && !(viewHolderFindViewHolderForAdapterPosition instanceof C1186260grl) && !(viewHolderFindViewHolderForAdapterPosition instanceof C0BLJ)) || (r2 - r3.findFirstVisibleItemPosition()) - 1 < 0) {
                    return;
                }
                parent.getPaddingLeft();
                UIUtils.dip2Px(parent.getContext(), 16.0f);
                parent.getWidth();
                parent.getPaddingRight();
                UIUtils.dip2Px(parent.getContext(), 16.0f);
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(parent, iFindFirstVisibleItemPosition);
                ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.LayoutParams");
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getBottom();
                this.a.getIntrinsicHeight();
                this.a.draw(c);
            }

            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public final void getItemOffsets(Rect outRect, View view2, RecyclerView parent, RecyclerView.State state) {
                Intrinsics.checkNotNullParameter(outRect, "outRect");
                Intrinsics.checkNotNullParameter(view2, "view");
                Intrinsics.checkNotNullParameter(parent, "parent");
                Intrinsics.checkNotNullParameter(state, "state");
                outRect.set(0, 0, 0, this.a.getIntrinsicHeight());
            }
        });
        EV().addOnScrollListener(new ASListenerS7S0000000_26(0));
        EV().setItemAnimator(null);
        EV().setAdapter(GV());
        C1165130gJg c1165130gJgGV = GV();
        RecyclerView recyclerViewEV2 = EV();
        c1165130gJgGV.getClass();
        recyclerViewEV2.getRecycledViewPool().setMaxRecycledViews(0, 10);
        recyclerViewEV2.getRecycledViewPool().setMaxRecycledViews(2, 10);
        boolean z = this instanceof SearchIntermediateCommodityFragment;
        FragmentActivity activity = getActivity();
        if (activity != null) {
            C1166380gLh.LIZ(activity);
        }
        initAdapter();
        List<String> list = SearchBackGestureOptAB.LIZ;
        if (SearchBackGestureOptAB.LIZJ(getContext()) && (swipeBackLayoutVV = vV()) != null) {
            SearchBackGestureOptimizeConfig searchBackGestureOptimizeConfig = SearchBackGestureOptimize.LIZ;
            if (SearchBackGestureOptimize.LIZIZ(getActivity()) && SearchBackGestureOptimize.LIZJ().getXiaomiSwipeBugFix()) {
                FragmentActivity activity2 = getActivity();
                if ((activity2 instanceof SearchResultActivity) && (searchResultActivity = (SearchResultActivity) activity2) != null && (searchResultFragmentO4 = searchResultActivity.o4()) != null) {
                    searchResultFragmentO4.FX(CV().yl1().getValue());
                }
            } else {
                swipeBackLayoutVV.setEnableGesture(SearchBackGestureOptAB.LIZJ(getContext()));
            }
            FragmentActivity activity3 = getActivity();
            if (activity3 != null && (numLIZ = SearchBackGestureOptEdgeConfigAB.LIZ(activity3)) != null) {
                swipeBackLayoutVV.setEdgeLevel(numLIZ.intValue());
            }
            ((ArrayList) swipeBackLayoutVV.x).add(new C1167600gNf(this) { // from class: X.0gNc
                public final /* synthetic */ SearchIntermediateFragment<Object> LIZ;

                @Override // X.C1167600gNf, X.InterfaceC1200720hF5
                public final void onDragStateChange(int i) {
                    SearchSwipeBaseActivity searchSwipeBaseActivity;
                    boolean zSwipeBackPriority;
                    View capturedContentView;
                    FragmentActivity activity4 = this.LIZ.getActivity();
                    if (activity4 instanceof SearchResultActivity) {
                        searchSwipeBaseActivity = (SearchSwipeBaseActivity) activity4;
                    } else {
                        searchSwipeBaseActivity = null;
                    }
                    if (searchSwipeBaseActivity != null) {
                        zSwipeBackPriority = searchSwipeBaseActivity.swipeBackPriority();
                    } else {
                        zSwipeBackPriority = false;
                    }
                    SearchSwipeBackViewModel searchSwipeBackViewModelLIZ = C860960XjH.LIZ(this.LIZ.getActivity());
                    if (!zSwipeBackPriority && searchSwipeBackViewModelLIZ != null) {
                        searchSwipeBackViewModelLIZ.bl1(i, DragScene.INTERMEDIATE);
                    }
                    if (i == 1) {
                        if (searchSwipeBackViewModelLIZ != null) {
                            searchSwipeBackViewModelLIZ.d = Float.valueOf(swipeBackLayoutVV.getDownX());
                            searchSwipeBackViewModelLIZ.e = Float.valueOf(swipeBackLayoutVV.getDownY());
                            return;
                        }
                        return;
                    }
                    if (i != 3 || (capturedContentView = swipeBackLayoutVV.getCapturedContentView()) == null) {
                        return;
                    }
                    SwipeBackLayout swipeBackLayout = swipeBackLayoutVV;
                    swipeBackLayout.s = 0;
                    swipeBackLayout.f12147t = 0;
                    ViewCompat.offsetLeftAndRight(capturedContentView, -capturedContentView.getLeft());
                }

                {
                    this.LIZ = this;
                }
            });
        }
        return attachToSwipeBack(view);
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x01b4 A[Catch: Exception -> 0x01d6, TryCatch #1 {Exception -> 0x01d6, blocks: (B:72:0x014b, B:74:0x015c, B:76:0x0162, B:85:0x017e, B:87:0x0184, B:88:0x0188, B:98:0x01a6, B:100:0x01b4, B:101:0x01b8, B:103:0x01c1, B:104:0x01c5, B:94:0x0195, B:96:0x019b, B:97:0x019f, B:77:0x0167, B:79:0x016f, B:80:0x0173), top: B:126:0x014b }] */
    /* JADX WARN: Removed duplicated region for block: B:103:0x01c1 A[Catch: Exception -> 0x01d6, TryCatch #1 {Exception -> 0x01d6, blocks: (B:72:0x014b, B:74:0x015c, B:76:0x0162, B:85:0x017e, B:87:0x0184, B:88:0x0188, B:98:0x01a6, B:100:0x01b4, B:101:0x01b8, B:103:0x01c1, B:104:0x01c5, B:94:0x0195, B:96:0x019b, B:97:0x019f, B:77:0x0167, B:79:0x016f, B:80:0x0173), top: B:126:0x014b }] */
    /* JADX WARN: Removed duplicated region for block: B:105:0x01d0  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x01d2  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x01e4  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x016f A[Catch: Exception -> 0x01d6, TryCatch #1 {Exception -> 0x01d6, blocks: (B:72:0x014b, B:74:0x015c, B:76:0x0162, B:85:0x017e, B:87:0x0184, B:88:0x0188, B:98:0x01a6, B:100:0x01b4, B:101:0x01b8, B:103:0x01c1, B:104:0x01c5, B:94:0x0195, B:96:0x019b, B:97:0x019f, B:77:0x0167, B:79:0x016f, B:80:0x0173), top: B:126:0x014b }] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x017e A[Catch: Exception -> 0x01d6, TRY_ENTER, TryCatch #1 {Exception -> 0x01d6, blocks: (B:72:0x014b, B:74:0x015c, B:76:0x0162, B:85:0x017e, B:87:0x0184, B:88:0x0188, B:98:0x01a6, B:100:0x01b4, B:101:0x01b8, B:103:0x01c1, B:104:0x01c5, B:94:0x0195, B:96:0x019b, B:97:0x019f, B:77:0x0167, B:79:0x016f, B:80:0x0173), top: B:126:0x014b }] */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0195 A[Catch: Exception -> 0x01d6, TRY_ENTER, TryCatch #1 {Exception -> 0x01d6, blocks: (B:72:0x014b, B:74:0x015c, B:76:0x0162, B:85:0x017e, B:87:0x0184, B:88:0x0188, B:98:0x01a6, B:100:0x01b4, B:101:0x01b8, B:103:0x01c1, B:104:0x01c5, B:94:0x0195, B:96:0x019b, B:97:0x019f, B:77:0x0167, B:79:0x016f, B:80:0x0173), top: B:126:0x014b }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.ss.android.ugc.aweme.search.model.SearchResultParam wV(com.ss.android.ugc.aweme.discover.model.SearchSugEntity r12, java.lang.String r13, kotlin.jvm.functions.Function1 r14) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 557
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.ui.SearchIntermediateFragment.wV(com.ss.android.ugc.aweme.discover.model.SearchSugEntity, java.lang.String, kotlin.jvm.functions.Function1):com.ss.android.ugc.aweme.search.model.SearchResultParam");
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [T, kotlin.Unit] */
    @Override // X.InterfaceC1164900gJJ
    public final void Br(SearchSugEntity entity, String requestId, int i, Function1<? super SearchResultParam, Unit> function1, long j) throws JSONException {
        Intrinsics.checkNotNullParameter(entity, "entity");
        Intrinsics.checkNotNullParameter(requestId, "requestId");
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            MV(entity, requestId, i, new ALambdaS499S0200000_26((Function1) function1, (Function1<? super SearchResultParam, Unit>) entity, (SearchSugEntity) 16), j);
            callResult.value = Unit.INSTANCE;
        }
        callScope.getCallResult();
    }

    public void xy(SearchSugEntity entity, String requestId, int i, String predictId, Function1<? super SearchResultParam, Unit> function1) throws JSONException {
        Fragment fragmentOW;
        C0ZHL c0zhl;
        C0ZHI c0zhi;
        SearchResultActivity searchResultActivity;
        SearchResultFragment searchResultFragmentO4;
        Intrinsics.checkNotNullParameter(entity, "entity");
        Intrinsics.checkNotNullParameter(requestId, "requestId");
        Intrinsics.checkNotNullParameter(predictId, "predictId");
        if (!SugGoodsKt.LIZJ(entity)) {
            SearchResultParam searchResultParamWV = wV(entity, requestId, function1);
            C890450Ypk.LIZ(searchResultParamWV);
            searchResultParamWV.setUniquePredictId(predictId);
            searchResultParamWV.setPrefetchType("press");
            FragmentActivity activity = getActivity();
            String strLJIIJ = null;
            if ((activity instanceof SearchResultActivity) && (searchResultActivity = (SearchResultActivity) activity) != null && (searchResultFragmentO4 = searchResultActivity.o4()) != null) {
                fragmentOW = searchResultFragmentO4.OW();
            } else {
                fragmentOW = null;
            }
            if ((fragmentOW instanceof TabSearchModuleFeedFragment) && (c0zhi = (C0ZHI) fragmentOW) != null) {
                c0zhl = c0zhi.e;
                if (c0zhl != null) {
                    strLJIIJ = C897930Z4i.LJIIJ(c0zhl);
                }
            } else {
                c0zhl = null;
            }
            if (Intrinsics.areEqual(strLJIIJ, "poi")) {
                searchResultParamWV.targetTab = "poi";
            }
            searchResultParamWV.setEnterPageType(CV().hl1());
            C1162590gFa.LIZ(searchResultParamWV, CV());
            SearchFeedPrefetcher.LIZ.LIZLLL(searchResultParamWV, c0zhl);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0182  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void MV(final com.ss.android.ugc.aweme.discover.model.SearchSugEntity r20, java.lang.String r21, final int r22, kotlin.jvm.functions.Function1<? super com.ss.android.ugc.aweme.search.model.SearchResultParam, kotlin.Unit> r23, long r24) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 462
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.ui.SearchIntermediateFragment.MV(com.ss.android.ugc.aweme.discover.model.SearchSugEntity, java.lang.String, int, kotlin.jvm.functions.Function1, long):void");
    }

    public void Tp(SearchSugEntity entity, String requestId, int i, Function1<? super SearchResultParam, Unit> function1, long j, View view) {
        Intrinsics.checkNotNullParameter(entity, "entity");
        Intrinsics.checkNotNullParameter(requestId, "requestId");
        if (!SugGoodsKt.LIZJ(entity)) {
            MV(entity, requestId, i, function1, j);
        } else {
            Br(entity, requestId, i, function1, j);
        }
    }
}
