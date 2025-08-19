package com.ss.android.ugc.aweme.discover.ui.feedcontainer;

import X.AbstractC900130ZCu;
import X.C0YWN;
import X.C0Z1B;
import X.C0Z27;
import X.C0Z2L;
import X.C0Z51;
import X.C0Z53;
import X.C0Z56;
import X.C0Z68;
import X.C0Z6J;
import X.C0Z77;
import X.C0Z7B;
import X.C0Z7G;
import X.C0Z7H;
import X.C0Z8Z;
import X.C0ZAU;
import X.C0ZB3;
import X.C0ZDO;
import X.C0ZDW;
import X.C0ZET;
import X.C0ZEW;
import X.C0ZF3;
import X.C0ZIF;
import X.C0ZIJ;
import X.C1163990gHq;
import X.C1164630gIs;
import X.C1164640gIt;
import X.C1165780gKj;
import X.C1166570gM0;
import X.C1170860gSv;
import X.C1170960gT5;
import X.C1175930gb6;
import X.C1176270gbe;
import X.C1178160geh;
import X.C1178580gfN;
import X.C1182980gmT;
import X.C1183050gma;
import X.C1183200gmp;
import X.C1184410gom;
import X.C1186290gro;
import X.C1187770guC;
import X.C1189170gwS;
import X.C1196550h8M;
import X.C1475205jH;
import X.C1894850zIe;
import X.C1972707hK;
import X.C2122508Dc;
import X.C782370Ufo;
import X.C819590Vyk;
import X.C873460Y8f;
import X.C884830Ygg;
import X.C886230Yiw;
import X.C890840YqN;
import X.C898990Z8k;
import X.C899050Z8q;
import X.C899460ZAf;
import X.C899580ZAr;
import X.C900040ZCl;
import X.C900120ZCt;
import X.C900160ZCx;
import X.C900590ZEo;
import X.C900620ZEr;
import X.C900850ZFo;
import X.C900880ZFr;
import X.C900890ZFs;
import X.InterfaceC1175480gaN;
import X.InterfaceC1179700ghB;
import X.InterfaceC1512505pI;
import X.InterfaceC898100Z4z;
import X.InterfaceC901630ZIo;
import Y.ACListenerS34S0200000_21;
import Y.ACListenerS40S0100000_2;
import Y.AObjectS159S0100000_21;
import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.android.bcm.api.model.BcmParams;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.ButtonStyle;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.android.material.appbar.AppBarLayout;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commercialize.egg.model.EasterEggPageParams;
import com.ss.android.ugc.aweme.commercialize.model.SearchAdInfo;
import com.ss.android.ugc.aweme.common.MobClick;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.discover.absettings.SearchFilterUseViewModelAB;
import com.ss.android.ugc.aweme.discover.helper.MusicPlayHelper;
import com.ss.android.ugc.aweme.discover.metrics.SearchResultShowEvent;
import com.ss.android.ugc.aweme.discover.mob.SearchResultStatistics;
import com.ss.android.ugc.aweme.discover.model.GuideSearchWord;
import com.ss.android.ugc.aweme.discover.model.GuideSearchWordsExtra;
import com.ss.android.ugc.aweme.discover.model.ISearchBusinessModel;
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
import com.ss.android.ugc.aweme.discover.ui.SearchBaseFragment;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.SearchFeedBusinessFragment;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.goods.card.GuideSearchData;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.mob.SearchNewShowExperiment;
import com.ss.android.ugc.aweme.framework.tab.TabFeedModel;
import com.ss.android.ugc.aweme.gold.newgold.SearchRefactorGoldHelper;
import com.ss.android.ugc.aweme.helper.ambient.ScrollBackgroundManager;
import com.ss.android.ugc.aweme.helper.ambient.ScrollHeadBgHelper;
import com.ss.android.ugc.aweme.helper.ambient.TabInfo;
import com.ss.android.ugc.aweme.helper.ambient.appbar.CorrectViewAmbientHelper;
import com.ss.android.ugc.aweme.helper.ambient.searchbox.SearchBoxHeaderAmbientHelper;
import com.ss.android.ugc.aweme.keyword.ISearchKeywordContract$IKeywordPresenter;
import com.ss.android.ugc.aweme.search.components.filter.FilterBoard;
import com.ss.android.ugc.aweme.search.components.filter.FilterViewModel;
import com.ss.android.ugc.aweme.search.filter.FilterOption;
import com.ss.android.ugc.aweme.search.mob.ISearchCommonMobParamProvider;
import com.ss.android.ugc.aweme.search.mob.SearchCommonMobParam;
import com.ss.android.ugc.aweme.search.mob.SearchDurationMobEvent;
import com.ss.android.ugc.aweme.search.mob.SearchResultSessionFinishMobEvent;
import com.ss.android.ugc.aweme.search.model.FilterSettingsModel;
import com.ss.android.ugc.aweme.search.model.FilterViewShowViewModel;
import com.ss.android.ugc.aweme.search.model.GlobalDoodleViewModel;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.aweme.search.monitor.SearchFluencyMonitor;
import com.ss.android.ugc.aweme.search.utils.FeelGoodEntranceParams;
import com.ss.android.ugc.aweme.search.utils.ISearchFeelGoodUtils;
import com.ss.android.ugc.aweme.search.utils.SearchInternal;
import com.ss.android.ugc.aweme.search.vm.SearchUpdateDynamicTabViewModel;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.FpsMonitorFactory;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.android.cachalot.common.CachalotExtendsKt;
import com.ss.ugc.android.cachalot.core.CachalotContext;
import com.ss.ugc.android.cachalot.core.async.CachalotAsyncConfig;
import com.ss.ugc.android.cachalot.core.model.BusinessDataItem;
import com.ss.ugc.android.cachalot.core.model.FeedModel;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import java.io.Serializable;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS494S0200000_21;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes15.dex */
public abstract class SearchFeedBusinessFragment extends SearchBaseFragment implements InterfaceC1512505pI, InterfaceC898100Z4z, C0Z51, C0Z56, InterfaceC1179700ghB, C0Z7H, C0Z7G, C0Z77, InterfaceC1175480gaN, C0Z53 {
    public static final /* synthetic */ int x1 = 0;
    public FrameLayout A;
    public final Lazy B;
    public final Lazy C;
    public final Lazy D;
    public final Lazy E;
    public final Lazy F;
    public final Lazy G;
    public final Lazy H;
    public CorrectViewAmbientHelper H0;
    public final Lazy I;

    /* renamed from: J, reason: collision with root package name */
    public int f9501J;
    public int K;
    public C0ZIF L;
    public final boolean L0;
    public final Lazy M;
    public String N;

    /* renamed from: O, reason: collision with root package name */
    public final Lazy f9502O;
    public C0ZB3 P;
    public SuggestViewModel P0;
    public boolean Q;
    public boolean R;
    public QueryCorrectInfo S;
    public SearchNilInfo T;
    public long U;
    public boolean V;
    public SearchUpdateDynamicTabViewModel V0;
    public MusicPlayHelper W;

    /* renamed from: X, reason: collision with root package name */
    public C1166570gM0 f9503X;

    /* renamed from: Y, reason: collision with root package name */
    public boolean f9504Y;
    public C1164630gIs Z;
    public boolean b1;
    public int g1;
    public Map<Integer, View> o = new LinkedHashMap();
    public final C1183050gma p = new C1183050gma(hashCode());
    public final Lazy p1;
    public FrameLayout q;
    public ViewGroup r;
    public CachalotContext s;

