package com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.data;

import X.C0YSH;
import X.C0Z2H;
import X.C0Z4H;
import X.C0ZHL;
import X.C1178580gfN;
import X.C1182980gmT;
import X.C1189170gwS;
import X.C880410YYy;
import X.C880420YYz;
import X.C888620Ymn;
import X.C897930Z4i;
import X.C898510Z6o;
import X.C899580ZAr;
import X.InterfaceC1331780keT;
import X.InterfaceC894640YwV;
import X.InterfaceC897950Z4k;
import androidx.activity.result.ActivityResultCaller;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.discover.metrics.SearchResultShowEvent;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.PageConfig;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.RequestType;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.ResponseType;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.keyword.SearchKeywordViewModel;
import com.ss.android.ugc.aweme.search.mob.ISearchCommonMobParamProvider;
import com.ss.android.ugc.aweme.search.mob.SearchCommonMobParam;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.aweme.search.model.card.ISearchData;
import com.ss.ugc.android.cachalot.core.model.BusinessDataItem;
import com.ss.ugc.android.cachalot.core.model.FeedModel;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import com.ss.ugc.android.cachalot.core.util.CachalotALog;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* loaded from: classes15.dex */
public class SearchDataHandleModule extends BaseModule implements InterfaceC894640YwV {
    public static final /* synthetic */ int e = 0;
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 659));

    public boolean L0() {
        return true;
    }

    public C888620Ymn I0() {
        return new C888620Ymn(this);
    }

    public void LLL(FeedModel feedModel) {
        M0(false, feedModel);
    }

    public void Y(FeedModel feedModel) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("processStruct, feedModel: ");
        sb.append(System.identityHashCode(feedModel));
        CachalotALog.LJ("SearchDataHandleModule", StringBuilderCache.release(sb));
        M0(false, feedModel);
    }

    public final void J0(C898510Z6o c898510Z6o) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handleData, feedModel: ");
        sb.append(System.identityHashCode(c898510Z6o));
        CachalotALog.LJ("SearchDataHandleModule", StringBuilderCache.release(sb));
        try {
            N0(c898510Z6o);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.d.ui.fee1.mod1.pag.mod.dat.sea419", "hd", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public void LLLLLLLZIL(C0ZHL moduleContext) {
        C0Z4H c0z4h;
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        super.LLLLLLLZIL(moduleContext);
        IModule iModuleLIZ = moduleContext.LIZLLL.LIZ("network");
        if ((iModuleLIZ instanceof C0Z4H) && (c0z4h = (C0Z4H) iModuleLIZ) != null) {
            c0z4h.E((C888620Ymn) this.d.getValue());
        }
    }

    public void N0(C898510Z6o c898510Z6o) {
        JsonObject jsonObjectLIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("realHandleData, feedModel: ");
        sb.append(System.identityHashCode(c898510Z6o));
        CachalotALog.LJ("SearchDataHandleModule", StringBuilderCache.release(sb));
        C0ZHL c0zhlB0 = B0();
        Fragment fragment = null;
        if (c0zhlB0 != null) {
            fragment = c0zhlB0.LIZIZ;
        }
        if (C0YSH.LIZ(fragment) != null) {
            C1182980gmT c1182980gmT = C1182980gmT.LIZ;
            SearchResultShowEvent searchResultShowEventLJIIIZ = C1182980gmT.LJIIIZ(D0());
            searchResultShowEventLJIIIZ.LJIILL(c898510Z6o);
            if (c898510Z6o != null && (jsonObjectLIZJ = c898510Z6o.LIZJ()) != null) {
                searchResultShowEventLJIIIZ.LJJLIIIJ = jsonObjectLIZJ;
            }
        }
        M0(true, c898510Z6o);
    }

    public void M0(boolean z, FeedModel feedModel) {
        Object data;
        Object data2;
        Object data3;
        Object data4;
        Object data5;
        int iIntValue;
        Object data6;
        Map<String, String> layoutInfo;
        Object data7;
        InterfaceC1331780keT interfaceC1331780keT;
        String str;
        C898510Z6o c898510Z6o;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onProcessData, feedModel: ");
        sb.append(System.identityHashCode(feedModel));
        CachalotALog.LJ("SearchDataHandleModule", StringBuilderCache.release(sb));
        if (feedModel == null) {
            return;
        }
        CachalotALog.LJ("SearchDataHandleModule", "requestId start");
        long jCurrentTimeMillis = System.currentTimeMillis();
        LogPbBean logPb = feedModel.getLogPb();
        for (FeedStructModel feedStructModel : feedModel.getFlatList()) {
            feedStructModel.setLogPbBean(logPb);
            BusinessDataItem businessDataItem = feedStructModel.getBusinessDataItem();
            String cardId = null;
            if (businessDataItem != null) {
                data = businessDataItem.getData();
            } else {
                data = null;
            }
            if (data instanceof InterfaceC1331780keT) {
                BusinessDataItem businessDataItem2 = feedStructModel.getBusinessDataItem();
                if (businessDataItem2 != null) {
                    data7 = businessDataItem2.getData();
                } else {
                    data7 = null;
                }
                if ((data7 instanceof InterfaceC1331780keT) && (interfaceC1331780keT = (InterfaceC1331780keT) data7) != null) {
                    if ((feedModel instanceof C898510Z6o) && (c898510Z6o = (C898510Z6o) feedModel) != null) {
                        str = c898510Z6o.a;
                    } else {
                        str = null;
                    }
                    interfaceC1331780keT.setRequestId(str);
                }
            }
            BusinessDataItem businessDataItem3 = feedStructModel.getBusinessDataItem();
            if (businessDataItem3 != null) {
                data2 = businessDataItem3.getData();
            } else {
                data2 = null;
            }
            if (data2 instanceof ISearchData) {
                BusinessDataItem businessDataItem4 = feedStructModel.getBusinessDataItem();
                if (businessDataItem4 != null) {
                    data5 = businessDataItem4.getData();
                } else {
                    data5 = null;
                }
                Intrinsics.checkNotNull(data5, "null cannot be cast to non-null type com.ss.android.ugc.aweme.search.model.card.ISearchData");
                ISearchData iSearchData = (ISearchData) data5;
                Integer layoutType = feedStructModel.getLayoutType();
                if (layoutType != null) {
                    iIntValue = layoutType.intValue();
                } else {
                    iIntValue = -1;
                }
                iSearchData.setLayoutType(iIntValue);
                BusinessDataItem businessDataItem5 = feedStructModel.getBusinessDataItem();
                if (businessDataItem5 != null) {
                    data6 = businessDataItem5.getData();
                } else {
                    data6 = null;
                }
                Intrinsics.checkNotNull(data6, "null cannot be cast to non-null type com.ss.android.ugc.aweme.search.model.card.ISearchData");
                ISearchData iSearchData2 = (ISearchData) data6;
                FeedStructModel feedStructModelM1036getParent = feedStructModel.m1036getParent();
                if (feedStructModelM1036getParent != null) {
                    layoutInfo = feedStructModelM1036getParent.getLayoutInfo();
                } else {
                    layoutInfo = null;
                }
                iSearchData2.setParentLayoutInfo(TypeIntrinsics.asMutableMap(layoutInfo));
            }
            BusinessDataItem businessDataItem6 = feedStructModel.getBusinessDataItem();
            if (businessDataItem6 != null) {
                data3 = businessDataItem6.getData();
            } else {
                data3 = null;
            }
            if (data3 instanceof ISearchData) {
                BusinessDataItem businessDataItem7 = feedStructModel.getBusinessDataItem();
                if (businessDataItem7 != null) {
                    data4 = businessDataItem7.getData();
                } else {
                    data4 = null;
                }
                Intrinsics.checkNotNull(data4, "null cannot be cast to non-null type com.ss.android.ugc.aweme.search.model.card.ISearchData");
                ISearchData iSearchData3 = (ISearchData) data4;
                BusinessDataItem businessDataItem8 = feedStructModel.getBusinessDataItem();
                if (businessDataItem8 != null) {
                    cardId = businessDataItem8.getCardId();
                }
                iSearchData3.setCardIdInOut(cardId);
            }
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("requestId end, ");
        sb2.append(System.currentTimeMillis() - jCurrentTimeMillis);
        CachalotALog.LJ("SearchDataHandleModule", StringBuilderCache.release(sb2));
    }

    public void K0(RequestType requestType, ResponseType responseType, C898510Z6o result) {
        String asString;
        JsonElement jsonElement;
        int iHashCode;
        ActivityResultCaller activityResultCaller;
        int pageIndex;
        String imprId;
        String str;
        PageConfig pageConfig;
        String str2;
        PageConfig pageConfig2;
        String str3;
        String enterSearchFrom;
        PageConfig pageConfig3;
        String str4;
        PageConfig pageConfig4;
        String str5;
        PageConfig pageConfig5;
        String str6;
        PageConfig pageConfig6;
        PageConfig pageConfig7;
        C0Z2H c0z2h;
        String str7;
        C0Z2H c0z2h2;
        Integer num;
        C0Z2H c0z2h3;
        C0Z2H c0z2h4;
        C0Z2H c0z2h5;
        SearchResultParam searchResultParamLJIIIZ;
        SearchEnterParam searchEnterParam;
        C0Z2H c0z2h6;
        C0Z2H c0z2h7;
        FragmentActivity fragmentActivity;
        C899580ZAr value;
        InterfaceC897950Z4k interfaceC897950Z4k;
        int iHashCode2;
        FragmentActivity fragmentActivity2;
        FragmentActivity fragmentActivity3;
        Intrinsics.checkNotNullParameter(requestType, "requestType");
        Intrinsics.checkNotNullParameter(responseType, "responseType");
        Intrinsics.checkNotNullParameter(result, "result");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handleSearchFeedModel, feedModel: ");
        sb.append(System.identityHashCode(result));
        CachalotALog.LJ("SearchDataHandleModule", StringBuilderCache.release(sb));
        result.LJIIL();
        if (requestType == RequestType.REFRESH) {
            Fragment fragment = null;
            if (L0()) {
                C1178580gfN c1178580gfN = C1178580gfN.LIZ;
                C0ZHL c0zhlB0 = B0();
                int iIntValue = 0;
                if (c0zhlB0 != null && (fragmentActivity3 = c0zhlB0.LIZJ) != null) {
                    iHashCode = fragmentActivity3.hashCode();
                } else {
                    iHashCode = 0;
                }
                ISearchCommonMobParamProvider iSearchCommonMobParamProviderLIZIZ = c1178580gfN.LIZIZ(iHashCode);
                ISearchCommonMobParamProvider iSearchCommonMobParamProvider = iSearchCommonMobParamProviderLIZIZ;
                if (iSearchCommonMobParamProviderLIZIZ == null) {
                    C1189170gwS c1189170gwS = new C1189170gwS();
                    C0ZHL c0zhlB02 = B0();
                    if (c0zhlB02 != null && (fragmentActivity2 = c0zhlB02.LIZJ) != null) {
                        iHashCode2 = fragmentActivity2.hashCode();
                    } else {
                        iHashCode2 = 0;
                    }
                    c1178580gfN.LIZLLL(iHashCode2, c1189170gwS);
                    iSearchCommonMobParamProvider = c1189170gwS;
                }
                C0ZHL c0zhlB03 = B0();
                if (c0zhlB03 != null) {
                    activityResultCaller = c0zhlB03.LIZIZ;
                } else {
                    activityResultCaller = null;
                }
                if ((activityResultCaller instanceof InterfaceC897950Z4k) && (interfaceC897950Z4k = (InterfaceC897950Z4k) activityResultCaller) != null) {
                    pageIndex = interfaceC897950Z4k.getPageIndex();
                } else {
                    pageIndex = 0;
                }
                SearchCommonMobParam searchCommonMobParam = new SearchCommonMobParam();
                LogPbBean logPb = result.getLogPb();
                if (logPb != null) {
                    imprId = logPb.getImprId();
                } else {
                    imprId = null;
                }
                String str8 = "";
                if (imprId == null) {
                    imprId = "";
                }
                searchCommonMobParam.LIZ = imprId;
                C0ZHL c0zhlB04 = B0();
                if (c0zhlB04 == null || (fragmentActivity = c0zhlB04.LIZJ) == null || (value = ((SearchKeywordViewModel) ViewModelProviders.of(fragmentActivity).get(SearchKeywordViewModel.class)).Yk1().getValue()) == null || (str = value.LIZ) == null) {
                    str = "";
                }
                searchCommonMobParam.LIZIZ = str;
                searchCommonMobParam.LIZJ = result.getLog();
                C0ZHL c0zhlB05 = B0();
                if (c0zhlB05 != null) {
                    pageConfig = c0zhlB05.LJ;
                } else {
                    pageConfig = null;
                }
                if (!(pageConfig instanceof C0Z2H) || (c0z2h7 = (C0Z2H) pageConfig) == null || (str2 = c0z2h7.LIZLLL) == null) {
                    str2 = "";
                }
                searchCommonMobParam.LIZLLL = str2;
                C0ZHL c0zhlB06 = B0();
                if (c0zhlB06 != null) {
                    pageConfig2 = c0zhlB06.LJ;
                } else {
                    pageConfig2 = null;
                }
                if (!(pageConfig2 instanceof C0Z2H) || (c0z2h6 = (C0Z2H) pageConfig2) == null || (str3 = c0z2h6.LIZLLL) == null) {
                    str3 = "";
                }
                searchCommonMobParam.LJ = str3;
                C0ZHL c0zhlB07 = B0();
                if (c0zhlB07 == null || (searchResultParamLJIIIZ = C897930Z4i.LJIIIZ(c0zhlB07)) == null || (searchEnterParam = searchResultParamLJIIIZ.getSearchEnterParam()) == null || (enterSearchFrom = searchEnterParam.getEnterSearchFrom()) == null) {
                    enterSearchFrom = "";
                }
                searchCommonMobParam.setEntranceEnterFrom(enterSearchFrom);
                C0ZHL c0zhlB08 = B0();
                if (c0zhlB08 != null) {
                    pageConfig3 = c0zhlB08.LJ;
                } else {
                    pageConfig3 = null;
                }
                if (!(pageConfig3 instanceof C0Z2H) || (c0z2h5 = (C0Z2H) pageConfig3) == null || (str4 = c0z2h5.LJFF) == null) {
                    str4 = "";
                }
                searchCommonMobParam.setResultEnterFrom(str4);
                C0ZHL c0zhlB09 = B0();
                if (c0zhlB09 != null) {
                    pageConfig4 = c0zhlB09.LJ;
                } else {
                    pageConfig4 = null;
                }
                if (!(pageConfig4 instanceof C0Z2H) || (c0z2h4 = (C0Z2H) pageConfig4) == null || (str5 = c0z2h4.LIZJ) == null) {
                    str5 = "";
                }
                searchCommonMobParam.setSearchLabel(str5);
                C0ZHL c0zhlB010 = B0();
                if (c0zhlB010 != null) {
                    pageConfig5 = c0zhlB010.LJ;
                } else {
                    pageConfig5 = null;
                }
                if (!(pageConfig5 instanceof C0Z2H) || (c0z2h3 = (C0Z2H) pageConfig5) == null || (str6 = c0z2h3.LJI) == null) {
                    str6 = "";
                }
                searchCommonMobParam.setSearchType(str6);
                C0ZHL c0zhlB011 = B0();
                if (c0zhlB011 != null) {
                    pageConfig6 = c0zhlB011.LJ;
                } else {
                    pageConfig6 = null;
                }
                if ((pageConfig6 instanceof C0Z2H) && (c0z2h2 = (C0Z2H) pageConfig6) != null && (num = c0z2h2.LJII) != null) {
                    iIntValue = num.intValue();
                }
                searchCommonMobParam.setSearchTypeInt(iIntValue);
                iSearchCommonMobParamProvider.LIZLLL(pageIndex, searchCommonMobParam);
                C0ZHL c0zhlB012 = B0();
                if (c0zhlB012 != null) {
                    pageConfig7 = c0zhlB012.LJ;
                } else {
                    pageConfig7 = null;
                }
                if ((pageConfig7 instanceof C0Z2H) && (c0z2h = (C0Z2H) pageConfig7) != null && (str7 = c0z2h.LIZLLL) != null) {
                    str8 = str7;
                }
                iSearchCommonMobParamProvider.setMobParamByTabType(str8, searchCommonMobParam);
            }
            JsonObject log = result.getLog();
            if (log != null && (jsonElement = log.get("search_id")) != null) {
                asString = jsonElement.getAsString();
            } else {
                asString = null;
            }
            C0ZHL c0zhlB013 = B0();
            if (c0zhlB013 != null) {
                fragment = c0zhlB013.LIZIZ;
            }
            C880420YYz c880420YYzLIZ = C880410YYy.LIZ(fragment);
            if (c880420YYzLIZ != null) {
                c880420YYzLIZ.a = asString;
            }
        }
    }
}
