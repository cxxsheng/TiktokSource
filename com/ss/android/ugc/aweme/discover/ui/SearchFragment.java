package com.ss.android.ugc.aweme.discover.ui;

import X.AbstractC882860YdV;
import X.C0MF9;
import X.C0XH9;
import X.C0YWN;
import X.C0Z1B;
import X.C0Z27;
import X.C0Z2L;
import X.C0Z53;
import X.C0Z56;
import X.C0Z67;
import X.C0Z6J;
import X.C0Z8G;
import X.C0Z8N;
import X.C0Z8Z;
import X.C0ZAU;
import X.C0ZB3;
import X.C0ZC7;
import X.C0ZC8;
import X.C0ZCB;
import X.C0ZD4;
import X.C0ZD8;
import X.C0ZDO;
import X.C0ZDV;
import X.C0ZDW;
import X.C0ZIJ;
import X.C1020100cXl;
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
import X.C1179560ggx;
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
import X.C2122508Dc;
import X.C2380391I0c;
import X.C408901bg;
import X.C782370Ufo;
import X.C819590Vyk;
import X.C860160Xhz;
import X.C873460Y8f;
import X.C884730YgW;
import X.C885150YhC;
import X.C886140Yin;
import X.C886230Yiw;
import X.C888640Ymp;
import X.C888820Yn7;
import X.C890840YqN;
import X.C893000Ytr;
import X.C893480Yud;
import X.C893510Yug;
import X.C898990Z8k;
import X.C899050Z8q;
import X.C899460ZAf;
import X.C899580ZAr;
import X.C899990ZCg;
import X.C900140ZCv;
import X.C900160ZCx;
import X.C900850ZFo;
import X.C900880ZFr;
import X.C900890ZFs;
import X.C900910ZFu;
import X.InterfaceC1168100gOT;
import X.InterfaceC1175480gaN;
import X.InterfaceC1179700ghB;
import X.InterfaceC1512505pI;
import X.RunnableC897610Z3c;
import X.ViewTreeObserverOnGlobalLayoutListenerC898240Z5n;
import Y.ACListenerS34S0200000_21;
import Y.ACListenerS53S0100000_16;
import Y.AObjectS154S0100000_16;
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
import android.view.Window;
import android.widget.FrameLayout;
import androidx.core.util.Pair;
import androidx.core.view.NestedScrollingChild;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.bcm.api.model.BcmParams;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Logger;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.ButtonStyle;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.android.material.appbar.AppBarLayout;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.commercialize.egg.model.EasterEggPageParams;
import com.ss.android.ugc.aweme.commercialize.model.SearchAdInfo;
import com.ss.android.ugc.aweme.common.MobClick;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.common.adapter.BaseAdapter;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.crossplatform.SearchMonitorServiceImplDelegate;
import com.ss.android.ugc.aweme.discover.absettings.SearchFilterUseViewModelAB;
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
import com.ss.android.ugc.aweme.discover.model.SearchNilInfo;
import com.ss.android.ugc.aweme.discover.model.SearchPreventSuicide;
import com.ss.android.ugc.aweme.discover.model.SearchRequestStateViewModel;
import com.ss.android.ugc.aweme.discover.model.SearchStateViewModel;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.GlobalDoodleConfig;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.PoiClassFilterOptionStruct;
import com.ss.android.ugc.aweme.discover.model.suggest.SuggestViewModel;
import com.ss.android.ugc.aweme.discover.presenter.SearchUserProfileFragment;
import com.ss.android.ugc.aweme.discover.ui.SearchFragment;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.goods.card.GuideSearchData;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.mob.MobForAmpleShowManager;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.mob.SearchNewShowExperiment;
import com.ss.android.ugc.aweme.discover.viewmodel.SearchTagMobViewModel;
import com.ss.android.ugc.aweme.discover.widget.GuideSearchHeadView;
import com.ss.android.ugc.aweme.feed.experiment.SearchChunk2MsgRecordExperiment;
import com.ss.android.ugc.aweme.framework.ITabFeed;
import com.ss.android.ugc.aweme.framework.tab.TabFeedModel;
import com.ss.android.ugc.aweme.gold.newgold.SearchRefactorGoldHelper;
import com.ss.android.ugc.aweme.helper.ambient.ScrollHeadBgHelper;
import com.ss.android.ugc.aweme.helper.ambient.appbar.CorrectViewAmbientHelper;
import com.ss.android.ugc.aweme.keyword.ISearchKeywordContract$IKeywordPresenter;
import com.ss.android.ugc.aweme.search.chunk.InterruptibleDrawingRecyclerView;
import com.ss.android.ugc.aweme.search.components.filter.FilterBoard;
import com.ss.android.ugc.aweme.search.components.filter.FilterViewModel;
import com.ss.android.ugc.aweme.search.filter.FilterOption;
import com.ss.android.ugc.aweme.search.helper.SearchWordTypeManager;
import com.ss.android.ugc.aweme.search.mob.ISearchCommonMobParamProvider;
import com.ss.android.ugc.aweme.search.mob.SearchCommonMobParam;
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
import com.ss.android.ugc.aweme.search.vm.SearchUpdateDynamicTabViewModel;
import com.ss.android.ugc.aweme.settings.SearchCommodityTabRequestRollBackSettings;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.FpsMonitorFactory;
import com.ss.android.ugc.aweme.views.DoubleBallSwipeRefreshLayout;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ttm.player.MediaPlayer;
import java.io.Serializable;
import java.util.Iterator;
import java.util.LinkedHashMap;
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
public abstract class SearchFragment<D> extends SearchBaseFragment implements InterfaceC1512505pI, C0XH9<D>, C0Z56, InterfaceC1179700ghB, ITabFeed, InterfaceC1175480gaN, C0Z53 {
    public static final /* synthetic */ int H1 = 0;
    public FrameLayout A;
    public int B;
    public boolean C;
    public boolean H0;
    public TabFeedModel L;
    public MusicPlayHelper L0;
    public DoubleBallSwipeRefreshLayout M;
    public C899990ZCg N;
    public C900910ZFu P;
    public boolean P0;
    public C0ZB3 S;
    public BaseAdapter<D> T;
    public C1020100cXl U;
    public C1164630gIs V0;

    /* renamed from: X, reason: collision with root package name */
    public QueryCorrectInfo f9488X;

    /* renamed from: Y, reason: collision with root package name */
    public SearchNilInfo f9489Y;
    public long Z;
    public CorrectViewAmbientHelper b1;
    public C1166570gM0 p1;
    public RecyclerView q;
    public DmtStatusView r;
    public ViewGroup s;

    /* renamed from: t, reason: collision with root package name */
    public View f9490t;
    public View u;
    public SuggestViewModel u1;
    public SearchUpdateDynamicTabViewModel v1;
    public FrameLayout w;
    public boolean x1;
    public C1213540hZl y;
    public C893510Yug z;
    public Map<Integer, View> o = new LinkedHashMap();
    public final C1183050gma p = new C1183050gma(hashCode());
    public final Lazy v = C408901bg.LIZ(new ALambdaS852S0100000_21((SearchFragment) this, 517));
    public boolean x = true;
    public final Lazy D = C408901bg.LIZ(new ALambdaS852S0100000_21((SearchFragment) this, MediaPlayer.MEDIA_PLAYER_OPTION_MODULE_ID));
    public final Lazy E = C408901bg.LIZ(new ALambdaS852S0100000_21((SearchFragment) this, 521));
    public final Lazy F = C408901bg.LIZ(new ALambdaS852S0100000_21((SearchFragment) this, 520));
    public final Lazy G = C408901bg.LIZ(new ALambdaS852S0100000_21((SearchFragment) this, 522));
    public final Lazy H = C408901bg.LIZ(new ALambdaS852S0100000_21((SearchFragment) this, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_EXPIRED_LICENSE));
    public final Lazy I = C408901bg.LIZ(new ALambdaS852S0100000_21((SearchFragment) this, 524));

    /* renamed from: J, reason: collision with root package name */
    public final Lazy f9486J = C408901bg.LIZ(new ALambdaS852S0100000_21((SearchFragment) this, 515));
    public final Lazy K = C408901bg.LIZ(new ALambdaS852S0100000_21((SearchFragment) this, 518));

    /* renamed from: O, reason: collision with root package name */
    public final Lazy f9487O = C408901bg.LIZ(new ALambdaS852S0100000_21((SearchFragment) this, 519));
    public String Q = "";
    public final Lazy R = C408901bg.LIZ(new ALambdaS852S0100000_21((SearchFragment) this, 516));
    public boolean V = true;
    public boolean W = true;
    public final boolean g1 = C0Z8Z.LIZ();
    public final Lazy y1 = C408901bg.LIZ(new ALambdaS852S0100000_21((SearchFragment) this, 523));
    public final Lazy C1 = C408901bg.LIZ(new ALambdaS852S0100000_21((SearchFragment) this, 512));

    public abstract int GV();

    public /* synthetic */ void LLILZIL(String str) {
    }