    /* renamed from: t, reason: collision with root package name */
    public C0ZF3 f9505t;
    public DmtStatusView u;
    public final Lazy u1;
    public ViewGroup v;
    public final Lazy v1;
    public View w;
    public View x;
    public final Lazy y;
    public final Lazy z;

    @Override // X.InterfaceC1176160gbT
    public final void Cy() {
    }

    public abstract int GV();

    @Override // X.C0Z56
    public final /* synthetic */ void LLILZIL(String str) {
    }

    @Override // X.C0Z56
    public final /* synthetic */ void Nc() {
    }

    @Override // X.C0Z77
    public final C0Z7B VS() {
        return null;
    }

    public abstract void VV();

    @Override // X.C0Z51
    public final void Vf0(boolean z, FeedModel data) {
        Intrinsics.checkNotNullParameter(data, "data");
    }

    @Override // X.C0Z77
    public void WG(DmtStatusView dmtStatusView) {
    }

    public abstract void WV(boolean z);

    @Override // X.C0Z77
    public CachalotAsyncConfig<FeedStructModel> Xg() {
        return null;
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

    public abstract void cW();

    @Override // X.C0Z7G
    public final boolean d0() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.SearchBaseFragment, X.InterfaceC897950Z4k
    public final void d3() {
        this.Q = true;
    }

    @Override // X.InterfaceC898100Z4z
    public final void f9() {
    }

    public abstract String getContainerId();

    @Override // X.C0Z53
    public final LifecycleOwner getLifecycleOwner() {
        return this;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.SearchBaseFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/discover/ui/feedcontainer/SearchFeedBusinessFragment";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.SearchBaseFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "SearchFeedBusinessFragment";
    }

    public abstract void initPresenter();

    @Override // X.C0Z77
    public final int tQ() {
        return 0;
    }

    @Override // X.InterfaceC898100Z4z, X.C0Z56
    public final boolean u(GuideSearchData guideSearchData) {
        return false;
    }

    @Override // X.C0Z77
    public int vL() {
        return 1;
    }

    @Override // X.InterfaceC898100Z4z, X.C0Z56
    public final void x() {
    }

    @Override // X.C0Z56
    public final /* synthetic */ void xF() {
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.SearchBaseFragment, X.InterfaceC897950Z4k, X.C0Z56
    public final SearchResultParam LJJ() {
        return this.d;
    }

    @Override // X.C0Z51
    public final void showLoadLatestLoading() {
        UV();
    }

    @Override // X.InterfaceC1176160gbT
    public void LJJJJI() {
        C1196550h8M.a.LIZIZ(this);
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.SearchBaseFragment, X.InterfaceC897950Z4k
    public final void LLLLLL() {
        C1196550h8M.a.LIZ(this);
    }

    @Override // X.InterfaceC898100Z4z, X.C0Z56
    public final ISearchKeywordContract$IKeywordPresenter p() {
        return AV();
    }

    public final View MV() {
        Object value = this.y.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (View) value;
    }

    public final C0ZF3 NV() {
        C0ZF3 c0zf3 = this.f9505t;
        if (c0zf3 != null) {
            return c0zf3;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mFeedContainerEngine");
        return null;
    }

    public final C1178160geh OV() {
        return (C1178160geh) this.E.getValue();
    }

    public void ZV() {
        View view = getView();
        if (view != null) {
            TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0Z70
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    SearchFluencyMonitor searchFluencyMonitorLIZ;
                    View view2 = this.a.getView();
                    if (view2 != null) {
                        final SearchFeedBusinessFragment searchFeedBusinessFragment = this.a;
                        TimonTransmit.android_view_View_postDelayed(view2, new Runnable() { // from class: X.0Z3g
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                searchFeedBusinessFragment.getClass();
                                C0Z2L.LJIIIZ("live");
                            }
                        }, 100L);
                    }
                    C1182980gmT c1182980gmT = C1182980gmT.LIZ;
                    C1182980gmT.LIZIZ(this.a.p);
                    ((AbstractC900130ZCu) this.a).RD();
                    if (this.a.getActivity() != null && (searchFluencyMonitorLIZ = C890840YqN.LIZ(this.a)) != null) {
                        searchFluencyMonitorLIZ.el1();
                    }
                }
            });
        }
    }

    @Override // X.C0Z53
    public final void lt() {
        C1196550h8M c1196550h8M = C1196550h8M.a;
        c1196550h8M.LJFF(this, true);
        FrameLayout frameLayout = this.q;
        if (frameLayout != null) {
            ISearchFeelGoodUtils.DefaultImpls.removeFeelGoodEntrance$default(c1196550h8M, frameLayout, null, 2, null);
        }
    }

    public void showLoadEmpty() {
        if (!isViewValid()) {
            return;
        }
        SV();
        ZV();
    }

    public final void SV() {
        eW(((C0ZAU) this.u1.getValue()).LIZ());
        ZV();
        C0Z2L.LJIIIIZZ("live");
    }

    public final void UV() {
        if (NV().getItemCount() > 0) {
            dW(true, true);
        } else {
            dW(true, false);
        }
    }

    public C0ZF3 XV() {
        C0ZET c0zet = C900620ZEr.LIZ;
        CachalotContext cachalotContext = this.s;
        if (cachalotContext == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cachalotContext");
            cachalotContext = null;
        }
        return CachalotExtendsKt.LIZ(c0zet, cachalotContext);
    }

    public final String getCurrentTabName() {
        TabFeedModel tabFeedModelAl1;
        FragmentActivity activity = getActivity();
        if (!(activity instanceof FragmentActivity) || activity == null || (tabFeedModelAl1 = C1163990gHq.LIZ(activity).al1(GV())) == null) {
            return null;
        }
        return tabFeedModelAl1.tabName;
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        View view = getView();
        if (view != null) {
            C1184410gom.LIZJ(view);
        }
        super.onDestroyView();
        EventBusWrapper.unregister(this);
        C1182980gmT c1182980gmT = C1182980gmT.LIZ;
        C1182980gmT.LIZ(this.p);
        ((LinkedHashMap) this.o).clear();
    }

