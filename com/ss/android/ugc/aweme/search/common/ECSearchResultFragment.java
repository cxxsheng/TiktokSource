package com.ss.android.ugc.aweme.search.common;

import X.C017R;
import X.C0K2D;
import X.C0UVT;
import X.C0YNF;
import X.C0Z05;
import X.C0Z7W;
import X.C0Z84;
import X.C0Z8X;
import X.C0ZJZ;
import X.C1019440cWh;
import X.C1162670gFi;
import X.C1166130gLI;
import X.C1168720gPT;
import X.C1169070gQ2;
import X.C1170940gT3;
import X.C1171070gTG;
import X.C1171180gTR;
import X.C1171190gTS;
import X.C1171290gTc;
import X.C1175110gZm;
import X.C1175500gaP;
import X.C1179360ggd;
import X.C1182040gkx;
import X.C1182080gl1;
import X.C1182090gl2;
import X.C1182120gl5;
import X.C1182260glJ;
import X.C1182480glf;
import X.C1182520glj;
import X.C1182720gm3;
import X.C1182800gmB;
import X.C1183500gnJ;
import X.C1184560gp1;
import X.C1196170h7k;
import X.C1211470hWQ;
import X.C1213540hZl;
import X.C1339440kqp;
import X.C2052007u7;
import X.C208100kO;
import X.C229700ns;
import X.C231100o6;
import X.C319900CZd;
import X.C333201Ax;
import X.C537801wT;
import X.C614260NwL;
import X.C771002sz;
import X.C777380UUr;
import X.C877770YOu;
import X.C878750YSo;
import X.C879680YWd;
import X.C879860YWv;
import X.C889920Yot;
import X.C890440Ypj;
import X.C890840YqN;
import X.C891830Yry;
import X.C898760Z7n;
import X.C900760ZFf;
import X.C901830ZJi;
import X.C901840ZJj;
import X.C901890ZJo;
import X.C901920ZJr;
import X.InterfaceC1171210gTU;
import X.InterfaceC1174790gZG;
import X.InterfaceC1175140gZp;
import X.InterfaceC1175240gZz;
import X.InterfaceC1178390gf4;
import X.InterfaceC1181750gkU;
import X.InterfaceC1181990gks;
import X.InterfaceC1182810gmC;
import X.InterfaceC1183520gnL;
import X.InterfaceC1212070hXO;
import X.InterfaceC2295641Emd;
import X.InterfaceC881890Ybw;
import Y.ACallableS121S0200000_26;
import Y.ACallableS413S0100000_26;
import Y.ASListenerS16S0100000_26;
import android.content.Context;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.bcm.api.BcmSDK;
import com.bytedance.android.bcm.api.model.BcmParams;
import com.bytedance.android.btm.api.BtmPageInstance;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.btm.api.viewpager.BtmViewPagerUtils;
import com.bytedance.android.livesdk.chatroom.replay_api.utils.VSScopeUtil;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.common.jato.gfx.DoFrameController;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Logger;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.bytedance.ies.xbridge.event.Event;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.google.android.material.appbar.AppBarLayout;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.anniex.ICommodityAnniexService;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.discover.commodity.api.AladdinStruct;
import com.ss.android.ugc.aweme.discover.commodity.api.KiwiStruct;
import com.ss.android.ugc.aweme.discover.commodity.api.MarketingComponent;
import com.ss.android.ugc.aweme.discover.commodity.api.SearchCommodityAggregateResponse;
import com.ss.android.ugc.aweme.discover.commodity.api.v3.BannerData;
import com.ss.android.ugc.aweme.discover.commodity.api.v3.BasicInfo;
import com.ss.android.ugc.aweme.discover.commodity.api.v3.BizData;
import com.ss.android.ugc.aweme.discover.commodity.api.v3.CardConfig;
import com.ss.android.ugc.aweme.discover.commodity.api.v3.ECSearchCommodityResponse;
import com.ss.android.ugc.aweme.discover.commodity.api.v3.FeedLayer;
import com.ss.android.ugc.aweme.discover.commodity.api.v3.FeedSection;
import com.ss.android.ugc.aweme.discover.commodity.api.v3.LoadMoreConfig;
import com.ss.android.ugc.aweme.discover.commodity.api.v3.OuterCardLayer;
import com.ss.android.ugc.aweme.discover.commodity.api.v3.PageData;
import com.ss.android.ugc.aweme.discover.commodity.api.v3.ResultSectionConfig;
import com.ss.android.ugc.aweme.discover.commodity.api.v3.SearchMarketingInfo;
import com.ss.android.ugc.aweme.discover.commodity.api.v3.SuspensionLayer;
import com.ss.android.ugc.aweme.discover.commodity.helper.IMonitorDependency;
import com.ss.android.ugc.aweme.discover.commodity.helper.SearchDataDiffViewModel;
import com.ss.android.ugc.aweme.discover.commodity.marketing.MarketingLynxServiceImpl;
import com.ss.android.ugc.aweme.discover.commodity.marketing.MarketingRitServiceImpl;
import com.ss.android.ugc.aweme.discover.commodity.marketing.service.MarketingLynxService;
import com.ss.android.ugc.aweme.discover.commodity.marketing.service.MarketingRitService;
import com.ss.android.ugc.aweme.discover.commodity.optimize.ECSearchTaskOptStrategy;
import com.ss.android.ugc.aweme.discover.commodity.pitaya.PitayaHelper;
import com.ss.android.ugc.aweme.discover.commodity.pitaya.model.InsertStatus;
import com.ss.android.ugc.aweme.discover.mixfeed.DynamicPatch;
import com.ss.android.ugc.aweme.discover.model.Commodity;
import com.ss.android.ugc.aweme.discover.model.Coupon;
import com.ss.android.ugc.aweme.discover.model.InsertRecommendSearchCardEvent;
import com.ss.android.ugc.aweme.discover.model.PriceAreaInfo;
import com.ss.android.ugc.aweme.discover.model.ProductRecommendInfo;
import com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity;
import com.ss.android.ugc.aweme.discover.model.SearchShopNewArrival;
import com.ss.android.ugc.aweme.discover.model.ShopInfo;
import com.ss.android.ugc.aweme.discover.model.ShoppingCart;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.GlobalDoodleConfig;
import com.ss.android.ugc.aweme.discover.model.pushtimecard.PushTimeLynxFeedOutData;
import com.ss.android.ugc.aweme.discover.utils.actionrecord.SearchActionRecordManager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.framework.ITabFeed;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.framework.tab.TabFeedModel;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.lego.lazy.LazyFragmentPagerAdapter;
import com.ss.android.ugc.aweme.legou.biz.api.search.ILegouSearchBizService;
import com.ss.android.ugc.aweme.search.api.business.commodity.ICommodityBusinessService;
import com.ss.android.ugc.aweme.search.common.ECSearchResultFragment;
import com.ss.android.ugc.aweme.search.common.activity.ECSearchActivity;
import com.ss.android.ugc.aweme.search.common.base.ECSearchBaseFragment;
import com.ss.android.ugc.aweme.search.common.bean.ECSearchParam;
import com.ss.android.ugc.aweme.search.common.kiwifruit.CommodityKiwiFruitHandler;
import com.ss.android.ugc.aweme.search.common.kiwifruit.KiwiFruitHandlerKt;
import com.ss.android.ugc.aweme.search.common.list.ESCommonList;
import com.ss.android.ugc.aweme.search.common.list.ESCommonListAdapter;
import com.ss.android.ugc.aweme.search.common.result.ECSearchResultGroupModule;
import com.ss.android.ugc.aweme.search.common.result.ECSearchResultListModule;
import com.ss.android.ugc.aweme.search.common.result.ECSearchResultListPresenter;
import com.ss.android.ugc.aweme.search.common.result.RefreshTrigger;
import com.ss.android.ugc.aweme.search.common.result.optimize.ECGsonParseOptStrategy;
import com.ss.android.ugc.aweme.search.common.result.optimize.ECLongTimeOptStrategy;
import com.ss.android.ugc.aweme.search.common.result.optimize.ECSearchDoFrameOptStrategy;
import com.ss.android.ugc.aweme.search.common.result.recycler.ECScrollViewController;
import com.ss.android.ugc.aweme.search.common.result.ribbon.ECSearchResultRibbonModule;
import com.ss.android.ugc.aweme.search.common.utils.ECSearchJatoTool;
import com.ss.android.ugc.aweme.search.dynamic.core.DynamicDocument;
import com.ss.android.ugc.aweme.search.ecommerce.api.ECSearchFragmentAddressService;
import com.ss.android.ugc.aweme.search.ecommerce.api.srp.ECSearchBizScene;
import com.ss.android.ugc.aweme.search.mob.ECSearchResultSessionFinishMobEvent;
import com.ss.android.ugc.aweme.search.model.SearchConfig;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.aweme.search.monitor.SearchFluencyMonitor;
import com.ss.android.ugc.aweme.search.performance.doframe.DoFrameBalancer;
import com.ss.android.ugc.aweme.search.smart.api.IFeatureCenter;
import com.ss.android.ugc.aweme.settings.SearchTabIndexRollbackSwitchSettings;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.FpsMonitorFactory;
import com.ss.android.ugc.aweme.utils.RealFpsMonitor;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import java.lang.reflect.Type;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import kotlin.jvm.internal.AFLambdaS384S0000000_26;
import kotlin.jvm.internal.ALambdaS344S0300000_26;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes20.dex */
public class ECSearchResultFragment extends ECSearchBaseFragment<C1182720gm3> implements InterfaceC1175140gZp, LazyFragmentPagerAdapter.Laziable, ITabFeed {
    public C1196170h7k A;
    public C901840ZJj B;
    public long C;
    public long D;
    public boolean E;
    public C0Z7W F;
    public final Map<String, MarketingLynxService> G;
    public SearchActionRecordManager H;
    public final QLiveData<Boolean> I;

    /* renamed from: J, reason: collision with root package name */
    public ECSearchResultGroupModule f12036J;
    public final C1182080gl1 K;
    public final CommodityKiwiFruitHandler L;
    public boolean M;
    public boolean N;

    /* renamed from: O, reason: collision with root package name */
    public final C901890ZJo f12037O;
    public final C1182260glJ P;
    public final C891830Yry Q;
    public final C1179360ggd R;
    public final C901920ZJr S;
    public final String j;
    public int k;
    public final String l;

    /* renamed from: m, reason: collision with root package name */
    public final String f12038m;
    public final String n;
    public final int o;
    public final ECSearchBizScene p;
    public final C1175500gaP q;
    public final int r;
    public final C2052007u7 s;

    /* renamed from: t, reason: collision with root package name */
    public String f12039t;
    public final C614260NwL u;
    public ECSearchParam v;
    public boolean w;
    public boolean x;
    public final Lazy y;
    public ECSearchResultListPresenter z;

