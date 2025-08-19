package com.ss.android.ugc.aweme.discover.commodity;

import X.AbstractC883080Ydr;
import X.AbstractC897210Z1o;
import X.C0MF9;
import X.C0XH9;
import X.C0YWK;
import X.C0YWN;
import X.C0Z1B;
import X.C0Z27;
import X.C0Z2L;
import X.C0Z53;
import X.C0Z55;
import X.C0Z56;
import X.C0Z67;
import X.C0Z6J;
import X.C0Z8G;
import X.C0Z8N;
import X.C0Z8Z;
import X.C0ZAU;
import X.C0ZB3;
import X.C0ZC8;
import X.C0ZCB;
import X.C0ZD4;
import X.C0ZDH;
import X.C0ZDV;
import X.C0ZDW;
import X.C0ZIJ;
import X.C1020100cXl;
import X.C1162760gFr;
import X.C1163990gHq;
import X.C1164630gIs;
import X.C1164640gIt;
import X.C1165780gKj;
import X.C1166570gM0;
import X.C1168060gOP;
import X.C1168140gOX;
import X.C1169800gRD;
import X.C1169910gRO;
import X.C1170360gS7;
import X.C1170860gSv;
import X.C1170960gT5;
import X.C1171120gTL;
import X.C1175930gb6;
import X.C1176270gbe;
import X.C1178160geh;
import X.C1178580gfN;
import X.C1181120gjT;
import X.C1182980gmT;
import X.C1183050gma;
import X.C1183110gmg;
import X.C1183200gmp;
import X.C1184410gom;
import X.C1186290gro;
import X.C1187770guC;
import X.C1189170gwS;
import X.C1196550h8M;
import X.C1211300hW9;
import X.C1213540hZl;
import X.C1475205jH;
import X.C1894850zIe;
import X.C207600kJ;
import X.C2122508Dc;
import X.C2380391I0c;
import X.C3255017y;
import X.C408801bf;
import X.C592910N7e;
import X.C671202ct;
import X.C782370Ufo;
import X.C819590Vyk;
import X.C860160Xhz;
import X.C873460Y8f;
import X.C884730YgW;
import X.C885150YhC;
import X.C886140Yin;
import X.C886230Yiw;
import X.C888820Yn7;
import X.C890840YqN;
import X.C893000Ytr;
import X.C893480Yud;
import X.C893510Yug;
import X.C898990Z8k;
import X.C899050Z8q;
import X.C899460ZAf;
import X.C899580ZAr;
import X.C900120ZCt;
import X.C900140ZCv;
import X.C900160ZCx;
import X.C900850ZFo;
import X.C900880ZFr;
import X.C900890ZFs;
import X.InterfaceC1168100gOT;
import X.InterfaceC1175480gaN;
import X.InterfaceC1179700ghB;
import X.InterfaceC1182810gmC;
import X.InterfaceC1512505pI;
import Y.ACListenerS34S0200000_21;
import Y.ACListenerS40S0100000_2;
import Y.AObjectS159S0100000_21;
import Y.ASListenerS12S0100000_21;
import Y.ASListenerS16S0100000_26;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.core.util.Pair;
import androidx.core.view.NestedScrollingChild;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.bcm.api.model.BcmParams;
import com.bytedance.android.btm.api.model.PageShowParams;
import com.bytedance.android.btm.api.viewpager.BtmViewPagerUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.ButtonStyle;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.vcloud.vctrace.BuildConfig;
import com.google.android.material.appbar.AppBarLayout;
import com.ss.android.cloudcontrol.library.utils.Worker;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.commercialize.egg.model.EasterEggPageParams;
import com.ss.android.ugc.aweme.commercialize.model.SearchAdInfo;
import com.ss.android.ugc.aweme.common.MobClick;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.common.adapter.BaseAdapter;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.crossplatform.SearchMonitorServiceImplDelegate;
import com.ss.android.ugc.aweme.discover.absettings.FoldP0BugFixAB;
import com.ss.android.ugc.aweme.discover.absettings.SearchFilterUseViewModelAB;
import com.ss.android.ugc.aweme.discover.commodity.SearchBaseCommodityFragment;
import com.ss.android.ugc.aweme.discover.commodity.helper.VideoInfoExtraHelper;
import com.ss.android.ugc.aweme.discover.helper.MusicPlayHelper;
import com.ss.android.ugc.aweme.discover.metrics.SearchResultShowEvent;
import com.ss.android.ugc.aweme.discover.mob.SearchMaskVmParams;
import com.ss.android.ugc.aweme.discover.mob.SearchResultStatistics;
import com.ss.android.ugc.aweme.discover.model.GuideSearchWord;
import com.ss.android.ugc.aweme.discover.model.GuideSearchWordsExtra;
import com.ss.android.ugc.aweme.discover.model.ISearchBusinessModel;
import com.ss.android.ugc.aweme.discover.model.PopWindowViewModel;
import com.ss.android.ugc.aweme.discover.model.QueryCorrectInfo;
import com.ss.android.ugc.aweme.discover.model.SearchHistory;
import com.ss.android.ugc.aweme.discover.model.SearchHistoryManager;
import com.ss.android.ugc.aweme.discover.model.SearchIntermediateViewModel;
import com.ss.android.ugc.aweme.discover.model.SearchNilInfo;
import com.ss.android.ugc.aweme.discover.model.SearchPreventSuicide;
import com.ss.android.ugc.aweme.discover.model.SearchRequestStateViewModel;
import com.ss.android.ugc.aweme.discover.model.SearchStateViewModel;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.GlobalDoodleConfig;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.PoiClassFilterOptionStruct;
import com.ss.android.ugc.aweme.discover.model.suggest.SuggestViewModel;
import com.ss.android.ugc.aweme.discover.ui.SearchBaseFragment;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.goods.card.GuideSearchData;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.mob.SearchNewShowExperiment;
import com.ss.android.ugc.aweme.discover.viewmodel.SearchTagMobViewModel;
import com.ss.android.ugc.aweme.feed.experiment.SearchChunk2MsgRecordExperiment;
import com.ss.android.ugc.aweme.framework.ITabFeed;
import com.ss.android.ugc.aweme.framework.tab.TabFeedModel;
import com.ss.android.ugc.aweme.gold.newgold.SearchRefactorGoldHelper;
import com.ss.android.ugc.aweme.helper.ambient.ScrollHeadBgHelper;
import com.ss.android.ugc.aweme.helper.ambient.appbar.CorrectViewAmbientHelper;
import com.ss.android.ugc.aweme.keyword.ISearchKeywordContract$IKeywordPresenter;
import com.ss.android.ugc.aweme.legou.biz.api.ILegouMallBizApi;
import com.ss.android.ugc.aweme.legou.biz.api.goldbooster.ILegouGoldBoosterBizService;
import com.ss.android.ugc.aweme.search.chunk.InterruptibleDrawingRecyclerView;
import com.ss.android.ugc.aweme.search.components.filter.FilterBoard;
import com.ss.android.ugc.aweme.search.components.filter.FilterViewModel;
import com.ss.android.ugc.aweme.search.filter.FilterOption;
import com.ss.android.ugc.aweme.search.helper.SearchWordTypeManager;
import com.ss.android.ugc.aweme.search.mob.ISearchCommonMobParamProvider;
import com.ss.android.ugc.aweme.search.mob.ISearchResultSessionFinishMobEvent;
import com.ss.android.ugc.aweme.search.mob.SearchCommonMobParam;
import com.ss.android.ugc.aweme.search.mob.SearchDurationMobEvent;
import com.ss.android.ugc.aweme.search.mob.SearchResultSessionFinishMobEvent;
import com.ss.android.ugc.aweme.search.model.FilterSettingsModel;
import com.ss.android.ugc.aweme.search.model.GlobalDoodleViewModel;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.aweme.search.model.commodity.CommodityResultParam;
import com.ss.android.ugc.aweme.search.monitor.SearchFluencyMonitor;
import com.ss.android.ugc.aweme.search.performance.JatoSearchTool;
import com.ss.android.ugc.aweme.search.performance.JatoTrigger;
import com.ss.android.ugc.aweme.search.smart.api.IFeatureCenter;
import com.ss.android.ugc.aweme.search.smart.api.ISearchFeatureCenterManager;
import com.ss.android.ugc.aweme.search.smart.common.SearchSmartServiceImpl;
import com.ss.android.ugc.aweme.search.tasks.When;
import com.ss.android.ugc.aweme.search.utils.FeelGoodEntranceParams;
import com.ss.android.ugc.aweme.search.utils.ISearchFeelGoodUtils;
import com.ss.android.ugc.aweme.search.utils.SearchInternal;
import com.ss.android.ugc.aweme.search.utils.SearchMixCorrectTools;
import com.ss.android.ugc.aweme.search.vm.SearchUpdateDynamicTabViewModel;
import com.ss.android.ugc.aweme.settings.SearchCommodityTabRequestRollBackSettings;
import com.ss.android.ugc.aweme.settings.SearchTabJumpKeywordFixConfig;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.FpsMonitorFactory;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS494S0200000_21;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes15.dex */
public abstract class SearchBaseCommodityFragment<D> extends SearchBaseFragment implements InterfaceC1512505pI, C0XH9<D>, C0Z56, InterfaceC1179700ghB, ITabFeed, InterfaceC1175480gaN, C0Z53, C0YWK {
    public static final /* synthetic */ int C1 = 0;
    public C893510Yug A;
    public FrameLayout B;
    public int C;
    public boolean D;
    public MusicPlayHelper H0;
    public AppBarLayout K;
    public ViewStub L;
    public boolean L0;
    public ViewGroup N;

    /* renamed from: O, reason: collision with root package name */
    public TabFeedModel f9348O;
    public C1164630gIs P0;
    public LinearLayout Q;
    public C0ZB3 R;
    public BaseAdapter<D> S;
    public C1020100cXl T;
    public CorrectViewAmbientHelper V0;
    public QueryCorrectInfo W;

    /* renamed from: X, reason: collision with root package name */
    public SearchNilInfo f9349X;

    /* renamed from: Y, reason: collision with root package name */
    public long f9350Y;
    public boolean Z;
    public C1166570gM0 g1;
    public RecyclerView p;
    public SuggestViewModel p1;
    public DmtStatusView q;
    public ViewGroup r;
    public View s;

    /* renamed from: t, reason: collision with root package name */
    public View f9351t;
    public C0Z55<?> u;
    public SearchUpdateDynamicTabViewModel u1;
    public boolean v;
    public boolean v1;
    public int w;
    public FrameLayout x;
    public C1213540hZl z;
    public final C1183050gma o = new C1183050gma(hashCode());
    public boolean y = true;
    public final Lazy E = C408801bf.LIZ(new ALambdaS852S0100000_21((SearchBaseCommodityFragment) this, 185));
    public final Lazy F = C408801bf.LIZ(new ALambdaS852S0100000_21((SearchBaseCommodityFragment) this, 189));
    public final Lazy G = C408801bf.LIZ(new ALambdaS852S0100000_21((SearchBaseCommodityFragment) this, 188));
    public final Lazy H = C408801bf.LIZ(new ALambdaS852S0100000_21((SearchBaseCommodityFragment) this, BuildConfig.VERSION_CODE));
    public final Lazy I = C408801bf.LIZ(new ALambdaS852S0100000_21((SearchBaseCommodityFragment) this, 186));

    /* renamed from: J, reason: collision with root package name */
    public final Lazy f9347J = C408801bf.LIZ(new ALambdaS852S0100000_21((SearchBaseCommodityFragment) this, 192));
    public final Lazy M = C408801bf.LIZ(new ALambdaS852S0100000_21((SearchBaseCommodityFragment) this, 187));
    public String P = "";
    public boolean U = true;
    public boolean V = true;
    public final boolean b1 = C0Z8Z.LIZ();
    public final Lazy x1 = C408801bf.LIZ(new ALambdaS852S0100000_21((SearchBaseCommodityFragment) this, 191));
    public final Lazy y1 = C408801bf.LIZ(new ALambdaS852S0100000_21((SearchBaseCommodityFragment) this, 184));

    @Override // X.InterfaceC1176160gbT
    public final void Cy() {
    }

    public void HV() {
    }

    public boolean IV() {
        return false;
    }

    public abstract int JV();

    @Override // X.C0Z56
    public final /* synthetic */ void LLILZIL(String str) {
    }

    @Override // X.C0Z56
    public final /* synthetic */ void Nc() {
    }

    public float SV() {
        return 8.0f;
    }

    @Override // X.InterfaceC1176160gbT
    public final void ae() {
    }

    @Override // X.C0Z56
    public final void c9() {
    }

    @Override // X.C0Z56
    public final /* synthetic */ void cA() {
    }