    @Override // X.C0Z51
    public final void showLoading() {
        if (C0Z27.LIZ) {
            TransmitHandler transmitHandler = new TransmitHandler();
            QmiHandler.setName2(transmitHandler, "SearchFeedBusinessFragment_showLoading");
            transmitHandler.post(new Runnable() { // from class: X.0ZCp
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.UV();
                }
            });
            return;
        }
        UV();
    }

    public final void IV() {
        TransmitHandler transmitHandler = new TransmitHandler();
        QmiHandler.setName2(transmitHandler, "SearchFeedBusinessFragment_searchDurationEndWarp");
        transmitHandler.post(new Runnable() { // from class: X.0YzZ
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                String str;
                SearchCommonMobParam searchCommonMobParamLIZ;
                SearchFeedBusinessFragment searchFeedBusinessFragment = this.a;
                searchFeedBusinessFragment.getClass();
                long jCurrentTimeMillis = System.currentTimeMillis() - searchFeedBusinessFragment.U;
                if (jCurrentTimeMillis > 0 && jCurrentTimeMillis <= 15000) {
                    String str2 = "live";
                    String str3 = "general_search";
                    if (Intrinsics.areEqual("live", "general_search")) {
                        str2 = "general";
                    } else {
                        str3 = "search_result";
                    }
                    ISearchCommonMobParamProvider iSearchCommonMobParamProviderLIZ = C1178580gfN.LIZ.LIZ();
                    if (iSearchCommonMobParamProviderLIZ == null || (searchCommonMobParamLIZ = iSearchCommonMobParamProviderLIZ.LIZ()) == null || (str = searchCommonMobParamLIZ.LIZ) == null) {
                        str = "";
                    }
                    SearchDurationMobEvent searchDurationMobEvent = new SearchDurationMobEvent();
                    searchDurationMobEvent.LJJIJIIJI(str3);
                    searchDurationMobEvent.LJJJLZIJ(searchFeedBusinessFragment.h);
                    searchDurationMobEvent.LJJZ(searchFeedBusinessFragment.zV());
                    searchDurationMobEvent.LJJI("duration", String.valueOf(jCurrentTimeMillis));
                    searchDurationMobEvent.LJLIIIL(str2);
                    searchDurationMobEvent.LJJLL(str);
                    searchDurationMobEvent.LJJLIIIJL(C1972707hK.LIZ.LIZIZ(str));
                    searchDurationMobEvent.post();
                }
            }
        });
        ((AbstractC900130ZCu) this).RD();
        this.f9504Y = false;
        TransmitHandler transmitHandler2 = new TransmitHandler();
        QmiHandler.setName2(transmitHandler2, "SearchFeedBusinessFragment_finishRefresh");
        transmitHandler2.postDelayed(new Runnable() { // from class: X.0ZCm
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (this.a.isViewValid()) {
                    this.a.dW(false, true);
                }
            }
        }, 500L);
    }

    public final int JV() {
        List<FeedStructModel> flatList;
        int i = this.f9501J;
        if (i != -1) {
            return i;
        }
        FeedModel feedModel = NV().s;
        if (feedModel != null && (flatList = feedModel.getFlatList()) != null) {
            int i2 = 0;
            for (Object feedStructModel : flatList) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                Intrinsics.checkNotNullParameter(feedStructModel, "feedStructModel");
                i2 = i3;
            }
            this.f9501J = -2;
            return -2;
        }
        return this.f9501J;
    }

    public final int KV() {
        if ((Intrinsics.areEqual(this.g, "hot_search_section_search") || Intrinsics.areEqual(this.g, "default_search_keyword")) && TextUtils.equals(this.e, zV())) {
            return 1;
        }
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        if (this.f9505t != null) {
            Iterator it = NV().U(C0Z68.class).iterator();
            while (it.hasNext()) {
                ((C0Z68) it.next()).LJJIJIL();
            }
            C0ZF3 c0zf3NV = NV();
            if (c0zf3NV != null) {
                c0zf3NV.detach();
            }
        }
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        Iterator it = NV().U(C0Z68.class).iterator();
        while (it.hasNext()) {
            ((C0Z68) it.next()).LJIL();
        }
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        Iterator it = NV().U(C0Z68.class).iterator();
        while (it.hasNext()) {
            ((C0Z68) it.next()).LJIJJLI();
        }
        SystemClock.uptimeMillis();
        this.b1 = false;
        if (C899050Z8q.LIZ) {
            C886230Yiw.LIZIZ(-1, getView());
        }
    }

    @Override // X.C0Z51
    public final void showLoadMoreLoading() {
        if (!isViewValid()) {
            return;
        }
        NV().showLoadMoreLoading();
        if (MV().getVisibility() == 0) {
            MV().setVisibility(8);
        }
    }

    public final void initViewModel() {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            this.Z = (C1164630gIs) ViewModelProviders.of(activity).get(C1164630gIs.class);
            this.W = (MusicPlayHelper) ViewModelProviders.of(activity).get(MusicPlayHelper.class);
            SearchRequestStateViewModel.Companion.getClass();
            SearchRequestStateViewModel.Companion.LIZ(activity);
            this.P0 = (SuggestViewModel) ViewModelProviders.of(activity).get(SuggestViewModel.class);
            if (C898990Z8k.LIZ) {
                this.V0 = (SearchUpdateDynamicTabViewModel) ViewModelProviders.of(activity).get(SearchUpdateDynamicTabViewModel.class);
            }
        }
    }

    @Override // X.InterfaceC898100Z4z
    public final void yq() {
        FragmentActivity fragmentActivity;
        int iHashCode;
        Context context = getContext();
        if (context instanceof FragmentActivity) {
            fragmentActivity = (FragmentActivity) context;
        } else {
            fragmentActivity = null;
        }
        int iHashCode2 = 0;
        if (fragmentActivity != null) {
            C0ZIJ.LIZIZ(fragmentActivity).tR(fragmentActivity, null, null, new TabInfo(GV(), true, false, false), true, true, null, true);
        }
        C1178580gfN c1178580gfN = C1178580gfN.LIZ;
        FragmentActivity activity = getActivity();
        if (activity != null) {
            iHashCode = activity.hashCode();
        } else {
            iHashCode = 0;
        }
        ISearchCommonMobParamProvider iSearchCommonMobParamProviderLIZIZ = c1178580gfN.LIZIZ(iHashCode);
        ISearchCommonMobParamProvider iSearchCommonMobParamProvider = iSearchCommonMobParamProviderLIZIZ;
        if (iSearchCommonMobParamProviderLIZIZ == null) {
            C1189170gwS c1189170gwS = new C1189170gwS();
            FragmentActivity activity2 = getActivity();
            if (activity2 != null) {
                iHashCode2 = activity2.hashCode();
            }
            c1178580gfN.LIZLLL(iHashCode2, c1189170gwS);
            iSearchCommonMobParamProvider = c1189170gwS;
        }
        CachalotContext cachalotContext = NV().k;
        Intrinsics.checkNotNull(cachalotContext);
        SearchCommonMobParam searchCommonMobParam = (SearchCommonMobParam) cachalotContext.LIZLLL(SearchCommonMobParam.class);
        if (searchCommonMobParam == null) {
            return;
        }
        iSearchCommonMobParamProvider.LIZLLL(getPageIndex(), searchCommonMobParam);
    }

    public SearchFeedBusinessFragment() {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.y = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS852S0100000_21(this, 553));
        this.z = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS852S0100000_21(this, 550));
        this.B = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS852S0100000_21(this, 539));
        this.C = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS852S0100000_21(this, 536));
        this.D = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS852S0100000_21(this, 555));
        this.E = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS852S0100000_21(this, 554));
        this.F = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS852S0100000_21(this, 537));
        this.G = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 558));
        this.H = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 556));
        this.I = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS852S0100000_21(this, 551));
        this.f9501J = -1;
        this.M = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 538));
        this.N = "";
        this.f9502O = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS852S0100000_21(this, 552));
        this.Q = true;
        this.R = true;
        this.L0 = C0Z8Z.LIZ();
        this.p1 = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 559));
        this.u1 = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS852S0100000_21(this, 557));
        this.v1 = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 535));
    }

    @Override // X.InterfaceC1512505pI
    public final void loadMore() {
        String correctedKeyword;
        SearchResultParam searchResultParam;
        String keyword;
        QueryCorrectInfo queryCorrectInfo;
        if (isViewValid() && !this.f9504Y) {
            String str = "";
            if (AV() != null) {
                String editText = AV().getEditText();
                C899580ZAr keyword2 = AV().getKeyword();
                if (keyword2 != null && !TextUtils.equals(editText, keyword2.LIZ)) {
                    SearchEnterParam searchEnterParam = null;
                    AV().LIZ(new C899580ZAr(editText, "", null, 4));
                    SearchResultParam searchResultParam2 = this.c;
                    if (searchResultParam2 != null) {
                        Intrinsics.checkNotNull(searchResultParam2);
                        searchEnterParam = searchResultParam2.getSearchEnterParam();
                    }
                    SearchHistoryManager.LJ(searchEnterParam).LJI(new SearchHistory(editText, 0));
                    SearchResultParam searchResultParam3 = new SearchResultParam();
                    searchResultParam3.setSearchFrom("related_search_keywords");
                    searchResultParam3.setKeyword(editText);
                    Intrinsics.checkNotNull(searchResultParam3);
                    EventBusWrapper.post(new C884830Ygg(searchResultParam3));
                    return;
                }
            }
            QueryCorrectInfo queryCorrectInfo2 = this.S;
            if (queryCorrectInfo2 == null || queryCorrectInfo2.getCorrectedLevel() != 2 || (queryCorrectInfo = this.S) == null || (correctedKeyword = queryCorrectInfo.getCorrectedKeyword()) == null) {
                correctedKeyword = "";
            }
            SearchResultParam searchResultParam4 = this.c;
            if (searchResultParam4 != null && searchResultParam4.fromGuideSearch() && (searchResultParam = this.c) != null && (keyword = searchResultParam.getKeyword()) != null) {
                str = keyword;
            }
            AV().LIZ(new C899580ZAr(zV(), correctedKeyword, str));
            VV();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x01ce  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void PV() {
        /*
            Method dump skipped, instructions count: 466
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.ui.feedcontainer.SearchFeedBusinessFragment.PV():void");
    }

    @Override // X.InterfaceC898100Z4z, X.C0Z56
    public final void E0(SearchNilInfo searchNilInfo) {
        this.T = searchNilInfo;
    }

    @Override // X.C0Z56
    public final void Mi(SearchPreventSuicide searchPreventSuicide) {
        if (searchPreventSuicide != null) {
            EventBusWrapper.post(searchPreventSuicide);
        }
    }

    @Override // X.C0Z77
    public int eu(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        return -1;
    }

    @Subscribe
    public final void onShowLoadingEvent(C873460Y8f event) {
        Intrinsics.checkNotNullParameter(event, "event");
        dW(event.LIZ, true);
    }

    @Override // X.C0Z51
    public final void showLoadLatestError(Exception e) {
        Intrinsics.checkNotNullParameter(e, "e");
        TV(e);
    }

    @Override // X.C0Z53
    public void K5(FeelGoodEntranceParams params) {
        FrameLayout frameLayout;
        Intrinsics.checkNotNullParameter(params, "params");
        if (getActivity() != null && (frameLayout = this.q) != null) {
            ISearchFeelGoodUtils.DefaultImpls.showFeelGoodView$default(C1196550h8M.a, this, frameLayout, params, null, null, 24, null);
        }
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        int i = newConfig.orientation;
        if (i != this.g1) {
            this.g1 = i;
            if (C899050Z8q.LIZ) {
                C886230Yiw.LIZIZ(newConfig.screenWidthDp, getView());
            }
        }
    }

    @Override // X.C0Z51
    public final void showLoadError(Exception e) {
        Intrinsics.checkNotNullParameter(e, "e");
        if (!isViewValid()) {
            return;
        }
        TV(e);
        ZV();
    }

    @Override // X.C0Z51
    public final void showLoadMoreError(Exception e) {
        Intrinsics.checkNotNullParameter(e, "e");
        if (!isViewValid()) {
            return;
        }
        IV();
        NV().showLoadMoreError(e);
        C1170960gT5.LIZIZ("result", "live", e);
    }

    @Override // X.InterfaceC898100Z4z, X.C0Z56
    public final void LLJJJIL(SearchAdInfo searchAdInfo) {
        if (searchAdInfo != null && searchAdInfo.getEasterEggInfo() != null) {
            cW();
            EasterEggPageParams easterEggPageParams = new EasterEggPageParams();
            easterEggPageParams.setEasterEggInfo(searchAdInfo.getEasterEggInfo());
            easterEggPageParams.setKeyWords(zV());
            easterEggPageParams.setEnterFrom(this.j);
            easterEggPageParams.setEnterMethod(this.h);
            SearchInternal.LJ(getActivity(), easterEggPageParams);
        }
    }

    public final void TV(Exception e) {
        Intrinsics.checkNotNullParameter(e, "e");
        DmtDefaultStatus dmtDefaultStatusLIZIZ = C0ZAU.LIZIZ((C0ZAU) this.u1.getValue(), null, e, 1);
        if (dmtDefaultStatusLIZIZ != null) {
            eW(dmtDefaultStatusLIZIZ);
            C0Z2L.LJIIIIZZ("live");
        } else {
            C819590Vyk.LJ(getContext(), e);
            SV();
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

    public final void eW(DmtDefaultStatus status) {
        View statusView;
        Intrinsics.checkNotNullParameter(status, "status");
        IV();
        NV().LJJJJJL(false);
        NV().clearData();
        DmtStatusView dmtStatusView = this.u;
        if (dmtStatusView != null) {
            statusView = dmtStatusView.getStatusView(1);
        } else {
            statusView = null;
        }
        if (statusView instanceof C1186290gro) {
            ((C1186290gro) statusView).setSearchNilInfo(this.T);
        }
        DmtStatusView dmtStatusView2 = this.u;
        if (dmtStatusView2 != null) {
            C899460ZAf.LIZ(dmtStatusView2, status);
        }
        WV(false);
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final void onAttach(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        super.onAttach(activity);
        C0ZET c0zet = C900620ZEr.LIZ;
        C0ZET c0zet2 = C900620ZEr.LIZ;
        String containerId = getContainerId();
        Context context = getContext();
        Intrinsics.checkNotNull(context);
        CachalotContext cachalotContextLIZJ = c0zet2.LIZJ(context, containerId);
        cachalotContextLIZJ.LJIIJ = this;
        this.s = cachalotContextLIZJ;
        boolean z = C0Z27.LIZ;
        if (C0Z27.LIZ) {
            initViewModel();
            initPresenter();
        }
    }

    @Subscribe
    public void onSearchAfterLogin(C1475205jH searchAfterLoginEvent) throws JSONException {
        Intrinsics.checkNotNullParameter(searchAfterLoginEvent, "searchAfterLoginEvent");
        DmtStatusView dmtStatusView = this.u;
        if (dmtStatusView != null) {
            searchAfterLoginEvent.getClass();
            if (isViewValid()) {
                if (dmtStatusView.isShowingError() || dmtStatusView.isShowingError2() || dmtStatusView.isShowingError3()) {
                    dmtStatusView.reset();
                    this.Q = true;
                    fW(false, false);
                }
            }
        }
    }

    @Override // X.C0Z56
    public final void El(ISearchBusinessModel iSearchBusinessModel) {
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
        iSearchCommonMobParamProvider.LIZLLL(pageIndex, searchCommonMobParam);
    }

    public void HV(View view) {
        FilterBoard filterBoard;
        Intrinsics.checkNotNullParameter(view, "view");
        this.r = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ihx);
        DmtStatusView dmtStatusView = (DmtStatusView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.uiz);
        this.u = dmtStatusView;
        Intrinsics.checkNotNull(dmtStatusView);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtStatusView, new ACListenerS34S0200000_21(this, dmtStatusView, 37));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.e56);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        FrameLayout frameLayout = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        Intrinsics.checkNotNullParameter(frameLayout, "<set-?>");
        this.A = frameLayout;
        FilterViewModel filterViewModelLIZIZ = C1187770guC.LIZIZ(this);
        View view2 = getView();
        if (view2 != null) {
            filterBoard = (FilterBoard) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.inm);
        } else {
            filterBoard = null;
        }
        filterViewModelLIZIZ.g = filterBoard;
        PV();
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        SearchResultParam searchResultParam;
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            Serializable serializable = arguments.getSerializable("search_key");
            Intrinsics.checkNotNull(serializable, "null cannot be cast to non-null type com.ss.android.ugc.aweme.search.model.SearchResultParam");
            YV((SearchResultParam) serializable);
        }
        if (C0Z27.LIZ && (searchResultParam = this.c) != null) {
            YV(searchResultParam);
        }
        FragmentActivity activity = getActivity();
        Intrinsics.checkNotNull(activity);
        SearchStateViewModel searchStateViewModelYk1 = SearchStateViewModel.Yk1(activity);
        Intrinsics.checkNotNullExpressionValue(searchStateViewModelYk1, "get(...)");
        searchStateViewModelYk1.searchState.observe(this, new AObjectS159S0100000_21(this, 308));
        if (bundle != null) {
            this.b1 = true;
        }
    }

    @Override // X.InterfaceC898100Z4z, X.C0Z56
    public final void E(QueryCorrectInfo queryCorrectInfo) {
        ViewGroup viewGroup;
        Context context;
        if (!isViewValid()) {
            return;
        }
        this.S = queryCorrectInfo;
        if (queryCorrectInfo == null) {
            C0ZB3 c0zb3 = this.P;
            if (c0zb3 != null) {
                c0zb3.setVisibility(8);
                return;
            }
            return;
        }
        if (this.P == null && getContext() != null) {
            Context context2 = getContext();
            Intrinsics.checkNotNull(context2);
            this.P = new C0ZB3(context2);
            if (getPageIndex() == C1165780gKj.LIZIZ && (context = getContext()) != null) {
                this.H0 = new CorrectViewAmbientHelper(context, this.P);
            }
            View view = getView();
            if (view != null && (viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.e9b)) != null) {
                C0ZB3 c0zb32 = this.P;
                Intrinsics.checkNotNull(c0zb32);
                viewGroup.addView(c0zb32);
            }
            C0ZB3 c0zb33 = this.P;
            if (c0zb33 != null) {
                c0zb33.setVisibility(8);
            }
        }
        if (C0ZDO.LIZ(getActivity())) {
            CorrectViewAmbientHelper correctViewAmbientHelper = this.H0;
            if (correctViewAmbientHelper != null) {
                correctViewAmbientHelper.LIZJ();
            }
            CorrectViewAmbientHelper correctViewAmbientHelper2 = this.H0;
            if (correctViewAmbientHelper2 != null) {
                correctViewAmbientHelper2.LIZ(queryCorrectInfo, zV());
            }
        } else {
            C0ZB3 c0zb34 = this.P;
            if (c0zb34 != null) {
                c0zb34.LIZ(queryCorrectInfo, zV(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(c0zb34.getContext(), R.color.TextPrimary), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(c0zb34.getContext(), R.color.__res_0x7f0601f2), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(c0zb34.getContext(), R.color.__res_0x7f0601f2));
            }
        }
        if (queryCorrectInfo.getCorrectedLevel() != 2) {
            return;
        }
        ISearchKeywordContract$IKeywordPresenter iSearchKeywordContract$IKeywordPresenterAV = AV();
        String strZV = zV();
        String correctedKeyword = queryCorrectInfo.getCorrectedKeyword();
        if (correctedKeyword == null) {
            correctedKeyword = "";
        }
        iSearchKeywordContract$IKeywordPresenterAV.LIZ(new C899580ZAr(strZV, correctedKeyword, null, 4));
    }

    public final void YV(SearchResultParam param) {
        String searchFrom;
        int iHashCode;
        Intrinsics.checkNotNullParameter(param, "param");
        SearchResultParam searchResultParamCopy = param.copy();
        this.c = searchResultParamCopy;
        if (searchResultParamCopy != null) {
            searchResultParamCopy.setIndex(getPageIndex());
        }
        SearchResultParam searchResultParam = this.c;
        if (searchResultParam != null) {
            searchResultParam.tabName = "live";
        }
        if (searchResultParam != null) {
            FragmentActivity activity = getActivity();
            if (activity != null) {
                iHashCode = activity.hashCode();
            } else {
                iHashCode = 0;
            }
            searchResultParam.activityCode = iHashCode;
        }
        SearchResultParam searchResultParam2 = this.c;
        if (searchResultParam2 != null) {
            searchResultParam2.fragmentCode = hashCode();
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
                this.N = param.getSugType();
            }
        } else {
            String keyword = param.getKeyword();
            Intrinsics.checkNotNullExpressionValue(keyword, "getKeyword(...)");
            this.e = keyword;
        }
    }

    @Override // X.C0Z56
    public final void Zj(GlobalDoodleConfig globalDoodleConfig) {
        String currentTabName;
        List<PoiClassFilterOptionStruct> list;
        FragmentActivity activity = getActivity();
        if (activity != null && (currentTabName = getCurrentTabName()) != null) {
            ((GlobalDoodleViewModel) ViewModelProviders.of(activity).get(currentTabName, GlobalDoodleViewModel.class)).Yk1().setValue(globalDoodleConfig);
            if (globalDoodleConfig != null && (list = globalDoodleConfig.filterSettings) != null) {
                if (!ComplianceServiceProvider.businessService().isGuestMode()) {
                    Iterator<PoiClassFilterOptionStruct> it = list.iterator();
                    while (it.hasNext()) {
                        if (it.next().filterStyle == 1) {
                            if (SearchFilterUseViewModelAB.LIZ()) {
                                C782370Ufo c782370Ufo = (C782370Ufo) this.M.getValue();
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
                        C782370Ufo c782370Ufo2 = (C782370Ufo) this.M.getValue();
                        if (c782370Ufo2 != null) {
                            C1175930gb6.LIZJ(0, c782370Ufo2);
                        }
                    } else {
                        C1175930gb6.LIZIZ(0);
                    }
                }
                long j = globalDoodleConfig.filterEntranceShowDot;
                int iGV = GV();
                if (iGV >= 0) {
                    FilterSettingsModel.LJ(iGV, j, list);
                }
            }
        }
    }

    public void setBackground(View view) throws Resources.NotFoundException {
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor;
        Intrinsics.checkNotNullParameter(view, "view");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.xci);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        if (Intrinsics.areEqual("live", "live") || Intrinsics.areEqual("live", "ecommerce") || Intrinsics.areEqual("live", "experience")) {
            if (Intrinsics.areEqual("live", "experience")) {
                iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f0618aa);
            } else {
                iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f060049);
            }
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackgroundColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor);
            DmtStatusView dmtStatusView = this.u;
            if (dmtStatusView != null) {
                dmtStatusView.setBackgroundColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor);
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.z2u);
            int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(requireContext(), R.color.BGPrimary);
            GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2, 16777215 & iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2});
            gradientDrawable.setShape(0);
            gradientDrawable.setGradientType(0);
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setBackground(gradientDrawable);
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(0);
        }
        if (Intrinsics.areEqual("live", UGCMonitor.TYPE_VIDEO)) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f060040));
        }
    }

    @Override // androidx.fragment.app.Fragment, X.InterfaceC275220Ajl
    public void setUserVisibleHint(boolean z) {
        FragmentActivity fragmentActivity;
        SearchBoxHeaderAmbientHelper searchBoxHeaderAmbientHelperTl1;
        super.setUserVisibleHint(z);
        fW(true, false);
        if (z) {
            C1176270gbe.LJIIL = getPageIndex();
            C1176270gbe.LJI(false);
        }
        if (z) {
            C1196550h8M.a.LIZ(this);
            SearchResultSessionFinishMobEvent searchResultSessionFinishMobEvent = SearchResultSessionFinishMobEvent.LJJIFFI;
            long time = new Date().getTime();
            searchResultSessionFinishMobEvent.getClass();
            SearchResultSessionFinishMobEvent.LJJII = time;
        } else {
            FrameLayout frameLayout = this.q;
            if (frameLayout != null) {
                ISearchFeelGoodUtils.DefaultImpls.hideFeelGoodTips$default(C1196550h8M.a, frameLayout, null, 2, null);
            }
            C1196550h8M.a.LIZIZ(this);
        }
        if (this.V && !z) {
            SearchResultSessionFinishMobEvent.LJJIFFI.logSearchSessionFinish(this.c, null, this);
        }
        this.V = z;
        if (z && this.L != null) {
            Context context = getContext();
            if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null) {
                ScrollBackgroundManager scrollBackgroundManagerLIZIZ = C0ZIJ.LIZIZ(fragmentActivity);
                C0ZIF c0zif = this.L;
                Intrinsics.checkNotNull(c0zif);
                scrollBackgroundManagerLIZIZ.bl1(fragmentActivity, c0zif);
                ScrollHeadBgHelper scrollHeadBgHelper = C0ZIJ.LIZIZ(fragmentActivity).e;
                if (scrollHeadBgHelper != null && (searchBoxHeaderAmbientHelperTl1 = scrollHeadBgHelper.tl1()) != null) {
                    searchBoxHeaderAmbientHelperTl1.LIZJ = (FrameLayout) _$_findCachedViewById(R.id.xfg);
                }
                C0ZIJ.LIZIZ(fragmentActivity).tR(fragmentActivity, null, null, new TabInfo(GV(), true, false, false), false, true, null, true);
                C0ZIF c0zif2 = this.L;
                if (c0zif2 != null) {
                    c0zif2.Va();
                }
            }
        }
    }

    @Override // X.C0Z51
    public void ED(boolean z, FeedModel data) {
        Intrinsics.checkNotNullParameter(data, "data");
        if (!isViewValid()) {
            return;
        }
        IV();
        if (!z) {
            NV().LJJJJL();
        } else {
            NV().LJJJJLI();
        }
        C0Z2L.LJII("live");
        NV().K(data);
        C1170960gT5.LIZLLL("result", "live");
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.SearchBaseFragment, X.InterfaceC1163690gHM
    public final void uu(SearchResultParam searchResultParam, FilterOption filterOption) throws JSONException {
        Intrinsics.checkNotNullParameter(searchResultParam, "searchResultParam");
        boolean z = true;
        this.Q = true;
        if (!isViewValid()) {
            Bundle arguments = getArguments();
            if (arguments != null) {
                arguments.putSerializable("search_key", searchResultParam);
                return;
            }
            return;
        }
        YV(searchResultParam);
        FragmentActivity activity = getActivity();
        if (activity != null) {
            C0YWN.LIZIZ(activity, searchResultParam);
        }
        if (filterOption == null) {
            z = false;
        }
        fW(false, z);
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

    public final void gW(boolean z, boolean z2) {
        String currentTabName;
        FragmentActivity activity = getActivity();
        if (activity != null && (currentTabName = getCurrentTabName()) != null) {
            FilterViewShowViewModel filterViewShowViewModel = (FilterViewShowViewModel) ViewModelProviders.of(activity).get(FilterViewShowViewModel.class);
            Map linkedHashMap = (Map) ((LiveData) filterViewShowViewModel.a.getValue()).getValue();
            if (linkedHashMap == null) {
                linkedHashMap = new LinkedHashMap();
            }
            linkedHashMap.put(currentTabName, Boolean.valueOf(z));
            ((LiveData) filterViewShowViewModel.a.getValue()).setValue(linkedHashMap);
            Map linkedHashMap2 = (Map) ((LiveData) filterViewShowViewModel.d.getValue()).getValue();
            if (linkedHashMap2 == null) {
                linkedHashMap2 = new LinkedHashMap();
            }
            linkedHashMap2.put(currentTabName, Boolean.valueOf(z2));
            ((LiveData) filterViewShowViewModel.d.getValue()).setValue(linkedHashMap2);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        String str;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        HV(view);
        RV(view, bundle);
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
        C0ZF3 c0zf3NV = NV();
        CachalotContext cachalotContext = c0zf3NV.k;
        if (cachalotContext == null || (str = cachalotContext.LIZIZ) == null) {
            str = "";
        }
        if (!Intrinsics.areEqual(str, "")) {
            FpsMonitorFactory.Companion.create(str).startRecyclerView(c0zf3NV.LJJIIZI());
        }
        final C0ZIF c0zif = new C0ZIF(NV());
        this.L = c0zif;
        c0zif.ng(new InterfaceC901630ZIo() { // from class: X.0ZCh
            @Override // X.InterfaceC901630ZIo
            public final void Mq(float f) {
                if (this.a.JV() != -2) {
                    int iOh = c0zif.oh(0, Math.max(0, this.a.JV() - 1));
                    SearchFeedBusinessFragment searchFeedBusinessFragment = this.a;
                    int i = searchFeedBusinessFragment.K;
                    if (iOh <= i) {
                        iOh = i;
                    }
                    searchFeedBusinessFragment.K = iOh;
                    float fCoerceAtMost = RangesKt___RangesKt.coerceAtMost(iOh, f);
                    View view2 = this.a.w;
                    if (view2 != null) {
                        view2.setTranslationY(-fCoerceAtMost);
                    }
                    SearchFeedBusinessFragment searchFeedBusinessFragment2 = this.a;
                    View view3 = searchFeedBusinessFragment2.x;
                    if (view3 != null) {
                        InterfaceC1177480gdb interfaceC1177480gdb = c0zif;
                        view3.setTranslationY(-fCoerceAtMost);
                        ViewGroup.LayoutParams layoutParams = view3.getLayoutParams();
                        if (layoutParams != null) {
                            layoutParams.height = interfaceC1177480gdb.oh(0, searchFeedBusinessFragment2.JV());
                        } else {
                            layoutParams = null;
                        }
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view3, layoutParams);
                    }
                }
            }
        });
        this.g1 = getResources().getConfiguration().orientation;
    }

    @Override // X.C0Z51
    public void NV0(boolean z, FeedModel data) throws JSONException {
        boolean z2;
        int size;
        Intrinsics.checkNotNullParameter(data, "data");
        if (!isViewValid()) {
            return;
        }
        if (Intrinsics.areEqual("live", "live")) {
            CopyOnWriteArrayList<BusinessDataItem> businessData = data.getBusinessData();
            if (businessData != null) {
                size = businessData.size();
            } else {
                size = 0;
            }
            if (data.getFlatList().size() != size) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(Scene.SCENE_SERVICE, "live");
                jSONObject.put("type", "businessDataCountNotMatchFlatListCount");
                TrackerAttributionWrapper.appLogNewUtilsOnEventV3("cachalot_debugger", jSONObject, "com.ss.android.ugc.aweme.discover.ui.feedcontainer.SearchCachalotDebug", "com.ss.android.ugc.aweme.discover.ui.feedcontainer.SearchCachalotDebug", "checkData", "(Ljava/lang/String;Lcom/ss/ugc/android/cachalot/core/model/FeedModel;)V", "0");
            }
        }
        C0ZIF c0zif = this.L;
        if (c0zif != null) {
            c0zif.reset();
        }
        IV();
        NV().LJJJJJL(true);
        if (!z) {
            NV().LJJJJL();
        } else {
            NV().LJJJJLI();
        }
        DmtStatusView dmtStatusView = this.u;
        if (dmtStatusView != null) {
            dmtStatusView.reset();
        }
        CachalotContext cachalotContext = NV().k;
        Intrinsics.checkNotNull(cachalotContext);
        String strLIZ = C1972707hK.LIZ.LIZ(data.getLogPb());
        Intrinsics.checkNotNullExpressionValue(strLIZ, "formatLogPb(...)");
        C0ZEW.LIZ(cachalotContext, strLIZ);
        NV().t(data);
        if (data.getFlatList().isEmpty()) {
            showLoadEmpty();
            z2 = false;
        } else {
            C0Z2L.LJI("live");
            z2 = true;
        }
        ZV();
        View view = getView();
        Intrinsics.checkNotNull(view);
        view.requestLayout();
        if (z2) {
            WV(true);
        }
        NV().scrollToTop();
        TimonTransmit.android_view_View_postDelayed((View) this.I.getValue(), new Runnable() { // from class: X.0ZCj
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (this.a.isViewValid()) {
                    ((AppBarLayout) this.a.I.getValue()).setExpanded(true);
                }
            }
        }, 400L);
        C2122508Dc.LIZ(this.d);
        FragmentActivity activity = getActivity();
        if (activity != null) {
            C0Z6J.LIZ(activity).Yk1();
        }
        this.f9501J = -1;
        this.K = 0;
    }

    public void RV(View view, Bundle bundle) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(view, "view");
        DmtDefaultStatus.Builder builder = new DmtDefaultStatus.Builder(getContext());
        builder.title(R.string.__res_0x7f11b48d);
        builder.desc(R.string.__res_0x7f11b489);
        builder.button(ButtonStyle.BORDER, R.string.__res_0x7f11b495, new ACListenerS40S0100000_2(this, 1875));
        builder.needLimitedRefreshWhenFestival();
        DmtDefaultStatus dmtDefaultStatusBuild = builder.build();
        DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(getContext());
        builderCreateDefaultBuilder.setErrorViewStatus(dmtDefaultStatusBuild);
        Context context = getContext();
        Intrinsics.checkNotNull(context);
        builderCreateDefaultBuilder.setEmptyView(new C1186290gro(context, getPageIndex(), false));
        DmtStatusView dmtStatusView = this.u;
        if (dmtStatusView != null) {
            dmtStatusView.setBuilder(builderCreateDefaultBuilder);
        }
        NV().X(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f060198));
        NV().x(2);
        NV().A();
        NV().J(new C900590ZEo() { // from class: X.0Z72
            @Override // X.C900590ZEo, X.C0ZFA
            public final void onScrollStateChanged(int i) {
                this.b.getClass();
                if (i == 0) {
                    C1162760gFr.LJIIJ();
                } else {
                    C1162760gFr.LJIIIZ();
                }
            }
        });
        C0ZF3 c0zf3NV = NV();
        c0zf3NV.LJJIIZI().setPadding(0, (int) UIUtils.dip2Px(getContext(), 8.0f), 0, 0);
        c0zf3NV.LJJIIZI().setClipToPadding(false);
        this.v = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.xci);
        this.q = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.lwo);
        this.w = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.z2u);
        this.x = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._0zj_res_0x7f0aaf7f);
        setBackground(view);
        SearchFluencyMonitor searchFluencyMonitorLIZ = C890840YqN.LIZ(this);
        if (searchFluencyMonitorLIZ != null) {
            String strLJ = C1165780gKj.LJ(getPageIndex());
            Intrinsics.checkNotNullExpressionValue(strLJ, "getTabName(...)");
            searchFluencyMonitorLIZ.gl1(strLJ);
        }
    }

    public void aW(int i, FilterOption filterOption) {
        boolean z;
        String keyword;
        MusicPlayHelper musicPlayHelper;
        SearchResultParam searchResultParam;
        String keyword2;
        SearchResultParam searchResultParam2;
        if (filterOption != null && filterOption.isCleaningUpAllFilter()) {
            z = true;
        } else {
            z = false;
        }
        if (z || (searchResultParam2 = this.c) == null || (keyword = searchResultParam2.getKeyword()) == null) {
            keyword = "";
        }
        AV().LIZ(new C899580ZAr(zV(), "", keyword));
        SearchResultParam searchResultParam3 = this.d;
        String keyword3 = null;
        if (searchResultParam3 != null && searchResultParam3.getKeyword() != null && (searchResultParam = this.c) != null && searchResultParam.getKeyword() != null) {
            SearchResultParam searchResultParam4 = this.d;
            if (searchResultParam4 != null) {
                keyword2 = searchResultParam4.getKeyword();
            } else {
                keyword2 = null;
            }
            SearchResultParam searchResultParam5 = this.c;
            if (searchResultParam5 != null) {
                keyword3 = searchResultParam5.getKeyword();
            }
            Intrinsics.areEqual(keyword2, keyword3);
        }
        this.d = this.c;
        SearchResultStatistics.INSTANCE.sendSearchResultShow("live", zV());
        MusicPlayHelper musicPlayHelper2 = this.W;
        if (musicPlayHelper2 != null && musicPlayHelper2.jl1() && (musicPlayHelper = this.W) != null) {
            musicPlayHelper.sl1();
        }
        SearchResultParam searchResultParam6 = this.c;
        if (searchResultParam6 != null) {
            searchResultParam6.setFilterOption(filterOption);
        }
        if (filterOption != null) {
            C900120ZCt.LIZ.getClass();
        }
        this.U = System.currentTimeMillis();
    }

    public final void dW(boolean z, boolean z2) {
        View view;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        TabFeedModel tabFeedModelAl1;
        if (!isDetached() && isAdded() && !isDestroyed()) {
            this.f9504Y = z;
            C1166570gM0 c1166570gM0 = null;
            str = null;
            str = null;
            String str = null;
            if (z) {
                MV().setVisibility(0);
                if (z2) {
                    C900040ZCl c900040ZCl = (C900040ZCl) this.z.getValue();
                    c900040ZCl.LIZJ.setBoxViewBackground(c900040ZCl.LIZLLL);
                } else {
                    ((C900040ZCl) this.z.getValue()).LIZJ.setBoxViewBackground(null);
                }
            } else {
                MV().setVisibility(8);
            }
            if (this.f9503X == null && (view = getView()) != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.w9s)) != null) {
                FragmentActivity activity = getActivity();
                if (activity != null) {
                    FragmentActivity activity2 = getActivity();
                    if ((activity2 instanceof FragmentActivity) && activity2 != null && (tabFeedModelAl1 = C1163990gHq.LIZ(activity2).al1(GV())) != null) {
                        str = tabFeedModelAl1.tabType;
                    }
                    c1166570gM0 = new C1166570gM0(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, this, activity, str);
                }
                this.f9503X = c1166570gM0;
            }
            C1894850zIe c1894850zIe = SearchRefactorGoldHelper.LIZ;
            SearchRefactorGoldHelper.LJII(!z, this.f9503X, this.c);
        }
    }

    public final void fW(boolean z, boolean z2) throws JSONException {
        SearchResultParam searchResultParam;
        SearchResultParam searchResultParam2;
        String first;
        String second;
        Pair<String, String> pair;
        if (isViewValid() && getUserVisibleHint()) {
            if (this.Q) {
                SearchResultShowEvent searchResultShowEventLJIILIIL = C1182980gmT.LIZ.LJIILIIL(this.p);
                if (searchResultShowEventLJIILIIL != null) {
                    searchResultShowEventLJIILIIL.LJII(this.b1);
                    C900850ZFo.LIZIZ(searchResultShowEventLJIILIIL, getPageIndex(), "live");
                    C900850ZFo.LIZ(searchResultShowEventLJIILIIL, this.c);
                    searchResultShowEventLJIILIIL.LJLJI = C1183200gmp.LIZ;
                }
                FilterOption filterOption = null;
                if (C1176270gbe.LIZJ) {
                    SearchResultParam searchResultParam3 = this.c;
                    if (searchResultParam3 != null && !searchResultParam3.isDirectJump()) {
                        Pair<String, String> pair2 = OV().j;
                        if (pair2 != null) {
                            first = pair2.getFirst();
                        } else {
                            first = null;
                        }
                        if (!Intrinsics.areEqual(first, C1176270gbe.LJIILL) || (pair = OV().j) == null || (second = pair.getSecond()) == null) {
                            second = "click_more_general_list";
                        }
                        this.h = second;
                        SearchResultParam searchResultParam4 = this.c;
                        if (searchResultParam4 != null) {
                            searchResultParam4.setEnterMethod(second);
                        }
                    }
                } else if (C1176270gbe.LJIIJ && C1176270gbe.LJIIL != getPageIndex() && (searchResultParam = this.c) != null && !searchResultParam.isDirectJump()) {
                    this.h = "switch_tab";
                    SearchResultParam searchResultParam5 = this.c;
                    if (searchResultParam5 != null) {
                        searchResultParam5.setEnterMethod("switch_tab");
                    }
                }
                if (z2 && (searchResultParam2 = this.c) != null) {
                    filterOption = searchResultParam2.getFilterOption();
                }
                aW(z ? 1 : 0, filterOption);
                this.Q = false;
                int i = this.f;
                if (i != C1165780gKj.LIZIZ) {
                    C1170860gSv.LIZJ(i);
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
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ui.fee1.sea178", "mrefdfov1", "org/json/JSONException", ProfileManager.VERSION);
                }
                MobClick mobClickObtain = MobClick.obtain();
                mobClickObtain.setEventName("search");
                mobClickObtain.setLabelName("live");
                mobClickObtain.setJsonObject(jSONObject);
                MobClickHelper.onEvent(mobClickObtain);
            }
        }
        View view = getView();
        if (view != null) {
            TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0ZCq
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C1176270gbe.LJIIJ = true;
                }
            });
        }
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        if (C899050Z8q.LIZ) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3008, viewGroup, false);
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3007, viewGroup, false);
    }

    @Override // X.InterfaceC1179700ghB
    public final void Cl(GuideSearchWord guideSearchWord, GuideSearchWordsExtra guideSearchWordsExtra, FilterOption filterOption) {
        String strLIZJ;
        FragmentActivity fragmentActivity;
        Intrinsics.checkNotNullParameter(guideSearchWord, "guideSearchWord");
        SearchResultParam searchResultParam = this.c;
        if (searchResultParam == null) {
            return;
        }
        SearchResultSessionFinishMobEvent.LJJIFFI.logSearchSessionFinish(searchResultParam, null, this);
        SearchResultSessionFinishMobEvent.LJJII = new Date().getTime();
        SearchResultParam searchResultParam2 = this.c;
        Intrinsics.checkNotNull(searchResultParam2);
        String guideSearchBaseWord = searchResultParam2.getGuideSearchBaseWord();
        if (Intrinsics.areEqual(this.h, "switch_tab") && this.L0) {
            C900890ZFs value = ((C900880ZFr) this.D.getValue()).c.getValue();
            Intrinsics.checkNotNull(value);
            guideSearchBaseWord = value.LIZ;
            SearchResultParam searchResultParam3 = this.c;
            Intrinsics.checkNotNull(searchResultParam3);
            searchResultParam3.setGuideSearchBaseWord(guideSearchBaseWord);
        }
        FilterOption value2 = ((C900880ZFr) this.D.getValue()).b.getValue();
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
        if (this.L0) {
            C900880ZFr.Yk1((C900880ZFr) this.D.getValue(), strLIZJ, 6);
        }
        SearchHistory searchHistory = new SearchHistory(strLIZJ, 0);
        searchHistory.LJIJJLI("guide_search");
        SearchHistoryManager.LJI(ProfileManager.VERSION).LJI(searchHistory);
        SearchResultParam searchResultParam5 = new SearchResultParam();
        searchResultParam5.setKeyword(strLIZJ);
        searchResultParam5.setNeedCorrect(this.f9484m);
        searchResultParam5.setEnterMethod("guide_search");
        searchResultParam5.setGuideSearchBaseWord(strLIZ);
        searchResultParam5.setSearchFrom("guide_search");
        SearchResultParam searchResultParam6 = this.c;
        Intrinsics.checkNotNull(searchResultParam6);
        Intrinsics.checkNotNull(searchResultParam5);
        C900160ZCx.LIZLLL(guideSearchWordsExtra, searchResultParam6, searchResultParam5);
        C900880ZFr c900880ZFr = (C900880ZFr) this.D.getValue();
        c900880ZFr.getClass();
        c900880ZFr.d.setValue(searchResultParam5);
        Intrinsics.checkNotNull(guideSearchBaseWord);
        String strLIZIZ = C900160ZCx.LIZIZ(guideSearchWord, guideSearchWordsExtra, guideSearchBaseWord);
        if (strLIZIZ != null) {
            C900880ZFr.Yk1((C900880ZFr) this.D.getValue(), strLIZIZ, 6);
        }
        if (value2 != null) {
            searchResultParam5.setFilterOption(value2);
        }
        searchResultParam5.setIndex(getPageIndex());
        if (C0Z8Z.LIZ()) {
            ISearchKeywordContract$IKeywordPresenter iSearchKeywordContract$IKeywordPresenterAV = AV();
            String keyword = searchResultParam5.getKeyword();
            Intrinsics.checkNotNullExpressionValue(keyword, "getKeyword(...)");
            iSearchKeywordContract$IKeywordPresenterAV.LIZ(new C899580ZAr(keyword, null, null, 6));
        } else {
            ISearchKeywordContract$IKeywordPresenter iSearchKeywordContract$IKeywordPresenterAV2 = AV();
            String guideSearchBaseWord3 = searchResultParam5.getGuideSearchBaseWord();
            Intrinsics.checkNotNullExpressionValue(guideSearchBaseWord3, "getGuideSearchBaseWord(...)");
            String keyword2 = searchResultParam5.getKeyword();
            Intrinsics.checkNotNullExpressionValue(keyword2, "getKeyword(...)");
            iSearchKeywordContract$IKeywordPresenterAV2.LIZ(new C899580ZAr(guideSearchBaseWord3, null, keyword2, 2));
        }
        Context context = getContext();
        if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null) {
            C0Z1B.LIZIZ(fragmentActivity, new ALambdaS494S0200000_21(guideSearchWord, fragmentActivity, 27));
        }
        C1182980gmT.LIZ.getClass();
        C1182980gmT.LJIIJJI(2, null, null, 0L);
        uu(searchResultParam5, value2);
    }
}