    public Integer CV() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.framework.ITabFeed
    public final TabFeedModel Ig() {
        return null;
    }

    public String JV() {
        return null;
    }

    public void d3() {
        this.x = true;
    }

    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/search/common/ECSearchResultFragment";
    }

    public String getSceneSimpleName() {
        return "ECSearchResultFragment";
    }

    @Override // com.ss.android.ugc.aweme.framework.ITabFeed
    public final boolean mD() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.framework.ITabFeed
    public final void n() {
    }

    public int xV() {
        return R.drawable.__res_0x7f081b80;
    }

    public String BV() {
        return this.f12038m;
    }

    public int EV() {
        return this.r;
    }

    @Override // X.InterfaceC1175140gZp
    public final boolean GL() {
        return this.x;
    }

    public ECSearchBizScene HV() {
        return this.p;
    }

    @Override // X.InterfaceC1175140gZp
    public final InterfaceC1171210gTU Ml() {
        return this.Q;
    }

    public int getPageIndex() {
        return this.k;
    }

    public String getTabType() {
        return this.l;
    }

    public int getTheme() {
        return this.o;
    }

    public String o2() {
        return this.n;
    }

    @Override // X.InterfaceC1175140gZp
    public final String sN() {
        return this.j;
    }

    public C1175500gaP wV() {
        return this.q;
    }

    public final ECSearchParam AV() {
        ECSearchParam eCSearchParam = this.v;
        if (eCSearchParam != null) {
            return eCSearchParam;
        }
        Intrinsics.throwUninitializedPropertyAccessException("ecSearchParam");
        return null;
    }

    public final C1182040gkx FV() {
        return (C1182040gkx) this.y.getValue();
    }

    public final InterfaceC1175240gZz zV() {
        InterfaceC1181990gks interfaceC1181990gksIV = IV();
        if (interfaceC1181990gksIV != null) {
            return interfaceC1181990gksIV.LJII();
        }
        return null;
    }

    public final InterfaceC1181990gks IV() {
        FragmentActivity fragmentActivity;
        C1168720gPT c1168720gPT;
        Context context = getContext();
        if (!(context instanceof FragmentActivity) || (fragmentActivity = (FragmentActivity) context) == null || (c1168720gPT = (C1168720gPT) ViewModelProviders.of(fragmentActivity).get(C1168720gPT.class)) == null) {
            return null;
        }
        return c1168720gPT.a;
    }

    public final boolean KV() {
        InterfaceC1181750gkU interfaceC1181750gkU;
        SearchDataDiffViewModel searchDataDiffViewModelLIZ = C1171190gTS.LIZ(this);
        if (searchDataDiffViewModelLIZ == null || (interfaceC1181750gkU = searchDataDiffViewModelLIZ.a) == null || !interfaceC1181750gkU.LJ()) {
            return false;
        }
        return true;
    }

    public void NV() {
        if (C333201Ax.LIZ()) {
            SearchTabIndexRollbackSwitchSettings.LIZ.getClass();
            if (SearchTabIndexRollbackSwitchSettings.LIZJ()) {
                ICommodityBusinessService.LIZ.getClass();
                ICommodityBusinessService iCommodityBusinessServiceLIZ = C877770YOu.LIZ();
                if (iCommodityBusinessServiceLIZ != null) {
                    iCommodityBusinessServiceLIZ.LJJIFFI();
                }
            }
        }
    }

    public void OV() {
        if (C333201Ax.LIZ()) {
            SearchTabIndexRollbackSwitchSettings searchTabIndexRollbackSwitchSettings = SearchTabIndexRollbackSwitchSettings.LIZ;
            searchTabIndexRollbackSwitchSettings.getClass();
            if (SearchTabIndexRollbackSwitchSettings.LIZJ()) {
                searchTabIndexRollbackSwitchSettings.getClass();
                if (SearchTabIndexRollbackSwitchSettings.LIZ().getWhenSwitchTabCanRelease()) {
                    ICommodityBusinessService.LIZ.getClass();
                    ICommodityBusinessService iCommodityBusinessServiceLIZ = C877770YOu.LIZ();
                    if (iCommodityBusinessServiceLIZ != null) {
                        iCommodityBusinessServiceLIZ.LJJIFFI();
                    }
                }
            }
        }
    }

    public final Map<String, Object> GV() {
        String searchFrom;
        String keyword;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String enterFrom = AV().getEnterFrom();
        String str = "";
        if (enterFrom == null) {
            enterFrom = "";
        }
        linkedHashMap.put("enter_from", enterFrom);
        String enterFromSecond = AV().getEnterFromSecond();
        if (enterFromSecond == null) {
            enterFromSecond = "";
        }
        linkedHashMap.put("enter_from_second", enterFromSecond);
        SearchResultParam searchResultParam = AV().getSearchResultParam();
        if (searchResultParam == null || (searchFrom = searchResultParam.getSearchFrom()) == null) {
            searchFrom = "";
        }
        linkedHashMap.put("search_source", searchFrom);
        SearchResultParam searchResultParam2 = AV().getSearchResultParam();
        if (searchResultParam2 == null || (keyword = searchResultParam2.getKeyword()) == null) {
            keyword = "";
        }
        linkedHashMap.put("key_word", keyword);
        String searchChannel = AV().getSearchChannel();
        if (searchChannel != null) {
            str = searchChannel;
        }
        linkedHashMap.put("search_channel", str);
        return linkedHashMap;
    }

    @Override // com.ss.android.ugc.aweme.search.common.base.ECSearchBaseFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        if (Intrinsics.areEqual(getTabType(), "goods")) {
            InsertStatus insertStatus = C901830ZJi.LIZ;
            if (C0UVT.LIZIZ()) {
                PitayaHelper.LIZIZ("aweme_ecom_search_interact_rec");
            }
            C901830ZJi.LIZLLL = null;
            PitayaHelper.LIZIZ("ecom_search_photo_search");
            if (C0ZJZ.LIZ()) {
                C1182090gl2.LIZJ(this);
            }
            C1171070gTG.LIZLLL(this);
        }
        Iterator it = ((LinkedHashMap) this.G).entrySet().iterator();
        while (it.hasNext()) {
            MarketingLynxService marketingLynxService = (MarketingLynxService) ((Map.Entry) it.next()).getValue();
            if (marketingLynxService != null) {
                marketingLynxService.release();
            }
        }
        ((LinkedHashMap) this.G).clear();
        SearchActionRecordManager searchActionRecordManager = this.H;
        if (searchActionRecordManager != null) {
            searchActionRecordManager.LIZLLL();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onPause() throws NoSuchMethodException, SecurityException {
        InterfaceC1175240gZz interfaceC1175240gZzLJII;
        RecyclerView recyclerView;
        this.M = false;
        super.onPause();
        TabFeedModel tabFeedModelNc = null;
        if (Intrinsics.areEqual(getTabType(), "goods")) {
            C901830ZJi.LIZLLL = null;
            ECSearchResultListPresenter eCSearchResultListPresenter = this.z;
            if (eCSearchResultListPresenter != null && (recyclerView = eCSearchResultListPresenter.b) != null) {
                RecyclerView.OnScrollListener onScrollListener = (RecyclerView.OnScrollListener) eCSearchResultListPresenter.P1.getValue();
                onScrollListener.getClass();
                recyclerView.removeOnScrollListener(onScrollListener);
            }
        }
        if (this.w) {
            InterfaceC1181990gks interfaceC1181990gksIV = IV();
            if (interfaceC1181990gksIV != null && (interfaceC1175240gZzLJII = interfaceC1181990gksIV.LJII()) != null) {
                tabFeedModelNc = interfaceC1175240gZzLJII.Nc(getPageIndex());
            }
            ECSearchResultSessionFinishMobEvent.LJJIFFI.LJLJL(AV(), tabFeedModelNc);
            ECSearchResultSessionFinishMobEvent.LJJII = System.currentTimeMillis();
        }
        C614260NwL c614260NwL = this.u;
        if (c614260NwL != null) {
            c614260NwL.LJIILJJIL(false);
        }
    }

    /* JADX WARN: Type inference failed for: r0v20, types: [X.0ZJo] */
    /* JADX WARN: Type inference failed for: r0v22, types: [X.0Yry] */
    /* JADX WARN: Type inference failed for: r0v24, types: [X.0ZJr] */
    public ECSearchResultFragment() {
        super(Reflection.getOrCreateKotlinClass(C1182720gm3.class));
        this.j = "ecom_search.event_srp";
        this.l = "goods";
        this.f12038m = "ecommerce_synthesis";
        this.n = "ecommerce";
        this.o = 1;
        this.p = ECSearchBizScene.EC_SEARCH;
        this.q = new C1175500gaP(true, false, true);
        this.r = R.color.__res_0x7f061838;
        this.s = new C2052007u7(hashCode());
        this.u = new C614260NwL();
        this.x = true;
        this.y = FragmentViewModelLazyKt.createViewModelLazy(this, Reflection.getOrCreateKotlinClass(C1182040gkx.class), new ALambdaS857S0100000_26(new ALambdaS857S0100000_26((Fragment) this, 788), 789), new ALambdaS857S0100000_26(this, 787));
        this.E = true;
        this.G = new LinkedHashMap();
        this.I = new QLiveData<>();
        C1182080gl1 c1182080gl1 = new C1182080gl1(this);
        this.K = c1182080gl1;
        this.L = KiwiFruitHandlerKt.LIZLLL(c1182080gl1);
        this.f12037O = new InterfaceC1183520gnL() { // from class: X.0ZJo
            @Override // X.InterfaceC1183520gnL
            public final void Km(JSONObject params) {
                Map<String, ? extends Object> mapEmptyMap;
                Intrinsics.checkNotNullParameter(params, "params");
                long jOptLong = params.optLong("doc_id", 0L);
                C901840ZJj c901840ZJj = this.a.B;
                Integer numValueOf = null;
                if (c901840ZJj != null) {
                    numValueOf = Integer.valueOf(c901840ZJj.dl1(String.valueOf(jOptLong)));
                }
                int iLIZ = C901830ZJi.LIZ(params.optInt("index", -1), numValueOf);
                C901840ZJj c901840ZJj2 = this.a.B;
                if (c901840ZJj2 != null) {
                    Object objOpt = params.opt("client_alg_data");
                    if (!(objOpt instanceof Map) || (mapEmptyMap = (Map) objOpt) == null) {
                        mapEmptyMap = MapsKt__MapsKt.emptyMap();
                    }
                    c901840ZJj2.al1(mapEmptyMap, Long.valueOf(jOptLong), params.optString("product_id", ""), iLIZ, params.optBoolean("is_lynx_ad", false));
                }
            }

            @Override // X.InterfaceC1183520gnL
            public final void qc(JSONObject params) {
                int size;
                Map<String, ? extends Object> mapEmptyMap;
                ESCommonListAdapter eSCommonListAdapter;
                SearchAggregateCommodity searchAggregateCommodityLJFF;
                Intrinsics.checkNotNullParameter(params, "params");
                long jOptLong = params.optLong("doc_id", 0L);
                C1182040gkx c1182040gkxFV = this.a.FV();
                List<SearchAggregateCommodity> items = c1182040gkxFV.getItems();
                if (items != null) {
                    size = items.size();
                } else {
                    size = 0;
                }
                int iOptInt = 0;
                while (true) {
                    if (iOptInt < size) {
                        ESCommonList eSCommonList = c1182040gkxFV.h;
                        if (eSCommonList != null && (eSCommonListAdapter = eSCommonList.b) != null && (searchAggregateCommodityLJFF = eSCommonListAdapter.LJFF(iOptInt)) != null && searchAggregateCommodityLJFF.getDocId() == jOptLong) {
                            if (iOptInt == -1) {
                                break;
                            }
                        } else {
                            iOptInt++;
                        }
                    } else {
                        break;
                    }
                }
                iOptInt = params.optInt("index", -1);
                C901840ZJj c901840ZJj = this.a.B;
                if (c901840ZJj != null) {
                    Long lValueOf = Long.valueOf(jOptLong);
                    Object objOpt = params.opt("client_alg_data");
                    if (!(objOpt instanceof Map) || (mapEmptyMap = (Map) objOpt) == null) {
                        mapEmptyMap = MapsKt__MapsKt.emptyMap();
                    }
                    c901840ZJj.fl1(lValueOf, mapEmptyMap, iOptInt, params.optString("show_format", ""), params.optString("trigger_source", ""), params.optString("button_type", ""), Integer.valueOf(params.optInt("doc_type", 0)), params.optString("product_id", ""), params.optString("cover_image_url", ""));
                }
            }
        };
        this.P = new C1182260glJ(this);
        this.Q = new InterfaceC1171210gTU() { // from class: X.0Yry
            @Override // X.InterfaceC1171210gTU
            public final LogPbBean LIZ() {
                if (!this.LIZ.isAdded()) {
                    return null;
                }
                return this.LIZ.FV().j;
            }

            @Override // X.InterfaceC1171210gTU
            public final String LIZIZ() {
                if (!this.LIZ.isAdded()) {
                    return null;
                }
                return this.LIZ.FV().al1();
            }

            @Override // X.InterfaceC1171210gTU
            public final Integer LIZJ() {
                C890440Ypj c890440YpjLIZ = C879680YWd.LIZ(this.LIZ);
                if (c890440YpjLIZ != null) {
                    return Integer.valueOf(c890440YpjLIZ.i);
                }
                return null;
            }

            @Override // X.InterfaceC1171210gTU
            public final Integer LIZLLL() {
                int iIntValue;
                StaggeredGridLayoutManager staggeredGridLayoutManager;
                RecyclerView recyclerView;
                RecyclerView.LayoutManager layoutManager = null;
                if (!this.LIZ.isAdded()) {
                    return null;
                }
                int[] iArr = new int[2];
                ECSearchResultListPresenter eCSearchResultListPresenter = this.LIZ.z;
                if (eCSearchResultListPresenter != null && (recyclerView = eCSearchResultListPresenter.b) != null) {
                    layoutManager = recyclerView.getLayoutManager();
                }
                if ((layoutManager instanceof StaggeredGridLayoutManager) && (staggeredGridLayoutManager = (StaggeredGridLayoutManager) layoutManager) != null) {
                    staggeredGridLayoutManager.findLastVisibleItemPositions(iArr);
                }
                Integer numMaxOrNull = ArraysKt___ArraysKt.maxOrNull(iArr);
                if (numMaxOrNull != null) {
                    iIntValue = numMaxOrNull.intValue();
                } else {
                    iIntValue = -1;
                }
                return Integer.valueOf(iIntValue);
            }
        };
        this.R = new C1179360ggd(this);
        this.S = new InterfaceC1212070hXO() { // from class: X.0ZJr
            @Override // X.InterfaceC1212070hXO
            public final String getCurrentTab() {
                return this.a.getTabType();
            }

            @Override // X.InterfaceC1212070hXO
            public final boolean k() {
                C1182040gkx c1182040gkxFV = this.a.FV();
                if (c1182040gkxFV != null) {
                    return c1182040gkxFV.bl1();
                }
                return false;
            }

            @Override // X.InterfaceC1212070hXO
            public final int ap() {
                AppBarLayout appBarLayout;
                ECSearchResultListPresenter eCSearchResultListPresenter = this.a.z;
                if (eCSearchResultListPresenter != null) {
                    appBarLayout = eCSearchResultListPresenter.F;
                } else {
                    appBarLayout = null;
                }
                if (appBarLayout != null) {
                    Rect rect = new Rect();
                    if (appBarLayout.getLocalVisibleRect(rect)) {
                        return rect.height();
                    }
                }
                return 0;
            }

            @Override // X.InterfaceC1212070hXO
            public final boolean sK() {
                ECSearchResultListPresenter eCSearchResultListPresenter;
                if (!this.a.isAdded() || (eCSearchResultListPresenter = this.a.z) == null) {
                    return false;
                }
                return eCSearchResultListPresenter.u1;
            }

            /* JADX WARN: Removed duplicated region for block: B:30:0x003f A[EXC_TOP_SPLITTER, SYNTHETIC] */
            @Override // X.InterfaceC1212070hXO
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final boolean ng() {
                /*
                    r6 = this;
                    com.ss.android.ugc.aweme.search.common.ECSearchResultFragment r0 = r6.a
                    boolean r0 = r0.isAdded()
                    r5 = 0
                    if (r0 != 0) goto La
                    return r5
                La:
                    com.ss.android.ugc.aweme.search.common.ECSearchResultFragment r4 = r6.a
                    com.ss.android.ugc.aweme.search.common.result.ECSearchResultListPresenter r0 = r4.z
                    if (r0 == 0) goto L3c
                    com.google.android.material.appbar.AppBarLayout r3 = r0.F
                    if (r3 == 0) goto L3c
                    X.0gkx r0 = r4.FV()
                    boolean r0 = r0.bl1()
                    if (r0 != 0) goto L3f
                    X.0gkx r0 = r4.FV()
                    com.ss.android.ugc.aweme.discover.commodity.api.SearchCommodityAggregateResponse r0 = r0.q
                    r2 = 0
                    if (r0 == 0) goto L3d
                    com.ss.android.ugc.aweme.discover.model.GuideSearchWordsV2 r1 = r0.getGuideSearchWordsV2()
                L2b:
                    X.0gkx r0 = r4.FV()
                    com.ss.android.ugc.aweme.discover.commodity.api.SearchCommodityAggregateResponse r0 = r0.q
                    if (r0 == 0) goto L37
                    com.ss.android.ugc.aweme.discover.model.QueryCorrectInfo r2 = r0.getQueryCorrectInfo()
                L37:
                    if (r1 != 0) goto L3f
                    if (r2 != 0) goto L3f
                L3b:
                    r5 = 1
                L3c:
                    return r5
                L3d:
                    r1 = r2
                    goto L2b
                L3f:
                    float r0 = r3.getY()     // Catch: java.lang.Exception -> L5c
                    float r0 = java.lang.Math.abs(r0)     // Catch: java.lang.Exception -> L5c
                    int r0 = (int) r0     // Catch: java.lang.Exception -> L5c
                    if (r0 == 0) goto L3c
                    float r0 = r3.getY()     // Catch: java.lang.Exception -> L5c
                    float r1 = java.lang.Math.abs(r0)     // Catch: java.lang.Exception -> L5c
                    int r0 = r3.getTotalScrollRange()     // Catch: java.lang.Exception -> L5c
                    float r0 = (float) r0     // Catch: java.lang.Exception -> L5c
                    int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
                    if (r0 < 0) goto L3c
                    goto L3b
                L5c:
                    r4 = move-exception
                    java.lang.String r3 = "c.s.a.u.aw.sea.com.ecs11"
                    java.lang.String r2 = "iscol10"
                    java.lang.String r1 = "java/lang/Exception"
                    java.lang.String r0 = "1"
                    com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
                    return r5
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C901920ZJr.ng():boolean");
            }
        };
    }

    public void RV() {
        Object searchResultShowEventListener$default;
        InterfaceC1181990gks interfaceC1181990gksIV = IV();
        if (interfaceC1181990gksIV != null) {
            interfaceC1181990gksIV.LJJ(true);
        }
        if (this.c && getUserVisibleHint() && this.x) {
            this.x = false;
            C1182800gmB c1182800gmBLJII = C1182480glf.LIZ.LJII(this.s);
            if (c1182800gmBLJII != null) {
                String tabType = getTabType();
                if (tabType == null) {
                    tabType = "";
                }
                C1171290gTc.LIZIZ(c1182800gmBLJII, tabType);
                C1171290gTc.LIZ(c1182800gmBLJII, AV(), this);
                ICommodityBusinessService.LIZ.getClass();
                ICommodityBusinessService iCommodityBusinessServiceLIZ = C877770YOu.LIZ();
                InterfaceC1182810gmC interfaceC1182810gmC = null;
                if (iCommodityBusinessServiceLIZ != null) {
                    searchResultShowEventListener$default = ICommodityBusinessService.DefaultImpls.getSearchResultShowEventListener$default(iCommodityBusinessServiceLIZ, null, 1, null);
                } else {
                    searchResultShowEventListener$default = null;
                }
                if (searchResultShowEventListener$default instanceof InterfaceC1182810gmC) {
                    interfaceC1182810gmC = (InterfaceC1182810gmC) searchResultShowEventListener$default;
                }
                c1182800gmBLJII.LJJIJIIJI = interfaceC1182810gmC;
            }
            FV().ol1(AV());
            FV().el1(RefreshTrigger.RefreshOthers);
            SearchShopNewArrival.INSTANCE.getClass();
            SearchShopNewArrival.LIZ().postValue(Boolean.FALSE);
        }
        View view = getView();
        if (view != null) {
            TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0gTY
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    InterfaceC1181750gkU interfaceC1181750gkU;
                    SearchDataDiffViewModel searchDataDiffViewModelLIZ = C1171190gTS.LIZ(this.a);
                    if (searchDataDiffViewModelLIZ != null && (interfaceC1181750gkU = searchDataDiffViewModelLIZ.a) != null) {
                        interfaceC1181750gkU.LIZLLL();
                    }
                }
            });
        }
    }

    @Override // com.ss.android.ugc.aweme.search.common.base.ECSearchBaseFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        FragmentActivity activity;
        super.onDestroyView();
        EventBusWrapper.unregister(this);
        NV();
        C1182480glf c1182480glf = C1182480glf.LIZ;
        C2052007u7 sceneKey = this.s;
        Intrinsics.checkNotNullParameter(sceneKey, "sceneKey");
        C1182800gmB c1182800gmBLJFF = C1182480glf.LJFF(sceneKey);
        c1182800gmBLJFF.LIZIZ("cancelWhenPageDestroy");
        c1182800gmBLJFF.LIZ();
        if (this.v != null) {
            C1182520glj.LIZ.LIZ(2, AV().getSearchResultParam());
        }
        int iHashCode = hashCode();
        String enterFrom = C0YNF.LIZLLL(getContext());
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(iHashCode);
        sb.append('_');
        sb.append(enterFrom);
        String strRelease = StringBuilderCache.release(sb);
        Map<String, Map<String, String>> map = C1211470hWQ.LIZIZ;
        if (map.containsKey(strRelease)) {
            map.remove(strRelease);
        }
        int iHashCode2 = hashCode();
        Map<Integer, InterfaceC1175140gZp> map2 = C1019440cWh.LIZIZ;
        InterfaceC1175140gZp interfaceC1175140gZp = (InterfaceC1175140gZp) ((LinkedHashMap) map2).get(Integer.valueOf(iHashCode2));
        if (interfaceC1175140gZp != null) {
            map2.remove(Integer.valueOf(iHashCode2));
            JsEventSubscriber jsEventSubscriber = (JsEventSubscriber) ((LinkedHashMap) C1019440cWh.LIZ).get(Integer.valueOf(iHashCode2));
            if (jsEventSubscriber != null) {
                EventCenter.unregisterJsEventSubscriber(interfaceC1175140gZp.sN(), jsEventSubscriber);
            }
            C1019440cWh.LIZJ.remove(interfaceC1175140gZp);
        }
        ECSearchFragmentAddressService.INSTANCE.remove(this);
        ECSearchJatoTool.LIZIZ(1, 16);
        if (C208100kO.LIZ()) {
            C1339440kqp.LJ(AFLambdaS324S0000000_26.get$arr$(647));
        }
        ECSearchDoFrameOptStrategy.LIZ.getClass();
        if (ECSearchDoFrameOptStrategy.LIZIZ() && ECSearchDoFrameOptStrategy.LIZLLL()) {
            DoFrameBalancer doFrameBalancer = DoFrameBalancer.LIZ;
            DoFrameBalancer.LJ("ec_enter_search");
        }
        if (ECSearchDoFrameOptStrategy.LIZJ() && ECSearchDoFrameOptStrategy.LIZLLL()) {
            DoFrameController.setSendMode(0);
        }
        ECSearchTaskOptStrategy.LIZ.getClass();
        if (ECSearchTaskOptStrategy.LIZIZ() && (activity = getActivity()) != null) {
            C1184560gp1.LIZ.remove(activity);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() throws NoSuchMethodException, SecurityException {
        RecyclerView recyclerView;
        this.M = true;
        super.onResume();
        WeakReference<Context> weakReference = C879860YWv.LIZ;
        C879860YWv.LIZ = new WeakReference<>(requireContext());
        ECSearchFragmentAddressService.INSTANCE.setCurPage(this);
        if (Intrinsics.areEqual(getTabType(), "goods")) {
            InsertStatus insertStatus = C901830ZJi.LIZ;
            C901890ZJo listener = this.f12037O;
            Intrinsics.checkNotNullParameter(listener, "listener");
            C901830ZJi.LIZLLL = listener;
            PV(null, null, null);
            ECSearchResultListPresenter eCSearchResultListPresenter = this.z;
            if (eCSearchResultListPresenter != null && (recyclerView = eCSearchResultListPresenter.b) != null) {
                C1183500gnJ c1183500gnJ = (C1183500gnJ) eCSearchResultListPresenter.P1.getValue();
                IMonitorDependency paramsFetcher = (IMonitorDependency) eCSearchResultListPresenter.T1.getValue();
                c1183500gnJ.getClass();
                Intrinsics.checkNotNullParameter(paramsFetcher, "paramsFetcher");
                c1183500gnJ.e = paramsFetcher;
                recyclerView.addOnScrollListener(c1183500gnJ);
            }
        }
        long j = this.C;
        if (j <= 0) {
            this.C = System.currentTimeMillis();
        } else {
            long j2 = this.D;
            if (j2 > 0) {
                j = j2;
            }
            this.C = j;
            this.D = System.currentTimeMillis();
            C900760ZFf.LIZ(Long.valueOf(this.C), Long.valueOf(this.D), AV().getEnterFrom(), AV().getEnterFromSecond());
        }
        ECSearchResultSessionFinishMobEvent eCSearchResultSessionFinishMobEvent = ECSearchResultSessionFinishMobEvent.LJJIFFI;
        long jCurrentTimeMillis = System.currentTimeMillis();
        eCSearchResultSessionFinishMobEvent.getClass();
        ECSearchResultSessionFinishMobEvent.LJJII = jCurrentTimeMillis;
        C614260NwL c614260NwL = this.u;
        if (c614260NwL != null) {
            c614260NwL.LJIILJJIL(true);
        }
    }

    public void registerBtm() {
        String customSrpBtm;
        String strLIZ;
        SearchEnterParam searchEnterParam;
        SearchConfig searchConfig;
        String authorId;
        ECSearchHelper eCSearchHelper = ECSearchHelper.LIZ;
        ECSearchParam eCSearchParamAV = AV();
        eCSearchHelper.getClass();
        String sourceBtmToken = null;
        if (ECSearchHelper.LJ(eCSearchParamAV)) {
            BtmSDK.INSTANCE.registerPageInstance(this, "a1.b00325", true);
            BcmSDK bcmSDK = BcmSDK.LIZIZ;
            PageFinder pageFinderVia = PageFinder.via((Fragment) this);
            BcmParams bcmParams = new BcmParams();
            ECSearchParam eCSearchParamAV2 = AV();
            if (eCSearchParamAV2 != null) {
                authorId = eCSearchParamAV2.getAuthorId();
            } else {
                authorId = null;
            }
            bcmParams.put("author_id", authorId);
            ECSearchParam eCSearchParamAV3 = AV();
            if (eCSearchParamAV3 != null) {
                sourceBtmToken = eCSearchParamAV3.getRoomId();
            }
            bcmParams.put("room_id", sourceBtmToken);
            bcmSDK.getClass();
            BcmSDK.LIZIZ(pageFinderVia, bcmParams, true);
            return;
        }
        ECSearchParam eCSearchParamAV4 = AV();
        if (eCSearchParamAV4 == null || (searchEnterParam = eCSearchParamAV4.getSearchEnterParam()) == null || (searchConfig = searchEnterParam.getSearchConfig()) == null || (customSrpBtm = searchConfig.getCustomSrpBtm()) == null) {
            customSrpBtm = "";
        }
        if (C017R.LIZ(customSrpBtm)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("set customSrpBtm goods tab is ");
            sb.append(customSrpBtm);
            CrashlyticsWrapper.log("ECSearchResultFragment", StringBuilderCache.release(sb));
            BtmSDK.INSTANCE.registerBtmPageOnCreate(this, customSrpBtm, (String) null);
            return;
        }
        String enterFrom = AV().getEnterFrom();
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        C1175110gZm c1175110gZmLIZ = C1166130gLI.LIZ(enterFrom);
        if (c1175110gZmLIZ != null && (strLIZ = c1175110gZmLIZ.LIZ()) != null && strLIZ.length() != 0) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("setBtm goods tab is ");
            sb2.append(strLIZ);
            CrashlyticsWrapper.log("ECSearchResultFragment", StringBuilderCache.release(sb2));
            BtmSDK.INSTANCE.registerPageInstance(new BtmPageInstance(new WeakReference(this), strLIZ, true, false, false, null));
            return;
        }
        if (AV().isFromAlienCard() && C231100o6.LIZ) {
            BtmSDK btmSDK = BtmSDK.INSTANCE;
            SearchEnterParam searchEnterParam2 = AV().getSearchEnterParam();
            if (searchEnterParam2 != null) {
                sourceBtmToken = searchEnterParam2.getSourceBtmToken();
            }
            btmSDK.registerBtmPageOnCreate(this, "a1128.b4421", sourceBtmToken);
            return;
        }
        BtmSDK.INSTANCE.registerPageInstance(new BtmPageInstance(new WeakReference(this), "a1128.b4421", true, false, false, null));
    }

    public void setPageIndex(int i) {
        this.k = i;
    }

    @Override // com.ss.android.ugc.aweme.framework.ITabFeed, com.ss.android.ugc.aweme.search.smart.api.ITabFeatureCenterProvider
    public final IFeatureCenter getTabFeatureCenter(String str) {
        return ITabFeed.DefaultImpls.getTabFeatureCenter(this, str);
    }

    @Override // com.ss.android.ugc.aweme.framework.ITabFeed
    public final void z5(TabFeedModel tabFeedModel) {
        Intrinsics.checkNotNullParameter(tabFeedModel, "tabFeedModel");
    }

    private final void MV(SearchResultParam searchResultParam) {
        SearchResultParam searchResultParamCopy;
        int iHashCode;
        ECSearchParam eCSearchParamAV = AV();
        if (searchResultParam != null) {
            searchResultParamCopy = searchResultParam.copy();
        } else {
            searchResultParamCopy = null;
        }
        eCSearchParamAV.setSearchResultParam(searchResultParamCopy);
        SearchResultParam searchResultParam2 = AV().getSearchResultParam();
        if (searchResultParam2 != null) {
            searchResultParam2.setIndex(getPageIndex());
            searchResultParam2.tabName = getTabType();
            FragmentActivity activity = getActivity();
            if (activity != null) {
                iHashCode = activity.hashCode();
            } else {
                iHashCode = 0;
            }
            searchResultParam2.activityCode = iHashCode;
            searchResultParam2.fragmentCode = hashCode();
        }
    }

    @Override // X.InterfaceC1175140gZp
    public final void kn(ECSearchParam ecSearchParam) {
        Intrinsics.checkNotNullParameter(ecSearchParam, "ecSearchParam");
        this.v = ecSearchParam;
        this.x = true;
        if (!this.c) {
            Bundle arguments = getArguments();
            if (arguments != null) {
                arguments.putSerializable("search_key", ecSearchParam);
                return;
            }
            return;
        }
        SearchFluencyMonitor searchFluencyMonitorLIZ = C890840YqN.LIZ(this);
        if (searchFluencyMonitorLIZ != null) {
            String keyword = AV().getKeyword();
            if (keyword == null) {
                keyword = "";
            }
            searchFluencyMonitorLIZ.i = keyword;
        }
        MV(AV().getSearchResultParam());
        RV();
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onUpdateSearchKeyWordEvent(C1162670gFi event) {
        ECSearchResultListPresenter eCSearchResultListPresenter;
        ESCommonList eSCommonList;
        Intrinsics.checkNotNullParameter(event, "event");
        if (C1170940gT3.LIZ(FV().getItems()) && (eCSearchResultListPresenter = this.z) != null && (eSCommonList = eCSearchResultListPresenter.C2) != null) {
            eSCommonList.LJ(0);
        }
        String enterMethod = event.LIZ.getEnterMethod();
        SearchResultParam searchResultParam = new SearchResultParam();
        searchResultParam.setKeyword(event.LIZ.getKeyword());
        searchResultParam.setSearchFrom(enterMethod);
        searchResultParam.setSearchFrom(event.LIZ.getSearchFrom());
        searchResultParam.setEnterMethod(event.LIZ.getEnterMethod());
        Intrinsics.checkNotNull(searchResultParam);
        InterfaceC1181990gks interfaceC1181990gksIV = IV();
        if (interfaceC1181990gksIV != null) {
            interfaceC1181990gksIV.LJFF(searchResultParam);
        }
    }

    @Subscribe
    public final void onEvent(InsertRecommendSearchCardEvent event) {
        KiwiStruct kiwiStructLJLIL;
        RecyclerView recyclerView;
        ECScrollViewController eCScrollViewController;
        InterfaceC1178390gf4 interfaceC1178390gf4LJIIIZ;
        ESCommonList eSCommonList;
        ECSearchResultListPresenter eCSearchResultListPresenter;
        FrameLayout frameLayout;
        FrameLayout frameLayout2;
        ESCommonList eSCommonList2;
        InterfaceC881890Ybw topSectionManager;
        Intrinsics.checkNotNullParameter(event, "event");
        C1182040gkx c1182040gkxFV = FV();
        SearchCommodityAggregateResponse searchCommodityAggregateResponse = c1182040gkxFV.q;
        C1182040gkx c1182040gkx = null;
        if (searchCommodityAggregateResponse != null) {
            kiwiStructLJLIL = searchCommodityAggregateResponse.LJLIL();
        } else {
            kiwiStructLJLIL = null;
        }
        if (kiwiStructLJLIL == null) {
            if (c1182040gkxFV.bl1()) {
                if (c1182040gkxFV.bl1() && (eSCommonList2 = c1182040gkxFV.h) != null && (topSectionManager = eSCommonList2.getTopSectionManager()) != null && topSectionManager.rv0()) {
                    return;
                }
            } else {
                List<SearchAggregateCommodity> items = c1182040gkxFV.getItems();
                int i = -1;
                if (items != null) {
                    int i2 = 0;
                    for (Object obj : items) {
                        int i3 = i2 + 1;
                        if (i2 < 0) {
                            CollectionsKt__CollectionsKt.throwIndexOverflow();
                        }
                        Integer resultType = ((SearchAggregateCommodity) obj).getResultType();
                        if (resultType != null && resultType.intValue() == 22) {
                            i = i2 - 1;
                        }
                        i2 = i3;
                    }
                    if (i >= 0) {
                        return;
                    }
                }
            }
            SearchCommodityAggregateResponse searchCommodityAggregateResponse2 = FV().q;
            if (searchCommodityAggregateResponse2 != null && searchCommodityAggregateResponse2.getGuideSearchWordsV2() != null && (eCSearchResultListPresenter = this.z) != null && (frameLayout = eCSearchResultListPresenter.s) != null && frameLayout.getVisibility() == 0 && (frameLayout2 = eCSearchResultListPresenter.s) != null) {
                frameLayout2.setVisibility(8);
            }
            C1182040gkx c1182040gkxFV2 = FV();
            SearchAggregateCommodity item = event.LIZ();
            c1182040gkxFV2.getClass();
            Intrinsics.checkNotNullParameter(item, "item");
            List<SearchAggregateCommodity> items2 = c1182040gkxFV2.getItems();
            if (items2 != null && !items2.isEmpty() && items2.size() > 0 && (eSCommonList = c1182040gkxFV2.h) != null) {
                eSCommonList.LIZ(item, 0);
            }
            InterfaceC1181990gks interfaceC1181990gksIV = IV();
            if (interfaceC1181990gksIV != null && (interfaceC1178390gf4LJIIIZ = interfaceC1181990gksIV.LJIIIZ()) != null) {
                interfaceC1178390gf4LJIIIZ.LIZIZ();
            }
            ECSearchResultListPresenter eCSearchResultListPresenter2 = this.z;
            if (eCSearchResultListPresenter2 != null && (eCScrollViewController = eCSearchResultListPresenter2.I) != null) {
                C1182040gkx c1182040gkx2 = eCSearchResultListPresenter2.d;
                if (c1182040gkx2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                } else {
                    c1182040gkx = c1182040gkx2;
                }
                eCScrollViewController.dl1(1, c1182040gkx.getItems());
            }
            ECSearchResultListPresenter eCSearchResultListPresenter3 = this.z;
            if (eCSearchResultListPresenter3 != null && (recyclerView = eCSearchResultListPresenter3.b) != null) {
                recyclerView.smoothScrollToPosition(0);
            }
        }
    }

    @Override // androidx.fragment.app.Fragment, X.InterfaceC275220Ajl
    public void setUserVisibleHint(boolean z) {
        TabFeedModel tabFeedModelNc;
        InterfaceC1175240gZz interfaceC1175240gZzLJII;
        super.setUserVisibleHint(z);
        this.N = z;
        BtmViewPagerUtils.INSTANCE.setUserVisibleHint(this, z);
        if (z) {
            C1171180gTR.LIZ = hashCode();
            C1211470hWQ.LIZ = hashCode();
            C1019440cWh.LIZLLL = hashCode();
            ECSearchFragmentAddressService.INSTANCE.setCurPage(this);
        }
        RV();
        ECSearchResultListPresenter eCSearchResultListPresenter = this.z;
        if (eCSearchResultListPresenter != null) {
            eCSearchResultListPresenter.H0 = z;
            eCSearchResultListPresenter.LLLIIII();
        }
        if (z) {
            if (C1171190gTS.LIZ(this) != null) {
                int pageIndex = getPageIndex();
                if (C537801wT.LIZ()) {
                    new NextLiveData().setValue(Integer.valueOf(pageIndex));
                } else {
                    new NextLiveData().postValue(Integer.valueOf(pageIndex));
                }
            }
            ECSearchResultSessionFinishMobEvent eCSearchResultSessionFinishMobEvent = ECSearchResultSessionFinishMobEvent.LJJIFFI;
            long jCurrentTimeMillis = System.currentTimeMillis();
            eCSearchResultSessionFinishMobEvent.getClass();
            ECSearchResultSessionFinishMobEvent.LJJII = jCurrentTimeMillis;
        } else if (this.E) {
            this.E = false;
        } else {
            OV();
        }
        InterfaceC1181990gks interfaceC1181990gksIV = IV();
        if (interfaceC1181990gksIV != null && (interfaceC1175240gZzLJII = interfaceC1181990gksIV.LJII()) != null) {
            tabFeedModelNc = interfaceC1175240gZzLJII.Nc(getPageIndex());
        } else {
            tabFeedModelNc = null;
        }
        if (this.w && !z && this.v != null) {
            ECSearchResultSessionFinishMobEvent.LJJIFFI.LJLJL(AV(), tabFeedModelNc);
            ECSearchResultSessionFinishMobEvent.LJJII = System.currentTimeMillis();
        }
        this.w = z;
    }

    public final void vV(SearchCommodityAggregateResponse response) {
        Map<String, MarketingLynxService> map;
        List<PushTimeLynxFeedOutData> list;
        List<PushTimeLynxFeedOutData> list2;
        String type;
        View view;
        FrameLayout frameLayout;
        String imprId;
        BulletContainerView view2;
        String imprId2;
        ECSearchResultRibbonModule eCSearchResultRibbonModuleLJIL;
        Intrinsics.checkNotNullParameter(response, "response");
        try {
            GlobalDoodleConfig globalDoodleConfig = response.getGlobalDoodleConfig();
            if ((globalDoodleConfig == null || globalDoodleConfig.pushTimeLynxFeedOutData == null) && (map = this.G) != null) {
                CollectionsKt__MutableCollectionsKt.removeAll(((LinkedHashMap) map).entrySet(), AFLambdaS384S0000000_26.get$arr$(90));
            }
            GlobalDoodleConfig globalDoodleConfig2 = response.getGlobalDoodleConfig();
            if (globalDoodleConfig2 != null && (list2 = globalDoodleConfig2.pushTimeLynxFeedOutData) != null) {
                for (PushTimeLynxFeedOutData pushTimeLynxFeedOutData : list2) {
                    if (pushTimeLynxFeedOutData != null && (type = pushTimeLynxFeedOutData.getType()) != null && type.length() != 0) {
                        MarketingLynxService marketingLynxService = (MarketingLynxService) ((LinkedHashMap) this.G).get(type);
                        if (marketingLynxService != null) {
                            marketingLynxService.release();
                        }
                        ECSearchResultGroupModule eCSearchResultGroupModule = this.f12036J;
                        if (eCSearchResultGroupModule != null && (eCSearchResultRibbonModuleLJIL = eCSearchResultGroupModule.LJIL()) != null) {
                            view = eCSearchResultRibbonModuleLJIL.b;
                        } else {
                            view = null;
                        }
                        if (pushTimeLynxFeedOutData.getNoShow() == 0) {
                            String str = "";
                            if (C0Z05.LIZ().LIZ() && view != null) {
                                Map<String, MarketingLynxService> map2 = this.G;
                                MarketingLynxServiceImpl marketingLynxServiceImpl = new MarketingLynxServiceImpl();
                                marketingLynxServiceImpl.LIZIZ(getContext(), (ViewGroup) view, pushTimeLynxFeedOutData, false);
                                marketingLynxServiceImpl.addGlobalProps("log_pb", new Gson().toJson(FV().j));
                                LogPbBean logPbBean = FV().j;
                                if (logPbBean != null && (imprId2 = logPbBean.getImprId()) != null) {
                                    str = imprId2;
                                }
                                marketingLynxServiceImpl.addGlobalProps("impr_id", str);
                                marketingLynxServiceImpl.LIZ(true);
                                map2.put(type, marketingLynxServiceImpl);
                            } else {
                                Map<String, MarketingLynxService> map3 = this.G;
                                MarketingLynxServiceImpl marketingLynxServiceImpl2 = new MarketingLynxServiceImpl();
                                Context context = getContext();
                                ECSearchResultListPresenter eCSearchResultListPresenter = this.z;
                                if (eCSearchResultListPresenter != null) {
                                    frameLayout = eCSearchResultListPresenter.x;
                                } else {
                                    frameLayout = null;
                                }
                                marketingLynxServiceImpl2.LIZIZ(context, frameLayout, pushTimeLynxFeedOutData, true);
                                marketingLynxServiceImpl2.addGlobalProps("log_pb", new Gson().toJson(FV().j));
                                LogPbBean logPbBean2 = FV().j;
                                if (logPbBean2 != null && (imprId = logPbBean2.getImprId()) != null) {
                                    str = imprId;
                                }
                                marketingLynxServiceImpl2.addGlobalProps("impr_id", str);
                                marketingLynxServiceImpl2.LIZ(false);
                                map3.put(type, marketingLynxServiceImpl2);
                            }
                            C1196170h7k c1196170h7k = this.A;
                            if (c1196170h7k != null) {
                                MarketingLynxService marketingLynxService2 = (MarketingLynxService) ((LinkedHashMap) this.G).get(type);
                                if (marketingLynxService2 != null) {
                                    view2 = marketingLynxService2.getView();
                                } else {
                                    view2 = null;
                                }
                                c1196170h7k.b = view2;
                            }
                        }
                    }
                }
            }
            GlobalDoodleConfig globalDoodleConfig3 = response.getGlobalDoodleConfig();
            if (globalDoodleConfig3 != null && (list = globalDoodleConfig3.pushTimeLynxFeedOutData) != null) {
                list.clear();
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sea.com.ecs11", "dis1mar1lyn1vdec7bser1", "java/lang/Throwable", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(th, "ECSearchResultFragment displayMarketingLynViewDecideByServer");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:110:0x024a  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x025f  */
    @Override // com.ss.android.ugc.aweme.search.common.base.ECSearchBaseFragment, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onCreate(android.os.Bundle r15) {
        /*
            Method dump skipped, instructions count: 748
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.common.ECSearchResultFragment.onCreate(android.os.Bundle):void");
    }

    @Override // com.ss.android.ugc.aweme.framework.ITabFeed, com.ss.android.ugc.aweme.search.smart.api.ITabFeatureCenterProvider
    public final void createTabFeatureCenter(String str, FragmentActivity fragmentActivity) {
        ITabFeed.DefaultImpls.createTabFeatureCenter(this, str, fragmentActivity);
    }

    @Override // com.ss.android.ugc.aweme.search.common.base.ECSearchBaseFragment
    public QUIModule createRootModule(LayoutInflater inflater, ViewGroup viewGroup) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2fbe, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        ECSearchResultGroupModule eCSearchResultGroupModule = new ECSearchResultGroupModule(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this);
        this.f12036J = eCSearchResultGroupModule;
        Intrinsics.checkNotNull(eCSearchResultGroupModule);
        return eCSearchResultGroupModule;
    }

    @Override // com.ss.android.ugc.aweme.search.common.base.ECSearchBaseFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        ECSearchResultListPresenter eCSearchResultListPresenter;
        C1196170h7k c1196170h7k;
        C0Z84 vHManager;
        RecyclerView innerView;
        InterfaceC2295641Emd<SearchAggregateCommodity> asyncLoad;
        C889920Yot lynxViewTypeManager;
        RecyclerView recyclerView;
        RecyclerView recyclerView2;
        RecyclerView recyclerView3;
        boolean z;
        FragmentActivity activity;
        ESCommonList eSCommonList;
        RecyclerView recyclerView4;
        RecyclerView recyclerView5;
        FrameLayout frameLayout;
        MarketingRitService marketingRitServiceLIZIZ;
        MarketingRitServiceImpl marketingRitServiceImplLJ;
        FrameLayout frameLayout2;
        DynamicDocument dynamicDocumentLJJIIJZLJL;
        RecyclerView recyclerView6;
        ESCommonList eSCommonList2;
        ESCommonList eSCommonList3;
        ESCommonList eSCommonList4;
        ESCommonList eSCommonList5;
        ECSearchResultListModule eCSearchResultListModuleLJIJJLI;
        LiveData<String> liveDataLJIJI;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        InterfaceC1181990gks interfaceC1181990gksIV = IV();
        if (interfaceC1181990gksIV != null) {
            interfaceC1181990gksIV.LIZJ(this, new InterfaceC1174790gZG() { // from class: X.0glA
                @Override // X.InterfaceC1174790gZG
                public final void LIZ(boolean z2) {
                    if (z2 && this.LIZ.getUserVisibleHint() && this.LIZ.isAdded()) {
                        BtmSDK.INSTANCE.onPageShow(this, (Boolean) null);
                    }
                }
            });
        }
        InterfaceC1181990gks interfaceC1181990gksIV2 = IV();
        if (interfaceC1181990gksIV2 != null && (liveDataLJIJI = interfaceC1181990gksIV2.LJIJI()) != null) {
            Intrinsics.checkNotNull(this, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
            liveDataLJIJI.observe(this, new C0K2D(new Function1<String, Unit>() { // from class: com.ss.android.ugc.aweme.search.common.ECSearchResultFragment.onViewCreated.2
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(String str) throws JSONException {
                    long j;
                    Boolean boolValueOf;
                    String str2 = str;
                    JSONObject jSONObject = new JSONObject();
                    ECSearchResultListPresenter eCSearchResultListPresenter2 = ECSearchResultFragment.this.z;
                    if (eCSearchResultListPresenter2 == null || !eCSearchResultListPresenter2.x2) {
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        C1182800gmB c1182800gmBLJII = C1182480glf.LIZ.LJII(ECSearchResultFragment.this.s);
                        if (c1182800gmBLJII != null) {
                            j = c1182800gmBLJII.LIZIZ;
                        } else {
                            j = 0;
                        }
                        jSONObject.put("wait_time", jCurrentTimeMillis - j);
                    }
                    jSONObject.put("is_saas", true);
                    ECSearchResultListPresenter eCSearchResultListPresenter3 = ECSearchResultFragment.this.z;
                    if (eCSearchResultListPresenter3 != null) {
                        boolValueOf = Boolean.valueOf(eCSearchResultListPresenter3.x2);
                    } else {
                        boolValueOf = null;
                    }
                    jSONObject.put("firstViewDrawEnd", boolValueOf);
                    jSONObject.put("search_id", C1171180gTR.LIZIZ(ECSearchResultFragment.this.hashCode()));
                    jSONObject.put("intercept", Intrinsics.areEqual(str2, "intercept-back"));
                    for (Map.Entry entry : ((LinkedHashMap) ECSearchResultFragment.this.GV()).entrySet()) {
                        jSONObject.put((String) entry.getKey(), entry.getValue());
                    }
                    TrackerAttributionWrapper.appLogNewUtilsOnEventV3("search_result_page_bounce_rate", jSONObject, "com.ss.android.ugc.aweme.search.common.ECSearchResultFragment", "com.ss.android.ugc.aweme.search.common.ECSearchResultFragment$onViewCreated$2", "invoke", "(Ljava/lang/String;)V", "0");
                    return Unit.INSTANCE;
                }
            }));
        }
        WeakReference<Context> weakReference = C879860YWv.LIZ;
        C879860YWv.LIZ = new WeakReference<>(requireContext());
        ECSearchResultGroupModule eCSearchResultGroupModule = this.f12036J;
        RecyclerView innerView2 = null;
        if (eCSearchResultGroupModule != null && (eCSearchResultListModuleLJIJJLI = eCSearchResultGroupModule.LJIJJLI()) != null) {
            eCSearchResultListPresenter = eCSearchResultListModuleLJIJJLI.c;
            if (eCSearchResultListPresenter == null) {
                eCSearchResultListPresenter = new ECSearchResultListPresenter(eCSearchResultListModuleLJIJJLI.b);
                eCSearchResultListModuleLJIJJLI.c = eCSearchResultListPresenter;
            }
        } else {
            eCSearchResultListPresenter = null;
        }
        this.z = eCSearchResultListPresenter;
        ECSearchResultGroupModule eCSearchResultGroupModule2 = this.f12036J;
        if (eCSearchResultGroupModule2 != null) {
            ECSearchResultRibbonModule eCSearchResultRibbonModuleLJIL = eCSearchResultGroupModule2.LJIL();
            c1196170h7k = eCSearchResultRibbonModuleLJIL.d;
            if (c1196170h7k == null) {
                c1196170h7k = new C1196170h7k(eCSearchResultRibbonModuleLJIL.c);
                eCSearchResultRibbonModuleLJIL.d = c1196170h7k;
            }
        } else {
            c1196170h7k = null;
        }
        this.A = c1196170h7k;
        ECSearchResultListPresenter eCSearchResultListPresenter2 = this.z;
        if (eCSearchResultListPresenter2 != null && (eSCommonList5 = eCSearchResultListPresenter2.C2) != null) {
            vHManager = eSCommonList5.getVHManager();
        } else {
            vHManager = null;
        }
        ECSearchResultListPresenter eCSearchResultListPresenter3 = this.z;
        if (eCSearchResultListPresenter3 != null && (eSCommonList4 = eCSearchResultListPresenter3.C2) != null) {
            innerView = eSCommonList4.getInnerView();
        } else {
            innerView = null;
        }
        ECSearchResultListPresenter eCSearchResultListPresenter4 = this.z;
        if (eCSearchResultListPresenter4 != null && (eSCommonList3 = eCSearchResultListPresenter4.C2) != null) {
            asyncLoad = eSCommonList3.getAsyncLoad();
        } else {
            asyncLoad = null;
        }
        ECSearchResultListPresenter eCSearchResultListPresenter5 = this.z;
        if (eCSearchResultListPresenter5 != null && (eSCommonList2 = eCSearchResultListPresenter5.C2) != null) {
            lynxViewTypeManager = eSCommonList2.getLynxViewTypeManager();
        } else {
            lynxViewTypeManager = null;
        }
        if (vHManager != null) {
            String strO2 = o2();
            String enterFrom = AV().getEnterFrom();
            FragmentActivity fragmentActivityRequireActivity = requireActivity();
            Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
            Intrinsics.checkNotNull(innerView);
            Intrinsics.checkNotNull(asyncLoad);
            Intrinsics.checkNotNull(lynxViewTypeManager);
            this.F = new C0Z7W(strO2, enterFrom, fragmentActivityRequireActivity, innerView, asyncLoad, lynxViewTypeManager, vHManager, this);
        }
        C0Z7W c0z7w = this.F;
        if (c0z7w != null) {
            c0z7w.LIZ();
        }
        ECSearchResultListPresenter eCSearchResultListPresenter6 = this.z;
        if (eCSearchResultListPresenter6 != null) {
            eCSearchResultListPresenter6.o = this.F;
        }
        C890440Ypj c890440YpjLIZ = C879680YWd.LIZ(this);
        if (c890440YpjLIZ != null) {
            ICommodityAnniexService.LIZ.getClass();
            ICommodityAnniexService iCommodityAnniexServiceLIZ = C878750YSo.LIZ();
            if (iCommodityAnniexServiceLIZ != null) {
                Context context = getContext();
                String strO22 = o2();
                ECSearchResultListPresenter eCSearchResultListPresenter7 = this.z;
                if (eCSearchResultListPresenter7 != null) {
                    recyclerView6 = eCSearchResultListPresenter7.b;
                } else {
                    recyclerView6 = null;
                }
                dynamicDocumentLJJIIJZLJL = iCommodityAnniexServiceLIZ.LJJIIJZLJL(context, strO22, this, recyclerView6);
            } else {
                dynamicDocumentLJJIIJZLJL = null;
            }
            c890440YpjLIZ.j = dynamicDocumentLJJIIJZLJL;
        }
        C0Z7W c0z7w2 = this.F;
        if (c0z7w2 != null) {
            c0z7w2.LIZIZ(true, new C898760Z7n((String) null, (String) null, "saas_search", (String) null, 24));
        }
        if (Intrinsics.areEqual(getTabType(), "goods") && (marketingRitServiceLIZIZ = C1171070gTG.LIZIZ(this)) != null && (marketingRitServiceImplLJ = marketingRitServiceLIZIZ.LJ(getActivity())) != null) {
            marketingRitServiceImplLJ.LJIJ(this);
            ECSearchResultListPresenter eCSearchResultListPresenter8 = this.z;
            if (eCSearchResultListPresenter8 != null) {
                frameLayout2 = eCSearchResultListPresenter8.x;
            } else {
                frameLayout2 = null;
            }
            marketingRitServiceImplLJ.LJIIZILJ(frameLayout2);
            marketingRitServiceImplLJ.LJIJI(FV());
        }
        ECSearchResultListPresenter eCSearchResultListPresenter9 = this.z;
        if (eCSearchResultListPresenter9 != null && (frameLayout = eCSearchResultListPresenter9.G) != null) {
            frameLayout.setVisibility(8);
        }
        TransmitHandler transmitHandler = ECSearchJatoTool.LIZ;
        ECSearchResultListPresenter eCSearchResultListPresenter10 = this.z;
        if (eCSearchResultListPresenter10 != null) {
            recyclerView = eCSearchResultListPresenter10.b;
        } else {
            recyclerView = null;
        }
        if (C229700ns.LIZ && recyclerView != null) {
            ASListenerS16S0100000_26 aSListenerS16S0100000_26 = ECSearchJatoTool.LJ;
            recyclerView.removeOnScrollListener(aSListenerS16S0100000_26);
            recyclerView.addOnScrollListener(aSListenerS16S0100000_26);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ec_");
        sb.append(getTabType());
        String strRelease = StringBuilderCache.release(sb);
        if (Intrinsics.areEqual(AV().getSearchChannel(), "ecom_inner_search") || Intrinsics.areEqual(AV().getSearchChannel(), "ecom_supermarket_product_search")) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("ec_");
            sb2.append(AV().getSearchChannel());
            strRelease = StringBuilderCache.release(sb2);
        }
        RealFpsMonitor realFpsMonitorLIZ = FpsMonitorFactory.Companion.create("search_ec_commodity").LIZ(strRelease, "ec_scene");
        ECSearchResultListPresenter eCSearchResultListPresenter11 = this.z;
        if (eCSearchResultListPresenter11 != null) {
            recyclerView2 = eCSearchResultListPresenter11.b;
        } else {
            recyclerView2 = null;
        }
        realFpsMonitorLIZ.startRecyclerView(recyclerView2);
        SearchFluencyMonitor searchFluencyMonitorLIZ = C890840YqN.LIZ(this);
        if (searchFluencyMonitorLIZ != null) {
            searchFluencyMonitorLIZ.gl1(strRelease);
            C1213540hZl c1213540hZl = searchFluencyMonitorLIZ.o;
            if (c1213540hZl != null) {
                String str = searchFluencyMonitorLIZ.j;
                Intrinsics.checkNotNullParameter(str, "<set-?>");
                c1213540hZl.c = str;
            }
            ECSearchResultListPresenter eCSearchResultListPresenter12 = this.z;
            if (eCSearchResultListPresenter12 != null && (recyclerView5 = eCSearchResultListPresenter12.b) != null) {
                searchFluencyMonitorLIZ.dl1(recyclerView5);
            }
        }
        ECSearchResultListPresenter eCSearchResultListPresenter13 = this.z;
        if (eCSearchResultListPresenter13 != null && (recyclerView4 = eCSearchResultListPresenter13.b) != null) {
            recyclerView4.addOnScrollListener(new ASListenerS16S0100000_26(this, 11));
        }
        C1182080gl1 c1182080gl1 = this.K;
        ECSearchResultListPresenter eCSearchResultListPresenter14 = this.z;
        if (eCSearchResultListPresenter14 != null) {
            recyclerView3 = eCSearchResultListPresenter14.b;
        } else {
            recyclerView3 = null;
        }
        c1182080gl1.LIZIZ = recyclerView3;
        String passThroughMarketingInfo = AV().getPassThroughMarketingInfo();
        if (passThroughMarketingInfo != null && StringExtKt.isNotNullOrEmpty(passThroughMarketingInfo)) {
            C614260NwL c614260NwL = this.u;
            ECSearchResultListPresenter eCSearchResultListPresenter15 = this.z;
            if (eCSearchResultListPresenter15 != null) {
                eSCommonList = eCSearchResultListPresenter15.C2;
                ESCommonList eSCommonList6 = eCSearchResultListPresenter15.C2;
                if (eSCommonList6 != null) {
                    innerView2 = eSCommonList6.getInnerView();
                }
            } else {
                eSCommonList = null;
            }
            c614260NwL.LJIILLIIL(this, eSCommonList, innerView2, passThroughMarketingInfo);
        }
        ECGsonParseOptStrategy.LIZ.getClass();
        Lazy lazy = ECGsonParseOptStrategy.LIZIZ;
        Integer numLIZ = ((C319900CZd) lazy.getValue()).LIZ();
        if (numLIZ != null && numLIZ.intValue() == 1) {
            z = true;
        } else {
            z = false;
        }
        int i = 16;
        if (z && !C1169070gQ2.LIZ) {
            Task.callInBackground(new ACallableS413S0100000_26(new Type[]{ECSearchCommodityResponse.class, PageData.class, BizData.class, LogPbBean.class, FeedLayer.class, OuterCardLayer.class, SuspensionLayer.class, FeedSection.class, SearchAggregateCommodity.class, Commodity.class, Aweme.class, ShopInfo.class, AladdinStruct.class, KiwiStruct.class, DynamicPatch.class, MarketingComponent.class, BannerData.class, ResultSectionConfig.class, BasicInfo.class, SearchMarketingInfo.class, LoadMoreConfig.class, CardConfig.class, ProductRecommendInfo.class, PriceAreaInfo.class, Coupon.class, ShoppingCart.class}, 11));
            C1169070gQ2.LIZ = true;
        }
        Integer numLIZIZ = ((C319900CZd) lazy.getValue()).LIZIZ();
        if (numLIZIZ != null && numLIZIZ.intValue() == 1 && !C1169070gQ2.LIZIZ) {
            TypeToken typeToken = TypeToken.get(ECSearchCommodityResponse.class);
            Intrinsics.checkNotNullExpressionValue(typeToken, "get(...)");
            Task.callInBackground(new ACallableS121S0200000_26(typeToken, ECSearchCommodityResponse.class, 6));
            C1169070gQ2.LIZIZ = true;
        }
        ECLongTimeOptStrategy.LIZ.getClass();
        Integer numLIZIZ2 = ((C777380UUr) ECLongTimeOptStrategy.LIZIZ.getValue()).LIZIZ();
        if (numLIZIZ2 != null && numLIZIZ2.intValue() == 1 && !C1169070gQ2.LIZJ) {
            ThreadPoolHelper.getDefaultExecutor().execute(new Runnable() { // from class: X.1EE2
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C1169070gQ2.LIZJ = true;
                    AwemeService.LJIJI().LLIIIZ(null);
                    VSScopeUtil.INSTANCE.getScope();
                    LivePluginProperties.LIVE_PAY_PERFORM_WATCH_DURATION.LIZ();
                }
            });
        }
        ECSearchTaskOptStrategy.LIZ.getClass();
        if (ECSearchTaskOptStrategy.LIZIZ() && (activity = getActivity()) != null) {
            if (activity instanceof ECSearchActivity) {
                C1184560gp1.LIZ(16, activity);
            } else {
                if (C0Z8X.LIZ(activity)) {
                    i = 32;
                }
                C1184560gp1.LIZ(i, activity);
            }
        }
        ILegouSearchBizService.LIZ.getClass();
        ILegouSearchBizService iLegouSearchBizServiceLIZ = C771002sz.LIZ();
        if (iLegouSearchBizServiceLIZ != null) {
            iLegouSearchBizServiceLIZ.LIZIZ();
        }
        ILegouSearchBizService iLegouSearchBizServiceLIZ2 = C771002sz.LIZ();
        if (iLegouSearchBizServiceLIZ2 != null) {
            iLegouSearchBizServiceLIZ2.LIZLLL();
        }
    }

    public final void PV(final List<SearchAggregateCommodity> list, final List<PushTimeLynxFeedOutData> list2, final List<Object> list3) {
        ECSearchResultListPresenter eCSearchResultListPresenter;
        RecyclerView recyclerView;
        if (SettingsManager.getInstance().getIntValue("ec_search_realtime_push", 1) == 1 && (eCSearchResultListPresenter = this.z) != null && (recyclerView = eCSearchResultListPresenter.b) != null) {
            TimonTransmit.android_view_View_post(recyclerView, new Runnable() { // from class: X.0ZJc
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Integer numValueOf;
                    C901840ZJj c901840ZJj;
                    Boolean bool;
                    List<SearchAggregateCommodity> list4;
                    C2068907wq c2068907wqJl1;
                    int size;
                    Unit unit;
                    List<Object> list5;
                    List<Object> list6;
                    Unit unit2;
                    List<PushTimeLynxFeedOutData> list7;
                    List<PushTimeLynxFeedOutData> list8;
                    String type;
                    FrameLayout frameLayout;
                    String imprId;
                    C901840ZJj c901840ZJj2;
                    C901840ZJj c901840ZJj3;
                    C901840ZJj c901840ZJj4;
                    ECSearchResultFragment eCSearchResultFragment = this.a;
                    List<SearchAggregateCommodity> list9 = list;
                    List<PushTimeLynxFeedOutData> list10 = list2;
                    List<Object> list11 = list3;
                    eCSearchResultFragment.getClass();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("tryInsertCards list size = ");
                    Integer numValueOf2 = null;
                    if (list9 != null) {
                        numValueOf = Integer.valueOf(list9.size());
                    } else {
                        numValueOf = null;
                    }
                    sb.append(numValueOf);
                    Logger.d("ECRealtimePush", StringBuilderCache.release(sb));
                    if (C0UVT.LIZIZ()) {
                        if (list10 != null && (c901840ZJj4 = eCSearchResultFragment.B) != null) {
                            c901840ZJj4.f = list10;
                        }
                        if (list9 != null && (c901840ZJj3 = eCSearchResultFragment.B) != null) {
                            c901840ZJj3.e = list9;
                        }
                        if (list11 != null && (c901840ZJj2 = eCSearchResultFragment.B) != null) {
                            c901840ZJj2.g = list11;
                        }
                        InterfaceC1181990gks interfaceC1181990gksIV = eCSearchResultFragment.IV();
                        if (interfaceC1181990gksIV != null && interfaceC1181990gksIV.LJIILL() && eCSearchResultFragment.getUserVisibleHint() && eCSearchResultFragment.M && (c901840ZJj = eCSearchResultFragment.B) != null && (bool = c901840ZJj.x) != null && !(!bool.booleanValue())) {
                            try {
                                C901840ZJj c901840ZJj5 = eCSearchResultFragment.B;
                                if (c901840ZJj5 != null && (list8 = c901840ZJj5.f) != null) {
                                    for (PushTimeLynxFeedOutData pushTimeLynxFeedOutData : list8) {
                                        if (pushTimeLynxFeedOutData != null && (type = pushTimeLynxFeedOutData.getType()) != null && type.length() != 0) {
                                            MarketingLynxService marketingLynxService = (MarketingLynxService) ((LinkedHashMap) eCSearchResultFragment.G).get(type);
                                            if (marketingLynxService != null) {
                                                marketingLynxService.release();
                                            }
                                            Map<String, MarketingLynxService> map = eCSearchResultFragment.G;
                                            MarketingLynxServiceImpl marketingLynxServiceImpl = new MarketingLynxServiceImpl();
                                            Context context = eCSearchResultFragment.getContext();
                                            ECSearchResultListPresenter eCSearchResultListPresenter2 = eCSearchResultFragment.z;
                                            if (eCSearchResultListPresenter2 != null) {
                                                frameLayout = eCSearchResultListPresenter2.x;
                                            } else {
                                                frameLayout = null;
                                            }
                                            marketingLynxServiceImpl.LIZIZ(context, frameLayout, pushTimeLynxFeedOutData, true);
                                            marketingLynxServiceImpl.addGlobalProps("log_pb", new Gson().toJson(eCSearchResultFragment.FV().j));
                                            LogPbBean logPbBean = eCSearchResultFragment.FV().j;
                                            if (logPbBean == null || (imprId = logPbBean.getImprId()) == null) {
                                                imprId = "";
                                            }
                                            marketingLynxServiceImpl.addGlobalProps("impr_id", imprId);
                                            marketingLynxServiceImpl.LIZ(false);
                                            map.put(type, marketingLynxServiceImpl);
                                        }
                                    }
                                }
                                C901840ZJj c901840ZJj6 = eCSearchResultFragment.B;
                                if (c901840ZJj6 != null && (list7 = c901840ZJj6.f) != null) {
                                    list7.clear();
                                    unit2 = Unit.INSTANCE;
                                } else {
                                    unit2 = null;
                                }
                                Result.m1866constructorimpl(unit2);
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sea.com.ecs11", "trinscar3bmaith", "java/lang/Throwable", ProfileManager.VERSION);
                                Result.m1866constructorimpl(ResultKt.createFailure(th));
                            }
                            try {
                                Gson gson = new Gson();
                                C901840ZJj c901840ZJj7 = eCSearchResultFragment.B;
                                if (c901840ZJj7 != null && (list6 = c901840ZJj7.g) != null) {
                                    for (Object obj : list6) {
                                        Event event = new Event("ecom.search.real_time_push.on_card", System.currentTimeMillis(), null);
                                        event.setMapParams((Map) gson.fromJson(gson.toJson(obj), new TypeToken<HashMap<String, Object>>() { // from class: X.088s
                                        }.getType()));
                                        EventCenter.enqueueEvent(event);
                                    }
                                }
                                C901840ZJj c901840ZJj8 = eCSearchResultFragment.B;
                                if (c901840ZJj8 != null && (list5 = c901840ZJj8.g) != null) {
                                    list5.clear();
                                    unit = Unit.INSTANCE;
                                } else {
                                    unit = null;
                                }
                                Result.m1866constructorimpl(unit);
                            } catch (Throwable th2) {
                                CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.sea.com.ecs11", "trinscar3bmaith", "java/lang/Throwable", ProfileManager.VERSION);
                                Result.m1866constructorimpl(ResultKt.createFailure(th2));
                            }
                            C901840ZJj c901840ZJj9 = eCSearchResultFragment.B;
                            if (c901840ZJj9 != null && (list4 = c901840ZJj9.e) != null && !list4.isEmpty()) {
                                C901840ZJj c901840ZJj10 = eCSearchResultFragment.B;
                                if (c901840ZJj10 != null) {
                                    numValueOf2 = Integer.valueOf(c901840ZJj10.h);
                                }
                                if ((!list4.isEmpty()) && numValueOf2 != null && numValueOf2.intValue() != -1) {
                                    for (SearchAggregateCommodity item : list4) {
                                        C901840ZJj c901840ZJj11 = eCSearchResultFragment.B;
                                        if (c901840ZJj11 != null && (c2068907wqJl1 = c901840ZJj11.jl1(item, numValueOf2.intValue())) != null && Intrinsics.areEqual(c2068907wqJl1.LIZ, Boolean.TRUE)) {
                                            C901840ZJj c901840ZJj12 = eCSearchResultFragment.B;
                                            if (c901840ZJj12 != null) {
                                                c901840ZJj12.Zk1(item, numValueOf2.intValue(), c2068907wqJl1.LIZIZ);
                                            }
                                            C1182040gkx c1182040gkxFV = eCSearchResultFragment.FV();
                                            int iIntValue = numValueOf2.intValue();
                                            c1182040gkxFV.getClass();
                                            Intrinsics.checkNotNullParameter(item, "item");
                                            List<SearchAggregateCommodity> items = c1182040gkxFV.getItems();
                                            if (items != null && items.size() > 0 && iIntValue >= 0 && iIntValue < items.size()) {
                                                ESCommonList eSCommonList = c1182040gkxFV.h;
                                                if (eSCommonList != null) {
                                                    eSCommonList.LIZ(item, iIntValue);
                                                }
                                                ESCommonList eSCommonList2 = c1182040gkxFV.h;
                                                String strValueOf = String.valueOf(item.getDocId());
                                                int i = iIntValue + 1;
                                                if (strValueOf != null && strValueOf.length() != 0 && eSCommonList2 != null) {
                                                    List<SearchAggregateCommodity> itemList = eSCommonList2.getItemList();
                                                    if (itemList != null) {
                                                        size = itemList.size();
                                                    } else {
                                                        size = 0;
                                                    }
                                                    if (i >= 0 && i < size && itemList != null) {
                                                        Iterator<T> it = itemList.iterator();
                                                        int i2 = 0;
                                                        while (true) {
                                                            if (!it.hasNext()) {
                                                                break;
                                                            }
                                                            Object next = it.next();
                                                            int i3 = i2 + 1;
                                                            if (i2 < 0) {
                                                                CollectionsKt__CollectionsKt.throwIndexOverflow();
                                                            }
                                                            if (Intrinsics.areEqual(String.valueOf(((SearchAggregateCommodity) next).getDocId()), strValueOf) && i2 >= i) {
                                                                eSCommonList2.LJ(i2);
                                                                break;
                                                            }
                                                            i2 = i3;
                                                        }
                                                    }
                                                }
                                            }
                                            numValueOf2 = Integer.valueOf(numValueOf2.intValue() + 1);
                                        }
                                    }
                                    C901840ZJj c901840ZJj13 = eCSearchResultFragment.B;
                                    if (c901840ZJj13 != null) {
                                        c901840ZJj13.hl1();
                                    }
                                }
                            }
                        }
                    }
                }
            });
        }
    }

    @Override // com.ss.android.ugc.aweme.search.common.base.ECSearchBaseFragment, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        ViewParent parent;
        LayoutInflater layoutInflaterCloneInContext;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        ECSearchDoFrameOptStrategy.LIZ.getClass();
        if (ECSearchDoFrameOptStrategy.LIZIZ() && ECSearchDoFrameOptStrategy.LIZLLL()) {
            DoFrameBalancer.LIZ.LIZLLL("ec_enter_search", new C1182120gl5());
        }
        if (ECSearchDoFrameOptStrategy.LIZJ() && ECSearchDoFrameOptStrategy.LIZLLL()) {
            DoFrameController.setSendMode(3);
        }
        try {
            return this.L.onCreateView(inflater, viewGroup, bundle, new ALambdaS344S0300000_26(this, inflater, bundle, 2));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.com.ecs11", "ocv", "java/lang/Exception", ProfileManager.VERSION);
            try {
                try {
                    layoutInflaterCloneInContext = inflater.cloneInContext(new ContextThemeWrapper(getActivity(), R.style.__res_0x7f1201f5));
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.sea.com.ecs11", "ocv", "java/lang/Exception", ProfileManager.VERSION);
                    layoutInflaterCloneInContext = inflater;
                }
                CommodityKiwiFruitHandler commodityKiwiFruitHandler = this.L;
                Intrinsics.checkNotNull(layoutInflaterCloneInContext);
                return commodityKiwiFruitHandler.onCreateView(layoutInflaterCloneInContext, viewGroup, bundle, new ALambdaS344S0300000_26(this, layoutInflaterCloneInContext, bundle, 3));
            } catch (Exception e3) {
                CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.sea.com.ecs11", "ocv", "java/lang/Exception", ProfileManager.VERSION);
                EnsureManager.ensureNotReachHere(e3, "ECSearchResultFragment superOnCreateView");
                View viewOnCreateView = super.onCreateView(inflater, viewGroup, bundle);
                ViewGroup viewGroup2 = null;
                if (viewOnCreateView != null) {
                    parent = viewOnCreateView.getParent();
                } else {
                    parent = null;
                }
                if (parent != null) {
                    ViewParent parent2 = viewOnCreateView.getParent();
                    if (parent2 instanceof ViewGroup) {
                        viewGroup2 = (ViewGroup) parent2;
                    }
                    if (viewGroup2 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup2, viewOnCreateView);
                    }
                }
                return viewOnCreateView;
            }
        }
    }
}