    @Override // X.C0Z53
    public String cx() {
        return "";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.SearchBaseFragment, X.InterfaceC897950Z4k
    public final void d3() {
        this.U = true;
    }

    @Override // X.C0Z53
    public final LifecycleOwner getLifecycleOwner() {
        return this;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.SearchBaseFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/discover/commodity/SearchBaseCommodityFragment";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.SearchBaseFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "SearchBaseCommodityFragment";
    }

    public boolean hW() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.SearchBaseFragment, X.InterfaceC897950Z4k
    public final void ik() {
        this.y = false;
    }

    public abstract void initAdapter();

    public abstract void initPresenter();

    @Override // com.ss.android.ugc.aweme.framework.ITabFeed
    public boolean mD() {
        return false;
    }

    public void mW() {
    }

    @Override // com.ss.android.ugc.aweme.framework.ITabFeed
    public final void n() {
    }

    @Override // X.C0XH9
    public void onLoadLatestResult(List<? extends D> list, boolean z) {
        Intrinsics.checkNotNullParameter(list, "list");
    }

    @Override // X.C0Z56
    public boolean u(GuideSearchData guideSearchData) {
        return false;
    }

    public abstract void wW();

    @Override // X.C0Z56
    @Deprecated(message = "老筛选")
    public void x() {
    }

    @Override // X.C0Z56
    public final /* synthetic */ void xF() {
    }

    @Override // com.ss.android.ugc.aweme.framework.ITabFeed
    public final TabFeedModel Ig() {
        return this.f9348O;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.SearchBaseFragment, X.InterfaceC897950Z4k, X.C0Z56
    public final SearchResultParam LJJ() {
        return this.d;
    }

    public InterfaceC1182810gmC VV() {
        return C1183200gmp.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.SearchBaseFragment, X.InterfaceC897950Z4k
    public final int getPageIndex() {
        return this.w;
    }

    @Override // X.C0XH9
    public final void showLoadLatestLoading() {
        fW();
    }

    @Override // X.InterfaceC1176160gbT
    public void LJJJJI() {
        C1196550h8M.a.LIZIZ(this);
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.SearchBaseFragment, X.InterfaceC897950Z4k
    public final void LLLLLL() {
        C1196550h8M.a.LIZ(this);
    }

    @Override // X.InterfaceC1512505pI
    public final void loadMore() {
        kW(null);
    }

    @Override // X.C0Z56
    public final ISearchKeywordContract$IKeywordPresenter p() {
        return AV();
    }

    public final AppBarLayout NV() {
        AppBarLayout appBarLayout = this.K;
        if (appBarLayout != null) {
            return appBarLayout;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mAppBarLayout");
        return null;
    }

    public final View OV() {
        Object value = this.M.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (View) value;
    }

    public final C0Z55<?> PV() {
        C0Z55<?> c0z55 = this.u;
        if (c0z55 != null) {
            return c0z55;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mPresenter");
        return null;
    }

    public final BaseAdapter<D> RV() {
        BaseAdapter<D> baseAdapter = this.S;
        if (baseAdapter != null) {
            return baseAdapter;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mSearchAdapter");
        return null;
    }

    public final C1178160geh TV() {
        return (C1178160geh) this.G.getValue();
    }

    public final C900880ZFr UV() {
        return (C900880ZFr) this.F.getValue();
    }

    public void clearData() {
        C1181120gjT.LIZLLL("SearchNotifyLog", "clean data");
        RV().setData(null);
    }

    public RecyclerView.LayoutManager getLayoutManager() {
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getActivity());
        linearLayoutManager.setOrientation(1);
        return linearLayoutManager;
    }

    public final RecyclerView getMRecyclerView() {
        RecyclerView recyclerView = this.p;
        if (recyclerView != null) {
            return recyclerView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mRecyclerView");
        return null;
    }

    public final DmtStatusView getMStatusView() {
        DmtStatusView dmtStatusView = this.q;
        if (dmtStatusView != null) {
            return dmtStatusView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mStatusView");
        return null;
    }

    @Override // X.C0Z53
    public final void lt() {
        C1196550h8M c1196550h8M = C1196550h8M.a;
        c1196550h8M.LJFF(this, true);
        FrameLayout frameLayout = this.x;
        if (frameLayout != null) {
            ISearchFeelGoodUtils.DefaultImpls.removeFeelGoodEntrance$default(c1196550h8M, frameLayout, null, 2, null);
        }
    }

    @Override // X.C0Z56
    public final void RD() {
        String str;
        C0ZCB c0zcb;
        TabFeedModel tabFeedModel = this.f9348O;
        if (tabFeedModel != null && (str = tabFeedModel.tabType) != null && (c0zcb = (C0ZCB) this.f9347J.getValue()) != null) {
            c0zcb.Zk1(str, false);
        }
    }

    public final List<TabFeedModel> WV() {
        FragmentActivity activity = getActivity();
        if ((activity instanceof FragmentActivity) && activity != null) {
            return C1163990gHq.LIZ(activity).m9();
        }
        return C1170360gS7.LIZJ();
    }

    public void XV() {
        FilterBoard filterBoard;
        FilterViewModel filterViewModelLIZIZ = C1187770guC.LIZIZ(this);
        View view = getView();
        if (view != null) {
            filterBoard = (FilterBoard) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.inm);
        } else {
            filterBoard = null;
        }
        filterViewModelLIZIZ.g = filterBoard;
    }

    public void dW() {
        zW(((C0ZAU) this.x1.getValue()).LIZ());
        pW(this);
        C0Z2L.LJIIIIZZ(o2());
    }

    public final String getSearchEnterFrom() {
        String enterSearchFrom;
        SearchEnterParam searchEnterParam = C1168140gOX.LJIJI(getActivity()).a;
        if (searchEnterParam == null || TextUtils.isEmpty(searchEnterParam.getEnterSearchFrom()) || (enterSearchFrom = searchEnterParam.getEnterSearchFrom()) == null) {
            return "";
        }
        return enterSearchFrom;
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        if (C3255017y.LIZ && this.u != null) {
            PV().unBindView();
        }
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public void onPause() {
        C0Z8N c0z8n;
        super.onPause();
        C1213540hZl c1213540hZl = this.z;
        if (c1213540hZl != null) {
            c1213540hZl.cl1();
        }
        Object layoutManager = getMRecyclerView().getLayoutManager();
        if ((layoutManager instanceof C0Z8N) && (c0z8n = (C0Z8N) layoutManager) != null) {
            C0Z8G.LIZ.LJIILJJIL(c0z8n);
        }
    }

    public void scrollToTop() {
        RecyclerView mRecyclerView = getMRecyclerView();
        if (mRecyclerView != null) {
            mRecyclerView.scrollToPosition(0);
        }
        TimonTransmit.android_view_View_postDelayed(NV(), new Runnable(this) { // from class: X.0ZD0
            public CallbackRunnable _d_p;
            public final /* synthetic */ SearchBaseCommodityFragment<D> a;

            {
                this.a = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                if (this.a.isViewValid()) {
                    this.a.NV().setExpanded(true);
                }
            }
        }, 400L);
    }

    @Override // X.C0XH9
    public final void showLoading() {
        boolean z = C0Z27.LIZ;
        if (C0Z27.LIZ) {
            TransmitHandler transmitHandler = new TransmitHandler();
            QmiHandler.setName2(transmitHandler, "SearchBaseCommodityFragment_showLoading");
            transmitHandler.post(new Runnable(this) { // from class: X.0ZD3
                public CallbackRunnable _d_p;
                public final /* synthetic */ SearchBaseCommodityFragment<D> a;

                {
                    this.a = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    if (this.a.getActivity() != null) {
                        this.a.fW();
                    }
                }
            });
            return;
        }
        fW();
    }

    public void KV() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "SearchBaseCommodityFragment_searchDurationEndWarp");
        transmitHandler.post(new Runnable(this) { // from class: X.0Z3d
            public CallbackRunnable _d_p;
            public final /* synthetic */ SearchBaseCommodityFragment<Object> a;

            {
                this.a = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                String str;
                SearchCommonMobParam searchCommonMobParamLIZ;
                SearchBaseCommodityFragment<Object> searchBaseCommodityFragment = this.a;
                searchBaseCommodityFragment.getClass();
                long jCurrentTimeMillis = System.currentTimeMillis() - searchBaseCommodityFragment.f9350Y;
                if (jCurrentTimeMillis > 0 && jCurrentTimeMillis <= 15000) {
                    String strO2 = searchBaseCommodityFragment.o2();
                    ISearchCommonMobParamProvider iSearchCommonMobParamProviderLIZ = C1178580gfN.LIZ.LIZ();
                    if (iSearchCommonMobParamProviderLIZ == null || (searchCommonMobParamLIZ = iSearchCommonMobParamProviderLIZ.LIZ()) == null || (str = searchCommonMobParamLIZ.LIZ) == null) {
                        str = "";
                    }
                    SearchDurationMobEvent searchDurationMobEvent = new SearchDurationMobEvent();
                    searchDurationMobEvent.LJJIJIIJI("search_result");
                    searchDurationMobEvent.LJJJLZIJ(searchBaseCommodityFragment.h);
                    searchDurationMobEvent.LJJZ(searchBaseCommodityFragment.zV());
                    searchDurationMobEvent.LJJI("duration", String.valueOf(jCurrentTimeMillis));
                    searchDurationMobEvent.LJLIIIL(strO2);
                    searchDurationMobEvent.LJJLL(str);
                    searchDurationMobEvent.LJJLIIIJL(C1972707hK.LIZ.LIZIZ(str));
                    searchDurationMobEvent.post();
                }
            }
        });
        RD();
        this.L0 = false;
        TransmitHandler transmitHandler2 = new TransmitHandler();
        QmiHandler.setName2(transmitHandler2, "SearchBaseCommodityFragment_finishRefresh");
        transmitHandler2.postDelayed(new Runnable(this) { // from class: X.0ZD5
            public CallbackRunnable _d_p;
            public final /* synthetic */ SearchBaseCommodityFragment<D> a;

            {
                this.a = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                if (this.a.isViewValid()) {
                    this.a.yW(false);
                }
            }
        }, 500L);
    }

    public final int MV() {
        if ((Intrinsics.areEqual(this.g, "hot_search_section_search") || Intrinsics.areEqual(this.g, "default_search_keyword")) && TextUtils.equals(this.e, zV())) {
            return 1;
        }
        return 0;
    }

    public void fW() {
        DmtStatusView mStatusView;
        if (this.p != null && getMRecyclerView().getChildCount() > 0) {
            yW(true);
        } else {
            if (this.q == null || (mStatusView = getMStatusView()) == null) {
                return;
            }
            mStatusView.showLoading();
        }
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        View view = getView();
        if (view != null) {
            C1184410gom.LIZJ(view);
        }
        super.onDestroyView();
        C1183110gmg.LIZ.LIZ(2, this.d);
        EventBusWrapper.unregister(this);
        C1213540hZl c1213540hZl = this.z;
        if (c1213540hZl != null) {
            c1213540hZl.gl1();
        }
        C1182980gmT c1182980gmT = C1182980gmT.LIZ;
        C1182980gmT.LIZ(this.o);
        if (!C3255017y.LIZ && this.u != null) {
            PV().unBindView();
        }
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public void onResume() {
        C0Z8N c0z8n;
        super.onResume();
        getMRecyclerView();
        SystemClock.uptimeMillis();
        this.v1 = false;
        C1213540hZl c1213540hZl = this.z;
        if (c1213540hZl != null) {
            c1213540hZl.el1();
        }
        vW(-1, getView());
        Object layoutManager = getMRecyclerView().getLayoutManager();
        if ((layoutManager instanceof C0Z8N) && (c0z8n = (C0Z8N) layoutManager) != null) {
            C0Z8G.LIZ.LJIILIIL(c0z8n);
        }
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.0G80] */
    @Override // X.C0XH9
    public void showLoadEmpty() {
        ISearchBusinessModel iSearchBusinessModel;
        if (PV().getModel() != null) {
            C0ZAU c0zau = (C0ZAU) this.x1.getValue();
            Object data = PV().getModel().getData();
            if (data instanceof ISearchBusinessModel) {
                iSearchBusinessModel = (ISearchBusinessModel) data;
            } else {
                iSearchBusinessModel = null;
            }
            DmtDefaultStatus dmtDefaultStatusLIZIZ = C0ZAU.LIZIZ(c0zau, iSearchBusinessModel, null, 2);
            if (dmtDefaultStatusLIZIZ != null) {
                zW(dmtDefaultStatusLIZIZ);
                return;
            }
        }
        dW();
        pW(this);
    }

    @Override // X.C0XH9
    public void showLoadMoreLoading() {
        if (!isViewValid()) {
            return;
        }
        RV().showLoadMoreLoading();
        if (OV().getVisibility() == 0) {
            OV().setVisibility(8);
        }
    }

    public boolean CW() {
        if (AV() != null) {
            String editText = AV().getEditText();
            C899580ZAr keyword = AV().getKeyword();
            if (keyword != null && !TextUtils.equals(editText, keyword.LIZ)) {
                SearchEnterParam searchEnterParam = null;
                AV().LIZ(new C899580ZAr(editText, "", null, 4));
                SearchResultParam searchResultParam = this.c;
                if (searchResultParam != null) {
                    Intrinsics.checkNotNull(searchResultParam);
                    searchEnterParam = searchResultParam.getSearchEnterParam();
                }
                SearchHistoryManager.LJ(searchEnterParam).LJI(new SearchHistory(editText, 0));
                final SearchResultParam searchResultParam2 = new SearchResultParam();
                searchResultParam2.setSearchFrom("related_search_keywords");
                searchResultParam2.setKeyword(editText);
                View view = getView();
                if (view != null) {
                    TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0Ygi
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            SearchResultParam searchResultParam3 = searchResultParam2;
                            Intrinsics.checkNotNull(searchResultParam3);
                            EventBusWrapper.post(new C884830Ygg(searchResultParam3));
                        }
                    });
                    return true;
                }
                return true;
            }
        }
        return false;
    }

    public void YV() {
        Context context;
        if (this.R != null || getContext() == null) {
            return;
        }
        Context context2 = getContext();
        Intrinsics.checkNotNull(context2);
        this.R = new C0ZB3(context2);
        if (this.w == C1165780gKj.LIZIZ && (context = getContext()) != null) {
            this.V0 = new CorrectViewAmbientHelper(context, this.R);
            Context context3 = getContext();
            Intrinsics.checkNotNull(context3, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            ScrollHeadBgHelper scrollHeadBgHelper = C0ZIJ.LIZIZ((FragmentActivity) context3).e;
            if (scrollHeadBgHelper != null) {
                scrollHeadBgHelper.l = this.V0;
            }
        }
        LinearLayout linearLayout = this.Q;
        if (linearLayout != null) {
            C0ZB3 c0zb3 = this.R;
            Intrinsics.checkNotNull(c0zb3);
            linearLayout.addView(c0zb3, 0);
        }
        C0ZB3 c0zb32 = this.R;
        if (c0zb32 != null) {
            c0zb32.setVisibility(8);
        }
    }

    public void gW() {
        if (EV()) {
            return;
        }
        E(null);
        if (RV().isShowFooter()) {
            RV().setShowFooter(false);
            RV().notifyDataSetChanged();
        }
        C1181120gjT.LIZLLL("SearchNotifyLog", "clean data , method : invokeShowNetWorkError ");
        clearData();
        DmtStatusView mStatusView = getMStatusView();
        if (mStatusView != null) {
            mStatusView.showError();
        }
        if (this.f != C1165780gKj.LIZIZ) {
            DmtToast.makeNegativeToast(getActivity(), R.string.network_unavailable).show();
        }
    }

    public void initViewModel() {
        NextLiveData<Boolean> nextLiveDataYk1;
        FragmentActivity activity = getActivity();
        if (activity != null) {
            this.P0 = (C1164630gIs) ViewModelProviders.of(activity).get(C1164630gIs.class);
            this.H0 = (MusicPlayHelper) ViewModelProviders.of(activity).get(MusicPlayHelper.class);
            SearchRequestStateViewModel.Companion.getClass();
            SearchRequestStateViewModel.Companion.LIZ(activity);
            this.A = C893480Yud.LIZ(activity);
            PopWindowViewModel popWindowViewModel = (PopWindowViewModel) ViewModelProviders.of(activity).get(PopWindowViewModel.class);
            if (popWindowViewModel != null && (nextLiveDataYk1 = popWindowViewModel.Yk1()) != null) {
                nextLiveDataYk1.observe(activity, new AObjectS159S0100000_21(this, 137));
            }
            this.p1 = (SuggestViewModel) ViewModelProviders.of(activity).get(SuggestViewModel.class);
            if (C898990Z8k.LIZ) {
                this.u1 = (SearchUpdateDynamicTabViewModel) ViewModelProviders.of(activity).get(SearchUpdateDynamicTabViewModel.class);
            }
        }
        this.z = (C1213540hZl) ViewModelProviders.of(this).get(C1213540hZl.class);
    }

    @Override // X.C0Z56
    public final void E0(SearchNilInfo searchNilInfo) {
        this.f9349X = searchNilInfo;
    }

    @Override // X.C0Z56
    public final void Mi(SearchPreventSuicide searchPreventSuicide) {
        if (searchPreventSuicide != null) {
            EventBusWrapper.post(searchPreventSuicide);
        }
    }

    @Override // com.ss.android.ugc.aweme.framework.ITabFeed
    public final void z5(TabFeedModel tabFeedModel) {
        Intrinsics.checkNotNullParameter(tabFeedModel, "tabFeedModel");
        this.f9348O = tabFeedModel;
    }

    @Subscribe
    public final void onShowLoadingEvent(C873460Y8f event) {
        Intrinsics.checkNotNullParameter(event, "event");
        yW(event.LIZ);
    }

    @Override // X.C0XH9
    public final void showLoadLatestError(Exception e) {
        Intrinsics.checkNotNullParameter(e, "e");
        eW(e);
    }

    @Override // X.C0Z53
    public final void K5(FeelGoodEntranceParams params) {
        FrameLayout frameLayout;
        Intrinsics.checkNotNullParameter(params, "params");
        if (getActivity() != null && (frameLayout = this.x) != null) {
            ISearchFeelGoodUtils.DefaultImpls.showFeelGoodView$default(C1196550h8M.a, this, frameLayout, params, null, null, 24, null);
        }
    }

    public void aW(boolean z) {
        KV();
        if (!z) {
            RV().LLLLLLLLLL();
        } else {
            RV().resetLoadMoreState();
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.SearchBaseFragment, X.InterfaceC897950Z4k
    public final void setPageIndex(int i) {
        T t2;
        if (this.u != null && (t2 = PV().mModel) != 0) {
            ((AbstractC897210Z1o) t2).j = i;
        }
        this.w = i;
    }

    @Override // X.C0XH9
    public void showLoadError(Exception e) {
        Intrinsics.checkNotNullParameter(e, "e");
        if (!isViewValid()) {
            return;
        }
        eW(e);
        pW(this);
    }

    public static void pW(final SearchBaseCommodityFragment searchBaseCommodityFragment) {
        C0Z67 c0z67;
        searchBaseCommodityFragment.getClass();
        final long jCurrentTimeMillis = System.currentTimeMillis();
        NestedScrollingChild mRecyclerView = searchBaseCommodityFragment.getMRecyclerView();
        if ((mRecyclerView instanceof C0Z67) && (c0z67 = (C0Z67) mRecyclerView) != null) {
            c0z67.LJIILLIIL(jCurrentTimeMillis);
        }
        Runnable runnable = new Runnable(searchBaseCommodityFragment) { // from class: X.0ZCA
            public CallbackRunnable _d_p;
            public final /* synthetic */ SearchBaseCommodityFragment<Object> a;

            {
                this.a = searchBaseCommodityFragment;
            }

            @Override // java.lang.Runnable
            public final void run() {
                String str;
                SearchFluencyMonitor searchFluencyMonitorLIZ;
                C0Z67 c0z672;
                View view = this.a.getView();
                if (view != null) {
                    final SearchBaseCommodityFragment<Object> searchBaseCommodityFragment2 = this.a;
                    TimonTransmit.android_view_View_postDelayed(view, new Runnable() { // from class: X.0Z3e
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            C0Z2L.LJIIIZ(searchBaseCommodityFragment2.o2());
                        }
                    }, 100L);
                }
                C1182980gmT c1182980gmT = C1182980gmT.LIZ;
                SearchResultShowEvent searchResultShowEventLJIIIIZZ = C1182980gmT.LJIIIIZZ(this.a.d);
                SearchBaseCommodityFragment<Object> searchBaseCommodityFragment3 = this.a;
                long j = jCurrentTimeMillis;
                NestedScrollingChild mRecyclerView2 = searchBaseCommodityFragment3.getMRecyclerView();
                C1183010gmW c1183010gmWLJI = null;
                if ((mRecyclerView2 instanceof C0Z67) && (c0z672 = (C0Z67) mRecyclerView2) != null) {
                    c1183010gmWLJI = c0z672.LJI(j);
                }
                searchResultShowEventLJIIIIZZ.LJLILLLLZI = c1183010gmWLJI;
                C1182980gmT.LIZIZ(this.a.o);
                this.a.RD();
                this.a.mW();
                FragmentActivity activity = this.a.getActivity();
                if (activity != null) {
                    C0Z6J.LIZ(activity).Yk1();
                }
                C1213540hZl c1213540hZl = this.a.z;
                if (c1213540hZl != null) {
                    c1213540hZl.fl1();
                }
                if (activity != null && (searchFluencyMonitorLIZ = C890840YqN.LIZ(this.a)) != null) {
                    searchFluencyMonitorLIZ.el1();
                }
                C1169800gRD c1169800gRDLIZ = C1169910gRO.LIZ(activity);
                When when = When.SEARCH_RESULT_PAGE_REFRESH_FINISH;
                TabFeedModel tabFeedModel = this.a.f9348O;
                if (tabFeedModel == null || (str = tabFeedModel.tabType) == null) {
                    str = "";
                }
                c1169800gRDLIZ.LIZJ(when, new C0ZC8(str));
                JatoSearchTool.LIZIZ(8, 16, 1);
                if (((Boolean) SearchChunk2MsgRecordExperiment.LIZ.getValue()).booleanValue()) {
                    C1HCZ.LIZIZ();
                }
            }
        };
        View view = searchBaseCommodityFragment.getView();
        if (view != null) {
            TimonTransmit.android_view_View_post(view, runnable);
        }
    }

    @Override // X.C0Z56
    public final void LLJJJIL(SearchAdInfo searchAdInfo) {
        if (searchAdInfo != null && searchAdInfo.getEasterEggInfo() != null) {
            wW();
            EasterEggPageParams easterEggPageParams = new EasterEggPageParams();
            easterEggPageParams.setEasterEggInfo(searchAdInfo.getEasterEggInfo());
            easterEggPageParams.setKeyWords(zV());
            easterEggPageParams.setEnterFrom(this.j);
            easterEggPageParams.setEnterMethod(this.h);
            SearchInternal.LJ(getActivity(), easterEggPageParams);
        }
    }

    public void cW(boolean z) {
        KV();
        RV().setShowFooter(true);
        if (!z) {
            RV().LLLLLLLLLL();
        } else {
            RV().resetLoadMoreState();
        }
        DmtStatusView mStatusView = getMStatusView();
        if (mStatusView != null) {
            mStatusView.reset();
        }
    }

    public final void eW(Exception e) {
        Intrinsics.checkNotNullParameter(e, "e");
        DmtDefaultStatus dmtDefaultStatusLIZIZ = C0ZAU.LIZIZ((C0ZAU) this.x1.getValue(), null, e, 1);
        if (dmtDefaultStatusLIZIZ != null) {
            zW(dmtDefaultStatusLIZIZ);
            C0Z2L.LJIIIIZZ(o2());
        } else {
            C819590Vyk.LJ(getContext(), e);
            dW();
        }
    }

    @Override // com.ss.android.ugc.aweme.framework.ITabFeed, com.ss.android.ugc.aweme.search.smart.api.ITabFeatureCenterProvider
    public final IFeatureCenter getTabFeatureCenter(String tabType) {
        Intrinsics.checkNotNullParameter(tabType, "tabType");
        FragmentActivity activity = getActivity();
        if (activity != null) {
            ISearchFeatureCenterManager searchFeatureCenterManager = SearchSmartServiceImpl.LIZ().getSearchFeatureCenterManager(activity);
            if (searchFeatureCenterManager != null) {
                return searchFeatureCenterManager.getFeatureCenter(tabType);
            }
            return null;
        }
        return ITabFeed.DefaultImpls.getTabFeatureCenter(this, tabType);
    }

    @Subscribe
    public void onSearchAfterLogin(C1475205jH searchAfterLoginEvent) throws JSONException {
        Intrinsics.checkNotNullParameter(searchAfterLoginEvent, "searchAfterLoginEvent");
        DmtStatusView mStatusView = getMStatusView();
        if (mStatusView != null) {
            searchAfterLoginEvent.getClass();
            if (isViewValid()) {
                if (mStatusView.isShowingError() || mStatusView.isShowingError2() || mStatusView.isShowingError3()) {
                    mStatusView.reset();
                    this.U = true;
                    AW(false, false);
                }
            }
        }
    }

    public void rW(int i) {
        PV().sendRequest(1, Integer.valueOf(i), Integer.valueOf(this.f9484m));
    }

    @Override // X.C0XH9
    public final void showLoadMoreError(Exception e) {
        Intrinsics.checkNotNullParameter(e, "e");
        if (!isViewValid()) {
            return;
        }
        KV();
        RV().showLoadMoreError();
        C1170960gT5.LIZIZ("result", o2(), e);
        C1183110gmg.LIZ.LIZ(1, this.d);
    }

    public final boolean BW(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        Pair<Integer, Integer> pairLIZIZ = C0MF9.LIZIZ(recyclerView);
        Integer num = pairLIZIZ.first;
        if (num != null && pairLIZIZ.second != null) {
            Integer num2 = num;
            if (num2 == null || num2.intValue() != -1) {
                Integer num3 = pairLIZIZ.second;
                if (num3 == null || num3.intValue() != -1) {
                    Integer num4 = pairLIZIZ.first;
                    Intrinsics.checkNotNull(num4);
                    int iIntValue = num4.intValue();
                    Integer num5 = pairLIZIZ.second;
                    Intrinsics.checkNotNull(num5);
                    int iIntValue2 = num5.intValue();
                    if (iIntValue <= iIntValue2 && iIntValue >= 0) {
                        try {
                            if (iIntValue2 <= RV().getData().size()) {
                                SearchResultStatistics.INSTANCE.addShownList(RV().getData().subList(iIntValue, iIntValue2));
                                return true;
                            }
                            return true;
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.com5.sea165", "oitsho7", "java/lang/Exception", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                            return true;
                        }
                    }
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    @Override // X.C0Z56
    public void E(QueryCorrectInfo queryCorrectInfo) {
        if (!isViewValid()) {
            return;
        }
        this.W = queryCorrectInfo;
        if (queryCorrectInfo == null) {
            CorrectViewAmbientHelper correctViewAmbientHelper = this.V0;
            if (correctViewAmbientHelper != null) {
                correctViewAmbientHelper.LIZJ();
            }
            C0ZB3 c0zb3 = this.R;
            if (c0zb3 != null) {
                c0zb3.setVisibility(8);
            }
        } else if (this.R == null) {
            YV();
        }
        GV(queryCorrectInfo);
        if (queryCorrectInfo != null && queryCorrectInfo.getCorrectedLevel() == 2) {
            ISearchKeywordContract$IKeywordPresenter iSearchKeywordContract$IKeywordPresenterAV = AV();
            String strZV = zV();
            String correctedKeyword = queryCorrectInfo.getCorrectedKeyword();
            if (correctedKeyword == null) {
                correctedKeyword = "";
            }
            iSearchKeywordContract$IKeywordPresenterAV.LIZ(new C899580ZAr(strZV, correctedKeyword, null, 4));
        }
    }

    public void El(ISearchBusinessModel iSearchBusinessModel) {
        int iHashCode;
        String strZV;
        String str;
        SearchResultParam searchResultParam;
        C1178580gfN c1178580gfN = C1178580gfN.LIZ;
        FragmentActivity activity = getActivity();
        int iHashCode2 = 0;
        if (activity != null) {
            iHashCode = activity.hashCode();
        } else {
            iHashCode = 0;
        }
        ISearchCommonMobParamProvider iSearchCommonMobParamProviderLIZIZ = c1178580gfN.LIZIZ(iHashCode);
        ISearchCommonMobParamProvider iSearchCommonMobParamProvider = iSearchCommonMobParamProviderLIZIZ;
        if (iSearchCommonMobParamProviderLIZIZ == null) {
            C1189170gwS c1189170gwS = new C1189170gwS();
            c1189170gwS.LIZLLL = this.w;
            FragmentActivity activity2 = getActivity();
            if (activity2 != null) {
                iHashCode2 = activity2.hashCode();
            }
            c1178580gfN.LIZLLL(iHashCode2, c1189170gwS);
            iSearchCommonMobParamProvider = c1189170gwS;
        }
        int i = this.w;
        SearchCommonMobParam searchCommonMobParam = new SearchCommonMobParam();
        String strLIZIZ = C1164640gIt.LIZIZ(iSearchBusinessModel);
        String str2 = "";
        if (strLIZIZ == null) {
            strLIZIZ = "";
        }
        searchCommonMobParam.LIZ = strLIZIZ;
        if (!SearchNewShowExperiment.LIZIZ ? (strZV = zV()) == null : !((searchResultParam = this.d) != null && (strZV = searchResultParam.getKeyword()) != null)) {
            strZV = "";
        }
        searchCommonMobParam.LIZIZ = strZV;
        C0ZDW c0zdw = (C0ZDW) this.H.getValue();
        if (c0zdw != null && (str = c0zdw.b) != null) {
            str2 = str;
        }
        searchCommonMobParam.LIZLLL = str2;
        iSearchCommonMobParamProvider.LIZLLL(i, searchCommonMobParam);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void GV(com.ss.android.ugc.aweme.discover.model.QueryCorrectInfo r9) {
        /*
            r8 = this;
            com.ss.android.ugc.aweme.helper.ambient.appbar.CorrectViewAmbientHelper r0 = r8.V0
            if (r0 == 0) goto L7
            r0.LIZJ()
        L7:
            androidx.fragment.app.FragmentActivity r2 = r8.getActivity()
            boolean r0 = r2 instanceof androidx.fragment.app.FragmentActivity
            r1 = 0
            r3 = r9
            if (r0 == 0) goto L21
            if (r2 == 0) goto L21
            com.ss.android.ugc.aweme.helper.ambient.ScrollBackgroundManager r0 = X.C0ZIJ.LIZIZ(r2)
            X.0gdh r0 = r0.al1()
            if (r0 != 0) goto L59
            boolean r0 = X.C0Z8X.LIZ(r1)
        L21:
            if (r3 == 0) goto L60
            com.ss.android.ugc.aweme.helper.ambient.appbar.CorrectViewAmbientHelper r1 = r8.V0
            if (r1 == 0) goto L2f
            java.lang.String r0 = r8.zV()
            r1.LJIILIIL = r3
            r1.LJIILJJIL = r0
        L2f:
            X.0ZB3 r2 = r8.R
            if (r2 == 0) goto L58
            java.lang.String r4 = r8.zV()
            android.content.Context r1 = r2.getContext()
            r0 = 2131100034(0x7f060182, float:1.7812438E38)
            int r5 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(r1, r0)
            android.content.Context r0 = r2.getContext()
            r1 = 2131100146(0x7f0601f2, float:1.7812665E38)
            int r6 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(r0, r1)
            android.content.Context r0 = r2.getContext()
            int r7 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(r0, r1)
            r2.LIZ(r3, r4, r5, r6, r7)
        L58:
            return
        L59:
            boolean r1 = r0.Gt()
            r0 = 1
            if (r1 != r0) goto L21
        L60:
            com.ss.android.ugc.aweme.helper.ambient.appbar.CorrectViewAmbientHelper r1 = r8.V0
            if (r1 == 0) goto L58
            java.lang.String r0 = r8.zV()
            r1.LIZ(r3, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.commodity.SearchBaseCommodityFragment.GV(com.ss.android.ugc.aweme.discover.model.QueryCorrectInfo):void");
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0G80] */
    public void jW(Integer num) {
        FilterOption filterOption;
        PV().LJJLIIIJ(MV());
        if (PV().getModel().isLoading()) {
            return;
        }
        C0Z55<?> c0z55PV = PV();
        Object[] objArr = new Object[5];
        objArr[0] = 4;
        objArr[1] = 1;
        objArr[2] = Integer.valueOf(this.f9484m);
        SearchResultParam searchResultParam = this.c;
        if (searchResultParam != null) {
            filterOption = searchResultParam.getFilterOption();
        } else {
            filterOption = null;
        }
        objArr[3] = filterOption;
        objArr[4] = num;
        c0z55PV.sendRequest(objArr);
    }

    public final void kW(Integer num) {
        boolean z;
        String correctedKeyword;
        SearchResultParam searchResultParam;
        String keyword;
        QueryCorrectInfo queryCorrectInfo;
        if (!isViewValid() || this.L0 || CW()) {
            return;
        }
        QueryCorrectInfo queryCorrectInfo2 = this.W;
        if (queryCorrectInfo2 != null && queryCorrectInfo2.getCorrectedLevel() == 2) {
            z = true;
        } else {
            z = false;
        }
        String str = "";
        if (!z || (queryCorrectInfo = this.W) == null || (correctedKeyword = queryCorrectInfo.getCorrectedKeyword()) == null) {
            correctedKeyword = "";
        }
        SearchResultParam searchResultParam2 = this.c;
        if (searchResultParam2 != null && searchResultParam2.fromGuideSearch() && (searchResultParam = this.c) != null && (keyword = searchResultParam.getKeyword()) != null) {
            str = keyword;
        }
        AV().LIZ(new C899580ZAr(zV(), correctedKeyword, str));
        jW(num);
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration newConfig) {
        boolean z;
        boolean z2;
        FragmentActivity activity;
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        if (RV() instanceof AbstractC883080Ydr) {
            BaseAdapter<D> baseAdapterRV = RV();
            Intrinsics.checkNotNull(baseAdapterRV, "null cannot be cast to non-null type com.ss.android.ugc.aweme.discover.commodity.SearchBaseCommodityAdapter<D of com.ss.android.ugc.aweme.discover.commodity.SearchBaseCommodityFragment>");
            C884730YgW.LIZ(getMRecyclerView(), ((AbstractC883080Ydr) baseAdapterRV).D);
        }
        int i = newConfig.orientation;
        boolean z3 = true;
        if (i != this.C) {
            this.C = i;
            vW(newConfig.screenWidthDp, getView());
            z = true;
        } else {
            z = false;
        }
        if (Build.VERSION.SDK_INT >= 24 && getActivity() != null && (activity = getActivity()) != null && activity.isInMultiWindowMode()) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2 == this.D) {
            z3 = false;
        }
        this.D = z2;
        if (C860160Xhz.LIZ && !z && z3) {
            vW(newConfig.screenWidthDp, getView());
        }
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        String str;
        C0ZCB c0zcb;
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            Serializable serializable = arguments.getSerializable("search_key");
            Intrinsics.checkNotNull(serializable, "null cannot be cast to non-null type com.ss.android.ugc.aweme.search.model.SearchResultParam");
            oW((SearchResultParam) serializable);
        }
        boolean z = C0Z27.LIZ;
        if (z) {
            SearchResultParam searchResultParam = this.c;
            if (searchResultParam != null) {
                oW(searchResultParam);
            }
            initViewModel();
            initPresenter();
        }
        FragmentActivity activity = getActivity();
        Intrinsics.checkNotNull(activity);
        SearchStateViewModel searchStateViewModelYk1 = SearchStateViewModel.Yk1(activity);
        Intrinsics.checkNotNullExpressionValue(searchStateViewModelYk1, "get(...)");
        searchStateViewModelYk1.searchState.observe(this, new AObjectS159S0100000_21(this, 143));
        if (bundle != null) {
            this.v1 = true;
        }
        if (z && IV()) {
            if (NetworkUtils.isNetworkAvailable(getActivity())) {
                tW(0);
                TabFeedModel tabFeedModel = this.f9348O;
                if (tabFeedModel != null && (str = tabFeedModel.tabType) != null && (c0zcb = (C0ZCB) this.f9347J.getValue()) != null) {
                    c0zcb.Zk1(str, true);
                }
            }
            this.v = true;
        }
        C671202ct.LIZIZ("preload_search");
    }

    public void setBackground(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.xci);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f060049));
        DmtStatusView mStatusView = getMStatusView();
        if (mStatusView != null) {
            mStatusView.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f060049));
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.z2u);
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(requireContext(), R.color.BGPrimary);
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2, 16777215 & iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2});
        gradientDrawable.setShape(0);
        gradientDrawable.setGradientType(0);
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setBackground(gradientDrawable);
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(0);
    }

    public void uW(SearchResultParam searchResultParam) {
        int iHashCode;
        Intrinsics.checkNotNullParameter(searchResultParam, "searchResultParam");
        searchResultParam.tabName = o2();
        FragmentActivity activity = getActivity();
        if (activity != null) {
            iHashCode = activity.hashCode();
        } else {
            iHashCode = 0;
        }
        searchResultParam.activityCode = iHashCode;
        searchResultParam.fragmentCode = hashCode();
        oW(searchResultParam);
        FragmentActivity activity2 = getActivity();
        if (activity2 != null) {
            C0YWN.LIZIZ(activity2, searchResultParam);
        }
        if (this.S != null && RV() != null && (RV() instanceof AbstractC883080Ydr)) {
            BaseAdapter<D> baseAdapterRV = RV();
            Intrinsics.checkNotNull(baseAdapterRV, "null cannot be cast to non-null type com.ss.android.ugc.aweme.discover.commodity.SearchBaseCommodityAdapter<D of com.ss.android.ugc.aweme.discover.commodity.SearchBaseCommodityFragment>");
            ((AbstractC883080Ydr) baseAdapterRV).B = searchResultParam;
        }
    }

    public void yW(boolean z) {
        View view;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        TabFeedModel tabFeedModelAl1;
        if (!isDetached() && isAdded() && !isDestroyed()) {
            this.L0 = z;
            if (z) {
                OV().setVisibility(0);
            } else {
                OV().setVisibility(8);
            }
            if (this.g1 == null && (view = getView()) != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.w9s)) != null) {
                FragmentActivity activity = getActivity();
                C1166570gM0 c1166570gM0 = null;
                str = null;
                str = null;
                String str = null;
                if (activity != null) {
                    FragmentActivity activity2 = getActivity();
                    if ((activity2 instanceof FragmentActivity) && activity2 != null && (tabFeedModelAl1 = C1163990gHq.LIZ(activity2).al1(JV())) != null) {
                        str = tabFeedModelAl1.tabType;
                    }
                    c1166570gM0 = new C1166570gM0(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, this, activity, str);
                }
                this.g1 = c1166570gM0;
            }
            C1894850zIe c1894850zIe = SearchRefactorGoldHelper.LIZ;
            SearchRefactorGoldHelper.LJII(!z, this.g1, this.c);
        }
    }

    public final void zW(DmtDefaultStatus status) {
        View statusView;
        Intrinsics.checkNotNullParameter(status, "status");
        KV();
        if (RV().isShowFooter()) {
            RV().setShowFooter(false);
            RV().notifyDataSetChanged();
        }
        C1181120gjT.LIZLLL("SearchNotifyLog", "clean data , method : showStatus ");
        clearData();
        DmtStatusView mStatusView = getMStatusView();
        if (mStatusView != null) {
            statusView = mStatusView.getStatusView(1);
        } else {
            statusView = null;
        }
        if (statusView instanceof C1186290gro) {
            ((C1186290gro) statusView).setSearchNilInfo(this.f9349X);
        }
        DmtStatusView mStatusView2 = getMStatusView();
        if (mStatusView2 != null) {
            C899460ZAf.LIZ(mStatusView2, status);
        }
        lW(false);
    }

    @Override // X.C0Z56
    public void Zj(GlobalDoodleConfig globalDoodleConfig) {
        TabFeedModel tabFeedModelAl1;
        String str;
        List<PoiClassFilterOptionStruct> list;
        FragmentActivity activity = getActivity();
        if (activity != null) {
            FragmentActivity activity2 = getActivity();
            if ((activity2 instanceof FragmentActivity) && activity2 != null && (tabFeedModelAl1 = C1163990gHq.LIZ(activity2).al1(JV())) != null && (str = tabFeedModelAl1.tabName) != null) {
                ((GlobalDoodleViewModel) ViewModelProviders.of(activity).get(str, GlobalDoodleViewModel.class)).Yk1().setValue(globalDoodleConfig);
                if (globalDoodleConfig != null && (list = globalDoodleConfig.filterSettings) != null) {
                    if (!ComplianceServiceProvider.businessService().isGuestMode()) {
                        Iterator<PoiClassFilterOptionStruct> it = list.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                break;
                            }
                            if (it.next().filterStyle == 1) {
                                if (SearchFilterUseViewModelAB.LIZ()) {
                                    C782370Ufo c782370Ufo = (C782370Ufo) this.I.getValue();
                                    if (c782370Ufo != null) {
                                        C1175930gb6.LIZJ(1, c782370Ufo);
                                    }
                                } else {
                                    C1175930gb6.LIZIZ(1);
                                }
                            }
                        }
                    } else if (C1175930gb6.LIZ()) {
                        if (SearchFilterUseViewModelAB.LIZ()) {
                            C782370Ufo c782370Ufo2 = (C782370Ufo) this.I.getValue();
                            if (c782370Ufo2 != null) {
                                C1175930gb6.LIZJ(0, c782370Ufo2);
                            }
                        } else {
                            C1175930gb6.LIZIZ(0);
                        }
                    }
                    long j = globalDoodleConfig.filterEntranceShowDot;
                    int iJV = JV();
                    if (iJV >= 0) {
                        FilterSettingsModel.LJ(iJV, j, list);
                    }
                }
            }
        }
    }

    public final void oW(SearchResultParam param) {
        String searchFrom;
        int iHashCode;
        Intrinsics.checkNotNullParameter(param, "param");
        SearchResultParam searchResultParamCopy = param.copy();
        this.c = searchResultParamCopy;
        if (searchResultParamCopy != null) {
            searchResultParamCopy.setIndex(this.w);
        }
        SearchResultParam searchResultParam = this.c;
        if (searchResultParam != null) {
            searchResultParam.tabName = o2();
        }
        SearchResultParam searchResultParam2 = this.c;
        if (searchResultParam2 != null) {
            FragmentActivity activity = getActivity();
            if (activity != null) {
                iHashCode = activity.hashCode();
            } else {
                iHashCode = 0;
            }
            searchResultParam2.activityCode = iHashCode;
        }
        SearchResultParam searchResultParam3 = this.c;
        if (searchResultParam3 != null) {
            searchResultParam3.fragmentCode = hashCode();
        }
        String searchFrom2 = param.getSearchFrom();
        Intrinsics.checkNotNullExpressionValue(searchFrom2, "getSearchFrom(...)");
        aS(searchFrom2);
        this.f9484m = param.getNeedCorrect();
        String enterMethod = param.getEnterMethod();
        if (enterMethod != null && enterMethod.length() != 0) {
            searchFrom = param.getEnterMethod();
        } else {
            searchFrom = param.getSearchFrom();
        }
        Intrinsics.checkNotNull(searchFrom);
        FM(searchFrom);
        if (!Intrinsics.areEqual(this.g, "hot_search_section_search") && !Intrinsics.areEqual(this.g, "default_search_keyword")) {
            if (Intrinsics.areEqual(this.g, "search_sug")) {
                this.P = param.getSugType();
            }
        } else {
            String keyword = param.getKeyword();
            Intrinsics.checkNotNullExpressionValue(keyword, "getKeyword(...)");
            this.e = keyword;
        }
    }

    @Override // androidx.fragment.app.Fragment, X.InterfaceC275220Ajl
    public void setUserVisibleHint(boolean z) {
        String str;
        C893510Yug c893510Yug;
        String str2;
        super.setUserVisibleHint(z);
        String str3 = "";
        if (z) {
            C1169800gRD c1169800gRDLIZ = C1169910gRO.LIZ(getActivity());
            When when = When.SEARCH_RESULT_PAGE_SHOW;
            TabFeedModel tabFeedModel = this.f9348O;
            if (tabFeedModel != null && (str2 = tabFeedModel.tabType) != null) {
                str3 = str2;
            }
            c1169800gRDLIZ.LIZJ(when, new C0ZC8(str3));
        } else {
            C1169800gRD c1169800gRDLIZ2 = C1169910gRO.LIZ(getActivity());
            When when2 = When.SEARCH_RESULT_PAGE_HIDE;
            TabFeedModel tabFeedModel2 = this.f9348O;
            if (tabFeedModel2 != null && (str = tabFeedModel2.tabType) != null) {
                str3 = str;
            }
            c1169800gRDLIZ2.LIZJ(when2, new C0ZC8(str3));
        }
        if (C207600kJ.LIZ()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setUserVisibleHint, isVisibleToUser:");
            sb.append(z);
            sb.append(", keyword: ");
            sb.append(C1176270gbe.LJIJ);
            sb.append(", search_id:");
            sb.append(C1176270gbe.LJIILLIIL);
            C1181120gjT.LIZLLL("ec_search_tab_request", StringBuilderCache.release(sb));
        }
        AW(true, false);
        if (z) {
            C1176270gbe.LJIIL = this.w;
            C1176270gbe.LJI(false);
            C1196550h8M.a.LIZ(this);
            SearchResultSessionFinishMobEvent searchResultSessionFinishMobEvent = SearchResultSessionFinishMobEvent.LJJIFFI;
            long jCurrentTimeMillis = System.currentTimeMillis();
            searchResultSessionFinishMobEvent.getClass();
            SearchResultSessionFinishMobEvent.LJJII = jCurrentTimeMillis;
            C1213540hZl c1213540hZl = this.z;
            if (c1213540hZl != null) {
                c1213540hZl.el1();
            }
        } else {
            FrameLayout frameLayout = this.x;
            if (frameLayout != null) {
                ISearchFeelGoodUtils.DefaultImpls.hideFeelGoodTips$default(C1196550h8M.a, frameLayout, null, 2, null);
            }
            C1196550h8M.a.LIZIZ(this);
            C1213540hZl c1213540hZl2 = this.z;
            if (c1213540hZl2 != null) {
                c1213540hZl2.cl1();
            }
        }
        if (this.Z && !z) {
            ISearchResultSessionFinishMobEvent.DefaultImpls.logSearchSessionFinish$default(SearchResultSessionFinishMobEvent.LJJIFFI, this.c, null, null, 4, null);
        }
        if (this.Z != z && (c893510Yug = this.A) != null) {
            c893510Yug.bl1(new C893000Ytr(o2(), z), "search_fragment_status");
        }
        this.Z = z;
        BtmViewPagerUtils btmViewPagerUtils = BtmViewPagerUtils.INSTANCE;
        PageShowParams pageShowParams = new PageShowParams();
        pageShowParams.setReuse(true);
        btmViewPagerUtils.setUserVisibleHint(this, z, pageShowParams);
    }

    public final void tW(int i) {
        String first;
        kotlin.Pair<String, String> pair;
        SearchResultParam searchResultParam = this.c;
        this.d = searchResultParam;
        String second = this.h;
        if (C1176270gbe.LIZJ) {
            if (searchResultParam != null && !searchResultParam.isDirectJump()) {
                kotlin.Pair<String, String> pair2 = TV().j;
                if (pair2 != null) {
                    first = pair2.getFirst();
                } else {
                    first = null;
                }
                if (!Intrinsics.areEqual(first, C1176270gbe.LJIILL) || (pair = TV().j) == null || (second = pair.getSecond()) == null) {
                    second = "click_more_general_list";
                }
            }
        } else if (C1176270gbe.LJIIJ && C1176270gbe.LJIIL != this.w && ((searchResultParam != null && !searchResultParam.isDirectJump()) || hW())) {
            second = "switch_tab";
        }
        PV().LJJLIIIJ(MV());
        PV().LJJLIIIJJI(second);
        SearchResultParam searchResultParam2 = this.d;
        if (searchResultParam2 != null) {
            ArrayList<String> arrayList = SearchTabJumpKeywordFixConfig.LIZ;
            if (second != null) {
                Lazy lazy = SearchTabJumpKeywordFixConfig.LIZIZ;
                if (!((ArrayList) lazy.getValue()).isEmpty() && ((ArrayList) lazy.getValue()).contains(second)) {
                    EventBusWrapper.post(new C0ZDH(searchResultParam2));
                }
            }
        }
        rW(i);
    }

    public void lW(boolean z) {
        boolean z2;
        SearchAdInfo searchAdInfoLJIJJ;
        final C0ZDV c0zdv;
        String str;
        FragmentActivity fragmentActivity;
        String enterSearchFrom;
        String strLJJI;
        String enterMethod;
        SearchEnterParam searchEnterParam;
        SearchMaskVmParams searchMaskVmParams;
        String commentSearchId;
        String enterGroupId;
        String qrecQueryId;
        long feedPlayDuration;
        String sortBy;
        String filterOption;
        String filterOptionId;
        Map<String, ? extends Object> filterLogInfo;
        String filterOptionListStr;
        List<JSONObject> filterOptionTotalList;
        String filterOptionType;
        String filterOptionNum;
        String filterOptionRank;
        String tabSearchType;
        String isHidden;
        String wordReason;
        String saleType;
        String saleStyle;
        String saleTextContent;
        String generalGoodClickArea;
        String generalGoodAladdinWords;
        String preTabSearchParams;
        String str2;
        Map<String, ? extends Object> ecomBtmMap;
        String searchStyle;
        String str3;
        String str4;
        String resultsFormat;
        String str5;
        String str6;
        String searchFrom;
        String subChannel;
        String lastChannel;
        String originSearchId;
        Integer value;
        com.bytedance.ies.sdk.widgets.NextLiveData<Integer> nextLiveDataBl1;
        SearchEnterParam searchEnterParam2;
        String fromGid;
        String groupResultId;
        String wordSource;
        String reason;
        String pictureUrl;
        String pageName;
        SearchEnterParam searchEnterParam3;
        SearchEnterParam searchEnterParam4;
        SearchEnterParam searchEnterParam5;
        SearchEnterParam searchEnterParam6;
        SearchEnterParam searchEnterParam7;
        SearchEnterParam searchEnterParam8;
        CommodityResultParam commodityResultParam;
        String extra;
        String extra2;
        String value2;
        String value3;
        com.bytedance.ies.sdk.widgets.NextLiveData<String> nextLiveData;
        com.bytedance.ies.sdk.widgets.NextLiveData<String> nextLiveData2;
        CommodityResultParam commodityResultParam2;
        CommodityResultParam commodityResultParam3;
        CommodityResultParam commodityResultParam4;
        CommodityResultParam commodityResultParam5;
        CommodityResultParam commodityResultParam6;
        CommodityResultParam commodityResultParam7;
        CommodityResultParam commodityResultParam8;
        CommodityResultParam commodityResultParam9;
        CommodityResultParam commodityResultParam10;
        CommodityResultParam commodityResultParam11;
        CommodityResultParam commodityResultParam12;
        CommodityResultParam commodityResultParam13;
        SearchEnterParam searchEnterParam9;
        SearchEnterParam searchEnterParam10;
        SearchEnterParam searchEnterParam11;
        SearchEnterParam searchEnterParam12;
        View view;
        SearchEnterParam searchEnterParam13;
        String searchStyle2;
        GlobalDoodleConfig globalDoodleConfig;
        String labelName = o2();
        Object model = PV().getModel();
        Intrinsics.checkNotNull(model, "null cannot be cast to non-null type com.ss.android.ugc.aweme.discover.commodity.SearchBaseCommodityModel<*, *>");
        AbstractC897210Z1o abstractC897210Z1o = (AbstractC897210Z1o) model;
        ISearchBusinessModel iSearchBusinessModel = (ISearchBusinessModel) abstractC897210Z1o.getData();
        if (iSearchBusinessModel != null && (globalDoodleConfig = iSearchBusinessModel.getGlobalDoodleConfig()) != null && globalDoodleConfig.jumpGeneral == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        String strLJJI2 = abstractC897210Z1o.LJJI();
        String keyword = zV();
        T t2 = abstractC897210Z1o.mData;
        if (t2 == 0) {
            searchAdInfoLJIJJ = null;
        } else {
            searchAdInfoLJIJJ = ((ISearchBusinessModel) t2).LJIJJ();
        }
        Intrinsics.checkNotNullParameter(labelName, "labelName");
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        boolean z3 = C1170860gSv.LIZ;
        C1170860gSv.LIZ(this.f);
        C0ZDV c0zdv2 = new C0ZDV();
        if (ABManager.getInstance().getIntValue(true, "refactor_search_mob_event_params", 31744, 1) == 1) {
            c0zdv = c0zdv2;
            str = keyword;
            ((C900140ZCv) this.y1.getValue()).LIZIZ(c0zdv2, this.d, labelName, keyword, this.g, this.h, strLJJI2, z, this.P, this.f, null);
            c0zdv2.LJ = this.e;
            SearchEnterParam searchEnterParam14 = c0zdv2.LJI;
            if (searchEnterParam14 != null) {
                searchStyle2 = searchEnterParam14.getSearchStyle();
            } else {
                searchStyle2 = null;
            }
            c0zdv2.LIZIZ = searchStyle2;
        } else {
            c0zdv = c0zdv2;
            str = keyword;
            Context context = getContext();
            if (context instanceof FragmentActivity) {
                fragmentActivity = (FragmentActivity) context;
            } else {
                fragmentActivity = null;
            }
            SearchEnterParam searchEnterParamLJIJJLI = C1168140gOX.LJIJJLI(fragmentActivity);
            if (searchEnterParamLJIJJLI != null) {
                enterSearchFrom = searchEnterParamLJIJJLI.getEnterSearchFrom();
            } else {
                enterSearchFrom = null;
            }
            if (TextUtils.equals(enterSearchFrom, "search_order_center_ecom_live_channel")) {
                strLJJI = "live";
            } else {
                strLJJI = C1168060gOP.LIZ(getContext()).LJJI(this.d, searchEnterParamLJIJJLI);
            }
            c0zdv2.LJJJJIZL = C1168060gOP.LIZ(getContext()).LIZ(labelName);
            if (strLJJI == null) {
                strLJJI = labelName;
            }
            c0zdv2.LIZ = strLJJI;
            c0zdv2.LIZJ = keyword;
            c0zdv2.LJ = this.e;
            String str7 = C1176270gbe.LJIJI;
            if (str7 == null) {
                str7 = this.g;
            }
            Intrinsics.checkNotNullParameter(str7, "<set-?>");
            c0zdv2.LIZLLL = str7;
            String str8 = C1176270gbe.LJIJI;
            if (str8 == null) {
                str8 = this.h;
            }
            c0zdv2.LJIILL = str8;
            SearchResultParam searchResultParam = this.d;
            if (searchResultParam != null) {
                enterMethod = searchResultParam.getEnterMethod();
            } else {
                enterMethod = null;
            }
            c0zdv2.LJIILLIIL = enterMethod;
            c0zdv2.LJFF = strLJJI2;
            c0zdv2.LJII = z;
            c0zdv2.LJIIIIZZ = searchAdInfoLJIJJ;
            C1164630gIs c1164630gIs = this.P0;
            if (c1164630gIs != null) {
                searchEnterParam = c1164630gIs.a;
            } else {
                searchEnterParam = null;
            }
            c0zdv2.LJI = searchEnterParam;
            C0ZDW c0zdw = (C0ZDW) this.H.getValue();
            if (c0zdw != null) {
                searchMaskVmParams = c0zdw.h;
            } else {
                searchMaskVmParams = null;
            }
            c0zdv2.LJIILJJIL = searchMaskVmParams;
            c0zdv2.LJIIJ = C1176270gbe.LJIIIZ;
            c0zdv2.LJIIJJI = C1176270gbe.LJIIJ;
            c0zdv2.LJIIIZ = this.w;
            c0zdv2.LJIIL = this.P;
            c0zdv2.LJIJJ = C1176270gbe.LIZIZ;
            c0zdv2.LJIJJLI = C1176270gbe.LJIJI;
            c0zdv2.LJJI = this.d;
            c0zdv2.LJIILIIL = C1170860gSv.LIZ;
            c0zdv2.LJIL = C1170860gSv.LIZIZ(this.f);
            SearchResultParam searchResultParam2 = this.d;
            if (searchResultParam2 != null && (searchEnterParam11 = searchResultParam2.getSearchEnterParam()) != null) {
                commentSearchId = searchEnterParam11.getCommentSearchId();
            } else {
                commentSearchId = null;
            }
            c0zdv2.LJIIZILJ = commentSearchId;
            SearchResultParam searchResultParam3 = this.d;
            if (searchResultParam3 != null && (searchEnterParam10 = searchResultParam3.getSearchEnterParam()) != null) {
                enterGroupId = searchEnterParam10.getEnterGroupId();
            } else {
                enterGroupId = null;
            }
            c0zdv2.LJIJ = enterGroupId;
            SearchResultParam searchResultParam4 = this.d;
            if (searchResultParam4 != null) {
                qrecQueryId = searchResultParam4.getQrecQueryId();
            } else {
                qrecQueryId = null;
            }
            c0zdv2.LJIJI = qrecQueryId;
            SearchResultParam searchResultParam5 = c0zdv2.LJJI;
            if (searchResultParam5 != null && (searchEnterParam9 = searchResultParam5.getSearchEnterParam()) != null) {
                feedPlayDuration = searchEnterParam9.getFeedPlayDuration();
            } else {
                feedPlayDuration = 0;
            }
            c0zdv2.LJJ = feedPlayDuration;
            c0zdv2.LJJIFFI = z2;
            SearchResultParam searchResultParam6 = c0zdv2.LJJI;
            if (searchResultParam6 != null && (commodityResultParam13 = searchResultParam6.getCommodityResultParam()) != null) {
                sortBy = commodityResultParam13.getSortBy();
            } else {
                sortBy = null;
            }
            c0zdv2.LJJII = sortBy;
            SearchResultParam searchResultParam7 = c0zdv2.LJJI;
            if (searchResultParam7 != null && (commodityResultParam12 = searchResultParam7.getCommodityResultParam()) != null) {
                filterOption = commodityResultParam12.getFilterOption();
            } else {
                filterOption = null;
            }
            c0zdv2.LJJIIZ = filterOption;
            SearchResultParam searchResultParam8 = c0zdv2.LJJI;
            if (searchResultParam8 != null && (commodityResultParam11 = searchResultParam8.getCommodityResultParam()) != null) {
                filterOptionId = commodityResultParam11.getFilterOptionId();
            } else {
                filterOptionId = null;
            }
            c0zdv2.LJJIIZI = filterOptionId;
            SearchResultParam searchResultParam9 = c0zdv2.LJJI;
            if (searchResultParam9 != null && (commodityResultParam10 = searchResultParam9.getCommodityResultParam()) != null) {
                filterLogInfo = commodityResultParam10.getFilterLogInfo();
            } else {
                filterLogInfo = null;
            }
            c0zdv2.LJJIJ = filterLogInfo;
            SearchResultParam searchResultParam10 = c0zdv2.LJJI;
            if (searchResultParam10 != null && (commodityResultParam9 = searchResultParam10.getCommodityResultParam()) != null) {
                filterOptionListStr = commodityResultParam9.getFilterOptionListStr();
            } else {
                filterOptionListStr = null;
            }
            c0zdv2.LJJIJIL = filterOptionListStr;
            SearchResultParam searchResultParam11 = c0zdv2.LJJI;
            if (searchResultParam11 != null && (commodityResultParam8 = searchResultParam11.getCommodityResultParam()) != null) {
                filterOptionTotalList = commodityResultParam8.getFilterOptionTotalList();
            } else {
                filterOptionTotalList = null;
            }
            c0zdv2.LJJIJL = filterOptionTotalList;
            SearchResultParam searchResultParam12 = c0zdv2.LJJI;
            if (searchResultParam12 != null && (commodityResultParam7 = searchResultParam12.getCommodityResultParam()) != null) {
                filterOptionType = commodityResultParam7.getFilterOptionType();
            } else {
                filterOptionType = null;
            }
            c0zdv2.LJJIJLIJ = filterOptionType;
            SearchResultParam searchResultParam13 = c0zdv2.LJJI;
            if (searchResultParam13 != null && (commodityResultParam6 = searchResultParam13.getCommodityResultParam()) != null) {
                filterOptionNum = commodityResultParam6.getFilterOptionNum();
            } else {
                filterOptionNum = null;
            }
            c0zdv2.LJJIL = filterOptionNum;
            SearchResultParam searchResultParam14 = c0zdv2.LJJI;
            if (searchResultParam14 != null && (commodityResultParam5 = searchResultParam14.getCommodityResultParam()) != null) {
                filterOptionRank = commodityResultParam5.getFilterOptionRank();
            } else {
                filterOptionRank = null;
            }
            c0zdv2.LJJIZ = filterOptionRank;
            SearchResultParam searchResultParam15 = c0zdv2.LJJI;
            if (searchResultParam15 != null && (commodityResultParam4 = searchResultParam15.getCommodityResultParam()) != null) {
                tabSearchType = commodityResultParam4.getTabSearchType();
            } else {
                tabSearchType = null;
            }
            c0zdv2.LJJJJJL = tabSearchType;
            SearchResultParam searchResultParam16 = c0zdv2.LJJI;
            if (searchResultParam16 != null && (commodityResultParam3 = searchResultParam16.getCommodityResultParam()) != null) {
                isHidden = commodityResultParam3.getIsHidden();
            } else {
                isHidden = null;
            }
            c0zdv2.LJJJJJ = isHidden;
            SearchResultParam searchResultParam17 = c0zdv2.LJJI;
            if (searchResultParam17 != null) {
                wordReason = searchResultParam17.getWordReason();
            } else {
                wordReason = null;
            }
            c0zdv2.LJJJLL = wordReason;
            SearchResultParam searchResultParam18 = c0zdv2.LJJI;
            if (searchResultParam18 != null) {
                saleType = searchResultParam18.getSaleType();
            } else {
                saleType = null;
            }
            c0zdv2.LJJL = saleType;
            SearchResultParam searchResultParam19 = c0zdv2.LJJI;
            if (searchResultParam19 != null) {
                saleStyle = searchResultParam19.getSaleStyle();
            } else {
                saleStyle = null;
            }
            c0zdv2.LJJLI = saleStyle;
            SearchResultParam searchResultParam20 = c0zdv2.LJJI;
            if (searchResultParam20 != null) {
                saleTextContent = searchResultParam20.getSaleTextContent();
            } else {
                saleTextContent = null;
            }
            c0zdv2.LJJLIIIIJ = saleTextContent;
            SearchResultParam searchResultParam21 = c0zdv2.LJJI;
            if (searchResultParam21 != null) {
                generalGoodClickArea = searchResultParam21.getGeneralGoodClickArea();
            } else {
                generalGoodClickArea = null;
            }
            c0zdv2.LJJLIIIJ = generalGoodClickArea;
            SearchResultParam searchResultParam22 = c0zdv2.LJJI;
            if (searchResultParam22 != null) {
                generalGoodAladdinWords = searchResultParam22.getGeneralGoodAladdinWords();
            } else {
                generalGoodAladdinWords = null;
            }
            c0zdv2.LJJLIIIJILLIZJL = generalGoodAladdinWords;
            SearchResultParam searchResultParam23 = c0zdv2.LJJI;
            if (searchResultParam23 != null && (commodityResultParam2 = searchResultParam23.getCommodityResultParam()) != null) {
                preTabSearchParams = commodityResultParam2.getPreTabSearchParams();
            } else {
                preTabSearchParams = null;
            }
            c0zdv2.LJJLIIIJLJLI = preTabSearchParams;
            SearchResultParam searchResultParam24 = c0zdv2.LJJI;
            if (searchResultParam24 != null) {
                str2 = searchResultParam24.targetTab;
            } else {
                str2 = null;
            }
            c0zdv2.LJJLIIIJLLLLLLLZ = str2;
            if (searchResultParam24 != null) {
                ecomBtmMap = searchResultParam24.getEcomBtmMap();
            } else {
                ecomBtmMap = null;
            }
            c0zdv2.LJJLIL = ecomBtmMap;
            SearchEnterParam searchEnterParam15 = c0zdv2.LJI;
            if (searchEnterParam15 != null) {
                searchStyle = searchEnterParam15.getSearchStyle();
            } else {
                searchStyle = null;
            }
            c0zdv2.LIZIZ = searchStyle;
            if (C898990Z8k.LIZ) {
                SearchUpdateDynamicTabViewModel searchUpdateDynamicTabViewModel = this.u1;
                if (searchUpdateDynamicTabViewModel != null && (nextLiveData2 = searchUpdateDynamicTabViewModel.b) != null) {
                    value2 = nextLiveData2.getValue();
                } else {
                    value2 = null;
                }
                c0zdv2.LJJJLZIJ = value2;
                SearchUpdateDynamicTabViewModel searchUpdateDynamicTabViewModel2 = this.u1;
                if (searchUpdateDynamicTabViewModel2 != null && (nextLiveData = searchUpdateDynamicTabViewModel2.c) != null) {
                    value3 = nextLiveData.getValue();
                } else {
                    value3 = null;
                }
                c0zdv2.LJJJZ = value3;
            }
            String strLIZIZ = SearchWordTypeManager.LIZIZ(keyword);
            if (strLIZIZ != null && (!StringsKt__StringsKt.isBlank(strLIZIZ))) {
                c0zdv2.LJJJ = strLIZIZ;
                SearchEnterParam searchEnterParam16 = c0zdv2.LJI;
                if (searchEnterParam16 != null && (extra2 = searchEnterParam16.getExtra()) != null) {
                    c0zdv2.LJJJI = new JSONObject(extra2).optString("query_extra");
                }
            }
            SearchEnterParam searchEnterParam17 = c0zdv2.LJI;
            if (searchEnterParam17 != null && (extra = searchEnterParam17.getExtra()) != null) {
                c0zdv2.LJJLIIIJL = new JSONObject(extra).optString("search_log_extra");
            }
            C1178160geh c1178160gehTV = TV();
            if (c1178160gehTV != null) {
                str3 = c1178160gehTV.a;
            } else {
                str3 = null;
            }
            c0zdv2.LJJIJIIJI = str3;
            C1178160geh c1178160gehTV2 = TV();
            if (c1178160gehTV2 != null) {
                c1178160gehTV2.a = null;
            }
            C1178160geh c1178160gehTV3 = TV();
            if (c1178160gehTV3 != null) {
                str4 = c1178160gehTV3.b;
            } else {
                str4 = null;
            }
            c0zdv2.LJJIJIIJIL = str4;
            C1178160geh c1178160gehTV4 = TV();
            if (c1178160gehTV4 != null) {
                c1178160gehTV4.b = null;
            }
            SearchResultParam searchResultParam25 = c0zdv2.LJJI;
            if (searchResultParam25 != null && (commodityResultParam = searchResultParam25.getCommodityResultParam()) != null) {
                resultsFormat = commodityResultParam.getResultsFormat();
            } else {
                resultsFormat = null;
            }
            c0zdv2.LJJJJI = resultsFormat;
            C1178160geh c1178160gehTV5 = TV();
            if (c1178160gehTV5 != null) {
                str5 = c1178160gehTV5.g;
            } else {
                str5 = null;
            }
            c0zdv2.LJJLIIIJILLIZJL = str5;
            C1178160geh c1178160gehTV6 = TV();
            if (c1178160gehTV6 != null) {
                c1178160gehTV6.g = null;
            }
            C1178160geh c1178160gehTV7 = TV();
            if (c1178160gehTV7 != null) {
                str6 = c1178160gehTV7.h;
            } else {
                str6 = null;
            }
            c0zdv2.LJJLIIIJ = str6;
            C1178160geh c1178160gehTV8 = TV();
            if (c1178160gehTV8 != null) {
                c1178160gehTV8.h = null;
            }
            if (C1168140gOX.LJFF(c0zdv2.LJJI)) {
                SearchResultParam searchResultParam26 = c0zdv2.LJJI;
                if (searchResultParam26 != null && (searchEnterParam8 = searchResultParam26.getSearchEnterParam()) != null) {
                    fromGid = searchEnterParam8.getFromGid();
                } else {
                    fromGid = null;
                }
                c0zdv2.LJJJJL = fromGid;
                SearchResultParam searchResultParam27 = c0zdv2.LJJI;
                if (searchResultParam27 != null && (searchEnterParam7 = searchResultParam27.getSearchEnterParam()) != null) {
                    groupResultId = searchEnterParam7.getGroupResultId();
                } else {
                    groupResultId = null;
                }
                c0zdv2.LJJJJLI = groupResultId;
                SearchResultParam searchResultParam28 = c0zdv2.LJJI;
                if (searchResultParam28 != null && (searchEnterParam6 = searchResultParam28.getSearchEnterParam()) != null) {
                    wordSource = searchEnterParam6.getWordSource();
                } else {
                    wordSource = null;
                }
                c0zdv2.LJJJJLL = wordSource;
                SearchResultParam searchResultParam29 = c0zdv2.LJJI;
                if (searchResultParam29 != null && (searchEnterParam5 = searchResultParam29.getSearchEnterParam()) != null) {
                    reason = searchEnterParam5.getReason();
                } else {
                    reason = null;
                }
                c0zdv2.LJJJJZ = reason;
                SearchResultParam searchResultParam30 = c0zdv2.LJJI;
                if (searchResultParam30 != null && (searchEnterParam4 = searchResultParam30.getSearchEnterParam()) != null) {
                    pictureUrl = searchEnterParam4.getPictureUrl();
                } else {
                    pictureUrl = null;
                }
                c0zdv2.LJJJJZI = pictureUrl;
                SearchResultParam searchResultParam31 = c0zdv2.LJJI;
                if (searchResultParam31 != null && (searchEnterParam3 = searchResultParam31.getSearchEnterParam()) != null) {
                    pageName = searchEnterParam3.getPageName();
                } else {
                    pageName = null;
                }
                c0zdv2.LJJJLIIL = pageName;
            }
            Lazy lazy = VideoInfoExtraHelper.LIZ;
            SearchResultParam searchResultParam32 = c0zdv2.LJJI;
            if (searchResultParam32 != null) {
                searchFrom = searchResultParam32.getSearchFrom();
            } else {
                searchFrom = null;
            }
            if (VideoInfoExtraHelper.LIZJ(searchFrom)) {
                SearchResultParam searchResultParam33 = c0zdv2.LJJI;
                if (searchResultParam33 != null) {
                    searchEnterParam2 = searchResultParam33.getSearchEnterParam();
                } else {
                    searchEnterParam2 = null;
                }
                c0zdv2.LJJLIIIJJI = VideoInfoExtraHelper.LIZ(searchEnterParam2);
            }
            SearchResultParam searchResultParam34 = c0zdv2.LJJI;
            if (searchResultParam34 != null) {
                subChannel = searchResultParam34.getSubChannel();
            } else {
                subChannel = null;
            }
            c0zdv2.LJJIII = subChannel;
            SearchResultParam searchResultParam35 = c0zdv2.LJJI;
            if (searchResultParam35 != null) {
                lastChannel = searchResultParam35.getLastChannel();
            } else {
                lastChannel = null;
            }
            c0zdv2.LJJIIJZLJL = lastChannel;
            SearchResultParam searchResultParam36 = c0zdv2.LJJI;
            if (searchResultParam36 != null) {
                originSearchId = searchResultParam36.getOriginSearchId();
            } else {
                originSearchId = null;
            }
            c0zdv2.LJJIIJ = originSearchId;
            this.H.getValue();
            SuggestViewModel suggestViewModel = this.p1;
            if (suggestViewModel != null && (nextLiveDataBl1 = suggestViewModel.bl1()) != null) {
                value = nextLiveDataBl1.getValue();
            } else {
                value = null;
            }
            c0zdv2.LJJLIIIJJIZ = value;
        }
        Object value4 = this.y1.getValue();
        String str9 = this.g;
        value4.getClass();
        C900140ZCv.LIZ(c0zdv, labelName, str, str9);
        SearchResultParam searchResultParam37 = this.d;
        if (searchResultParam37 != null) {
            searchEnterParam12 = searchResultParam37.getSearchEnterParam();
        } else {
            searchEnterParam12 = null;
        }
        C1171120gTL.LJ(c0zdv, searchEnterParam12, TV(), null, this);
        SearchTagMobViewModel searchTagMobViewModelLIZ = C0ZD4.LIZ(getActivity());
        if (searchTagMobViewModelLIZ != null) {
            searchTagMobViewModelLIZ.onMobTabTagEvent(C1176270gbe.LJIILLIIL, c0zdv);
        }
        SuggestViewModel suggestViewModel2 = this.p1;
        if (suggestViewModel2 != null) {
            suggestViewModel2.gl1(c0zdv);
        }
        SuggestViewModel suggestViewModel3 = this.p1;
        if (suggestViewModel3 != null) {
            suggestViewModel3.Zk1();
        }
        SearchResultParam searchResultParam38 = this.d;
        if (searchResultParam38 != null && (searchEnterParam13 = searchResultParam38.getSearchEnterParam()) != null) {
            searchEnterParam13.setFeedPlayDuration(0L);
        }
        SearchMonitorServiceImplDelegate.LIZ().onSearchClicked();
        C1170860gSv.LIZ = false;
        C1176270gbe.LIZIZ = false;
        C1176270gbe.LJIJI = null;
        C1176270gbe.LJIIIZ = this.w;
        if (this.f != C1165780gKj.LIZIZ) {
            C1170960gT5.LIZLLL("result", labelName);
        }
        int intValue = ABManager.getInstance().getIntValue(true, "search_stay_duration", 31744, -1);
        if (intValue > 0 && (view = getView()) != null) {
            TimonTransmit.android_view_View_postDelayed(view, new Runnable() { // from class: X.0ZD6
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    String enterSearchFrom2;
                    SearchEnterParam searchEnterParam18;
                    SearchEnterParam searchEnterParam19;
                    C0ZDV c0zdv3 = c0zdv;
                    String enterFromSecond = null;
                    if (c0zdv3 != null && (searchEnterParam19 = c0zdv3.LJI) != null) {
                        enterSearchFrom2 = searchEnterParam19.getEnterSearchFrom();
                    } else {
                        enterSearchFrom2 = null;
                    }
                    C0ZDV c0zdv4 = c0zdv;
                    if (c0zdv4 != null && (searchEnterParam18 = c0zdv4.LJI) != null) {
                        enterFromSecond = searchEnterParam18.getEnterFromSecond();
                    }
                    C900760ZFf.LIZJ(enterSearchFrom2, enterFromSecond);
                }
            }, intValue * 1000);
        }
        C0Z2L.LIZ.onSendSearchEvent(labelName, abstractC897210Z1o.LJJI());
        ILegouMallBizApi.LIZ.getClass();
        C592910N7e.LIZ().onSearchEvent();
    }

    @Override // com.ss.android.ugc.aweme.framework.ITabFeed, com.ss.android.ugc.aweme.search.smart.api.ITabFeatureCenterProvider
    public final void createTabFeatureCenter(String tabType, FragmentActivity fragmentActivity) {
        ISearchFeatureCenterManager searchFeatureCenterManager;
        Intrinsics.checkNotNullParameter(tabType, "tabType");
        if (fragmentActivity != null && (searchFeatureCenterManager = SearchSmartServiceImpl.LIZ().getSearchFeatureCenterManager(fragmentActivity)) != null) {
            searchFeatureCenterManager.addFeatureCenter(tabType);
        }
    }

    public void nW(RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        if (i == 0) {
            BW(recyclerView);
            C1162760gFr.LJIIJ();
        } else {
            C1162760gFr.LJIIIZ();
        }
    }

    public void vW(int i, View view) {
        if ((!C1211300hW9.LIZIZ() || !FoldP0BugFixAB.LIZ()) && C899050Z8q.LIZ) {
            C886230Yiw.LIZIZ(i, view);
        }
    }

    @Override // X.InterfaceC1175480gaN
    public final Map<String, BcmParams> xs(String pageBtm, Map<String, BcmParams> pageParams) {
        String str;
        SearchCommonMobParam searchCommonMobParamLJII;
        Intrinsics.checkNotNullParameter(pageBtm, "pageBtm");
        Intrinsics.checkNotNullParameter(pageParams, "pageParams");
        BcmParams bcmParams = pageParams.get("page_show");
        if (bcmParams == null) {
            bcmParams = new BcmParams();
        }
        ISearchCommonMobParamProvider iSearchCommonMobParamProviderLIZ = C1178580gfN.LIZ.LIZ();
        if (iSearchCommonMobParamProviderLIZ != null && (searchCommonMobParamLJII = iSearchCommonMobParamProviderLIZ.LJII(JV())) != null) {
            str = searchCommonMobParamLJII.LIZ;
        } else {
            str = null;
        }
        bcmParams.put("search_id", str);
        pageParams.put("page_show", bcmParams);
        return pageParams;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C0XH9
    public void onLoadMoreResult(final List<? extends D> list, boolean z) {
        if (!isViewValid()) {
            return;
        }
        C1183110gmg.LIZ.LJFF(this.d);
        if (list != 0 && !list.isEmpty()) {
            TransmitHandler transmitHandler = JatoSearchTool.LIZ;
            JatoSearchTool.LIZ(new int[]{2, 8}, 1000L, JatoTrigger.ON_SHOW_LOAD_MORE_RESULT);
        } else {
            z = false;
        }
        aW(z);
        C0Z2L.LJII(o2());
        RV().LLLLZI(list);
        C1170960gT5.LIZLLL("result", o2());
        View view = getView();
        if (view != null) {
            TimonTransmit.android_view_View_post(view, new Runnable(this) { // from class: X.0ZAm
                public CallbackRunnable _d_p;
                public final /* synthetic */ SearchBaseCommodityFragment<D> a;

                /* JADX WARN: Multi-variable type inference failed */
                {
                    this.a = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    int size;
                    C1183110gmg c1183110gmg = C1183110gmg.LIZ;
                    C1183120gmh c1183120gmhLIZLLL = C1183110gmg.LIZLLL(this.a.d);
                    c1183120gmhLIZLLL.LJIIIIZZ();
                    c1183120gmhLIZLLL.LJ();
                    List<D> list2 = list;
                    if (list2 != 0) {
                        size = list2.size();
                    } else {
                        size = 0;
                    }
                    C1183120gmh c1183120gmh = C1183140gmj.LIZ;
                    if (!Intrinsics.areEqual(c1183120gmhLIZLLL, c1183120gmh)) {
                        c1183120gmhLIZLLL.LJIIIZ = size;
                    }
                    c1183120gmhLIZLLL.LJFF(0);
                    String searchId = C1176270gbe.LJIILL;
                    Intrinsics.checkNotNullParameter(searchId, "searchId");
                    if (!Intrinsics.areEqual(c1183120gmhLIZLLL, c1183120gmh)) {
                        c1183120gmhLIZLLL.LJIIJ = searchId;
                    }
                    c1183120gmhLIZLLL.LIZLLL();
                }
            });
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onRefreshResult(List<? extends D> list, boolean z) {
        Intrinsics.checkNotNullParameter(list, "list");
        ILegouGoldBoosterBizService iLegouGoldBoosterBizService = ILegouGoldBoosterBizService.Companion.get();
        if (iLegouGoldBoosterBizService != null) {
            getActivity();
            iLegouGoldBoosterBizService.LJ();
        }
        if (!isViewValid()) {
            return;
        }
        if (!list.isEmpty()) {
            TransmitHandler transmitHandler = JatoSearchTool.LIZ;
            JatoSearchTool.LIZ(new int[]{2, 8, 16, 1}, 1000L, JatoTrigger.ON_REFRESH);
        }
        cW(z);
        C0Z2L.LJI(o2());
        RV().setData(list);
        pW(this);
        View view = getView();
        Intrinsics.checkNotNull(view);
        view.requestLayout();
        lW(true);
        scrollToTop();
        C2122508Dc.LIZ(this.d);
        FragmentActivity activity = getActivity();
        if (activity != null) {
            C0Z6J.LIZ(activity).Yk1();
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.SearchBaseFragment, X.InterfaceC1163690gHM
    public void uu(SearchResultParam searchResultParam, FilterOption filterOption) {
        Intrinsics.checkNotNullParameter(searchResultParam, "searchResultParam");
        boolean z = true;
        if (!this.y && SearchCommodityTabRequestRollBackSettings.INSTANCE.getChangeConfig()) {
            this.y = true;
        } else {
            this.U = true;
        }
        if (!isViewValid()) {
            Bundle arguments = getArguments();
            if (arguments != null) {
                arguments.putSerializable("search_key", searchResultParam);
                return;
            }
            return;
        }
        uW(searchResultParam);
        if (C207600kJ.LIZ()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setSearchKeyword, keyword:");
            sb.append(C1176270gbe.LJIJ);
            sb.append(", paramkeyword: ");
            sb.append(searchResultParam.getKeyword());
            sb.append(", paramkeywordList:");
            sb.append(searchResultParam.getKeywordList());
            C1181120gjT.LIZLLL("ec_search_tab_request", StringBuilderCache.release(sb));
        }
        if (filterOption == null) {
            z = false;
        }
        AW(false, z);
        SearchFluencyMonitor searchFluencyMonitorLIZ = C890840YqN.LIZ(this);
        if (searchFluencyMonitorLIZ != null) {
            String strZV = zV();
            Intrinsics.checkNotNullParameter(strZV, "<set-?>");
            searchFluencyMonitorLIZ.i = strZV;
        }
    }

    public void ZV(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        DmtDefaultStatus.Builder builder = new DmtDefaultStatus.Builder(getContext());
        builder.title(R.string.__res_0x7f11b48d);
        builder.desc(R.string.__res_0x7f11b489);
        builder.button(ButtonStyle.BORDER, R.string.__res_0x7f11b495, new ACListenerS40S0100000_2(this, 1841));
        builder.needLimitedRefreshWhenFestival();
        DmtDefaultStatus dmtDefaultStatusBuild = builder.build();
        DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(getContext());
        builderCreateDefaultBuilder.setErrorViewStatus(dmtDefaultStatusBuild);
        InterfaceC1168100gOT interfaceC1168100gOTLIZ = C1168060gOP.LIZ(getContext());
        Context context = getContext();
        Intrinsics.checkNotNull(context);
        builderCreateDefaultBuilder.setEmptyView(interfaceC1168100gOTLIZ.LJJIII(this.w, context));
        DmtStatusView mStatusView = getMStatusView();
        if (mStatusView != null) {
            mStatusView.setBuilder(builderCreateDefaultBuilder);
        }
        if (C885150YhC.LIZ) {
            getMRecyclerView().setRecycledViewPool(new C888820Yn7());
        }
        initAdapter();
        getMRecyclerView().setLayoutManager(getLayoutManager());
        this.T = new C1020100cXl(RV());
        RV().b = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f060198);
        RV().LLLLLL(this);
        RecyclerView mRecyclerView = getMRecyclerView();
        C1020100cXl c1020100cXl = this.T;
        if (c1020100cXl == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSearchAdapterWrapper");
            c1020100cXl = null;
        }
        mRecyclerView.setAdapter(c1020100cXl);
        getMRecyclerView().setOverScrollMode(2);
        RecyclerView.ItemAnimator itemAnimator = getMRecyclerView().getItemAnimator();
        Intrinsics.checkNotNull(itemAnimator);
        itemAnimator.setChangeDuration(0L);
        final RecyclerView recyclerView = getMRecyclerView();
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        recyclerView.addOnScrollListener(new ASListenerS12S0100000_21(this, 1));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(recyclerView.getViewTreeObserver(), new ViewTreeObserver.OnGlobalLayoutListener(this) { // from class: X.0ZCy
            public final /* synthetic */ SearchBaseCommodityFragment<Object> a;

            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                if (this.a.getUserVisibleHintCompat() && this.a.BW(recyclerView)) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(recyclerView.getViewTreeObserver(), this);
                }
            }

            {
                this.a = this;
            }
        });
        getMRecyclerView().setPadding(0, (int) UIUtils.dip2Px(getMRecyclerView().getContext(), SV()), 0, 0);
        getMRecyclerView().setClipToPadding(false);
        this.r = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.xci);
        this.s = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.z2u);
        this.f9351t = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._0zj_res_0x7f0aaf7f);
        TransmitHandler transmitHandler = JatoSearchTool.LIZ;
        RecyclerView mRecyclerView2 = getMRecyclerView();
        if (mRecyclerView2 != null) {
            ASListenerS16S0100000_26 aSListenerS16S0100000_26 = JatoSearchTool.LJI;
            mRecyclerView2.removeOnScrollListener(aSListenerS16S0100000_26);
            mRecyclerView2.addOnScrollListener(aSListenerS16S0100000_26);
        }
        XV();
        setBackground(view);
        this.x = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.lwo);
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.cj);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        RecyclerView recyclerView = (RecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        Intrinsics.checkNotNullParameter(recyclerView, "<set-?>");
        this.p = recyclerView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.uiz);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        DmtStatusView dmtStatusView = (DmtStatusView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        Intrinsics.checkNotNullParameter(dmtStatusView, "<set-?>");
        this.q = dmtStatusView;
        DmtStatusView mStatusView = getMStatusView();
        Window window = null;
        if (mStatusView != null) {
            mStatusView.setBackground(null);
        }
        DmtStatusView mStatusView2 = getMStatusView();
        Intrinsics.checkNotNull(mStatusView2);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(mStatusView2, new ACListenerS34S0200000_21(this, mStatusView2, 18));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.e56);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        FrameLayout frameLayout = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        Intrinsics.checkNotNullParameter(frameLayout, "<set-?>");
        this.B = frameLayout;
        this.N = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.itc);
        this.Q = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.e9b);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.w33);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        AppBarLayout appBarLayout = (AppBarLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        Intrinsics.checkNotNullParameter(appBarLayout, "<set-?>");
        this.K = appBarLayout;
        AppBarLayout appBarLayout2 = NV();
        Intrinsics.checkNotNullParameter(appBarLayout2, "appBarLayout");
        appBarLayout2.addOnOffsetChangedListener((AppBarLayout.OnOffsetChangedListener) new SearchMixCorrectTools.OnOffsetChangedListener(appBarLayout2));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.gba);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.L = (ViewStub) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        ZV(view, bundle);
        boolean z = C0Z27.LIZIZ;
        if (z) {
            initPresenter();
        }
        SearchResultParam searchResultParam = this.c;
        if (searchResultParam != null) {
            Intrinsics.checkNotNull(searchResultParam);
            uu(searchResultParam, null);
        }
        if (z) {
            initViewModel();
        }
        EventBusWrapper.register(this);
        String strLJ = C1165780gKj.LJ(this.w);
        Intrinsics.checkNotNull(strLJ);
        if (strLJ.length() > 0) {
            FpsMonitorFactory.Companion.create(strLJ).startRecyclerView(getMRecyclerView());
        }
        SearchFluencyMonitor searchFluencyMonitorLIZ = C890840YqN.LIZ(this);
        if (searchFluencyMonitorLIZ != null) {
            searchFluencyMonitorLIZ.o = this.z;
            String strLJ2 = C1165780gKj.LJ(this.w);
            Intrinsics.checkNotNullExpressionValue(strLJ2, "getTabName(...)");
            searchFluencyMonitorLIZ.gl1(strLJ2);
            if (C886140Yin.LIZ) {
                FragmentActivity activity = getActivity();
                if (activity != null) {
                    window = activity.getWindow();
                }
                searchFluencyMonitorLIZ.k = window;
                searchFluencyMonitorLIZ.l = (C2380391I0c) ViewModelProviders.of(this).get(C2380391I0c.class);
            }
            C1213540hZl c1213540hZl = searchFluencyMonitorLIZ.o;
            if (c1213540hZl != null) {
                String str = searchFluencyMonitorLIZ.j;
                Intrinsics.checkNotNullParameter(str, "<set-?>");
                c1213540hZl.c = str;
            }
            searchFluencyMonitorLIZ.dl1(getMRecyclerView());
        }
        if (RV() instanceof AbstractC883080Ydr) {
            BaseAdapter<D> baseAdapterRV = RV();
            Intrinsics.checkNotNull(baseAdapterRV, "null cannot be cast to non-null type com.ss.android.ugc.aweme.discover.commodity.SearchBaseCommodityAdapter<D of com.ss.android.ugc.aweme.discover.commodity.SearchBaseCommodityFragment>");
            C884730YgW.LIZ(getMRecyclerView(), ((AbstractC883080Ydr) baseAdapterRV).D);
        }
        this.C = getResources().getConfiguration().orientation;
        if (this.u != null) {
            C0Z55<?> c0z55PV = PV();
            int i = this.w;
            T t2 = c0z55PV.mModel;
            if (t2 != 0) {
                ((AbstractC897210Z1o) t2).j = i;
            }
        }
        FragmentActivity activity2 = getActivity();
        if (activity2 != null) {
            SearchIntermediateViewModel.Companion.getClass();
            SearchIntermediateViewModel.Companion.LIZIZ(activity2).yl1().observe(activity2, new AObjectS159S0100000_21(this, 138));
        }
    }

    public final void sW(int i, FilterOption filterOption) {
        boolean z;
        String keyword;
        String str;
        String str2;
        C0ZCB c0zcb;
        MusicPlayHelper musicPlayHelper;
        SearchResultParam searchResultParam;
        SearchResultParam searchResultParam2;
        SearchResultParam searchResultParam3;
        String keyword2;
        String keyword3;
        SearchResultParam searchResultParam4;
        C1213540hZl c1213540hZl = this.z;
        if (c1213540hZl != null) {
            c1213540hZl.gl1();
        }
        if (filterOption != null && filterOption.isCleaningUpAllFilter()) {
            z = true;
        } else {
            z = false;
        }
        String str3 = "";
        if (z || (searchResultParam4 = this.c) == null || (keyword = searchResultParam4.getKeyword()) == null) {
            keyword = "";
        }
        AV().LIZ(new C899580ZAr(zV(), "", keyword));
        SearchResultParam searchResultParam5 = this.d;
        if (searchResultParam5 != null && searchResultParam5.getKeyword() != null && (searchResultParam3 = this.c) != null && searchResultParam3.getKeyword() != null) {
            SearchResultParam searchResultParam6 = this.d;
            if (searchResultParam6 != null) {
                keyword2 = searchResultParam6.getKeyword();
            } else {
                keyword2 = null;
            }
            SearchResultParam searchResultParam7 = this.c;
            if (searchResultParam7 != null) {
                keyword3 = searchResultParam7.getKeyword();
            } else {
                keyword3 = null;
            }
            Intrinsics.areEqual(keyword2, keyword3);
        }
        this.d = this.c;
        String str4 = TV().d;
        if (str4 != null && str4.length() != 0 && (searchResultParam2 = this.d) != null) {
            searchResultParam2.setClientEngineExtra(TV().d);
        }
        if (TV().k != null && (searchResultParam = this.d) != null) {
            searchResultParam.setExtraInfo(TV().k);
        }
        TV().d = null;
        TV().k = null;
        SearchResultStatistics.INSTANCE.sendSearchResultShow(o2(), zV());
        MusicPlayHelper musicPlayHelper2 = this.H0;
        if (musicPlayHelper2 != null && musicPlayHelper2.jl1() && (musicPlayHelper = this.H0) != null) {
            musicPlayHelper.sl1();
        }
        SearchResultParam searchResultParam8 = this.c;
        if (searchResultParam8 != null) {
            searchResultParam8.setFilterOption(filterOption);
        }
        if (filterOption != null) {
            C900120ZCt.LIZ.getClass();
        }
        this.f9350Y = System.currentTimeMillis();
        SearchResultSessionFinishMobEvent searchResultSessionFinishMobEvent = SearchResultSessionFinishMobEvent.LJJIFFI;
        long jCurrentTimeMillis = System.currentTimeMillis();
        searchResultSessionFinishMobEvent.getClass();
        SearchResultSessionFinishMobEvent.LJJII = jCurrentTimeMillis;
        if (!this.v) {
            if (NetworkUtils.isNetworkAvailable(getActivity())) {
                if (C0Z27.LIZ) {
                    tW(i);
                } else {
                    PV().LJJLIIIJ(MV());
                    PV().LJJLIIIJJI(this.h);
                    rW(i);
                }
                TabFeedModel tabFeedModel = this.f9348O;
                if (tabFeedModel != null && (str2 = tabFeedModel.tabType) != null && (c0zcb = (C0ZCB) this.f9347J.getValue()) != null) {
                    c0zcb.Zk1(str2, true);
                }
                C1169800gRD c1169800gRDLIZ = C1169910gRO.LIZ(getActivity());
                When when = When.SEARCH_RESULT_PAGE_REFRESH_LOADING;
                TabFeedModel tabFeedModel2 = this.f9348O;
                if (tabFeedModel2 != null && (str = tabFeedModel2.tabType) != null) {
                    str3 = str;
                }
                c1169800gRDLIZ.LIZJ(when, new C0ZC8(str3));
            }
        } else {
            this.v = false;
        }
        if (!NetworkUtils.isNetworkAvailable(getActivity())) {
            Worker.postMain(new Runnable(this) { // from class: X.0ZD2
                public CallbackRunnable _d_p;
                public final /* synthetic */ SearchBaseCommodityFragment<D> a;

                {
                    this.a = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    if (!this.a.isViewValid()) {
                        return;
                    }
                    this.a.gW();
                    this.a.RD();
                }
            }, 100);
        }
    }

    public final void AW(boolean z, boolean z2) throws JSONException {
        boolean z3;
        String first;
        String second;
        kotlin.Pair<String, String> pair;
        InterruptibleDrawingRecyclerView interruptibleDrawingRecyclerView;
        SearchResultParam searchResultParam;
        if (isViewValid() && getUserVisibleHint()) {
            if (this.U) {
                SearchResultShowEvent searchResultShowEventLJIILIIL = C1182980gmT.LIZ.LJIILIIL(this.o);
                if (searchResultShowEventLJIILIIL != null) {
                    searchResultShowEventLJIILIIL.LJII(this.v1);
                    C900850ZFo.LIZIZ(searchResultShowEventLJIILIIL, this.w, o2());
                    C900850ZFo.LIZ(searchResultShowEventLJIILIIL, this.c);
                    searchResultShowEventLJIILIIL.LJLJI = VV();
                }
                String str = C1176270gbe.LJIJI;
                if (str != null && !StringsKt__StringsKt.isBlank(str)) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                FilterOption filterOption = null;
                if (!z3) {
                    SearchResultParam searchResultParam2 = this.c;
                    if (searchResultParam2 != null) {
                        searchResultParam2.setEnterMethod(str);
                    }
                } else if (C1176270gbe.LIZJ) {
                    SearchResultParam searchResultParam3 = this.c;
                    if (searchResultParam3 != null && !searchResultParam3.isDirectJump()) {
                        kotlin.Pair<String, String> pair2 = TV().j;
                        if (pair2 != null) {
                            first = pair2.getFirst();
                        } else {
                            first = null;
                        }
                        if (!Intrinsics.areEqual(first, C1176270gbe.LJIILL) || (pair = TV().j) == null || (second = pair.getSecond()) == null) {
                            second = "click_more_general_list";
                        }
                        this.h = second;
                        SearchResultParam searchResultParam4 = this.c;
                        if (searchResultParam4 != null) {
                            searchResultParam4.setEnterMethod(second);
                        }
                    }
                } else if (C1176270gbe.LJIIJ && C1176270gbe.LJIIL != this.w) {
                    HV();
                    SearchResultParam searchResultParam5 = this.c;
                    if ((searchResultParam5 != null && !searchResultParam5.isDirectJump()) || hW()) {
                        this.h = "switch_tab";
                        SearchResultParam searchResultParam6 = this.c;
                        if (searchResultParam6 != null) {
                            searchResultParam6.setEnterMethod("switch_tab");
                        }
                    }
                }
                if (z2 && (searchResultParam = this.c) != null) {
                    filterOption = searchResultParam.getFilterOption();
                }
                sW(z ? 1 : 0, filterOption);
                this.U = false;
                int i = this.f;
                if (i != C1165780gKj.LIZIZ) {
                    C1170860gSv.LIZJ(i);
                }
                RecyclerView mRecyclerView = getMRecyclerView();
                if ((mRecyclerView instanceof InterruptibleDrawingRecyclerView) && (interruptibleDrawingRecyclerView = (InterruptibleDrawingRecyclerView) mRecyclerView) != null) {
                    if (interruptibleDrawingRecyclerView.i) {
                        interruptibleDrawingRecyclerView.i = false;
                    } else {
                        interruptibleDrawingRecyclerView.f = true;
                    }
                }
            } else {
                C1176270gbe.LJIIIZ = this.w;
                C1182980gmT c1182980gmT = C1182980gmT.LIZ;
                SearchResultShowEvent searchResultShowEventLJIIIZ = C1182980gmT.LJIIIZ(this.o);
                if (searchResultShowEventLJIIIZ.LJJJLL == 6 && !searchResultShowEventLJIIIZ.LJIL()) {
                    C1182980gmT.LJII(this.o);
                    if (C207600kJ.LIZ()) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("tryToRefreshData2, keyword:");
                        sb.append(C1176270gbe.LJIJ);
                        sb.append(", search_id:");
                        sb.append(C1176270gbe.LJIILLIIL);
                        C1181120gjT.LIZLLL("ec_search_tab_request", StringBuilderCache.release(sb));
                    }
                }
            }
            if (!TextUtils.isEmpty(zV())) {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("key_word", zV());
                    if (Intrinsics.areEqual(this.g, "hot_search_section_search")) {
                        if (TextUtils.equals(zV(), this.e)) {
                            jSONObject.put("enter_from", "hot_search");
                            jSONObject.put("enter_method", this.h);
                        } else {
                            jSONObject.put("enter_from", "normal_search");
                        }
                        jSONObject.put("key_word_type", "general_word");
                    } else {
                        if (Intrinsics.areEqual(this.g, "search_history")) {
                            this.j = "search_history";
                        } else if (Intrinsics.areEqual(this.g, "search_sug")) {
                            this.j = "search_sug";
                        } else {
                            this.j = "normal_search";
                        }
                        jSONObject.put("enter_from", this.j);
                    }
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.com5.sea165", "mrefdfov1", "org/json/JSONException", ProfileManager.VERSION);
                }
                String strO2 = o2();
                MobClick mobClickObtain = MobClick.obtain();
                mobClickObtain.setEventName("search");
                mobClickObtain.setLabelName(strO2);
                mobClickObtain.setJsonObject(jSONObject);
                MobClickHelper.onEvent(mobClickObtain);
            }
        } else if (this.U && z && C207600kJ.LIZ()) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("tryToRefreshData2, keyword:");
            sb2.append(C1176270gbe.LJIJ);
            sb2.append(", isViewValid:");
            sb2.append(isViewValid());
            sb2.append(", userVisibleHint:");
            sb2.append(getUserVisibleHint());
            sb2.append(", search_id:");
            sb2.append(C1176270gbe.LJIILLIIL);
            C1181120gjT.LIZLLL("ec_search_tab_request", StringBuilderCache.release(sb2));
        }
        View view = getView();
        if (view != null) {
            TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0ZDE
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C1176270gbe.LJIIJ = true;
                }
            });
        }
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        if (C899050Z8q.LIZ) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d0e31, viewGroup, false);
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d0e30, viewGroup, false);
    }

    @Override // X.InterfaceC1179700ghB
    public final void Cl(GuideSearchWord guideSearchWord, GuideSearchWordsExtra guideSearchWordsExtra, FilterOption filterOption) {
        String strLIZJ;
        boolean z;
        FragmentActivity fragmentActivity;
        SearchEnterParam searchEnterParam;
        SearchEnterParam searchEnterParam2;
        Intrinsics.checkNotNullParameter(guideSearchWord, "guideSearchWord");
        SearchResultParam searchResultParam = this.c;
        if (searchResultParam == null) {
            return;
        }
        SearchResultSessionFinishMobEvent searchResultSessionFinishMobEvent = SearchResultSessionFinishMobEvent.LJJIFFI;
        ISearchResultSessionFinishMobEvent.DefaultImpls.logSearchSessionFinish$default(searchResultSessionFinishMobEvent, searchResultParam, null, null, 4, null);
        long jCurrentTimeMillis = System.currentTimeMillis();
        searchResultSessionFinishMobEvent.getClass();
        SearchResultSessionFinishMobEvent.LJJII = jCurrentTimeMillis;
        SearchResultParam searchResultParam2 = this.c;
        Intrinsics.checkNotNull(searchResultParam2);
        String guideSearchBaseWord = searchResultParam2.getGuideSearchBaseWord();
        if (Intrinsics.areEqual(this.h, "switch_tab") && this.b1) {
            C900890ZFs value = UV().c.getValue();
            Intrinsics.checkNotNull(value);
            guideSearchBaseWord = value.LIZ;
            SearchResultParam searchResultParam3 = this.c;
            Intrinsics.checkNotNull(searchResultParam3);
            searchResultParam3.setGuideSearchBaseWord(guideSearchBaseWord);
        }
        FilterOption value2 = UV().b.getValue();
        String strLIZ = "";
        if (TextUtils.isEmpty(guideSearchBaseWord)) {
            strLIZJ = guideSearchWord.getWord();
            if (strLIZJ == null) {
                strLIZJ = "";
            }
        } else {
            Intrinsics.checkNotNull(guideSearchBaseWord);
            strLIZJ = C900160ZCx.LIZJ(guideSearchWord, guideSearchWordsExtra, guideSearchBaseWord);
        }
        if (TextUtils.isEmpty(guideSearchBaseWord)) {
            String word = guideSearchWord.getWord();
            if (word != null) {
                strLIZ = word;
            }
        } else {
            SearchResultParam searchResultParam4 = this.c;
            Intrinsics.checkNotNull(searchResultParam4);
            String guideSearchBaseWord2 = searchResultParam4.getGuideSearchBaseWord();
            Intrinsics.checkNotNullExpressionValue(guideSearchBaseWord2, "getGuideSearchBaseWord(...)");
            strLIZ = C900160ZCx.LIZ(guideSearchWord, guideSearchWordsExtra, guideSearchBaseWord2);
        }
        if (this.b1) {
            C900880ZFr.Yk1(UV(), strLIZJ, 6);
        }
        SearchHistory searchHistory = new SearchHistory(strLIZJ, 0);
        searchHistory.LJIJJLI("guide_search");
        if (!C1168060gOP.LIZ(getContext()).LJIILLIIL() && this.f != C1165780gKj.LJII) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            SearchResultParam searchResultParam5 = this.c;
            if (searchResultParam5 != null) {
                searchEnterParam = searchResultParam5.getSearchEnterParam();
            } else {
                searchEnterParam = null;
            }
            if (C1168140gOX.LJII(searchEnterParam)) {
                SearchResultParam searchResultParam6 = this.c;
                if (searchResultParam6 != null) {
                    searchEnterParam2 = searchResultParam6.getSearchEnterParam();
                } else {
                    searchEnterParam2 = null;
                }
                SearchHistoryManager.LJ(searchEnterParam2).LJI(searchHistory);
            } else {
                SearchHistoryManager.LJI(ProfileManager.VERSION).LJI(searchHistory);
            }
        }
        SearchResultParam searchResultParam7 = new SearchResultParam();
        searchResultParam7.setKeyword(strLIZJ);
        searchResultParam7.setNeedCorrect(this.f9484m);
        searchResultParam7.setEnterMethod("guide_search");
        searchResultParam7.setGuideSearchBaseWord(strLIZ);
        searchResultParam7.setSearchFrom("guide_search");
        SearchResultParam searchResultParam8 = this.c;
        Intrinsics.checkNotNull(searchResultParam8);
        Intrinsics.checkNotNull(searchResultParam7);
        C900160ZCx.LIZLLL(guideSearchWordsExtra, searchResultParam8, searchResultParam7);
        C900880ZFr c900880ZFrUV = UV();
        c900880ZFrUV.getClass();
        c900880ZFrUV.d.setValue(searchResultParam7);
        Intrinsics.checkNotNull(guideSearchBaseWord);
        String strLIZIZ = C900160ZCx.LIZIZ(guideSearchWord, guideSearchWordsExtra, guideSearchBaseWord);
        if (strLIZIZ != null) {
            C900880ZFr.Yk1(UV(), strLIZIZ, 6);
        }
        if (value2 != null && value2.hasSelection()) {
            searchResultParam7.setFilterOption(value2);
        } else if (filterOption != null) {
            searchResultParam7.setFilterOption(filterOption);
        }
        searchResultParam7.setIndex(this.w);
        if (C0Z8Z.LIZ()) {
            ISearchKeywordContract$IKeywordPresenter iSearchKeywordContract$IKeywordPresenterAV = AV();
            String keyword = searchResultParam7.getKeyword();
            Intrinsics.checkNotNullExpressionValue(keyword, "getKeyword(...)");
            iSearchKeywordContract$IKeywordPresenterAV.LIZ(new C899580ZAr(keyword, null, null, 6));
        } else {
            ISearchKeywordContract$IKeywordPresenter iSearchKeywordContract$IKeywordPresenterAV2 = AV();
            String guideSearchBaseWord3 = searchResultParam7.getGuideSearchBaseWord();
            Intrinsics.checkNotNullExpressionValue(guideSearchBaseWord3, "getGuideSearchBaseWord(...)");
            String keyword2 = searchResultParam7.getKeyword();
            Intrinsics.checkNotNullExpressionValue(keyword2, "getKeyword(...)");
            iSearchKeywordContract$IKeywordPresenterAV2.LIZ(new C899580ZAr(guideSearchBaseWord3, null, keyword2, 2));
        }
        Context context = getContext();
        if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null) {
            C0Z1B.LIZIZ(fragmentActivity, new ALambdaS494S0200000_21(guideSearchWord, (GuideSearchWord) this, 5));
        }
        C1182980gmT.LIZ.getClass();
        C1182980gmT.LJIIJJI(2, null, null, 0L);
        uu(searchResultParam7, value2);
    }
}