    @Override // X.C0Z56
    public final /* synthetic */ void Nc() {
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

    public String cx() {
        return "";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.SearchBaseFragment, X.InterfaceC897950Z4k
    public final void d3() {
        this.V = true;
    }

    public abstract void eW();

    public abstract void fW(boolean z);

    public boolean gW() {
        return !(this instanceof SearchUserProfileFragment);
    }

    public LifecycleOwner getLifecycleOwner() {
        return this;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.SearchBaseFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/discover/ui/SearchFragment";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.SearchBaseFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "SearchFragment";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.SearchBaseFragment, X.InterfaceC897950Z4k
    public final void ik() {
        this.x = false;
    }

    public abstract void initAdapter();

    public abstract void initPresenter();

    public boolean mD() {
        return false;
    }

    public boolean mW() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.framework.ITabFeed
    public final void n() {
    }

    public abstract void nW();

    public void onLoadLatestResult(List<? extends D> list, boolean z) {
        Intrinsics.checkNotNullParameter(list, "list");
    }

    public boolean u(GuideSearchData guideSearchData) {
        return false;
    }

    @Override // X.C0Z56
    @Deprecated(message = "老筛选")
    public final void x() {
    }

    @Override // X.C0Z56
    public final /* synthetic */ void xF() {
    }

    @Override // com.ss.android.ugc.aweme.framework.ITabFeed
    public final TabFeedModel Ig() {
        return this.L;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.SearchBaseFragment, X.InterfaceC897950Z4k, X.C0Z56
    public final SearchResultParam LJJ() {
        return this.d;
    }

    @Override // X.C0XH9
    public final void showLoadLatestLoading() {
        cW();
    }

    @Override // X.C0Z56
    public final ISearchKeywordContract$IKeywordPresenter p() {
        return AV();
    }

    @Override // X.InterfaceC1176160gbT
    public final void Cy() {
        C900910ZFu c900910ZFu = this.P;
        if (c900910ZFu != null) {
            c900910ZFu.a.LJFF();
        }
    }

    @Override // X.InterfaceC1176160gbT
    public final void LJJJJI() {
        C1196550h8M c1196550h8M = C1196550h8M.a;
        getLifecycleOwner();
        c1196550h8M.LIZIZ(this);
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.SearchBaseFragment, X.InterfaceC897950Z4k
    public final void LLLLLL() {
        C1196550h8M c1196550h8M = C1196550h8M.a;
        getLifecycleOwner();
        c1196550h8M.LIZ(this);
    }

    public final View MV() {
        Object value = this.v.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (View) value;
    }

    public final GuideSearchHeadView NV() {
        return (GuideSearchHeadView) this.f9487O.getValue();
    }

    public final BaseAdapter<D> OV() {
        BaseAdapter<D> baseAdapter = this.T;
        if (baseAdapter != null) {
            return baseAdapter;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mSearchAdapter");
        return null;
    }

    public final C1178160geh SV() {
        return (C1178160geh) this.F.getValue();
    }

    public final C900880ZFr TV() {
        return (C900880ZFr) this.E.getValue();
    }

    public final C0ZDW UV() {
        return (C0ZDW) this.G.getValue();
    }

    public RecyclerView.LayoutManager getLayoutManager() {
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getActivity());
        linearLayoutManager.setOrientation(1);
        return linearLayoutManager;
    }

    public final RecyclerView getMRecyclerView() {
        RecyclerView recyclerView = this.q;
        if (recyclerView != null) {
            return recyclerView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mRecyclerView");
        return null;
    }

    public final DmtStatusView getMStatusView() {
        DmtStatusView dmtStatusView = this.r;
        if (dmtStatusView != null) {
            return dmtStatusView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mStatusView");
        return null;
    }

    public void showLoadEmpty() {
        if (!isViewValid()) {
            return;
        }
        ZV();
        jW(this);
    }

    public final String PV() {
        String str;
        C0ZDW c0zdwUV;
        C0ZDW c0zdwUV2 = UV();
        if (c0zdwUV2 == null || (str = c0zdwUV2.a) == null || str.length() == 0 || (c0zdwUV = UV()) == null) {
            return null;
        }
        return c0zdwUV.c;
    }

    @Override // X.C0Z56
    public final void RD() {
        String str;
        C0ZCB c0zcb;
        TabFeedModel tabFeedModel = this.L;
        if (tabFeedModel != null && (str = tabFeedModel.tabType) != null && (c0zcb = (C0ZCB) this.I.getValue()) != null) {
            c0zcb.Zk1(str, false);
        }
    }

    public final String RV() {
        String str;
        C0ZDW c0zdwUV;
        C0ZDW c0zdwUV2 = UV();
        if (c0zdwUV2 == null || (str = c0zdwUV2.a) == null || str.length() == 0 || (c0zdwUV = UV()) == null) {
            return null;
        }
        return c0zdwUV.a;
    }

    public final List<TabFeedModel> VV() {
        FragmentActivity activity = getActivity();
        if ((activity instanceof FragmentActivity) && activity != null) {
            return C1163990gHq.LIZ(activity).m9();
        }
        return C1170360gS7.LIZJ();
    }

    public void ZV() {
        rW(((C0ZAU) this.y1.getValue()).LIZ());
        jW(this);
        C0Z2L.LJIIIIZZ(o2());
    }

    public final String getCurrentTabName() {
        TabFeedModel tabFeedModelAl1;
        FragmentActivity activity = getActivity();
        if (!(activity instanceof FragmentActivity) || activity == null || (tabFeedModelAl1 = C1163990gHq.LIZ(activity).al1(GV())) == null) {
            return null;
        }
        return tabFeedModelAl1.tabName;
    }

    @Override // X.C0Z53
    public final void lt() {
        C1196550h8M c1196550h8M = C1196550h8M.a;
        getLifecycleOwner();
        c1196550h8M.LJFF(this, true);
        FrameLayout frameLayout = this.w;
        if (frameLayout != null) {
            ISearchFeelGoodUtils.DefaultImpls.removeFeelGoodEntrance$default(c1196550h8M, frameLayout, null, 2, null);
        }
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public void onPause() {
        C0Z8N c0z8n;
        super.onPause();
        C1213540hZl c1213540hZl = this.y;
        if (c1213540hZl != null) {
            c1213540hZl.cl1();
        }
        Object layoutManager = getMRecyclerView().getLayoutManager();
        if ((layoutManager instanceof C0Z8N) && (c0z8n = (C0Z8N) layoutManager) != null) {
            C0Z8G.LIZ.LJIILJJIL(c0z8n);
        }
    }

    public final void pW() {
        TransmitHandler transmitHandler = new TransmitHandler();
        QmiHandler.setName2(transmitHandler, "SearchFragment_searchDurationEndWarp");
        transmitHandler.post(new RunnableC897610Z3c(this));
    }

    public final void scrollToTop() {
        RecyclerView mRecyclerView = getMRecyclerView();
        if (mRecyclerView != null) {
            mRecyclerView.scrollToPosition(0);
        }
        TimonTransmit.android_view_View_postDelayed((View) this.f9486J.getValue(), new Runnable(this) { // from class: X.0ZCz
            public CallbackRunnable _d_p;
            public final /* synthetic */ SearchFragment<D> a;

            {
                this.a = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                if (this.a.isViewValid()) {
                    ((AppBarLayout) this.a.f9486J.getValue()).setExpanded(true);
                }
            }
        }, 400L);
    }

    @Override // X.C0XH9
    public final void showLoading() {
        boolean z = C0Z27.LIZ;
        if (C0Z27.LIZ) {
            TransmitHandler transmitHandler = new TransmitHandler();
            QmiHandler.setName2(transmitHandler, "SearchFragment_showLoading");
            transmitHandler.post(new Runnable(this) { // from class: X.0ZAn
                public CallbackRunnable _d_p;
                public final /* synthetic */ SearchFragment<D> a;

                {
                    this.a = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    if (this.a.getActivity() != null) {
                        this.a.cW();
                    }
                }
            });
            return;
        }
        cW();
    }

    public final void IV() {
        TransmitHandler transmitHandler = new TransmitHandler();
        QmiHandler.setName2(transmitHandler, "SearchFragment_searchDurationEndWarp");
        transmitHandler.post(new RunnableC897610Z3c(this));
        RD();
        this.P0 = false;
        TransmitHandler transmitHandler2 = new TransmitHandler();
        QmiHandler.setName2(transmitHandler2, "SearchFragment_finishRefresh");
        transmitHandler2.postDelayed(new Runnable(this) { // from class: X.0ZAo
            public CallbackRunnable _d_p;
            public final /* synthetic */ SearchFragment<D> a;

            {
                this.a = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                if (this.a.isViewValid()) {
                    this.a.oW(false);
                }
            }
        }, 500L);
    }

    public final GlobalDoodleConfig JV() {
        String currentTabName;
        FragmentActivity activity = getActivity();
        if (activity == null || (currentTabName = getCurrentTabName()) == null) {
            return null;
        }
        return ((GlobalDoodleViewModel) ViewModelProviders.of(activity).get(currentTabName, GlobalDoodleViewModel.class)).Yk1().getValue();
    }

    public final int KV() {
        if ((Intrinsics.areEqual(this.g, "hot_search_section_search") || Intrinsics.areEqual(this.g, "default_search_keyword")) && TextUtils.equals(this.e, zV())) {
            return 1;
        }
        return 0;
    }

    public final void cW() {
        DmtStatusView mStatusView;
        if (this.q != null && getMRecyclerView().getChildCount() > 0) {
            oW(true);
        } else {
            if (this.r == null || (mStatusView = getMStatusView()) == null) {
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
        C1213540hZl c1213540hZl = this.y;
        if (c1213540hZl != null) {
            c1213540hZl.gl1();
        }
        C1182980gmT c1182980gmT = C1182980gmT.LIZ;
        C1182980gmT.LIZ(this.p);
        ((LinkedHashMap) this.o).clear();
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public void onResume() {
        C0Z8N c0z8n;
        super.onResume();
        getMRecyclerView();
        SystemClock.uptimeMillis();
        this.x1 = false;
        C1213540hZl c1213540hZl = this.y;
        if (c1213540hZl != null) {
            c1213540hZl.el1();
        }
        View view = getView();
        if (C899050Z8q.LIZ) {
            C886230Yiw.LIZIZ(-1, view);
        }
        Object layoutManager = getMRecyclerView().getLayoutManager();
        if ((layoutManager instanceof C0Z8N) && (c0z8n = (C0Z8N) layoutManager) != null) {
            C0Z8G.LIZ.LJIILIIL(c0z8n);
        }
    }

    @Override // X.C0XH9
    public final void showLoadMoreLoading() {
        if (!isViewValid()) {
            return;
        }
        OV().showLoadMoreLoading();
        if (MV().getVisibility() == 0) {
            MV().setVisibility(8);
        }
    }

    public void dW() {
        if (EV()) {
            return;
        }
        E(null);
        if (OV().isShowFooter()) {
            OV().setShowFooter(false);
            OV().notifyDataSetChanged();
        }
        C1181120gjT.LIZLLL("SearchNotifyLog", "clean data , method : invokeShowNetWorkError ");
        C1181120gjT.LIZLLL("SearchNotifyLog", "clean data");
        OV().setData(null);
        DmtStatusView mStatusView = getMStatusView();
        if (mStatusView != null) {
            mStatusView.showError();
        }
        if (this.f != C1165780gKj.LIZIZ) {
            DmtToast.makeNegativeToast(getActivity(), R.string.network_unavailable).show();
        }
    }

    public final void initStatusView() {
        DmtDefaultStatus.Builder builder = new DmtDefaultStatus.Builder(getContext());
        builder.title(R.string.__res_0x7f11b48d);
        builder.desc(R.string.__res_0x7f11b489);
        builder.button(ButtonStyle.BORDER, R.string.__res_0x7f11b495, new ACListenerS53S0100000_16(this, 50));
        builder.needLimitedRefreshWhenFestival();
        DmtDefaultStatus dmtDefaultStatusBuild = builder.build();
        DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(getContext());
        builderCreateDefaultBuilder.setErrorViewStatus(dmtDefaultStatusBuild);
        InterfaceC1168100gOT interfaceC1168100gOTLIZ = C1168060gOP.LIZ(getContext());
        Context context = getContext();
        Intrinsics.checkNotNull(context);
        builderCreateDefaultBuilder.setEmptyView(interfaceC1168100gOTLIZ.LJJIII(getPageIndex(), context));
        DmtStatusView mStatusView = getMStatusView();
        if (mStatusView != null) {
            mStatusView.setBuilder(builderCreateDefaultBuilder);
        }
    }

    public final void initViewModel() {
        NextLiveData<Boolean> nextLiveDataYk1;
        FragmentActivity activity = getActivity();
        if (activity != null) {
            this.V0 = (C1164630gIs) ViewModelProviders.of(activity).get(C1164630gIs.class);
            this.L0 = (MusicPlayHelper) ViewModelProviders.of(activity).get(MusicPlayHelper.class);
            SearchRequestStateViewModel.Companion.getClass();
            SearchRequestStateViewModel.Companion.LIZ(activity);
            this.z = C893480Yud.LIZ(activity);
            PopWindowViewModel popWindowViewModel = (PopWindowViewModel) ViewModelProviders.of(activity).get(PopWindowViewModel.class);
            if (popWindowViewModel != null && (nextLiveDataYk1 = popWindowViewModel.Yk1()) != null) {
                nextLiveDataYk1.observe(activity, new AObjectS154S0100000_16(this, 3));
            }
            this.u1 = (SuggestViewModel) ViewModelProviders.of(activity).get(SuggestViewModel.class);
            if (C898990Z8k.LIZ) {
                this.v1 = (SearchUpdateDynamicTabViewModel) ViewModelProviders.of(activity).get(SearchUpdateDynamicTabViewModel.class);
            }
        }
        this.y = (C1213540hZl) ViewModelProviders.of(this).get(C1213540hZl.class);
    }

    public void loadMore() {
        String correctedKeyword;
        SearchResultParam searchResultParam;
        String keyword;
        QueryCorrectInfo queryCorrectInfo;
        if (isViewValid() && !this.P0) {
            String str = "";
            SearchEnterParam searchEnterParam = null;
            if (AV() != null) {
                String editText = AV().getEditText();
                C899580ZAr keyword2 = AV().getKeyword();
                if (keyword2 != null && !TextUtils.equals(editText, keyword2.LIZ)) {
                    AV().LIZ(new C899580ZAr(editText, "", null, 4));
                    SearchResultParam searchResultParam2 = this.c;
                    if (searchResultParam2 != null) {
                        Intrinsics.checkNotNull(searchResultParam2);
                        searchEnterParam = searchResultParam2.getSearchEnterParam();
                    }
                    SearchHistoryManager.LJ(searchEnterParam).LJI(new SearchHistory(editText, 0));
                    final SearchResultParam searchResultParam3 = new SearchResultParam();
                    searchResultParam3.setSearchFrom("related_search_keywords");
                    searchResultParam3.setKeyword(editText);
                    View view = getView();
                    if (view != null) {
                        TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0Ygj
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                SearchResultParam searchResultParam4 = searchResultParam3;
                                Intrinsics.checkNotNull(searchResultParam4);
                                EventBusWrapper.post(new C884830Ygg(searchResultParam4));
                            }
                        });
                        return;
                    }
                    return;
                }
            }
            C1183110gmg c1183110gmg = C1183110gmg.LIZ;
            C1183110gmg.LJ(this.d, getPageIndex(), o2(), null, null);
            QueryCorrectInfo queryCorrectInfo2 = this.f9488X;
            if (queryCorrectInfo2 == null || queryCorrectInfo2.getCorrectedLevel() != 2 || (queryCorrectInfo = this.f9488X) == null || (correctedKeyword = queryCorrectInfo.getCorrectedKeyword()) == null) {
                correctedKeyword = "";
            }
            SearchResultParam searchResultParam4 = this.c;
            if (searchResultParam4 != null && searchResultParam4.fromGuideSearch() && (searchResultParam = this.c) != null && (keyword = searchResultParam.getKeyword()) != null) {
                str = keyword;
            }
            AV().LIZ(new C899580ZAr(zV(), correctedKeyword, str));
            eW();
        }
    }

    @Override // X.C0Z56
    public final void E0(SearchNilInfo searchNilInfo) {
        this.f9489Y = searchNilInfo;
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
        this.L = tabFeedModel;
    }

    @Subscribe
    public final void onShowLoadingEvent(C873460Y8f event) {
        Intrinsics.checkNotNullParameter(event, "event");
        oW(event.LIZ);
    }

    @Override // X.C0XH9
    public final void showLoadLatestError(Exception e) {
        Intrinsics.checkNotNullParameter(e, "e");
        aW(e);
    }

    @Override // X.C0Z53
    public final void K5(FeelGoodEntranceParams params) {
        FrameLayout frameLayout;
        Intrinsics.checkNotNullParameter(params, "params");
        if (getActivity() != null && (frameLayout = this.w) != null) {
            ISearchFeelGoodUtils.DefaultImpls.showFeelGoodView$default(C1196550h8M.a, this, frameLayout, params, null, null, 24, null);
        }
    }

    public void XV(boolean z) {
        IV();
        if (!z) {
            OV().LLLLLLLLLL();
        } else {
            OV().resetLoadMoreState();
        }
    }

    @Override // X.C0XH9
    public final void showLoadError(Exception e) {
        Intrinsics.checkNotNullParameter(e, "e");
        if (!isViewValid()) {
            return;
        }
        aW(e);
        jW(this);
    }

    public static void jW(final SearchFragment searchFragment) {
        C0Z67 c0z67;
        searchFragment.getClass();
        final long jCurrentTimeMillis = System.currentTimeMillis();
        NestedScrollingChild mRecyclerView = searchFragment.getMRecyclerView();
        if ((mRecyclerView instanceof C0Z67) && (c0z67 = (C0Z67) mRecyclerView) != null) {
            c0z67.LJIILLIIL(jCurrentTimeMillis);
        }
        Runnable runnable = new Runnable(searchFragment) { // from class: X.0ZC9
            public CallbackRunnable _d_p;
            public final /* synthetic */ SearchFragment<Object> a;

            {
                this.a = searchFragment;
            }

            @Override // java.lang.Runnable
            public final void run() {
                String str;
                SearchFluencyMonitor searchFluencyMonitorLIZ;
                C0Z67 c0z672;
                View view = this.a.getView();
                if (view != null) {
                    final SearchFragment<Object> searchFragment2 = this.a;
                    TimonTransmit.android_view_View_postDelayed(view, new Runnable() { // from class: X.0Z3f
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            C0Z2L.LJIIIZ(searchFragment2.o2());
                        }
                    }, 100L);
                }
                C1182980gmT c1182980gmT = C1182980gmT.LIZ;
                SearchResultShowEvent searchResultShowEventLJIIIIZZ = C1182980gmT.LJIIIIZZ(this.a.d);
                SearchFragment<Object> searchFragment3 = this.a;
                long j = jCurrentTimeMillis;
                NestedScrollingChild mRecyclerView2 = searchFragment3.getMRecyclerView();
                C1183010gmW c1183010gmWLJI = null;
                if ((mRecyclerView2 instanceof C0Z67) && (c0z672 = (C0Z67) mRecyclerView2) != null) {
                    c1183010gmWLJI = c0z672.LJI(j);
                }
                searchResultShowEventLJIIIIZZ.LJLILLLLZI = c1183010gmWLJI;
                C1182980gmT.LIZIZ(this.a.p);
                this.a.RD();
                this.a.getClass();
                FragmentActivity activity = this.a.getActivity();
                if (activity != null) {
                    C0Z6J.LIZ(activity).Yk1();
                }
                C1213540hZl c1213540hZl = this.a.y;
                if (c1213540hZl != null) {
                    c1213540hZl.fl1();
                }
                if (activity != null && (searchFluencyMonitorLIZ = C890840YqN.LIZ(this.a)) != null) {
                    searchFluencyMonitorLIZ.el1();
                }
                C1169800gRD c1169800gRDLIZ = C1169910gRO.LIZ(activity);
                When when = When.SEARCH_RESULT_PAGE_REFRESH_FINISH;
                TabFeedModel tabFeedModel = this.a.L;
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
        View view = searchFragment.getView();
        if (view != null) {
            TimonTransmit.android_view_View_post(view, runnable);
        }
    }

    @Override // X.C0Z56
    public final void LLJJJIL(SearchAdInfo searchAdInfo) {
        if (searchAdInfo != null && searchAdInfo.getEasterEggInfo() != null) {
            nW();
            EasterEggPageParams easterEggPageParams = new EasterEggPageParams();
            easterEggPageParams.setEasterEggInfo(searchAdInfo.getEasterEggInfo());
            easterEggPageParams.setKeyWords(zV());
            easterEggPageParams.setEnterFrom(this.j);
            easterEggPageParams.setEnterMethod(this.h);
            SearchInternal.LJ(getActivity(), easterEggPageParams);
        }
    }

    public void YV(boolean z) {
        IV();
        OV().setShowFooter(true);
        if (!z) {
            OV().LLLLLLLLLL();
        } else {
            OV().resetLoadMoreState();
        }
        DmtStatusView mStatusView = getMStatusView();
        if (mStatusView != null) {
            mStatusView.reset();
        }
    }

    public final View _$_findCachedViewById(int i) {
        if (this.o == null) {
            this.o = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.o.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this.o.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    public final void aW(Exception e) {
        Intrinsics.checkNotNullParameter(e, "e");
        DmtDefaultStatus dmtDefaultStatusLIZIZ = C0ZAU.LIZIZ((C0ZAU) this.y1.getValue(), null, e, 1);
        if (dmtDefaultStatusLIZIZ != null) {
            rW(dmtDefaultStatusLIZIZ);
            C0Z2L.LJIIIIZZ(o2());
        } else {
            C819590Vyk.LJ(getContext(), e);
            ZV();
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
                    this.V = true;
                    sW(false, false);
                }
            }
        }
    }

    @Override // X.C0XH9
    public final void showLoadMoreError(Exception e) {
        Intrinsics.checkNotNullParameter(e, "e");
        if (!isViewValid()) {
            return;
        }
        IV();
        OV().showLoadMoreError();
        C1170960gT5.LIZIZ("result", o2(), e);
        C1183110gmg.LIZ.LIZ(1, this.d);
    }

    public void HV(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.cj);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        RecyclerView recyclerView = (RecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        Intrinsics.checkNotNullParameter(recyclerView, "<set-?>");
        this.q = recyclerView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.uiz);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        DmtStatusView dmtStatusView = (DmtStatusView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        Intrinsics.checkNotNullParameter(dmtStatusView, "<set-?>");
        this.r = dmtStatusView;
        DmtStatusView mStatusView = getMStatusView();
        DoubleBallSwipeRefreshLayout doubleBallSwipeRefreshLayout = null;
        if (mStatusView != null) {
            mStatusView.setBackground(null);
        }
        DmtStatusView mStatusView2 = getMStatusView();
        Intrinsics.checkNotNull(mStatusView2);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(mStatusView2, new ACListenerS34S0200000_21(this, mStatusView2, 36));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.e56);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        FrameLayout frameLayout = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        Intrinsics.checkNotNullParameter(frameLayout, "<set-?>");
        this.A = frameLayout;
        DoubleBallSwipeRefreshLayout doubleBallSwipeRefreshLayout2 = (DoubleBallSwipeRefreshLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.vua);
        if (doubleBallSwipeRefreshLayout2 != null) {
            doubleBallSwipeRefreshLayout2.setDoNotCatchException(true);
            doubleBallSwipeRefreshLayout = doubleBallSwipeRefreshLayout2;
        }
        this.M = doubleBallSwipeRefreshLayout;
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration newConfig) {
        boolean z;
        boolean z2;
        FragmentActivity activity;
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        if (OV() instanceof AbstractC882860YdV) {
            BaseAdapter<D> baseAdapterOV = OV();
            Intrinsics.checkNotNull(baseAdapterOV, "null cannot be cast to non-null type com.ss.android.ugc.aweme.discover.adapter.SearchBaseAdapter<D of com.ss.android.ugc.aweme.discover.ui.SearchFragment>");
            C884730YgW.LIZ(getMRecyclerView(), ((AbstractC882860YdV) baseAdapterOV).D);
        }
        int i = newConfig.orientation;
        boolean z3 = true;
        if (i != this.B) {
            this.B = i;
            View view = getView();
            int i2 = newConfig.screenWidthDp;
            if (C899050Z8q.LIZ) {
                C886230Yiw.LIZIZ(i2, view);
            }
            z = true;
        } else {
            z = false;
        }
        if (Build.VERSION.SDK_INT >= 24 && getActivity() != null && (activity = getActivity()) != null && activity.isInMultiWindowMode()) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2 == this.C) {
            z3 = false;
        }
        this.C = z2;
        if (C860160Xhz.LIZ && !z) {
            if (z3 || C1211300hW9.LIZIZ()) {
                View view2 = getView();
                int i3 = newConfig.screenWidthDp;
                if (C899050Z8q.LIZ) {
                    C886230Yiw.LIZIZ(i3, view2);
                }
            }
        }
    }

    public final void rW(DmtDefaultStatus status) {
        Intrinsics.checkNotNullParameter(status, "status");
        IV();
        if (OV().isShowFooter()) {
            OV().setShowFooter(false);
            OV().notifyDataSetChanged();
        }
        C1181120gjT.LIZLLL("SearchNotifyLog", "clean data , method : showStatus ");
        C1181120gjT.LIZLLL("SearchNotifyLog", "clean data");
        View statusView = null;
        OV().setData(null);
        DmtStatusView mStatusView = getMStatusView();
        if (mStatusView != null) {
            statusView = mStatusView.getStatusView(1);
        }
        if (statusView instanceof C1186290gro) {
            ((C1186290gro) statusView).setSearchNilInfo(this.f9489Y);
        }
        DmtStatusView mStatusView2 = getMStatusView();
        if (mStatusView2 != null) {
            C899460ZAf.LIZ(mStatusView2, status);
        }
        fW(false);
    }

    public final boolean tW(RecyclerView recyclerView) {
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
                            if (iIntValue2 <= OV().getData().size()) {
                                SearchResultStatistics.INSTANCE.addShownList(OV().getData().subList(iIntValue, iIntValue2));
                                return true;
                            }
                            return true;
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ui.sea155", "oitsho7", "java/lang/Exception", ProfileManager.VERSION);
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
    public final void E(QueryCorrectInfo queryCorrectInfo) {
        Context context;
        if (!isViewValid()) {
            return;
        }
        this.f9488X = queryCorrectInfo;
        if (queryCorrectInfo == null) {
            CorrectViewAmbientHelper correctViewAmbientHelper = this.b1;
            if (correctViewAmbientHelper != null) {
                correctViewAmbientHelper.LIZJ();
            }
            C0ZB3 c0zb3 = this.S;
            if (c0zb3 != null) {
                c0zb3.setVisibility(8);
            }
        } else if (this.S == null && getContext() != null) {
            Context context2 = getContext();
            Intrinsics.checkNotNull(context2);
            this.S = new C0ZB3(context2);
            if (getPageIndex() == C1165780gKj.LIZIZ && (context = getContext()) != null) {
                this.b1 = new CorrectViewAmbientHelper(context, this.S);
                Context context3 = getContext();
                Intrinsics.checkNotNull(context3, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                ScrollHeadBgHelper scrollHeadBgHelper = C0ZIJ.LIZIZ((FragmentActivity) context3).e;
                if (scrollHeadBgHelper != null) {
                    scrollHeadBgHelper.l = this.b1;
                }
            }
            ViewGroup viewGroup = (ViewGroup) this.R.getValue();
            C0ZB3 c0zb32 = this.S;
            Intrinsics.checkNotNull(c0zb32);
            viewGroup.addView(c0zb32, 0);
            C0ZB3 c0zb33 = this.S;
            if (c0zb33 != null) {
                c0zb33.setVisibility(8);
            }
        }
        CorrectViewAmbientHelper correctViewAmbientHelper2 = this.b1;
        if (correctViewAmbientHelper2 != null) {
            correctViewAmbientHelper2.LIZJ();
        }
        if (!C0ZDO.LIZ(getActivity()) && queryCorrectInfo != null) {
            CorrectViewAmbientHelper correctViewAmbientHelper3 = this.b1;
            if (correctViewAmbientHelper3 != null) {
                String strZV = zV();
                correctViewAmbientHelper3.LJIILIIL = queryCorrectInfo;
                correctViewAmbientHelper3.LJIILJJIL = strZV;
            }
            C0ZB3 c0zb34 = this.S;
            if (c0zb34 != null) {
                c0zb34.LIZ(queryCorrectInfo, zV(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(c0zb34.getContext(), R.color.TextPrimary), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(c0zb34.getContext(), R.color.__res_0x7f0601f2), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(c0zb34.getContext(), R.color.__res_0x7f0601f2));
            }
        } else {
            CorrectViewAmbientHelper correctViewAmbientHelper4 = this.b1;
            if (correctViewAmbientHelper4 != null) {
                correctViewAmbientHelper4.LIZ(queryCorrectInfo, zV());
            }
            if (queryCorrectInfo == null) {
                return;
            }
        }
        if (queryCorrectInfo.getCorrectedLevel() == 2) {
            ISearchKeywordContract$IKeywordPresenter iSearchKeywordContract$IKeywordPresenterAV = AV();
            String strZV2 = zV();
            String correctedKeyword = queryCorrectInfo.getCorrectedKeyword();
            if (correctedKeyword == null) {
                correctedKeyword = "";
            }
            iSearchKeywordContract$IKeywordPresenterAV.LIZ(new C899580ZAr(strZV2, correctedKeyword, null, 4));
        }
    }

    @Override // X.C0Z56
    public final void El(ISearchBusinessModel iSearchBusinessModel) {
        int iHashCode;
        String strZV;
        String str;
        String str2;
        String str3;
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
            c1189170gwS.LIZLLL = getPageIndex();
            FragmentActivity activity2 = getActivity();
            if (activity2 != null) {
                iHashCode2 = activity2.hashCode();
            }
            c1178580gfN.LIZLLL(iHashCode2, c1189170gwS);
            iSearchCommonMobParamProvider = c1189170gwS;
        }
        int pageIndex = getPageIndex();
        SearchCommonMobParam searchCommonMobParam = new SearchCommonMobParam();
        String strLIZIZ = C1164640gIt.LIZIZ(iSearchBusinessModel);
        String str4 = "";
        if (strLIZIZ == null) {
            strLIZIZ = "";
        }
        searchCommonMobParam.LIZ = strLIZIZ;
        if (!SearchNewShowExperiment.LIZIZ ? (strZV = zV()) == null : !((searchResultParam = this.d) != null && (strZV = searchResultParam.getKeyword()) != null)) {
            strZV = "";
        }
        searchCommonMobParam.LIZIZ = strZV;
        C0ZDW c0zdwUV = UV();
        if (c0zdwUV == null || (str = c0zdwUV.b) == null) {
            str = "";
        }
        searchCommonMobParam.LIZLLL = str;
        iSearchCommonMobParamProvider.LIZLLL(pageIndex, searchCommonMobParam);
        C0ZDW c0zdwLIZIZ = C888640Ymp.LIZIZ();
        if (c0zdwLIZIZ != null && (str2 = c0zdwLIZIZ.g) != null) {
            C0ZDW c0zdwUV2 = UV();
            if (c0zdwUV2 != null && (str3 = c0zdwUV2.b) != null) {
                str4 = str3;
            }
            if (Intrinsics.areEqual(str4, "general")) {
                Lazy<MobForAmpleShowManager> lazy = MobForAmpleShowManager.LIZLLL;
                C0ZD8.LIZ().LIZIZ(str2);
            }
        }
    }

    public void Zj(GlobalDoodleConfig globalDoodleConfig) {
        String currentTabName;
        List<PoiClassFilterOptionStruct> list;
        List<PoiClassFilterOptionStruct> list2;
        FragmentActivity activity = getActivity();
        if (activity != null && (currentTabName = getCurrentTabName()) != null) {
            ((GlobalDoodleViewModel) ViewModelProviders.of(activity).get(currentTabName, GlobalDoodleViewModel.class)).Yk1().setValue(globalDoodleConfig);
            if (ABManager.getInstance().getIntValue(true, "replace_filter_bar_logic", 31744, 0) == 1) {
                C899990ZCg c899990ZCg = this.N;
                if (c899990ZCg != null) {
                    Long lValueOf = null;
                    if (globalDoodleConfig != null) {
                        list2 = globalDoodleConfig.filterSettings;
                        lValueOf = Long.valueOf(globalDoodleConfig.filterEntranceShowDot);
                    } else {
                        list2 = null;
                    }
                    c899990ZCg.LIZ(lValueOf, list2);
                    return;
                }
                return;
            }
            if (globalDoodleConfig == null || (list = globalDoodleConfig.filterSettings) == null) {
                return;
            }
            if (!ComplianceServiceProvider.businessService().isGuestMode()) {
                Iterator<PoiClassFilterOptionStruct> it = list.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    if (it.next().filterStyle == 1) {
                        if (SearchFilterUseViewModelAB.LIZ()) {
                            C782370Ufo c782370Ufo = (C782370Ufo) this.H.getValue();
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
                    C782370Ufo c782370Ufo2 = (C782370Ufo) this.H.getValue();
                    if (c782370Ufo2 != null) {
                        C1175930gb6.LIZJ(0, c782370Ufo2);
                    }
                } else {
                    C1175930gb6.LIZIZ(0);
                }
            }
            long j = globalDoodleConfig.filterEntranceShowDot;
            int iGV = GV();
            if (iGV < 0) {
                return;
            }
            Lazy lazy = FilterSettingsModel.LIZ;
            if (!mW()) {
                j = 0;
            }
            FilterSettingsModel.LJ(iGV, j, list);
        }
    }

    public void hW(SearchResultParam param) {
        String searchFrom;
        C900910ZFu c900910ZFu;
        int iHashCode;
        Intrinsics.checkNotNullParameter(param, "param");
        SearchResultParam searchResultParamCopy = param.copy();
        this.c = searchResultParamCopy;
        if (searchResultParamCopy != null) {
            searchResultParamCopy.setIndex(getPageIndex());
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
                this.Q = param.getSugType();
            }
        } else {
            String keyword = param.getKeyword();
            Intrinsics.checkNotNullExpressionValue(keyword, "getKeyword(...)");
            this.e = keyword;
        }
        if (!param.fromGuideSearch() && (c900910ZFu = this.P) != null) {
            c900910ZFu.a.LJIIJ();
        }
    }

    public final void oW(boolean z) {
        DoubleBallSwipeRefreshLayout doubleBallSwipeRefreshLayout;
        View view;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        TabFeedModel tabFeedModelAl1;
        DoubleBallSwipeRefreshLayout doubleBallSwipeRefreshLayout2;
        if (!isDetached() && isAdded() && !isDestroyed()) {
            this.P0 = z;
            if (z) {
                if (!EV()) {
                    MV().setVisibility(0);
                    C900910ZFu c900910ZFu = this.P;
                    if (c900910ZFu != null) {
                        Intrinsics.checkNotNull(c900910ZFu);
                        if (c900910ZFu.b && (NV() instanceof C1179560ggx)) {
                            GuideSearchHeadView guideSearchHeadViewNV = NV();
                            Intrinsics.checkNotNull(guideSearchHeadViewNV, "null cannot be cast to non-null type com.ss.android.ugc.aweme.discover.widget.GuideSearchWithFilterHeadView");
                            ((C1179560ggx) guideSearchHeadViewNV).getFilterContainer().setEnabled(false);
                        }
                    }
                    DoubleBallSwipeRefreshLayout doubleBallSwipeRefreshLayout3 = this.M;
                    if (doubleBallSwipeRefreshLayout3 != null && doubleBallSwipeRefreshLayout3.isRefreshing() && (doubleBallSwipeRefreshLayout2 = this.M) != null) {
                        doubleBallSwipeRefreshLayout2.setRefreshing(false);
                    }
                }
            } else {
                DoubleBallSwipeRefreshLayout doubleBallSwipeRefreshLayout4 = this.M;
                if (doubleBallSwipeRefreshLayout4 != null && doubleBallSwipeRefreshLayout4.isRefreshing() && (doubleBallSwipeRefreshLayout = this.M) != null) {
                    doubleBallSwipeRefreshLayout.setRefreshing(false);
                }
                C900910ZFu c900910ZFu2 = this.P;
                if (c900910ZFu2 != null) {
                    Intrinsics.checkNotNull(c900910ZFu2);
                    if (c900910ZFu2.b && (NV() instanceof C1179560ggx)) {
                        GuideSearchHeadView guideSearchHeadViewNV2 = NV();
                        Intrinsics.checkNotNull(guideSearchHeadViewNV2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.discover.widget.GuideSearchWithFilterHeadView");
                        ((C1179560ggx) guideSearchHeadViewNV2).getFilterContainer().setEnabled(true);
                    }
                }
                MV().setVisibility(8);
            }
            if (this.p1 == null && (view = getView()) != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.w9s)) != null) {
                FragmentActivity activity = getActivity();
                C1166570gM0 c1166570gM0 = null;
                str = null;
                str = null;
                String str = null;
                if (activity != null) {
                    FragmentActivity activity2 = getActivity();
                    if ((activity2 instanceof FragmentActivity) && activity2 != null && (tabFeedModelAl1 = C1163990gHq.LIZ(activity2).al1(GV())) != null) {
                        str = tabFeedModelAl1.tabType;
                    }
                    c1166570gM0 = new C1166570gM0(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, this, activity, str);
                }
                this.p1 = c1166570gM0;
            }
            C1894850zIe c1894850zIe = SearchRefactorGoldHelper.LIZ;
            SearchRefactorGoldHelper.LJII(!z, this.p1, this.c);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            Serializable serializable = arguments.getSerializable("search_key");
            Intrinsics.checkNotNull(serializable, "null cannot be cast to non-null type com.ss.android.ugc.aweme.search.model.SearchResultParam");
            hW((SearchResultParam) serializable);
        }
        if (C0Z27.LIZ) {
            SearchResultParam searchResultParam = this.c;
            if (searchResultParam != null) {
                hW(searchResultParam);
            }
            initViewModel();
            initPresenter();
        }
        FragmentActivity activity = getActivity();
        Intrinsics.checkNotNull(activity);
        SearchStateViewModel searchStateViewModelYk1 = SearchStateViewModel.Yk1(activity);
        Intrinsics.checkNotNullExpressionValue(searchStateViewModelYk1, "get(...)");
        TabFeedModel tabFeedModelZk1 = null;
        searchStateViewModelYk1.searchState.observe(this, new AObjectS159S0100000_21(this, 309));
        if (bundle != null) {
            this.x1 = true;
        }
        if (ABManager.getInstance().getIntValue(true, "replace_filter_bar_logic", 31744, 0) == 1) {
            C899990ZCg c899990ZCg = new C899990ZCg();
            this.N = c899990ZCg;
            FragmentActivity activity2 = getActivity();
            boolean zMW = mW();
            FragmentActivity activity3 = getActivity();
            if (activity3 != null) {
                tabFeedModelZk1 = C1163990gHq.LIZ(activity3).Zk1(getPageIndex());
            }
            if (activity2 != null) {
                c899990ZCg.LIZ = (C782370Ufo) ViewModelProviders.of(activity2).get(C782370Ufo.class);
            }
            c899990ZCg.LIZJ = activity2;
            c899990ZCg.LIZIZ = Boolean.valueOf(zMW);
            c899990ZCg.LIZLLL = tabFeedModelZk1;
        }
    }

    public void setBackground(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.xci);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        if (!Intrinsics.areEqual(o2(), "live") && !Intrinsics.areEqual(o2(), "ecommerce")) {
            if (Intrinsics.areEqual(o2(), UGCMonitor.TYPE_VIDEO)) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f060040));
                return;
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackground(null);
                return;
            }
        }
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
            TabFeedModel tabFeedModel = this.L;
            if (tabFeedModel != null && (str2 = tabFeedModel.tabType) != null) {
                str3 = str2;
            }
            c1169800gRDLIZ.LIZJ(when, new C0ZC8(str3));
        } else {
            C1169800gRD c1169800gRDLIZ2 = C1169910gRO.LIZ(getActivity());
            When when2 = When.SEARCH_RESULT_PAGE_HIDE;
            TabFeedModel tabFeedModel2 = this.L;
            if (tabFeedModel2 != null && (str = tabFeedModel2.tabType) != null) {
                str3 = str;
            }
            c1169800gRDLIZ2.LIZJ(when2, new C0ZC8(str3));
        }
        sW(true, false);
        if (z) {
            C1176270gbe.LJIIL = getPageIndex();
            C1176270gbe.LJI(false);
            C1196550h8M c1196550h8M = C1196550h8M.a;
            getLifecycleOwner();
            c1196550h8M.LIZ(this);
            SearchResultSessionFinishMobEvent searchResultSessionFinishMobEvent = SearchResultSessionFinishMobEvent.LJJIFFI;
            long jCurrentTimeMillis = System.currentTimeMillis();
            searchResultSessionFinishMobEvent.getClass();
            SearchResultSessionFinishMobEvent.LJJII = jCurrentTimeMillis;
            C1213540hZl c1213540hZl = this.y;
            if (c1213540hZl != null) {
                c1213540hZl.el1();
            }
        } else {
            FrameLayout frameLayout = this.w;
            if (frameLayout != null) {
                ISearchFeelGoodUtils.DefaultImpls.hideFeelGoodTips$default(C1196550h8M.a, frameLayout, null, 2, null);
            }
            C1196550h8M c1196550h8M2 = C1196550h8M.a;
            getLifecycleOwner();
            c1196550h8M2.LIZIZ(this);
            C1213540hZl c1213540hZl2 = this.y;
            if (c1213540hZl2 != null) {
                c1213540hZl2.cl1();
            }
        }
        if (this.H0 && !z) {
            SearchResultSessionFinishMobEvent.LJJIFFI.logSearchSessionFinish(this.c, null, this);
        }
        if (this.H0 != z && (c893510Yug = this.z) != null) {
            c893510Yug.bl1(new C893000Ytr(o2(), z), "search_fragment_status");
        }
        this.H0 = z;
    }

    @Override // com.ss.android.ugc.aweme.framework.ITabFeed, com.ss.android.ugc.aweme.search.smart.api.ITabFeatureCenterProvider
    public final void createTabFeatureCenter(String tabType, FragmentActivity fragmentActivity) {
        ISearchFeatureCenterManager searchFeatureCenterManager;
        Intrinsics.checkNotNullParameter(tabType, "tabType");
        if (fragmentActivity != null && (searchFeatureCenterManager = SearchSmartServiceImpl.LIZ().getSearchFeatureCenterManager(fragmentActivity)) != null) {
            searchFeatureCenterManager.addFeatureCenter(tabType);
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
        if (iSearchCommonMobParamProviderLIZ != null && (searchCommonMobParamLJII = iSearchCommonMobParamProviderLIZ.LJII(GV())) != null) {
            str = searchCommonMobParamLJII.LIZ;
        } else {
            str = null;
        }
        bcmParams.put("search_id", str);
        pageParams.put("page_show", bcmParams);
        return pageParams;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onLoadMoreResult(List<? extends D> list, boolean z) {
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
        XV(z);
        C0Z2L.LJII(o2());
        OV().LLLLZI(list);
        C1170960gT5.LIZLLL("result", o2());
        View view = getView();
        if (view != null) {
            TimonTransmit.android_view_View_post(view, new Runnable(this) { // from class: X.0ZAl
                public CallbackRunnable _d_p;
                public final /* synthetic */ SearchFragment<D> a;

                {
                    this.a = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    C1183110gmg c1183110gmg = C1183110gmg.LIZ;
                    C1183120gmh c1183120gmhLIZLLL = C1183110gmg.LIZLLL(this.a.d);
                    c1183120gmhLIZLLL.LJIIIIZZ();
                    c1183120gmhLIZLLL.LJ();
                    c1183120gmhLIZLLL.LJFF(0);
                    c1183120gmhLIZLLL.LIZLLL();
                }
            });
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onRefreshResult(List<? extends D> list, boolean z) {
        Intrinsics.checkNotNullParameter(list, "list");
        if (!isViewValid()) {
            return;
        }
        if (!list.isEmpty()) {
            TransmitHandler transmitHandler = JatoSearchTool.LIZ;
            JatoSearchTool.LIZ(new int[]{2, 8, 16, 1}, 1000L, JatoTrigger.ON_REFRESH);
        }
        YV(z);
        C0Z2L.LJI(o2());
        OV().setData(list);
        jW(this);
        View view = getView();
        Intrinsics.checkNotNull(view);
        view.requestLayout();
        fW(true);
        scrollToTop();
        C2122508Dc.LIZ(this.d);
        FragmentActivity activity = getActivity();
        if (activity != null) {
            C0Z6J.LIZ(activity).Yk1();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00d6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void kW(int r7, com.ss.android.ugc.aweme.search.filter.FilterOption r8) {
        /*
            r6 = this;
            X.0hZl r0 = r6.y
            if (r0 == 0) goto L7
            r0.gl1()
        L7:
            r3 = 1
            if (r8 == 0) goto Le5
            boolean r0 = r8.isCleaningUpAllFilter()
            if (r0 != r3) goto Le5
            r0 = 1
        L11:
            java.lang.String r5 = ""
            if (r0 == 0) goto Ld9
            com.ss.android.ugc.aweme.discover.widget.GuideSearchHeadView r0 = r6.NV()
            r0.LJIIJ()
        L1c:
            r4 = r5
        L1d:
            com.ss.android.ugc.aweme.keyword.ISearchKeywordContract$IKeywordPresenter r2 = r6.AV()
            X.0ZAr r1 = new X.0ZAr
            java.lang.String r0 = r6.zV()
            r1.<init>(r0, r5, r4)
            r2.LIZ(r1)
            com.ss.android.ugc.aweme.search.model.SearchResultParam r0 = r6.d
            r2 = 0
            if (r0 == 0) goto L55
            java.lang.String r0 = r0.getKeyword()
            if (r0 == 0) goto L55
            com.ss.android.ugc.aweme.search.model.SearchResultParam r0 = r6.c
            if (r0 == 0) goto L55
            java.lang.String r0 = r0.getKeyword()
            if (r0 == 0) goto L55
            com.ss.android.ugc.aweme.search.model.SearchResultParam r0 = r6.d
            if (r0 == 0) goto Ld6
            java.lang.String r1 = r0.getKeyword()
        L4a:
            com.ss.android.ugc.aweme.search.model.SearchResultParam r0 = r6.c
            if (r0 == 0) goto Ld3
            java.lang.String r0 = r0.getKeyword()
        L52:
            kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
        L55:
            com.ss.android.ugc.aweme.search.model.SearchResultParam r0 = r6.c
            r6.d = r0
            X.0geh r0 = r6.SV()
            java.lang.String r0 = r0.d
            if (r0 == 0) goto L74
            int r0 = r0.length()
            if (r0 == 0) goto L74
            com.ss.android.ugc.aweme.search.model.SearchResultParam r1 = r6.d
            if (r1 == 0) goto L74
            X.0geh r0 = r6.SV()
            java.lang.String r0 = r0.d
            r1.setClientEngineExtra(r0)
        L74:
            X.0geh r0 = r6.SV()
            java.util.Map<java.lang.String, ? extends java.lang.Object> r0 = r0.k
            if (r0 == 0) goto L89
            com.ss.android.ugc.aweme.search.model.SearchResultParam r1 = r6.d
            if (r1 == 0) goto L89
            X.0geh r0 = r6.SV()
            java.util.Map<java.lang.String, ? extends java.lang.Object> r0 = r0.k
            r1.setExtraInfo(r0)
        L89:
            X.0geh r0 = r6.SV()
            r0.d = r2
            X.0geh r0 = r6.SV()
            r0.k = r2
            com.ss.android.ugc.aweme.discover.mob.SearchResultStatistics r2 = com.ss.android.ugc.aweme.discover.mob.SearchResultStatistics.INSTANCE
            java.lang.String r1 = r6.o2()
            java.lang.String r0 = r6.zV()
            r2.sendSearchResultShow(r1, r0)
            com.ss.android.ugc.aweme.discover.helper.MusicPlayHelper r0 = r6.L0
            if (r0 == 0) goto Lb3
            boolean r0 = r0.jl1()
            if (r0 != r3) goto Lb3
            com.ss.android.ugc.aweme.discover.helper.MusicPlayHelper r0 = r6.L0
            if (r0 == 0) goto Lb3
            r0.sl1()
        Lb3:
            com.ss.android.ugc.aweme.search.model.SearchResultParam r0 = r6.c
            if (r0 == 0) goto Lba
            r0.setFilterOption(r8)
        Lba:
            if (r8 == 0) goto Lc1
            X.0ZCt r0 = X.C900120ZCt.LIZ
            r0.getClass()
        Lc1:
            long r0 = java.lang.System.currentTimeMillis()
            r6.Z = r0
            com.ss.android.ugc.aweme.search.mob.SearchResultSessionFinishMobEvent r2 = com.ss.android.ugc.aweme.search.mob.SearchResultSessionFinishMobEvent.LJJIFFI
            long r0 = java.lang.System.currentTimeMillis()
            r2.getClass()
            com.ss.android.ugc.aweme.search.mob.SearchResultSessionFinishMobEvent.LJJII = r0
            return
        Ld3:
            r0 = r2
            goto L52
        Ld6:
            r1 = r2
            goto L4a
        Ld9:
            com.ss.android.ugc.aweme.search.model.SearchResultParam r0 = r6.c
            if (r0 == 0) goto L1c
            java.lang.String r4 = r0.getKeyword()
            if (r4 != 0) goto L1d
            goto L1c
        Le5:
            r0 = 0
            goto L11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.ui.SearchFragment.kW(int, com.ss.android.ugc.aweme.search.filter.FilterOption):void");
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        HV(view);
        WV(view, bundle);
        boolean z = C0Z27.LIZIZ;
        if (z) {
            initPresenter();
        }
        SearchResultParam searchResultParam = this.c;
        Window window = null;
        if (searchResultParam != null) {
            Intrinsics.checkNotNull(searchResultParam);
            uu(searchResultParam, null);
        }
        if (z) {
            initViewModel();
        }
        EventBusWrapper.register(this);
        String strLJ = C1165780gKj.LJ(getPageIndex());
        Intrinsics.checkNotNull(strLJ);
        if (strLJ.length() > 0) {
            FpsMonitorFactory.Companion.create(strLJ).startRecyclerView(getMRecyclerView());
        }
        SearchFluencyMonitor searchFluencyMonitorLIZ = C890840YqN.LIZ(this);
        if (searchFluencyMonitorLIZ != null) {
            searchFluencyMonitorLIZ.o = this.y;
            String strLJ2 = C1165780gKj.LJ(getPageIndex());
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
        if (OV() instanceof AbstractC882860YdV) {
            BaseAdapter<D> baseAdapterOV = OV();
            Intrinsics.checkNotNull(baseAdapterOV, "null cannot be cast to non-null type com.ss.android.ugc.aweme.discover.adapter.SearchBaseAdapter<D of com.ss.android.ugc.aweme.discover.ui.SearchFragment>");
            C884730YgW.LIZ(getMRecyclerView(), ((AbstractC882860YdV) baseAdapterOV).D);
        }
        this.B = getResources().getConfiguration().orientation;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.SearchBaseFragment, X.InterfaceC1163690gHM
    public final void uu(SearchResultParam searchResultParam, FilterOption filterOption) throws JSONException {
        int iHashCode;
        Intrinsics.checkNotNullParameter(searchResultParam, "searchResultParam");
        boolean z = true;
        if (!this.x && SearchCommodityTabRequestRollBackSettings.INSTANCE.getChangeConfig()) {
            this.x = true;
        } else {
            this.V = true;
        }
        if (!isViewValid()) {
            Bundle arguments = getArguments();
            if (arguments != null) {
                arguments.putSerializable("search_key", searchResultParam);
                return;
            }
            return;
        }
        searchResultParam.tabName = o2();
        FragmentActivity activity = getActivity();
        if (activity != null) {
            iHashCode = activity.hashCode();
        } else {
            iHashCode = 0;
        }
        searchResultParam.activityCode = iHashCode;
        searchResultParam.fragmentCode = hashCode();
        hW(searchResultParam);
        FragmentActivity activity2 = getActivity();
        if (activity2 != null) {
            C0YWN.LIZIZ(activity2, searchResultParam);
        }
        if (this.T != null && OV() != null && (OV() instanceof AbstractC882860YdV)) {
            BaseAdapter<D> baseAdapterOV = OV();
            Intrinsics.checkNotNull(baseAdapterOV, "null cannot be cast to non-null type com.ss.android.ugc.aweme.discover.adapter.SearchBaseAdapter<D of com.ss.android.ugc.aweme.discover.ui.SearchFragment>");
            ((AbstractC882860YdV) baseAdapterOV).B = searchResultParam;
        }
        if (filterOption == null) {
            z = false;
        }
        sW(false, z);
        SearchFluencyMonitor searchFluencyMonitorLIZ = C890840YqN.LIZ(this);
        if (searchFluencyMonitorLIZ != null) {
            String strZV = zV();
            Intrinsics.checkNotNullParameter(strZV, "<set-?>");
            searchFluencyMonitorLIZ.i = strZV;
        }
    }

    public void WV(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        initStatusView();
        getMRecyclerView().setLayoutManager(getLayoutManager());
        if (C885150YhC.LIZ) {
            getMRecyclerView().setRecycledViewPool(new C888820Yn7());
        }
        initAdapter();
        this.U = new C1020100cXl(OV());
        OV().b = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f060198);
        OV().LLLLLL(this);
        RecyclerView mRecyclerView = getMRecyclerView();
        C1020100cXl c1020100cXl = this.U;
        FilterBoard filterBoard = null;
        if (c1020100cXl == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSearchAdapterWrapper");
            c1020100cXl = null;
        }
        mRecyclerView.setAdapter(c1020100cXl);
        getMRecyclerView().setOverScrollMode(2);
        RecyclerView.ItemAnimator itemAnimator = getMRecyclerView().getItemAnimator();
        Intrinsics.checkNotNull(itemAnimator);
        itemAnimator.setChangeDuration(0L);
        RecyclerView recyclerView = getMRecyclerView();
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        recyclerView.addOnScrollListener(new ASListenerS12S0100000_21(this, 8));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(recyclerView.getViewTreeObserver(), new ViewTreeObserverOnGlobalLayoutListenerC898240Z5n(this, recyclerView));
        if (gW()) {
            getMRecyclerView().setPadding(0, (int) UIUtils.dip2Px(getMRecyclerView().getContext(), 8.0f), 0, 0);
            getMRecyclerView().setClipToPadding(false);
        }
        this.s = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.xci);
        this.f9490t = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.z2u);
        this.u = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._0zj_res_0x7f0aaf7f);
        TransmitHandler transmitHandler = JatoSearchTool.LIZ;
        RecyclerView mRecyclerView2 = getMRecyclerView();
        if (mRecyclerView2 != null) {
            ASListenerS16S0100000_26 aSListenerS16S0100000_26 = JatoSearchTool.LJI;
            mRecyclerView2.removeOnScrollListener(aSListenerS16S0100000_26);
            mRecyclerView2.addOnScrollListener(aSListenerS16S0100000_26);
        }
        FilterViewModel filterViewModelLIZIZ = C1187770guC.LIZIZ(this);
        View view2 = getView();
        if (view2 != null) {
            filterBoard = (FilterBoard) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.inm);
        }
        filterViewModelLIZIZ.g = filterBoard;
        setBackground(view);
        this.w = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.lwo);
    }

    public final void sW(boolean z, boolean z2) throws JSONException {
        boolean z3;
        String first;
        String second;
        kotlin.Pair<String, String> pair;
        InterruptibleDrawingRecyclerView interruptibleDrawingRecyclerView;
        SearchResultParam searchResultParam;
        if (isViewValid() && getUserVisibleHint()) {
            if (this.V) {
                SearchResultShowEvent searchResultShowEventLJIILIIL = C1182980gmT.LIZ.LJIILIIL(this.p);
                if (searchResultShowEventLJIILIIL != null) {
                    searchResultShowEventLJIILIIL.LJII(this.x1);
                    C900850ZFo.LIZIZ(searchResultShowEventLJIILIIL, getPageIndex(), o2());
                    C900850ZFo.LIZ(searchResultShowEventLJIILIIL, this.c);
                    searchResultShowEventLJIILIIL.LJLJI = C1183200gmp.LIZ;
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
                        kotlin.Pair<String, String> pair2 = SV().j;
                        if (pair2 != null) {
                            first = pair2.getFirst();
                        } else {
                            first = null;
                        }
                        if (!Intrinsics.areEqual(first, C1176270gbe.LJIILL) || (pair = SV().j) == null || (second = pair.getSecond()) == null) {
                            second = "click_more_general_list";
                        }
                        this.h = second;
                        SearchResultParam searchResultParam4 = this.c;
                        if (searchResultParam4 != null) {
                            searchResultParam4.setEnterMethod(second);
                        }
                    }
                } else if (C1176270gbe.LJIIJ && C1176270gbe.LJIIL != getPageIndex()) {
                    if (NV().getVisibility() == 0) {
                        NV().setVisibility(8);
                    }
                    SearchResultParam searchResultParam5 = this.c;
                    if (searchResultParam5 != null && !searchResultParam5.isDirectJump()) {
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
                kW(z ? 1 : 0, filterOption);
                this.V = false;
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
                C1176270gbe.LJIIIZ = getPageIndex();
                C1182980gmT c1182980gmT = C1182980gmT.LIZ;
                SearchResultShowEvent searchResultShowEventLJIIIZ = C1182980gmT.LJIIIZ(this.p);
                if (searchResultShowEventLJIIIZ.LJJJLL == 6 && !searchResultShowEventLJIIIZ.LJIL()) {
                    C1182980gmT.LJII(this.p);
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
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ui.sea155", "mrefdfov1", "org/json/JSONException", ProfileManager.VERSION);
                }
                String strO2 = o2();
                MobClick mobClickObtain = MobClick.obtain();
                mobClickObtain.setEventName("search");
                mobClickObtain.setLabelName(strO2);
                mobClickObtain.setJsonObject(jSONObject);
                MobClickHelper.onEvent(mobClickObtain);
            }
        }
        View view = getView();
        if (view != null) {
            TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0ZDF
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
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d300a, viewGroup, false);
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3002, viewGroup, false);
    }

    @Override // X.InterfaceC1179700ghB
    public final void Cl(GuideSearchWord guideSearchWord, GuideSearchWordsExtra guideSearchWordsExtra, FilterOption filterOption) {
        String strLIZJ;
        FragmentActivity fragmentActivity;
        SearchEnterParam searchEnterParam;
        SearchEnterParam searchEnterParam2;
        Intrinsics.checkNotNullParameter(guideSearchWord, "guideSearchWord");
        SearchResultParam searchResultParam = this.c;
        if (searchResultParam == null) {
            return;
        }
        SearchResultSessionFinishMobEvent.LJJIFFI.logSearchSessionFinish(searchResultParam, null, this);
        SearchResultSessionFinishMobEvent.LJJII = System.currentTimeMillis();
        SearchResultParam searchResultParam2 = this.c;
        Intrinsics.checkNotNull(searchResultParam2);
        String guideSearchBaseWord = searchResultParam2.getGuideSearchBaseWord();
        if (Intrinsics.areEqual(this.h, "switch_tab") && this.g1) {
            C900890ZFs value = TV().c.getValue();
            Intrinsics.checkNotNull(value);
            guideSearchBaseWord = value.LIZ;
            SearchResultParam searchResultParam3 = this.c;
            Intrinsics.checkNotNull(searchResultParam3);
            searchResultParam3.setGuideSearchBaseWord(guideSearchBaseWord);
        }
        FilterOption value2 = TV().b.getValue();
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
        if (this.g1) {
            C900880ZFr.Yk1(TV(), strLIZJ, 6);
        }
        SearchHistory searchHistory = new SearchHistory(strLIZJ, 0);
        searchHistory.LJIJJLI("guide_search");
        if (!C1168060gOP.LIZ(getContext()).LJIILLIIL() && this.f != C1165780gKj.LJII) {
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
        C900880ZFr c900880ZFrTV = TV();
        c900880ZFrTV.getClass();
        c900880ZFrTV.d.setValue(searchResultParam7);
        Intrinsics.checkNotNull(guideSearchBaseWord);
        String strLIZIZ = C900160ZCx.LIZIZ(guideSearchWord, guideSearchWordsExtra, guideSearchBaseWord);
        if (strLIZIZ != null) {
            C900880ZFr.Yk1(TV(), strLIZIZ, 6);
        }
        if (value2 != null && value2.hasSelection()) {
            searchResultParam7.setFilterOption(value2);
        } else if (filterOption != null) {
            searchResultParam7.setFilterOption(filterOption);
        }
        searchResultParam7.setIndex(getPageIndex());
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
            C0Z1B.LIZIZ(fragmentActivity, new ALambdaS494S0200000_21(guideSearchWord, (GuideSearchWord) this, 25));
        }
        C1182980gmT.LIZ.getClass();
        C1182980gmT.LJIIJJI(2, null, null, 0L);
        uu(searchResultParam7, value2);
    }

    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.lang.String, kotlin.jvm.functions.Function1] */
    /* JADX WARN: Type inference failed for: r5v5 */
    public final void lW(String str, String str2, String keyword, boolean z, SearchAdInfo searchAdInfo, boolean z2) {
        boolean z3;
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
        String str3;
        Map<String, ? extends Object> ecomBtmMap;
        String str4;
        ?? r5;
        String str5;
        String resultsFormat;
        String str6;
        String str7;
        String searchFrom;
        String subChannel;
        String lastChannel;
        String originSearchId;
        String str8;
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
        String labelName = str;
        Intrinsics.checkNotNullParameter(labelName, "labelName");
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        int i = this.f;
        if (i != C1165780gKj.LIZIZ) {
            boolean z4 = C1170860gSv.LIZ;
            C1170860gSv.LIZ(i);
        }
        final C0ZDV c0zdv = new C0ZDV();
        if (ABManager.getInstance().getIntValue(true, "refactor_search_mob_event_params", 31744, 1) == 1) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (z3) {
            ((C900140ZCv) this.C1.getValue()).LIZIZ(c0zdv, this.d, labelName, keyword, this.g, this.h, str2, z, this.Q, this.f, null);
            c0zdv.LJ = this.e;
            r5 = 0;
        } else {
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
            c0zdv.LJJJJIZL = C1168060gOP.LIZ(getContext()).LIZ(labelName);
            if (strLJJI == null) {
                if (Intrinsics.areEqual(labelName, "general_search")) {
                    strLJJI = "general";
                } else {
                    strLJJI = labelName;
                }
            }
            c0zdv.LIZ = strLJJI;
            c0zdv.LIZJ = keyword;
            c0zdv.LJ = this.e;
            String str9 = C1176270gbe.LJIJI;
            if (str9 == null) {
                str9 = this.g;
            }
            Intrinsics.checkNotNullParameter(str9, "<set-?>");
            c0zdv.LIZLLL = str9;
            String str10 = C1176270gbe.LJIJI;
            if (str10 == null) {
                str10 = this.h;
            }
            c0zdv.LJIILL = str10;
            SearchResultParam searchResultParam = this.d;
            if (searchResultParam != null) {
                enterMethod = searchResultParam.getEnterMethod();
            } else {
                enterMethod = null;
            }
            c0zdv.LJIILLIIL = enterMethod;
            c0zdv.LJFF = str2;
            c0zdv.LJII = z;
            c0zdv.LJIIIIZZ = searchAdInfo;
            C1164630gIs c1164630gIs = this.V0;
            if (c1164630gIs != null) {
                searchEnterParam = c1164630gIs.a;
            } else {
                searchEnterParam = null;
            }
            c0zdv.LJI = searchEnterParam;
            C0ZDW c0zdwUV = UV();
            if (c0zdwUV != null) {
                searchMaskVmParams = c0zdwUV.h;
            } else {
                searchMaskVmParams = null;
            }
            c0zdv.LJIILJJIL = searchMaskVmParams;
            c0zdv.LJIIJ = C1176270gbe.LJIIIZ;
            c0zdv.LJIIJJI = C1176270gbe.LJIIJ;
            c0zdv.LJIIIZ = ((C0ZC7) this).P1;
            c0zdv.LJIIL = this.Q;
            c0zdv.LJIJJ = C1176270gbe.LIZIZ;
            c0zdv.LJIJJLI = C1176270gbe.LJIJI;
            c0zdv.LJJI = this.d;
            boolean z5 = C1170860gSv.LIZ;
            c0zdv.LJIILIIL = C1170860gSv.LIZ;
            c0zdv.LJIL = C1170860gSv.LIZIZ(this.f);
            SearchResultParam searchResultParam2 = this.d;
            if (searchResultParam2 != null && (searchEnterParam11 = searchResultParam2.getSearchEnterParam()) != null) {
                commentSearchId = searchEnterParam11.getCommentSearchId();
            } else {
                commentSearchId = null;
            }
            c0zdv.LJIIZILJ = commentSearchId;
            SearchResultParam searchResultParam3 = this.d;
            if (searchResultParam3 != null && (searchEnterParam10 = searchResultParam3.getSearchEnterParam()) != null) {
                enterGroupId = searchEnterParam10.getEnterGroupId();
            } else {
                enterGroupId = null;
            }
            c0zdv.LJIJ = enterGroupId;
            SearchResultParam searchResultParam4 = this.d;
            if (searchResultParam4 != null) {
                qrecQueryId = searchResultParam4.getQrecQueryId();
            } else {
                qrecQueryId = null;
            }
            c0zdv.LJIJI = qrecQueryId;
            SearchResultParam searchResultParam5 = c0zdv.LJJI;
            if (searchResultParam5 != null && (searchEnterParam9 = searchResultParam5.getSearchEnterParam()) != null) {
                feedPlayDuration = searchEnterParam9.getFeedPlayDuration();
            } else {
                feedPlayDuration = 0;
            }
            c0zdv.LJJ = feedPlayDuration;
            c0zdv.LJJIFFI = z2;
            SearchResultParam searchResultParam6 = c0zdv.LJJI;
            if (searchResultParam6 != null && (commodityResultParam13 = searchResultParam6.getCommodityResultParam()) != null) {
                sortBy = commodityResultParam13.getSortBy();
            } else {
                sortBy = null;
            }
            c0zdv.LJJII = sortBy;
            SearchResultParam searchResultParam7 = c0zdv.LJJI;
            if (searchResultParam7 != null && (commodityResultParam12 = searchResultParam7.getCommodityResultParam()) != null) {
                filterOption = commodityResultParam12.getFilterOption();
            } else {
                filterOption = null;
            }
            c0zdv.LJJIIZ = filterOption;
            SearchResultParam searchResultParam8 = c0zdv.LJJI;
            if (searchResultParam8 != null && (commodityResultParam11 = searchResultParam8.getCommodityResultParam()) != null) {
                filterOptionId = commodityResultParam11.getFilterOptionId();
            } else {
                filterOptionId = null;
            }
            c0zdv.LJJIIZI = filterOptionId;
            SearchResultParam searchResultParam9 = c0zdv.LJJI;
            if (searchResultParam9 != null && (commodityResultParam10 = searchResultParam9.getCommodityResultParam()) != null) {
                filterLogInfo = commodityResultParam10.getFilterLogInfo();
            } else {
                filterLogInfo = null;
            }
            c0zdv.LJJIJ = filterLogInfo;
            SearchResultParam searchResultParam10 = c0zdv.LJJI;
            if (searchResultParam10 != null && (commodityResultParam9 = searchResultParam10.getCommodityResultParam()) != null) {
                filterOptionListStr = commodityResultParam9.getFilterOptionListStr();
            } else {
                filterOptionListStr = null;
            }
            c0zdv.LJJIJIL = filterOptionListStr;
            SearchResultParam searchResultParam11 = c0zdv.LJJI;
            if (searchResultParam11 != null && (commodityResultParam8 = searchResultParam11.getCommodityResultParam()) != null) {
                filterOptionTotalList = commodityResultParam8.getFilterOptionTotalList();
            } else {
                filterOptionTotalList = null;
            }
            c0zdv.LJJIJL = filterOptionTotalList;
            SearchResultParam searchResultParam12 = c0zdv.LJJI;
            if (searchResultParam12 != null && (commodityResultParam7 = searchResultParam12.getCommodityResultParam()) != null) {
                filterOptionType = commodityResultParam7.getFilterOptionType();
            } else {
                filterOptionType = null;
            }
            c0zdv.LJJIJLIJ = filterOptionType;
            SearchResultParam searchResultParam13 = c0zdv.LJJI;
            if (searchResultParam13 != null && (commodityResultParam6 = searchResultParam13.getCommodityResultParam()) != null) {
                filterOptionNum = commodityResultParam6.getFilterOptionNum();
            } else {
                filterOptionNum = null;
            }
            c0zdv.LJJIL = filterOptionNum;
            SearchResultParam searchResultParam14 = c0zdv.LJJI;
            if (searchResultParam14 != null && (commodityResultParam5 = searchResultParam14.getCommodityResultParam()) != null) {
                filterOptionRank = commodityResultParam5.getFilterOptionRank();
            } else {
                filterOptionRank = null;
            }
            c0zdv.LJJIZ = filterOptionRank;
            SearchResultParam searchResultParam15 = c0zdv.LJJI;
            if (searchResultParam15 != null && (commodityResultParam4 = searchResultParam15.getCommodityResultParam()) != null) {
                tabSearchType = commodityResultParam4.getTabSearchType();
            } else {
                tabSearchType = null;
            }
            c0zdv.LJJJJJL = tabSearchType;
            SearchResultParam searchResultParam16 = c0zdv.LJJI;
            if (searchResultParam16 != null && (commodityResultParam3 = searchResultParam16.getCommodityResultParam()) != null) {
                isHidden = commodityResultParam3.getIsHidden();
            } else {
                isHidden = null;
            }
            c0zdv.LJJJJJ = isHidden;
            SearchResultParam searchResultParam17 = c0zdv.LJJI;
            if (searchResultParam17 != null) {
                wordReason = searchResultParam17.getWordReason();
            } else {
                wordReason = null;
            }
            c0zdv.LJJJLL = wordReason;
            SearchResultParam searchResultParam18 = c0zdv.LJJI;
            if (searchResultParam18 != null) {
                saleType = searchResultParam18.getSaleType();
            } else {
                saleType = null;
            }
            c0zdv.LJJL = saleType;
            SearchResultParam searchResultParam19 = c0zdv.LJJI;
            if (searchResultParam19 != null) {
                saleStyle = searchResultParam19.getSaleStyle();
            } else {
                saleStyle = null;
            }
            c0zdv.LJJLI = saleStyle;
            SearchResultParam searchResultParam20 = c0zdv.LJJI;
            if (searchResultParam20 != null) {
                saleTextContent = searchResultParam20.getSaleTextContent();
            } else {
                saleTextContent = null;
            }
            c0zdv.LJJLIIIIJ = saleTextContent;
            SearchResultParam searchResultParam21 = c0zdv.LJJI;
            if (searchResultParam21 != null) {
                generalGoodClickArea = searchResultParam21.getGeneralGoodClickArea();
            } else {
                generalGoodClickArea = null;
            }
            c0zdv.LJJLIIIJ = generalGoodClickArea;
            SearchResultParam searchResultParam22 = c0zdv.LJJI;
            if (searchResultParam22 != null) {
                generalGoodAladdinWords = searchResultParam22.getGeneralGoodAladdinWords();
            } else {
                generalGoodAladdinWords = null;
            }
            c0zdv.LJJLIIIJILLIZJL = generalGoodAladdinWords;
            SearchResultParam searchResultParam23 = c0zdv.LJJI;
            if (searchResultParam23 != null && (commodityResultParam2 = searchResultParam23.getCommodityResultParam()) != null) {
                preTabSearchParams = commodityResultParam2.getPreTabSearchParams();
            } else {
                preTabSearchParams = null;
            }
            c0zdv.LJJLIIIJLJLI = preTabSearchParams;
            SearchResultParam searchResultParam24 = c0zdv.LJJI;
            if (searchResultParam24 != null) {
                str3 = searchResultParam24.targetTab;
            } else {
                str3 = null;
            }
            c0zdv.LJJLIIIJLLLLLLLZ = str3;
            if (searchResultParam24 != null) {
                ecomBtmMap = searchResultParam24.getEcomBtmMap();
            } else {
                ecomBtmMap = null;
            }
            c0zdv.LJJLIL = ecomBtmMap;
            if (C898990Z8k.LIZ) {
                SearchUpdateDynamicTabViewModel searchUpdateDynamicTabViewModel = this.v1;
                if (searchUpdateDynamicTabViewModel != null && (nextLiveData2 = searchUpdateDynamicTabViewModel.b) != null) {
                    value2 = nextLiveData2.getValue();
                } else {
                    value2 = null;
                }
                c0zdv.LJJJLZIJ = value2;
                SearchUpdateDynamicTabViewModel searchUpdateDynamicTabViewModel2 = this.v1;
                if (searchUpdateDynamicTabViewModel2 != null && (nextLiveData = searchUpdateDynamicTabViewModel2.c) != null) {
                    value3 = nextLiveData.getValue();
                } else {
                    value3 = null;
                }
                c0zdv.LJJJZ = value3;
            }
            String strLIZIZ = SearchWordTypeManager.LIZIZ(keyword);
            if (strLIZIZ != null && (!StringsKt__StringsKt.isBlank(strLIZIZ))) {
                c0zdv.LJJJ = strLIZIZ;
                SearchEnterParam searchEnterParam14 = c0zdv.LJI;
                if (searchEnterParam14 != null && (extra2 = searchEnterParam14.getExtra()) != null) {
                    c0zdv.LJJJI = new JSONObject(extra2).optString("query_extra");
                }
            }
            SearchEnterParam searchEnterParam15 = c0zdv.LJI;
            if (searchEnterParam15 != null && (extra = searchEnterParam15.getExtra()) != null) {
                c0zdv.LJJLIIIJL = new JSONObject(extra).optString("search_log_extra");
            }
            C1178160geh c1178160gehSV = SV();
            if (c1178160gehSV != null) {
                str4 = c1178160gehSV.a;
            } else {
                str4 = null;
            }
            c0zdv.LJJIJIIJI = str4;
            C1178160geh c1178160gehSV2 = SV();
            r5 = 0;
            if (c1178160gehSV2 != null) {
                c1178160gehSV2.a = null;
            }
            C1178160geh c1178160gehSV3 = SV();
            if (c1178160gehSV3 != null) {
                str5 = c1178160gehSV3.b;
            } else {
                str5 = null;
            }
            c0zdv.LJJIJIIJIL = str5;
            C1178160geh c1178160gehSV4 = SV();
            if (c1178160gehSV4 != null) {
                c1178160gehSV4.b = null;
            }
            SearchResultParam searchResultParam25 = c0zdv.LJJI;
            if (searchResultParam25 != null && (commodityResultParam = searchResultParam25.getCommodityResultParam()) != null) {
                resultsFormat = commodityResultParam.getResultsFormat();
            } else {
                resultsFormat = null;
            }
            c0zdv.LJJJJI = resultsFormat;
            C1178160geh c1178160gehSV5 = SV();
            if (c1178160gehSV5 != null) {
                str6 = c1178160gehSV5.g;
            } else {
                str6 = null;
            }
            c0zdv.LJJLIIIJILLIZJL = str6;
            C1178160geh c1178160gehSV6 = SV();
            if (c1178160gehSV6 != null) {
                c1178160gehSV6.g = null;
            }
            C1178160geh c1178160gehSV7 = SV();
            if (c1178160gehSV7 != null) {
                str7 = c1178160gehSV7.h;
            } else {
                str7 = null;
            }
            c0zdv.LJJLIIIJ = str7;
            C1178160geh c1178160gehSV8 = SV();
            if (c1178160gehSV8 != null) {
                c1178160gehSV8.h = null;
            }
            if (C1168140gOX.LJFF(c0zdv.LJJI)) {
                SearchResultParam searchResultParam26 = c0zdv.LJJI;
                if (searchResultParam26 != null && (searchEnterParam8 = searchResultParam26.getSearchEnterParam()) != null) {
                    fromGid = searchEnterParam8.getFromGid();
                } else {
                    fromGid = null;
                }
                c0zdv.LJJJJL = fromGid;
                SearchResultParam searchResultParam27 = c0zdv.LJJI;
                if (searchResultParam27 != null && (searchEnterParam7 = searchResultParam27.getSearchEnterParam()) != null) {
                    groupResultId = searchEnterParam7.getGroupResultId();
                } else {
                    groupResultId = null;
                }
                c0zdv.LJJJJLI = groupResultId;
                SearchResultParam searchResultParam28 = c0zdv.LJJI;
                if (searchResultParam28 != null && (searchEnterParam6 = searchResultParam28.getSearchEnterParam()) != null) {
                    wordSource = searchEnterParam6.getWordSource();
                } else {
                    wordSource = null;
                }
                c0zdv.LJJJJLL = wordSource;
                SearchResultParam searchResultParam29 = c0zdv.LJJI;
                if (searchResultParam29 != null && (searchEnterParam5 = searchResultParam29.getSearchEnterParam()) != null) {
                    reason = searchEnterParam5.getReason();
                } else {
                    reason = null;
                }
                c0zdv.LJJJJZ = reason;
                SearchResultParam searchResultParam30 = c0zdv.LJJI;
                if (searchResultParam30 != null && (searchEnterParam4 = searchResultParam30.getSearchEnterParam()) != null) {
                    pictureUrl = searchEnterParam4.getPictureUrl();
                } else {
                    pictureUrl = null;
                }
                c0zdv.LJJJJZI = pictureUrl;
                SearchResultParam searchResultParam31 = c0zdv.LJJI;
                if (searchResultParam31 != null && (searchEnterParam3 = searchResultParam31.getSearchEnterParam()) != null) {
                    pageName = searchEnterParam3.getPageName();
                } else {
                    pageName = null;
                }
                c0zdv.LJJJLIIL = pageName;
            }
            Lazy lazy = VideoInfoExtraHelper.LIZ;
            SearchResultParam searchResultParam32 = c0zdv.LJJI;
            if (searchResultParam32 != null) {
                searchFrom = searchResultParam32.getSearchFrom();
            } else {
                searchFrom = null;
            }
            if (VideoInfoExtraHelper.LIZJ(searchFrom)) {
                SearchResultParam searchResultParam33 = c0zdv.LJJI;
                if (searchResultParam33 != null) {
                    searchEnterParam2 = searchResultParam33.getSearchEnterParam();
                } else {
                    searchEnterParam2 = null;
                }
                c0zdv.LJJLIIIJJI = VideoInfoExtraHelper.LIZ(searchEnterParam2);
            }
            SearchResultParam searchResultParam34 = c0zdv.LJJI;
            if (searchResultParam34 != null) {
                subChannel = searchResultParam34.getSubChannel();
            } else {
                subChannel = null;
            }
            c0zdv.LJJIII = subChannel;
            SearchResultParam searchResultParam35 = c0zdv.LJJI;
            if (searchResultParam35 != null) {
                lastChannel = searchResultParam35.getLastChannel();
            } else {
                lastChannel = null;
            }
            c0zdv.LJJIIJZLJL = lastChannel;
            SearchResultParam searchResultParam36 = c0zdv.LJJI;
            if (searchResultParam36 != null) {
                originSearchId = searchResultParam36.getOriginSearchId();
            } else {
                originSearchId = null;
            }
            c0zdv.LJJIIJ = originSearchId;
            UV();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("SearchFragment preSearchId = ");
            C0ZDW c0zdwUV2 = UV();
            if (c0zdwUV2 != null) {
                str8 = c0zdwUV2.c;
            } else {
                str8 = null;
            }
            sb.append(str8);
            Logger.d("SrpProxyDebug", StringBuilderCache.release(sb));
            SuggestViewModel suggestViewModel = this.u1;
            if (suggestViewModel != null && (nextLiveDataBl1 = suggestViewModel.bl1()) != null) {
                value = nextLiveDataBl1.getValue();
            } else {
                value = null;
            }
            c0zdv.LJJLIIIJJIZ = value;
        }
        Object value4 = this.C1.getValue();
        String str11 = this.g;
        value4.getClass();
        C900140ZCv.LIZ(c0zdv, labelName, keyword, str11);
        SearchResultParam searchResultParam37 = this.d;
        if (searchResultParam37 != null) {
            searchEnterParam12 = searchResultParam37.getSearchEnterParam();
        } else {
            searchEnterParam12 = r5;
        }
        C1171120gTL.LJ(c0zdv, searchEnterParam12, SV(), r5, this);
        SearchTagMobViewModel searchTagMobViewModelLIZ = C0ZD4.LIZ(getActivity());
        if (searchTagMobViewModelLIZ != null) {
            searchTagMobViewModelLIZ.onMobTabTagEvent(C1176270gbe.LJIILLIIL, c0zdv);
        }
        SuggestViewModel suggestViewModel2 = this.u1;
        if (suggestViewModel2 != null) {
            suggestViewModel2.gl1(c0zdv);
        }
        SuggestViewModel suggestViewModel3 = this.u1;
        if (suggestViewModel3 != null) {
            suggestViewModel3.Zk1();
        }
        SearchResultParam searchResultParam38 = this.d;
        if (searchResultParam38 != null && (searchEnterParam13 = searchResultParam38.getSearchEnterParam()) != null) {
            searchEnterParam13.setFeedPlayDuration(0L);
        }
        SearchMonitorServiceImplDelegate.LIZ().onSearchClicked();
        boolean z6 = C1170860gSv.LIZ;
        C1170860gSv.LIZ = false;
        C1176270gbe.LIZIZ = false;
        C1176270gbe.LJIJI = r5;
        C1176270gbe.LJIIIZ = ((C0ZC7) this).P1;
        if (this.f != C1165780gKj.LIZIZ) {
            if (Intrinsics.areEqual(labelName, "general")) {
                labelName = labelName + '_' + this.g;
            }
            C1170960gT5.LIZLLL("result", labelName);
        }
        int intValue = ABManager.getInstance().getIntValue(true, "search_stay_duration", 31744, -1);
        if (intValue > 0 && (view = getView()) != null) {
            TimonTransmit.android_view_View_postDelayed(view, new Runnable() { // from class: X.0ZD7
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    String enterSearchFrom2;
                    SearchEnterParam searchEnterParam16;
                    SearchEnterParam searchEnterParam17;
                    C0ZDV c0zdv2 = c0zdv;
                    String enterFromSecond = null;
                    if (c0zdv2 != null && (searchEnterParam17 = c0zdv2.LJI) != null) {
                        enterSearchFrom2 = searchEnterParam17.getEnterSearchFrom();
                    } else {
                        enterSearchFrom2 = null;
                    }
                    C0ZDV c0zdv3 = c0zdv;
                    if (c0zdv3 != null && (searchEnterParam16 = c0zdv3.LJI) != null) {
                        enterFromSecond = searchEnterParam16.getEnterFromSecond();
                    }
                    C900760ZFf.LIZJ(enterSearchFrom2, enterFromSecond);
                }
            }, intValue * 1000);
        }
    }
}
