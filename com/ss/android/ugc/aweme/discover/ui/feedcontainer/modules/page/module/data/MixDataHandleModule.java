package com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.data;

import X.C0YOR;
import X.C0YSH;
import X.C0YYD;
import X.C0Z14;
import X.C0Z2H;
import X.C0Z4H;
import X.C0ZDW;
import X.C0ZHL;
import X.C1163990gHq;
import X.C1176270gbe;
import X.C1184950gpe;
import X.C1184960gpf;
import X.C1972707hK;
import X.C20224513y4;
import X.C400020FfZ;
import X.C868310Xv8;
import X.C880410YYy;
import X.C880420YYz;
import X.C885620Yhx;
import X.C888560Ymh;
import X.C888620Ymn;
import X.C888640Ymp;
import X.C897930Z4i;
import X.C898070Z4w;
import X.C898510Z6o;
import X.C900880ZFr;
import X.InterfaceC862090Xl6;
import X.InterfaceC888420YmT;
import X.InterfaceC888570Ymi;
import X.InterfaceC888580Ymj;
import Y.ACallableS408S0100000_21;
import Y.AObjectS77S0200000_21;
import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.apm.ApmAgent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.awemeservice.api.IAwemeService;
import com.ss.android.ugc.aweme.commercialize.model.SearchAdInfo;
import com.ss.android.ugc.aweme.commercialize.search.service.CommercialFlowFeedService;
import com.ss.android.ugc.aweme.commercialize.search.service.ISearchAdHotSpotLogHelperService;
import com.ss.android.ugc.aweme.commercialize.search.service.SearchAdDataService;
import com.ss.android.ugc.aweme.commercialize.search.service.SearchAdHotSpotLogHelperService;
import com.ss.android.ugc.aweme.commercialize.search.service.SearchViewCheckShowService;
import com.ss.android.ugc.aweme.commercialize.utils.SearchCpmIntoFeedRefreshUtil;
import com.ss.android.ugc.aweme.discover.base.Reducer;
import com.ss.android.ugc.aweme.discover.mixfeed.LogControl;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchMixFeed;
import com.ss.android.ugc.aweme.discover.model.AISearchBarStateViewModel;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.BusinessConfig;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.experiment.SearchFusionCardRankFix;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.PageConfig;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.RequestType;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.ResponseType;
import com.ss.android.ugc.aweme.feed.detail_page_panel.ui.bottom.InnerRelatedRecommend;
import com.ss.android.ugc.aweme.feed.detail_page_panel.ui.bottom.SearchGuideConfig;
import com.ss.android.ugc.aweme.feed.detail_page_panel.ui.bottom.SearchGuideHelper;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.framework.tab.TabFeedModel;
import com.ss.android.ugc.aweme.framework.tabfeed.TabFeedManager;
import com.ss.android.ugc.aweme.rank.api.search.ISearchAsyncParamManager;
import com.ss.android.ugc.aweme.rank.impl.search.SearchAsyncAdParamManagerImpl;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchInputBarAiConfig;
import com.ss.android.ugc.aweme.search.components.absettings.MonitorSearchAutoPlayEventExperiment;
import com.ss.android.ugc.aweme.search.components.media.mob.StartAutoPlayMonitorEvent;
import com.ss.android.ugc.aweme.search.dynamic.base.model.DynamicCardData;
import com.ss.android.ugc.aweme.search.feed.SearchBackToFeedManager;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.model.GlobalDoodleViewModel;
import com.ss.android.ugc.aweme.search.model.SearchCardTypeId;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.aweme.search.model.card.HostData;
import com.ss.android.ugc.aweme.search.model.card.IChannelLogData;
import com.ss.android.ugc.aweme.search.model.card.ISearchData;
import com.ss.android.ugc.aweme.service.IPerfService;
import com.ss.android.ugc.aweme.service.PerfServiceImpl;
import com.ss.ugc.android.cachalot.core.model.BusinessDataItem;
import com.ss.ugc.android.cachalot.core.model.FeedModel;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import com.ss.ugc.android.cachalot.core.model.FlatFeedModelToListHelperKt;
import com.ss.ugc.android.cachalot.core.model.RenderInfoItem;
import com.ss.ugc.android.cachalot.core.util.CachalotALog;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.ALambdaS905S0100000_21;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* loaded from: classes15.dex */
public class MixDataHandleModule extends SearchDataHandleModule implements InterfaceC888580Ymj {
    public static final /* synthetic */ int n = 0;
    public final MixDataHandleModuleConfig f;
    public int g;
    public Object h;
    public InterfaceC862090Xl6 i;
    public boolean k;
    public SearchAdInfo l;
    public final InterfaceC888420YmT j = CommercialFlowFeedService.LIZ().LJIIJJI();

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f9518m = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 657));

    @Override // X.InterfaceC888580Ymj
    public final InterfaceC888420YmT LJIIJJI() {
        return this.j;
    }

    public MixDataHandleModuleConfig P0() {
        return this.f;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.data.SearchDataHandleModule
    public final C888620Ymn I0() {
        return new C888620Ymn() { // from class: X.0Yme
            {
                super(this.LIZIZ);
            }

            @Override // X.C888620Ymn, X.InterfaceC1184650gpA
            public final void LIZIZ(RequestType requestType, ResponseType responseType, Object result, Map requestParams) {
                C898510Z6o c898510Z6o;
                Intrinsics.checkNotNullParameter(requestType, "requestType");
                Intrinsics.checkNotNullParameter(responseType, "responseType");
                Intrinsics.checkNotNullParameter(result, "result");
                Intrinsics.checkNotNullParameter(requestParams, "requestParams");
                boolean z = result instanceof C898510Z6o;
                if (z) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("then, feedModel: ");
                    sb.append(System.identityHashCode(result));
                    CachalotALog.LJ("MixSyncDataHandler", StringBuilderCache.release(sb));
                    if (z && (c898510Z6o = (C898510Z6o) result) != null) {
                        c898510Z6o.f = requestParams;
                    }
                    this.LIZIZ.K0(requestType, responseType, (C898510Z6o) result);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("then finished, feedModel: ");
                    sb2.append(System.identityHashCode(result));
                    CachalotALog.LJ("MixSyncDataHandler", StringBuilderCache.release(sb2));
                }
            }
        };
    }

    public final String R0() {
        Fragment fragment;
        String str;
        C0ZHL c0zhlB0 = B0();
        if (c0zhlB0 != null) {
            fragment = c0zhlB0.LIZIZ;
        } else {
            fragment = null;
        }
        C880420YYz c880420YYzLIZ = C880410YYy.LIZ(fragment);
        if (c880420YYzLIZ == null || (str = c880420YYzLIZ.a) == null) {
            return "";
        }
        return str;
    }

    public final String S0() {
        Fragment fragment;
        SearchResultParam searchResultParam;
        String searchFrom;
        C0ZHL c0zhlB0 = B0();
        if (c0zhlB0 != null) {
            fragment = c0zhlB0.LIZIZ;
        } else {
            fragment = null;
        }
        C0Z14 c0z14LIZ = C0YSH.LIZ(fragment);
        if (c0z14LIZ == null || (searchResultParam = c0z14LIZ.a) == null || (searchFrom = searchResultParam.getSearchFrom()) == null) {
            return "";
        }
        return searchFrom;
    }

    public final String getKeyword() {
        Fragment fragment;
        SearchResultParam searchResultParam;
        String keyword;
        C0ZHL c0zhlB0 = B0();
        if (c0zhlB0 != null) {
            fragment = c0zhlB0.LIZIZ;
        } else {
            fragment = null;
        }
        C0Z14 c0z14LIZ = C0YSH.LIZ(fragment);
        if (c0z14LIZ == null || (searchResultParam = c0z14LIZ.a) == null || (keyword = searchResultParam.getKeyword()) == null) {
            return "";
        }
        return keyword;
    }

    public MixDataHandleModule(MixDataHandleModuleConfig mixDataHandleModuleConfig) {
        this.f = mixDataHandleModuleConfig;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.data.SearchDataHandleModule, X.InterfaceC894640YwV
    public final void Y(FeedModel feedModel) {
        C898510Z6o c898510Z6o;
        super.Y(feedModel);
        if ((feedModel instanceof C898510Z6o) && (c898510Z6o = (C898510Z6o) feedModel) != null) {
            CachalotALog.LJ("MixDataHandleModule", "call handleFusionCard from processStruct");
            U0(c898510Z6o);
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.data.SearchDataHandleModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void LLLLLLLZIL(C0ZHL moduleContext) {
        Object obj;
        Object next;
        Object next2;
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        super.LLLLLLLZIL(moduleContext);
        Iterator<T> it = moduleContext.LIZLLL.LIZIZ().iterator();
        while (true) {
            obj = null;
            if (it.hasNext()) {
                next = it.next();
                if (next instanceof C0Z4H) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        if (!(next instanceof C0Z4H)) {
            next = null;
        }
        C0Z4H c0z4h = (C0Z4H) next;
        if (c0z4h != null) {
            c0z4h.LJJIIZI(moduleContext.LIZIZ, new AObjectS77S0200000_21(this, moduleContext, 14));
        }
        Iterator<T> it2 = moduleContext.LIZLLL.LIZIZ().iterator();
        while (true) {
            if (it2.hasNext()) {
                next2 = it2.next();
                if (next2 == null || (next2 instanceof InterfaceC862090Xl6)) {
                    break;
                }
            } else {
                next2 = null;
                break;
            }
        }
        if (next2 instanceof InterfaceC862090Xl6) {
            obj = next2;
        }
        this.i = (InterfaceC862090Xl6) obj;
    }

    public final void O0(SearchMixFeed searchMixFeed) {
        ISearchAdHotSpotLogHelperService iSearchAdHotSpotLogHelperServiceLIZJ;
        String searchEnterFromPage;
        SearchResultParam searchResultParam;
        Fragment fragment = null;
        if (searchMixFeed.getAdModuleInfo() != null) {
            C0YOR adModuleInfo = searchMixFeed.getAdModuleInfo();
            Intrinsics.checkNotNull(adModuleInfo);
            if (adModuleInfo.LIZ() != null) {
                C0YOR adModuleInfo2 = searchMixFeed.getAdModuleInfo();
                Intrinsics.checkNotNull(adModuleInfo2);
                C400020FfZ c400020FfZLIZ = adModuleInfo2.LIZ();
                Intrinsics.checkNotNull(c400020FfZLIZ);
                if (c400020FfZLIZ.LIZ() != null) {
                    C0YOR adModuleInfo3 = searchMixFeed.getAdModuleInfo();
                    Intrinsics.checkNotNull(adModuleInfo3);
                    C400020FfZ c400020FfZLIZ2 = adModuleInfo3.LIZ();
                    Intrinsics.checkNotNull(c400020FfZLIZ2);
                    AwemeRawAd awemeRawAdLIZ = c400020FfZLIZ2.LIZ();
                    Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ISearchAdHotSpotLogHelperService.class, false);
                    if (serviceFromMap != null) {
                        iSearchAdHotSpotLogHelperServiceLIZJ = (ISearchAdHotSpotLogHelperService) serviceFromMap;
                    } else {
                        iSearchAdHotSpotLogHelperServiceLIZJ = SearchAdHotSpotLogHelperService.LIZJ();
                    }
                    Intrinsics.checkNotNull(awemeRawAdLIZ);
                    C0ZHL c0zhlB0 = B0();
                    if (c0zhlB0 != null) {
                        fragment = c0zhlB0.LIZIZ;
                    }
                    C0Z14 c0z14LIZ = C0YSH.LIZ(fragment);
                    if (c0z14LIZ == null || (searchResultParam = c0z14LIZ.a) == null || (searchEnterFromPage = searchResultParam.getSearchEnterFromPage()) == null) {
                        searchEnterFromPage = "";
                    }
                    iSearchAdHotSpotLogHelperServiceLIZJ.LIZ(awemeRawAdLIZ, searchEnterFromPage);
                    return;
                }
            }
        }
        ApmAgent.monitorEvent("hotspot_slardar_failed", null, null, null);
    }

    public final void T0(C898510Z6o data) {
        SearchAdInfo adInfo;
        String adInfoList;
        Intrinsics.checkNotNullParameter(data, "data");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handleDataGenerally, feedModel: ");
        sb.append(System.identityHashCode(data));
        CachalotALog.LJ("MixDataHandleModule", StringBuilderCache.release(sb));
        J0(data);
        this.k = CollectionUtils.isEmpty(data.getBusinessData());
        BusinessConfig businessConfig = data.c;
        String searchAdFeedExtra = null;
        if (businessConfig != null) {
            adInfo = businessConfig.getAdInfo();
        } else {
            adInfo = null;
        }
        this.l = adInfo;
        if (!this.k && adInfo != null) {
            SearchAdDataService.LJI().LIZLLL();
            SearchCpmIntoFeedRefreshUtil searchCpmIntoFeedRefreshUtil = SearchCpmIntoFeedRefreshUtil.LIZ;
            String strS0 = S0();
            String keyword = getKeyword();
            String str = data.a;
            SearchAdInfo searchAdInfo = this.l;
            if (searchAdInfo != null) {
                adInfoList = searchAdInfo.getAdInfoList();
            } else {
                adInfoList = null;
            }
            SearchAdInfo searchAdInfo2 = this.l;
            if (searchAdInfo2 != null) {
                searchAdFeedExtra = searchAdInfo2.getSearchAdFeedExtra();
            }
            searchCpmIntoFeedRefreshUtil.getClass();
            SearchCpmIntoFeedRefreshUtil.LIZIZ(strS0, keyword, str, adInfoList, searchAdFeedExtra);
        }
    }

    public void Z0(C898510Z6o result) {
        FragmentActivity fragmentActivity;
        FragmentActivity fragmentActivity2;
        PageConfig pageConfig;
        String str;
        String str2;
        C0Z2H c0z2h;
        Intrinsics.checkNotNullParameter(result, "result");
        C0ZHL c0zhlB0 = B0();
        if (c0zhlB0 != null && (fragmentActivity = c0zhlB0.LIZJ) != null) {
            C0ZHL c0zhlB02 = B0();
            PageConfig pageConfig2 = null;
            if (c0zhlB02 != null) {
                fragmentActivity2 = c0zhlB02.LIZJ;
            } else {
                fragmentActivity2 = null;
            }
            if ((fragmentActivity2 instanceof FragmentActivity) && fragmentActivity2 != null) {
                C0ZHL c0zhlB03 = B0();
                if (c0zhlB03 != null) {
                    pageConfig = c0zhlB03.LJ;
                } else {
                    pageConfig = null;
                }
                boolean z = pageConfig instanceof C0Z2H;
                TabFeedManager tabFeedManagerLIZ = C1163990gHq.LIZ(fragmentActivity2);
                C0ZHL c0zhlB04 = B0();
                if (c0zhlB04 != null) {
                    pageConfig2 = c0zhlB04.LJ;
                }
                if (!(pageConfig2 instanceof C0Z2H) || (c0z2h = (C0Z2H) pageConfig2) == null || (str = c0z2h.LIZLLL) == null) {
                    str = "";
                }
                TabFeedModel tabFeedModelW40 = tabFeedManagerLIZ.w40(str);
                if (tabFeedModelW40 != null && (str2 = tabFeedModelW40.tabName) != null) {
                    ((GlobalDoodleViewModel) ViewModelProviders.of(fragmentActivity).get(str2, GlobalDoodleViewModel.class)).Yk1().setValue(C898070Z4w.LJFF(result));
                }
            }
        }
    }

    public final void V0(C898510Z6o c898510Z6o) {
        FragmentActivity fragmentActivity;
        String strLJ;
        String strLJIIIIZZ;
        SearchGuideConfig searchGuideConfig;
        PageConfig pageConfig;
        String str;
        if (c898510Z6o == null) {
            return;
        }
        C0ZHL c0zhlB0 = B0();
        InnerRelatedRecommend innerRelatedRecommend = null;
        if (c0zhlB0 != null) {
            fragmentActivity = c0zhlB0.LIZJ;
            if (fragmentActivity != null) {
                SearchViewCheckShowService.LJI().LIZJ(fragmentActivity);
                SearchViewCheckShowService.LJI().LJ(fragmentActivity);
            }
        } else {
            fragmentActivity = null;
        }
        String strR0 = R0();
        Intrinsics.checkNotNullParameter(strR0, "<set-?>");
        C1176270gbe.LJIILL = strR0;
        C900880ZFr c900880ZFr = (C900880ZFr) this.f9518m.getValue();
        C0ZHL c0zhlB02 = B0();
        String str2 = "";
        if (c0zhlB02 == null || (strLJ = C897930Z4i.LJ(c0zhlB02)) == null) {
            strLJ = "";
        }
        C0ZHL c0zhlB03 = B0();
        if (c0zhlB03 != null && (pageConfig = c0zhlB03.LJ) != null && (str = pageConfig.LIZ) != null) {
            str2 = str;
        }
        c900880ZFr.Zk1(strLJ, str2);
        C0ZHL c0zhlB04 = B0();
        Intrinsics.checkNotNull(c0zhlB04);
        C0ZDW c0zdwLIZ = C888640Ymp.LIZ(c0zhlB04.LIZJ);
        C0ZHL c0zhlB05 = B0();
        if (c0zhlB05 != null) {
            strLJIIIIZZ = C897930Z4i.LJIIIIZZ(c0zhlB05);
        } else {
            strLJIIIIZZ = null;
        }
        if (TextUtils.isEmpty(c0zdwLIZ.f)) {
            c0zdwLIZ.f = strLJIIIIZZ;
        }
        c0zdwLIZ.g = strLJIIIIZZ;
        c0zdwLIZ.c = strLJIIIIZZ;
        if (C898070Z4w.LJIIJ(c898510Z6o)) {
            IPerfService iPerfServiceLIZ = PerfServiceImpl.LIZ();
            Intrinsics.checkNotNull(fragmentActivity);
            iPerfServiceLIZ.getRoutePageReportHelper("search", fragmentActivity).addDataFailedStage(fragmentActivity, 1, "dataFailed");
            return;
        }
        BusinessConfig businessConfig = c898510Z6o.c;
        if (businessConfig != null && (searchGuideConfig = businessConfig.getSearchGuideConfig()) != null) {
            innerRelatedRecommend = searchGuideConfig.getInnerRelatedRecommend();
        }
        SearchGuideHelper.lastSearchGuideConfig = innerRelatedRecommend;
        IPerfService iPerfServiceLIZ2 = PerfServiceImpl.LIZ();
        Intrinsics.checkNotNull(fragmentActivity);
        iPerfServiceLIZ2.getRoutePageReportHelper("search", fragmentActivity).addDataArrivedStage(fragmentActivity);
    }

    public final void Y0(C898510Z6o result) {
        Boolean flatListHelperUseTransactionV2;
        String imprId;
        Intrinsics.checkNotNullParameter(result, "result");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("responseReducer, feedModel: ");
        sb.append(System.identityHashCode(result));
        CachalotALog.LJ("MixDataHandleModule", StringBuilderCache.release(sb));
        LogPbBean logPb = result.getLogPb();
        X0(result, logPb);
        if (TextUtils.isEmpty(result.a)) {
            if (logPb == null || (imprId = logPb.getImprId()) == null) {
                imprId = "";
            }
            result.a = imprId;
        }
        C1972707hK.LIZ.LJII(logPb, result.a);
        ItemMobParam.LJLIL.getClass();
        ItemMobParam itemMobParam = new ItemMobParam();
        String searchId = R0();
        Intrinsics.checkNotNullParameter(searchId, "searchId");
        itemMobParam.LJIIL = searchId;
        itemMobParam.LJII = "general_search";
        String searchKeyword = getKeyword();
        Intrinsics.checkNotNullParameter(searchKeyword, "searchKeyword");
        itemMobParam.LJFF = searchKeyword;
        IAwemeService iAwemeService = Reducer.LIZ;
        Reducer.LIZ(result, S0(), result.size(), itemMobParam);
        MixDataHandleModuleConfig mixDataHandleModuleConfigP0 = P0();
        if (mixDataHandleModuleConfigP0 != null && (flatListHelperUseTransactionV2 = mixDataHandleModuleConfigP0.getFlatListHelperUseTransactionV2()) != null) {
            FlatFeedModelToListHelperKt.LJIIIIZZ(result).i = flatListHelperUseTransactionV2.booleanValue();
        }
        Reducer.LIZIZ(result.getFlatList());
        U0(result);
        Task.callInBackground(new ACallableS408S0100000_21(result, 11));
    }

    public static void U0(C898510Z6o c898510Z6o) {
        BusinessDataItem businessDataItem;
        Object data;
        IChannelLogData iChannelLogData;
        int iIntValue;
        Integer intOrNull;
        int size;
        Object data2;
        HostData hostData;
        Map<String, Object> map;
        InterfaceC888570Ymi interfaceC888570Ymi;
        Map<String, Object> subcardCommonData;
        Map<String, String> serverLogData;
        String sendBackStr;
        ISearchData iSearchData;
        SearchCardTypeId cardTypeId;
        String str;
        JsonObject log;
        CopyOnWriteArrayList<FeedStructModel> children;
        BusinessDataItem businessDataItem2;
        JsonObject log2;
        LogControl logControl;
        Object data3;
        IChannelLogData iChannelLogData2;
        FeedStructModel feedStructModel;
        BusinessDataItem businessDataItem3;
        Object data4;
        SearchMixFeed searchMixFeed;
        BusinessDataItem next;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handleFusionCard, feedModel: ");
        sb.append(System.identityHashCode(c898510Z6o));
        CachalotALog.LJ("MixDataHandleModule", StringBuilderCache.release(sb));
        ArrayList arrayList = new ArrayList();
        FlatFeedModelToListHelperKt.LJIIIIZZ(c898510Z6o).LIZLLL(new ALambdaS905S0100000_21(arrayList, (ArrayList<FeedStructModel>) 93));
        if (arrayList.isEmpty()) {
            CachalotALog.LJ("MixDataHandleModule", "fusion card not found, skip handle");
            return;
        }
        CachalotALog.LJ("MixDataHandleModule", "start handle fusion card");
        Iterator it = arrayList.iterator();
        int i = 0;
        int i2 = 0;
        while (it.hasNext()) {
            FeedStructModel feedStructModel2 = (FeedStructModel) it.next();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("handle fusion struct: ");
            sb2.append(System.identityHashCode(feedStructModel2));
            CachalotALog.LJ("MixDataHandleModule", StringBuilderCache.release(sb2));
            CopyOnWriteArrayList<BusinessDataItem> businessData = c898510Z6o.getBusinessData();
            if (businessData != null) {
                Iterator<BusinessDataItem> it2 = businessData.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        next = it2.next();
                        if (Intrinsics.areEqual(next.getDataId(), feedStructModel2.getDataId())) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                businessDataItem = next;
            } else {
                businessDataItem = null;
            }
            BusinessDataItem businessDataItem4 = feedStructModel2.getBusinessDataItem();
            if (businessDataItem4 != null) {
                data = businessDataItem4.getData();
            } else {
                data = null;
            }
            if ((data instanceof IChannelLogData) && (iChannelLogData = (IChannelLogData) data) != null) {
                LogControl logControl2 = iChannelLogData.getLogControl();
                if (logControl2 != null) {
                    logControl2.getUploadMixCardLog();
                    CachalotALog.LJ("MixDataHandleModule", "uploadMixCardLog is not null");
                    RenderInfoItem renderInfoItem = new RenderInfoItem();
                    renderInfoItem.LJFF("11283");
                    renderInfoItem.LJI("0");
                    JsonObject jsonObject = new JsonObject();
                    jsonObject.addProperty("type", "11283");
                    renderInfoItem.LJ(jsonObject);
                    FeedStructModel feedStructModel3 = new FeedStructModel();
                    feedStructModel3.setRenderId("11283");
                    feedStructModel3.setRenderInfoItem(renderInfoItem);
                    feedStructModel3.setLayoutType(feedStructModel2.getLayoutType());
                    feedStructModel3.setLayoutInfo(feedStructModel2.getLayoutInfo());
                    feedStructModel3.setDataId(feedStructModel2.getDataId());
                    feedStructModel3.setBusinessDataItem(businessDataItem);
                    feedStructModel3.setParent(feedStructModel2);
                    BusinessDataItem businessDataItem5 = feedStructModel3.getBusinessDataItem();
                    if (businessDataItem5 != null) {
                        data4 = businessDataItem5.getData();
                    } else {
                        data4 = null;
                    }
                    if ((data4 instanceof SearchMixFeed) && (searchMixFeed = (SearchMixFeed) data4) != null) {
                        searchMixFeed.setCardUiInfo(null);
                    }
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("add fusion fake card, dataId: ");
                    sb3.append(feedStructModel3.getDataId());
                    CachalotALog.LJ("MixDataHandleModule", StringBuilderCache.release(sb3));
                    FlatFeedModelToListHelperKt.LJIIIIZZ(c898510Z6o).LIZ(feedStructModel2).LJFF(feedStructModel3, i);
                }
                if (C888560Ymh.LIZ && ((logControl = iChannelLogData.getLogControl()) == null || Boolean.valueOf(logControl.getUploadMixCardLog()) == null)) {
                    CopyOnWriteArrayList<FeedStructModel> children2 = feedStructModel2.getChildren();
                    if (children2 != null && (feedStructModel = (FeedStructModel) CollectionsKt___CollectionsKt.firstOrNull((List) children2)) != null && (businessDataItem3 = feedStructModel.getBusinessDataItem()) != null) {
                        data3 = businessDataItem3.getData();
                    } else {
                        data3 = null;
                    }
                    if ((data3 instanceof IChannelLogData) && (iChannelLogData2 = (IChannelLogData) data3) != null) {
                        iChannelLogData2.setSendBackStr(iChannelLogData.getSendBackStr());
                    }
                }
                i2++;
                BusinessDataItem businessDataItem6 = feedStructModel2.getBusinessDataItem();
                if (businessDataItem6 != null && (log = businessDataItem6.getLog()) != null && (children = feedStructModel2.getChildren()) != null) {
                    Iterator<FeedStructModel> it3 = children.iterator();
                    while (it3.hasNext()) {
                        FeedStructModel next2 = it3.next();
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("merge fusion businessDataItem.log into child(FeedStructModel): ");
                        sb4.append(System.identityHashCode(next2));
                        CachalotALog.LJ("MixDataHandleModule", StringBuilderCache.release(sb4));
                        BusinessDataItem businessDataItem7 = next2.getBusinessDataItem();
                        if ((businessDataItem7 == null || businessDataItem7.getLog() == null) && (businessDataItem2 = next2.getBusinessDataItem()) != null) {
                            businessDataItem2.setLog(new JsonObject());
                        }
                        BusinessDataItem businessDataItem8 = next2.getBusinessDataItem();
                        if (businessDataItem8 != null) {
                            log2 = businessDataItem8.getLog();
                        } else {
                            log2 = null;
                        }
                        Set<Map.Entry<String, JsonElement>> setEntrySet = log.entrySet();
                        Intrinsics.checkNotNullExpressionValue(setEntrySet, "entrySet(...)");
                        Iterator<T> it4 = setEntrySet.iterator();
                        while (it4.hasNext()) {
                            Map.Entry entry = (Map.Entry) it4.next();
                            if (log2 == null || !log2.has("it.key")) {
                                JsonElement jsonElement = (JsonElement) entry.getValue();
                                if (jsonElement instanceof JsonPrimitive) {
                                    JsonPrimitive jsonPrimitive = (JsonPrimitive) jsonElement;
                                    if (jsonPrimitive.isBoolean()) {
                                        if (log2 != null) {
                                            log2.addProperty((String) entry.getKey(), Boolean.valueOf(jsonPrimitive.getAsBoolean()));
                                        }
                                    } else if (jsonPrimitive.isNumber()) {
                                        if (log2 != null) {
                                            log2.addProperty((String) entry.getKey(), jsonPrimitive.getAsNumber());
                                        }
                                    } else if (jsonPrimitive.isString() && log2 != null) {
                                        log2.addProperty((String) entry.getKey(), jsonPrimitive.getAsString());
                                    }
                                }
                            }
                        }
                    }
                }
                if (((Boolean) SearchFusionCardRankFix.LIZ.getValue()).booleanValue()) {
                    iIntValue = i2;
                } else {
                    String id = feedStructModel2.getId();
                    if (id != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(id)) != null) {
                        iIntValue = intOrNull.intValue();
                    } else {
                        iIntValue = 0;
                    }
                }
                CopyOnWriteArrayList<FeedStructModel> children3 = feedStructModel2.getChildren();
                if (children3 != null) {
                    size = children3.size();
                } else {
                    size = 0;
                }
                CopyOnWriteArrayList<FeedStructModel> children4 = feedStructModel2.getChildren();
                if (children4 != null) {
                    Iterator<FeedStructModel> it5 = children4.iterator();
                    int i3 = 0;
                    while (it5.hasNext()) {
                        FeedStructModel next3 = it5.next();
                        int i4 = i3 + 1;
                        if (i3 < 0) {
                            CollectionsKt__CollectionsKt.throwIndexOverflow();
                        }
                        FeedStructModel feedStructModel4 = next3;
                        StringBuilder sb5 = StringBuilderCache.get();
                        sb5.append("start merge data into child(FeedStructModel): ");
                        sb5.append(System.identityHashCode(feedStructModel4));
                        CachalotALog.LJ("MixDataHandleModule", StringBuilderCache.release(sb5));
                        BusinessDataItem businessDataItem9 = feedStructModel4.getBusinessDataItem();
                        if (businessDataItem9 != null) {
                            data2 = businessDataItem9.getData();
                        } else {
                            data2 = null;
                        }
                        if ((iChannelLogData instanceof ISearchData) && (iSearchData = (ISearchData) iChannelLogData) != null && (cardTypeId = iSearchData.getCardTypeId()) != null) {
                            Map<String, String> serverLogData2 = ((ISearchData) iChannelLogData).getServerLogData();
                            if (serverLogData2 != null) {
                                str = serverLogData2.get("search_result_id");
                            } else {
                                str = null;
                            }
                            hostData = new HostData(str, cardTypeId.LIZJ(), cardTypeId.LIZIZ());
                        } else {
                            hostData = null;
                        }
                        if (data2 instanceof SearchMixFeed) {
                            if (hostData != null) {
                                ((SearchMixFeed) data2).setHostDataF(hostData);
                            }
                            SearchMixFeed searchMixFeed2 = (SearchMixFeed) data2;
                            searchMixFeed2.rankInSubList = i3;
                            searchMixFeed2.totalCountInParent = size;
                            searchMixFeed2.parentRank = iIntValue;
                            searchMixFeed2.rank = iIntValue;
                            if (i3 == 0 && (sendBackStr = iChannelLogData.getSendBackStr()) != null && sendBackStr.length() > 0) {
                                searchMixFeed2.sendBack = iChannelLogData.getSendBackStr();
                            }
                            if (i3 != size - 1) {
                                searchMixFeed2.noDivider();
                            }
                            Map<String, String> serverLogData3 = iChannelLogData.getServerLogData();
                            if (serverLogData3 != null) {
                                StringBuilder sb6 = StringBuilderCache.get();
                                sb6.append("merge fusion serverLogData into child(SearchMixFeed): ");
                                sb6.append(System.identityHashCode(data2));
                                CachalotALog.LJ("MixDataHandleModule", StringBuilderCache.release(sb6));
                                if (searchMixFeed2.getServerLogData() == null) {
                                    searchMixFeed2.setServerLogData(new HashMap());
                                }
                                Iterator<T> it6 = serverLogData3.entrySet().iterator();
                                while (it6.hasNext()) {
                                    Map.Entry entry2 = (Map.Entry) it6.next();
                                    if (entry2.getKey() != null && entry2.getValue() != null && (serverLogData = searchMixFeed2.getServerLogData()) != null) {
                                        C20224513y4.LIZJ(serverLogData, entry2.getKey(), entry2.getValue());
                                    }
                                }
                            }
                            Map<String, Object> subcardCommonData2 = iChannelLogData.getSubcardCommonData();
                            if (subcardCommonData2 != null) {
                                StringBuilder sb7 = StringBuilderCache.get();
                                sb7.append("merge fusion subcardCommonData into child(SearchMixFeed): ");
                                sb7.append(System.identityHashCode(data2));
                                CachalotALog.LJ("MixDataHandleModule", StringBuilderCache.release(sb7));
                                if (searchMixFeed2.getSubcardCommonData() == null) {
                                    searchMixFeed2.setSubcardCommonData(new HashMap());
                                }
                                Iterator<T> it7 = subcardCommonData2.entrySet().iterator();
                                while (it7.hasNext()) {
                                    Map.Entry entry3 = (Map.Entry) it7.next();
                                    if (entry3.getKey() != null && entry3.getValue() != null && (subcardCommonData = searchMixFeed2.getSubcardCommonData()) != null) {
                                        C20224513y4.LIZJ(subcardCommonData, entry3.getKey(), entry3.getValue());
                                    }
                                }
                            }
                        } else if (data2 instanceof DynamicCardData) {
                            if (hostData != null) {
                                ((DynamicCardData) data2).setHostDataF(hostData);
                            }
                            DynamicCardData dynamicCardData = (DynamicCardData) data2;
                            dynamicCardData.setRankInSubList(i3);
                            dynamicCardData.setTotalCountInParent(size);
                            dynamicCardData.setParentRank(iIntValue);
                            dynamicCardData.setRank(iIntValue);
                            if (i3 != size - 1) {
                                dynamicCardData.noDivider();
                            }
                            Map<String, String> serverLogData4 = iChannelLogData.getServerLogData();
                            if (serverLogData4 != null) {
                                StringBuilder sb8 = StringBuilderCache.get();
                                sb8.append("merge fusion serverLogData into child(DynamicCardData): ");
                                sb8.append(System.identityHashCode(data2));
                                CachalotALog.LJ("MixDataHandleModule", StringBuilderCache.release(sb8));
                                if (dynamicCardData.getServerLogData() == null) {
                                    dynamicCardData.setServerLogData(new HashMap());
                                }
                                Iterator<T> it8 = serverLogData4.entrySet().iterator();
                                while (it8.hasNext()) {
                                    Map.Entry entry4 = (Map.Entry) it8.next();
                                    if (entry4.getKey() != null && entry4.getValue() != null) {
                                        Map<String, String> serverLogData5 = dynamicCardData.getServerLogData();
                                        if (TypeIntrinsics.isMutableMap(serverLogData5) && serverLogData5 != null) {
                                            C20224513y4.LIZJ(serverLogData5, entry4.getKey(), entry4.getValue());
                                        }
                                    }
                                }
                            }
                            Map<String, Object> subcardCommonData3 = iChannelLogData.getSubcardCommonData();
                            if (subcardCommonData3 != null) {
                                StringBuilder sb9 = StringBuilderCache.get();
                                sb9.append("merge fusion subcardCommonData into child(DynamicCardData): ");
                                sb9.append(System.identityHashCode(data2));
                                CachalotALog.LJ("MixDataHandleModule", StringBuilderCache.release(sb9));
                                if (dynamicCardData.subcardCommonData == null) {
                                    dynamicCardData.subcardCommonData = new HashMap();
                                }
                                Iterator<T> it9 = subcardCommonData3.entrySet().iterator();
                                while (it9.hasNext()) {
                                    Map.Entry entry5 = (Map.Entry) it9.next();
                                    if (entry5.getKey() != null && entry5.getValue() != null && (map = dynamicCardData.subcardCommonData) != null) {
                                        C20224513y4.LIZJ(map, entry5.getKey(), entry5.getValue());
                                    }
                                }
                            }
                        }
                        if ((data2 instanceof InterfaceC888570Ymi) && (interfaceC888570Ymi = (InterfaceC888570Ymi) data2) != null) {
                            interfaceC888570Ymi.setNeedSkipRank(true);
                        }
                        Lazy lazy = CachalotALog.LIZ;
                        i3 = i4;
                    }
                }
            }
            i = 0;
        }
        Lazy lazy2 = CachalotALog.LIZ;
    }

    public static void X0(C898510Z6o result, LogPbBean logPbBean) {
        Intrinsics.checkNotNullParameter(result, "result");
        CopyOnWriteArrayList<BusinessDataItem> businessData = result.getBusinessData();
        if (businessData != null) {
            Iterator<BusinessDataItem> it = businessData.iterator();
            while (it.hasNext()) {
                Object data = it.next().getData();
                if (data instanceof ISearchData) {
                    ((ISearchData) data).setLogPbBean(logPbBean);
                }
            }
        }
    }

    public final Map<String, String> Q0(int i, String str) {
        HashMap map = new HashMap();
        if (str == null) {
            str = "";
        }
        map.put("impr_id", str);
        map.put("search_id", R0());
        map.put("search_keyword", getKeyword());
        map.put("rank", String.valueOf(i));
        map.put("enter_from", "general_search");
        map.put("search_type", "general");
        return map;
    }

    /* JADX WARN: Removed duplicated region for block: B:160:0x02ae  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x0392  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void W0(X.C898510Z6o r22, boolean r23) {
        /*
            Method dump skipped, instructions count: 1389
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.data.MixDataHandleModule.W0(X.0Z6o, boolean):void");
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.data.SearchDataHandleModule
    public final void K0(RequestType requestType, ResponseType responseType, C898510Z6o result) {
        FragmentActivity fragmentActivity;
        Fragment fragment;
        SearchResultParam searchResultParam;
        String asString;
        ISearchAsyncParamManager iSearchAsyncParamManagerLIZ;
        FragmentActivity fragmentActivity2;
        StartAutoPlayMonitorEvent startAutoPlayMonitorEvent;
        String strLJ;
        JsonElement jsonElement;
        JsonElement jsonElement2;
        InterfaceC888570Ymi interfaceC888570Ymi;
        Intrinsics.checkNotNullParameter(requestType, "requestType");
        Intrinsics.checkNotNullParameter(responseType, "responseType");
        Intrinsics.checkNotNullParameter(result, "result");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handleSearchFeedModel, feedModel: ");
        sb.append(System.identityHashCode(result));
        CachalotALog.LJ("MixDataHandleModule", StringBuilderCache.release(sb));
        super.K0(requestType, responseType, result);
        Y0(result);
        Iterator<T> it = result.getFlatList().iterator();
        while (true) {
            fragmentActivity = null;
            Object data = null;
            if (!it.hasNext()) {
                break;
            }
            BusinessDataItem businessDataItem = ((FeedStructModel) it.next()).getBusinessDataItem();
            if (businessDataItem != null) {
                data = businessDataItem.getData();
            }
            if (this.h != null && (!(data instanceof InterfaceC888570Ymi) || (interfaceC888570Ymi = (InterfaceC888570Ymi) data) == null || !interfaceC888570Ymi.getNeedSkipRank())) {
                this.g++;
            }
            if (data instanceof DynamicCardData) {
                ((DynamicCardData) data).setRank(this.g);
            } else if (data instanceof SearchMixFeed) {
                ((SearchMixFeed) data).rank = this.g;
            }
            this.h = data;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("realHandleMixData, feedModel: ");
        sb2.append(System.identityHashCode(result));
        CachalotALog.LJ("MixDataHandleModule", StringBuilderCache.release(sb2));
        try {
            W0(result, false);
            C0YYD.LIZIZ(result);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ui.fee1.mod1.pag.mod.dat.mix10", "rea1hmixd", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        this.k = CollectionUtils.isEmpty(result.getFlatList());
        T0(result);
        C0ZHL c0zhlB0 = B0();
        if (c0zhlB0 != null) {
            fragment = c0zhlB0.LIZIZ;
        } else {
            fragment = null;
        }
        C0Z14 c0z14LIZ = C0YSH.LIZ(fragment);
        if (c0z14LIZ != null) {
            searchResultParam = c0z14LIZ.a;
        } else {
            searchResultParam = null;
        }
        C1184960gpf c1184960gpfLIZIZ = C1184950gpe.LIZIZ(searchResultParam);
        c1184960gpfLIZIZ.LIZJ(result.getFlatList().size());
        c1184960gpfLIZIZ.LIZIZ(R0());
        c1184960gpfLIZIZ.LIZ();
        Lazy lazy = CachalotALog.LIZ;
        Gson gson = C898070Z4w.LIZ;
        JsonObject log = result.getLog();
        if (log != null && (jsonElement2 = log.get("impr_id")) != null) {
            asString = jsonElement2.getAsString();
        } else {
            asString = null;
        }
        SearchBackToFeedManager.LIZ(asString);
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ISearchAsyncParamManager.class, false);
        if (serviceFromMap != null) {
            iSearchAsyncParamManagerLIZ = (ISearchAsyncParamManager) serviceFromMap;
        } else {
            iSearchAsyncParamManagerLIZ = SearchAsyncAdParamManagerImpl.LIZ();
        }
        if (iSearchAsyncParamManagerLIZ != null) {
            iSearchAsyncParamManagerLIZ.setLastSearchFeedRequestTimeStamp(System.currentTimeMillis());
            C0ZHL c0zhlB02 = B0();
            if (c0zhlB02 != null) {
                strLJ = C897930Z4i.LJ(c0zhlB02);
            } else {
                strLJ = null;
            }
            iSearchAsyncParamManagerLIZ.updateKeywordAndSatiParam(strLJ);
            JsonObject businessConfigJson = result.getBusinessConfigJson();
            if (businessConfigJson != null && (jsonElement = businessConfigJson.get("sati_param_for_pitaya")) != null && (jsonElement instanceof JsonObject)) {
                String string = jsonElement.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                if (string.length() > 0) {
                    iSearchAsyncParamManagerLIZ.setLatestSatiParamForPitaya(jsonElement.toString());
                }
            }
        }
        if (requestType == RequestType.REFRESH) {
            Z0(result);
            if (MonitorSearchAutoPlayEventExperiment.LIZIZ) {
                C0ZHL c0zhlB03 = B0();
                if (c0zhlB03 != null) {
                    fragmentActivity2 = c0zhlB03.LIZJ;
                } else {
                    fragmentActivity2 = null;
                }
                C868310Xv8 c868310Xv8LIZIZ = C885620Yhx.LIZIZ(fragmentActivity2);
                if (c868310Xv8LIZIZ != null && (startAutoPlayMonitorEvent = c868310Xv8LIZIZ.a) != null) {
                    startAutoPlayMonitorEvent.LJJJJL(R0());
                }
            }
            if (SearchInputBarAiConfig.LIZ().getEnable()) {
                AISearchBarStateViewModel.Companion companion = AISearchBarStateViewModel.Companion;
                C0ZHL c0zhlB04 = B0();
                if (c0zhlB04 != null) {
                    fragmentActivity = c0zhlB04.LIZJ;
                }
                companion.getClass();
                AISearchBarStateViewModel.Companion.LIZ(fragmentActivity).cl1().setValue(R0());
            }
        }
    }
}
