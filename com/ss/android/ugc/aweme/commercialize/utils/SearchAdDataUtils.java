package com.ss.android.ugc.aweme.commercialize.utils;

import X.AbstractC20793016Ib;
import X.C0YG3;
import X.C0YOR;
import X.C0YOZ;
import X.C0Z8X;
import X.C1975207hj;
import X.C19779812Kj;
import X.C19810812Wh;
import X.C19818112Zc;
import X.C1B0H;
import X.C21400218iD;
import X.C21403418ij;
import X.C3190015l;
import X.C400020FfZ;
import X.C8398039t;
import X.C861680XkR;
import X.C895310Yxa;
import X.C930390aD4;
import X.InterfaceC1572150quA;
import X.InterfaceC1992507kW;
import X.InterfaceC888420YmT;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.UserIdCompat;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.search.experiment.SearchAdEcomSceneIdExperiment;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.commercialize.depend.CommercialFlowFeedDependImpl;
import com.ss.android.ugc.aweme.commercialize.model.SearchData;
import com.ss.android.ugc.aweme.commercialize.model.SearchQualityOptimization;
import com.ss.android.ugc.aweme.commercialize.model.feed.model.AdLynxContainerModel;
import com.ss.android.ugc.aweme.commercialize.search.service.SearchAdDataService;
import com.ss.android.ugc.aweme.commercialize.service.ISendTrackService;
import com.ss.android.ugc.aweme.discover.mixfeed.DynamicPatch;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchCardUiInfo;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchMixFeed;
import com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity;
import com.ss.android.ugc.aweme.discover.model.SearchLiveStruct;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.AwemeTextLabelModel;
import com.ss.android.ugc.aweme.feed.model.search.SearchMergedLogData;
import com.ss.android.ugc.aweme.live.utils.AwemeUtilsKt;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.search.dynamic.base.model.DynamicCardData;
import com.ss.android.ugc.aweme.search.ecommerce.api.EcommerceService;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.mob.SearchResultClickMobEvent;
import com.ss.android.ugc.aweme.search.mob.SearchResultShowMobEvent;
import com.ss.android.ugc.aweme.search.model.SearchDynamicPatch;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.ugc.android.cachalot.core.model.BusinessDataItem;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes15.dex */
public final class SearchAdDataUtils implements C0YG3 {
    public static final SearchAdDataUtils INSTANCE = new SearchAdDataUtils();

    @JvmStatic
    public static final String getFrontAdFirstShowtime() {
        Map<String, Long> mapLIZIZ = SearchAdDataService.LJI().LIZIZ();
        if (mapLIZIZ != null && !mapLIZIZ.isEmpty()) {
            JSONArray jSONArray = new JSONArray();
            for (Map.Entry<String, Long> entry : mapLIZIZ.entrySet()) {
                String key = entry.getKey();
                long jLongValue = entry.getValue().longValue();
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("creative_id", key);
                jSONObject.put("first_showtime_ts", jLongValue);
                jSONArray.put(jSONObject);
            }
            return jSONArray.toString();
        }
        return null;
    }

    @Override // X.C0YG3
    public long getLiveRoomAnchorIdLongOuter(Aweme aweme) {
        return getLiveRoomAnchorIdLong(aweme);
    }

    @Override // X.C0YG3
    public String getLiveRoomAnchorIdOuter(Aweme aweme) {
        return getLiveRoomAnchorId(aweme);
    }

    @Override // X.C0YG3
    public Long getLiveRoomIdOuter(Aweme aweme) {
        return getLiveRoomId(aweme);
    }

    private final boolean shouldShowAdLynxBottomButton(AwemeRawAd awemeRawAd) {
        if (awemeRawAd != null && awemeRawAd.getOutFlowButtonStyle() == 3) {
            return true;
        }
        return false;
    }

    @Override // X.C0YG3
    public Map<String, Object> getAdExtraData(String str) {
        if (str == null) {
            return null;
        }
        return C21403418ij.LIZ(str);
    }

    public final boolean shouldShowAdLynxBottomView(AwemeRawAd awemeRawAd) {
        if (!shouldShowAdLynxBottomButton(awemeRawAd) && !shouldShowOutflowCouponLynxView(awemeRawAd)) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final boolean isAd(SearchAggregateCommodity searchAggregateCommodity) {
        Intrinsics.checkNotNullParameter(searchAggregateCommodity, "searchAggregateCommodity");
        if (searchAggregateCommodity.getAwemeRawAd() != null) {
            return true;
        }
        return C1975207hj.LIZ(searchAggregateCommodity.getAweme());
    }

    private final boolean isBrandData(SearchMixFeed searchMixFeed) {
        C0YOR adModuleInfo;
        Integer numLIZJ;
        if (searchMixFeed.getAdModuleInfo() == null || (adModuleInfo = searchMixFeed.getAdModuleInfo()) == null || (numLIZJ = adModuleInfo.LIZJ()) == null || numLIZJ.intValue() != 6) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final boolean isSearchAdDownloadNormal(SearchMixFeed mixFeed) {
        Integer numLIZJ;
        Intrinsics.checkNotNullParameter(mixFeed, "mixFeed");
        C0YOR adModuleInfo = mixFeed.getAdModuleInfo();
        if (adModuleInfo == null || (numLIZJ = adModuleInfo.LIZJ()) == null || numLIZJ.intValue() != 24) {
            return false;
        }
        return true;
    }

    public final boolean shouldQualityOptimization(AwemeRawAd awemeRawAd) {
        SearchData searchAdData;
        SearchQualityOptimization qualityOptimization;
        if (awemeRawAd == null || (searchAdData = awemeRawAd.getSearchAdData()) == null || (qualityOptimization = searchAdData.getQualityOptimization()) == null) {
            return false;
        }
        return qualityOptimization.getEnable();
    }

    public final boolean shouldShowAdBottomBar(AwemeRawAd awemeRawAd) {
        if (awemeRawAd == null) {
            return false;
        }
        if (awemeRawAd.getOutFlowButtonStyle() != 2 && awemeRawAd.getOutFlowButtonStyle() != 1) {
            return false;
        }
        return true;
    }

    public final boolean shouldShowAdLynxLiveCardView(Aweme aweme) {
        AwemeRawAd awemeRawAdLIZIZ;
        String lynxButtonUrl = null;
        if (aweme != null && AwemeRawAdExtensions.LIZIZ(aweme) != null) {
            if (aweme != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null) {
                lynxButtonUrl = awemeRawAdLIZIZ.getLynxButtonUrl();
            }
            if (!TextUtils.isEmpty(lynxButtonUrl)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean shouldShowAdLynxSmallLiveCard(Aweme aweme) {
        AwemeRawAd awemeRawAdLIZIZ;
        AwemeRawAd awemeRawAdLIZIZ2;
        if (aweme != null) {
            awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
        } else {
            awemeRawAdLIZIZ = null;
        }
        if (!shouldShowAdLynxLiveCardView(awemeRawAdLIZIZ) || aweme == null || (awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme)) == null || awemeRawAdLIZIZ2.getOutFlowButtonStyle() != 3) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final List<AwemeRawAd> extractAwemeRawAdList(List<? extends SearchMixFeed> searchMixFeeds) {
        Intrinsics.checkNotNullParameter(searchMixFeeds, "searchMixFeeds");
        if (searchMixFeeds.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = searchMixFeeds.iterator();
        while (it.hasNext()) {
            INSTANCE.extractAweme(arrayList, it.next());
        }
        return arrayList;
    }

    @JvmStatic
    public static final List<AwemeRawAd> extractAwemeRawAdListInCachalot(List<BusinessDataItem> list) {
        if (list != null && !list.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                INSTANCE.extractAweme(arrayList, ((BusinessDataItem) it.next()).getData());
            }
            return arrayList;
        }
        return null;
    }

    @JvmStatic
    public static final Long getLiveRoomId(Aweme aweme) {
        User author;
        if (aweme != null) {
            if (AwemeUtilsKt.LIZ(aweme) != null) {
                Room roomLIZ = AwemeUtilsKt.LIZ(aweme);
                if (roomLIZ == null) {
                    return null;
                }
                return Long.valueOf(roomLIZ.getId());
            }
            if (aweme != null && (author = aweme.getAuthor()) != null && author.isLive()) {
                User author2 = aweme.getAuthor();
                Intrinsics.checkNotNull(author2);
                return Long.valueOf(author2.roomId);
            }
        }
        return 0L;
    }

    @JvmStatic
    public static final void handleLiveTabReceived(List<? extends Object> list) {
        Aweme liveAweme;
        AwemeRawAd awemeRawAdLIZIZ;
        if (list != null) {
            for (Object obj : list) {
                if ((obj instanceof SearchLiveStruct) && (liveAweme = ((SearchLiveStruct) obj).getLiveAweme()) != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(liveAweme)) != null) {
                    C0YOZ c0yoz = C0YOZ.LIZ;
                    if (!TextUtils.isEmpty(awemeRawAdLIZIZ.getCreativeIdStr())) {
                        C0YOZ.LIZIZ(c0yoz, awemeRawAdLIZIZ, null, 40056, 0, null, 0, 56);
                        C0YOZ.LIZJ(awemeRawAdLIZIZ);
                    }
                }
            }
        }
    }

    @JvmStatic
    public static final boolean isSearchAdBid(SearchMixFeed mixFeed) {
        Aweme aweme;
        AwemeRawAd awemeRawAdLIZIZ;
        Intrinsics.checkNotNullParameter(mixFeed, "mixFeed");
        Aweme aweme2 = mixFeed.getAweme();
        if (aweme2 != null && aweme2.isAd() && (aweme = mixFeed.getAweme()) != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null && awemeRawAdLIZIZ.getAdStyleType() == 0) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final boolean isSearchAdDownloadStrong(SearchMixFeed mixFeed) {
        Aweme aweme;
        AwemeRawAd awemeRawAdLIZIZ;
        Intrinsics.checkNotNullParameter(mixFeed, "mixFeed");
        Aweme aweme2 = mixFeed.getAweme();
        if (aweme2 != null && aweme2.isAd() && (aweme = mixFeed.getAweme()) != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null && awemeRawAdLIZIZ.getAdStyleType() == 23 && mixFeed.getFeedType() != 65514) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final boolean isSearchAdHotSpotBrand(SearchMixFeed mixFeed) {
        C0YOR adModuleInfo;
        Integer numLIZJ;
        Intrinsics.checkNotNullParameter(mixFeed, "mixFeed");
        if (mixFeed.getFeedType() != 65469 || (adModuleInfo = mixFeed.getAdModuleInfo()) == null || (numLIZJ = adModuleInfo.LIZJ()) == null || numLIZJ.intValue() != 14) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final boolean isShortVideoBrandSearchAd(AwemeRawAd awemeRawAd) {
        if (awemeRawAd != null) {
            if (awemeRawAd.getAdStyleType() == 3 || awemeRawAd.getAdStyleType() == 4 || awemeRawAd.getAdStyleType() == 13 || awemeRawAd.getAdStyleType() == 15 || awemeRawAd.getAdStyleType() == 28) {
                return true;
            }
            return false;
        }
        return false;
    }

    private final boolean shouldShowOutflowCouponLynxView(AwemeRawAd awemeRawAd) {
        List<AdLynxContainerModel> adLynxContainerModel;
        if (awemeRawAd != null && awemeRawAd.getOutFlowButtonStyle() == 3 && (adLynxContainerModel = awemeRawAd.getAdLynxContainerModel()) != null) {
            Iterator<T> it = adLynxContainerModel.iterator();
            if (it.hasNext() && ((AdLynxContainerModel) it.next()).getLynxType() == 2) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean shouldQualityOptimizationLongButton(AwemeRawAd awemeRawAd) {
        SearchData searchAdData;
        SearchQualityOptimization qualityOptimization;
        SearchData searchAdData2;
        SearchQualityOptimization qualityOptimization2;
        if (awemeRawAd == null || (searchAdData = awemeRawAd.getSearchAdData()) == null || (qualityOptimization = searchAdData.getQualityOptimization()) == null || !qualityOptimization.getEnable() || (searchAdData2 = awemeRawAd.getSearchAdData()) == null || (qualityOptimization2 = searchAdData2.getQualityOptimization()) == null || !qualityOptimization2.getShouldShowLongConvertButton()) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final String getLiveRoomAnchorId(Aweme aweme) {
        User author;
        String uid = null;
        if (aweme != null) {
            Room roomLIZ = AwemeUtilsKt.LIZ(aweme);
            if (roomLIZ != null && roomLIZ.getOwner() != null) {
                com.bytedance.android.live.base.model.user.User owner = roomLIZ.getOwner();
                if (owner == null) {
                    return null;
                }
                return owner.getIdString();
            }
            if (aweme != null && (author = aweme.getAuthor()) != null && author.isLive()) {
                User author2 = aweme.getAuthor();
                if (author2 != null) {
                    uid = author2.getUid();
                }
                if (!TextUtils.isEmpty(uid)) {
                    User author3 = aweme.getAuthor();
                    Intrinsics.checkNotNull(author3);
                    return author3.getUid();
                }
                return "";
            }
            return "";
        }
        return "";
    }

    @JvmStatic
    public static final long getLiveRoomAnchorIdLong(Aweme aweme) {
        User author;
        User author2;
        String uid;
        String uid2 = null;
        if (aweme != null) {
            Room roomLIZ = AwemeUtilsKt.LIZ(aweme);
            if (roomLIZ != null && roomLIZ.getOwner() != null) {
                UserIdCompat.Companion companion = UserIdCompat.Companion;
                com.bytedance.android.live.base.model.user.User owner = roomLIZ.getOwner();
                if (owner != null) {
                    uid2 = owner.getIdString();
                }
                return companion.toAwemeUserId(uid2);
            }
            if (aweme != null && (author = aweme.getAuthor()) != null && author.isLive()) {
                User author3 = aweme.getAuthor();
                if (author3 != null) {
                    uid2 = author3.getUid();
                }
                if (!TextUtils.isEmpty(uid2) && (author2 = aweme.getAuthor()) != null && (uid = author2.getUid()) != null) {
                    return Long.parseLong(uid);
                }
                return 0L;
            }
            return 0L;
        }
        return 0L;
    }

    public final boolean shouldShowAdLynxLiveCardView(AwemeRawAd awemeRawAd) {
        boolean z = false;
        if (awemeRawAd == null) {
            return false;
        }
        String lynxButtonUrl = awemeRawAd.getLynxButtonUrl();
        List<AdLynxContainerModel> adLynxContainerModel = awemeRawAd.getAdLynxContainerModel();
        if (adLynxContainerModel != null) {
            for (AdLynxContainerModel adLynxContainerModel2 : adLynxContainerModel) {
                if (adLynxContainerModel2 != null && (adLynxContainerModel2.getLynxType() == 103 || adLynxContainerModel2.getLynxType() == 104)) {
                    lynxButtonUrl = adLynxContainerModel2.getTemplateUrl();
                }
            }
        }
        if (lynxButtonUrl == null || lynxButtonUrl.length() == 0) {
            z = true;
        }
        return !z;
    }

    @Override // X.C0YG3
    public void sendThirdLogOuter(AwemeRawAd awemeRawAd, boolean z) {
        sendThirdLog(awemeRawAd, z);
    }

    public final void addAdExtraData(Aweme aweme, C19810812Wh adLog) {
        String creativeIdStr;
        Intrinsics.checkNotNullParameter(adLog, "adLog");
        if (aweme == null) {
            return;
        }
        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
        if (awemeRawAdLIZIZ != null) {
            creativeIdStr = awemeRawAdLIZIZ.getCreativeIdStr();
        } else {
            creativeIdStr = null;
        }
        Map<String, Object> adExtraData = getAdExtraData(creativeIdStr);
        if (adExtraData != null) {
            adLog.LIZ(adExtraData);
        }
    }

    @JvmStatic
    public static final void addLiveAdCommodityParams(C1B0H params, Aweme aweme) {
        AwemeRawAd awemeRawAdLIZIZ;
        Intrinsics.checkNotNullParameter(params, "params");
        if (aweme != null && AwemeRawAdExtensions.LIZIZ(aweme) != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null && awemeRawAdLIZIZ.getAdStyleType() == 26) {
            params.LIZ(1, "commodity_click_enter_detail");
        }
    }

    @JvmStatic
    public static final int getThemeType(Context context, SearchMixFeed searchMixFeed) {
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(searchMixFeed, "searchMixFeed");
        if (C0Z8X.LIZ(context)) {
            SearchCardUiInfo searchCardUiInfo = searchMixFeed.uiInfo;
            if (searchCardUiInfo != null) {
                numValueOf = Integer.valueOf(searchCardUiInfo.getDarkThemeStyle());
            } else {
                return 0;
            }
        } else {
            SearchCardUiInfo searchCardUiInfo2 = searchMixFeed.uiInfo;
            if (searchCardUiInfo2 != null) {
                numValueOf = Integer.valueOf(searchCardUiInfo2.getLightThemeStyle());
            } else {
                return 0;
            }
        }
        if (numValueOf != null) {
            return numValueOf.intValue();
        }
        return 0;
    }

    private final SearchMixFeed handleBrandData(SearchMixFeed searchMixFeed, String str) {
        Aweme awemeLIZLLL;
        C0YOR adModuleInfo = searchMixFeed.getAdModuleInfo();
        SearchMixFeed searchMixFeed2 = new SearchMixFeed(searchMixFeed);
        if (adModuleInfo != null) {
            awemeLIZLLL = adModuleInfo.LIZLLL();
        } else {
            awemeLIZLLL = null;
        }
        searchMixFeed2.setAweme(awemeLIZLLL);
        searchMixFeed2.setFeedType(searchMixFeed.getFeedType());
        Aweme aweme = searchMixFeed2.getAweme();
        if (aweme != null) {
            aweme.setRequestId(str);
        }
        searchMixFeed2.setSearchAdModel(adModuleInfo);
        searchMixFeed2.setGroupFp(searchMixFeed.getGroupFp());
        return searchMixFeed2;
    }

    @JvmStatic
    public static final void handleSearchMixFeedForLoadMore(SearchMixFeed searchMixFeed, InterfaceC888420YmT interfaceC888420YmT) {
        C0YOR adModuleInfo;
        Integer numLIZJ;
        C0YOR adModuleInfo2;
        List<Aweme> listLJ;
        if (searchMixFeed != null && interfaceC888420YmT != null && (adModuleInfo = searchMixFeed.getAdModuleInfo()) != null && (numLIZJ = adModuleInfo.LIZJ()) != null && numLIZJ.intValue() == 12 && (adModuleInfo2 = searchMixFeed.getAdModuleInfo()) != null && (listLJ = adModuleInfo2.LJ()) != null) {
            Iterator<T> it = listLJ.iterator();
            while (it.hasNext()) {
                interfaceC888420YmT.LIZIZ((Aweme) it.next());
            }
        }
    }

    @Override // X.C0YG3
    public void appendAdParam(AbstractC20793016Ib<?> event, Aweme aweme) {
        String creativeIdStr;
        String logExtra;
        Intrinsics.checkNotNullParameter(event, "event");
        if (aweme != null && aweme.isAd()) {
            AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
            if (awemeRawAdLIZIZ != null && (logExtra = awemeRawAdLIZIZ.getLogExtra()) != null) {
                event.LIZLLL("log_extra", logExtra);
            }
            AwemeRawAd awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme);
            if (awemeRawAdLIZIZ2 != null && (creativeIdStr = awemeRawAdLIZIZ2.getCreativeIdStr()) != null) {
                event.LIZLLL("value", creativeIdStr);
            }
        }
    }

    public final void appendAdSearchParams(Aweme aweme, Map<String, ? extends Object> params) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (aweme == null) {
            return;
        }
        SearchMergedLogData searchLogData = aweme.getSearchLogData();
        if (searchLogData == null) {
            searchLogData = new SearchMergedLogData();
        }
        searchLogData.LJ("pipeline_version", ProfileManager.VERSION);
        searchLogData.LJFF(params);
        aweme.setSearchLogData(searchLogData);
    }

    public final void sendThirdLog(AwemeRawAd awemeRawAd, boolean z) {
        String str;
        UrlModel trackUrlList;
        if (awemeRawAd != null) {
            ISendTrackService.LIZ.getClass();
            ISendTrackService iSendTrackServiceLIZ = C930390aD4.LIZ();
            if (z) {
                str = "click";
                trackUrlList = awemeRawAd.getClickTrackUrlList();
            } else {
                str = "show";
                trackUrlList = awemeRawAd.getTrackUrlList();
            }
            iSendTrackServiceLIZ.LIZ(str, trackUrlList, awemeRawAd.getCreativeId(), awemeRawAd.getLogExtra());
        }
    }

    private final JSONObject buildSearchParamsForCommodity(String str, AwemeRawAd awemeRawAd) throws JSONException {
        String creativeIdStr;
        String creativeIdStr2;
        JSONObject jSONObject = new JSONObject();
        if (!C861680XkR.LIZ()) {
            return jSONObject;
        }
        String str2 = "";
        if (str == null) {
            str = "";
        }
        try {
            jSONObject.put("search_id", str);
            if (awemeRawAd != null && (creativeIdStr2 = awemeRawAd.getCreativeIdStr()) != null) {
                str2 = creativeIdStr2;
            }
            jSONObject.put("search_result_id", str2);
            if (awemeRawAd != null) {
                creativeIdStr = awemeRawAd.getCreativeIdStr();
            } else {
                creativeIdStr = null;
            }
            jSONObject.put("value", creativeIdStr);
            jSONObject.put("is_ad", "true");
            return jSONObject;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.ut.sea8", "buseapfocom16", "org/json/JSONException", ProfileManager.VERSION);
            return jSONObject;
        }
    }

    @JvmStatic
    public static final String getAdExtraData(ItemMobParam itemMobParam, String str) {
        Intrinsics.checkNotNullParameter(itemMobParam, "itemMobParam");
        HashMap map = new HashMap();
        map.put("query", itemMobParam.LJFF);
        map.put("search_id", itemMobParam.LJIIL);
        String str2 = itemMobParam.LJJIJIIJIL;
        if (str2 != null) {
            map.put("search_source", str2);
        }
        map.put("search_subtab_name", itemMobParam.LJII);
        map.put("rank", String.valueOf(itemMobParam.LJIIZILJ));
        if (str == null || str.length() == 0) {
            str = "";
        }
        map.put("aid", str);
        String str3 = itemMobParam.LJJIJIIJI;
        if (str3 != null) {
            map.put("link_list", str3);
        }
        String json = GsonUtil.toJson(map);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        return json;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x003d  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.String getSearchLiveEnterFromMerge(com.ss.android.ugc.aweme.feed.model.Aweme r3, java.lang.String r4) {
        /*
            java.lang.String r0 = "defaultValue"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            if (r3 != 0) goto L8
            return r4
        L8:
            boolean r0 = r3.isAd()
            if (r0 == 0) goto L38
            com.ss.android.ugc.aweme.feed.model.AwemeRawAd r0 = com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions.LIZIZ(r3)
            if (r0 == 0) goto L38
            boolean r0 = r3.isAd()
            if (r0 == 0) goto L3d
            com.ss.android.ugc.aweme.feed.model.AwemeRawAd r0 = com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions.LIZIZ(r3)
            r1 = 0
            if (r0 == 0) goto L3b
            java.lang.String r0 = r0.getEnterFromMerge()
        L25:
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L3d
            com.ss.android.ugc.aweme.feed.model.AwemeRawAd r0 = com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions.LIZIZ(r3)
            if (r0 == 0) goto L39
            java.lang.String r4 = r0.getEnterFromMerge()
        L35:
            kotlin.jvm.internal.Intrinsics.checkNotNull(r4)
        L38:
            return r4
        L39:
            r4 = r1
            goto L35
        L3b:
            r0 = r1
            goto L25
        L3d:
            boolean r0 = r3.isAd()
            if (r0 == 0) goto L54
            com.ss.android.ugc.aweme.feed.model.AwemeRawAd r0 = com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions.LIZIZ(r3)
            if (r0 == 0) goto L54
            int r1 = r0.getAdStyleType()
            r0 = 8
            if (r1 != r0) goto L54
            java.lang.String r4 = "ad_feedslive_search"
            return r4
        L54:
            boolean r0 = r3.isAd()
            java.lang.String r2 = "ad_link_search"
            if (r0 == 0) goto L6b
            com.ss.android.ugc.aweme.feed.model.AwemeRawAd r0 = com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions.LIZIZ(r3)
            if (r0 == 0) goto L6b
            int r1 = r0.getAdStyleType()
            r0 = 10
            if (r1 != r0) goto L6b
            return r2
        L6b:
            boolean r0 = r3.isAd()
            if (r0 == 0) goto L38
            com.ss.android.ugc.aweme.feed.model.AwemeRawAd r0 = com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions.LIZIZ(r3)
            if (r0 == 0) goto L38
            int r1 = r0.getAdStyleType()
            r0 = 11
            if (r1 != r0) goto L38
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commercialize.utils.SearchAdDataUtils.getSearchLiveEnterFromMerge(com.ss.android.ugc.aweme.feed.model.Aweme, java.lang.String):java.lang.String");
    }

    @JvmStatic
    public static final void handleLiveAdParamsForCommoditySubCard(Bundle bundle, Aweme aweme) {
        AwemeRawAd awemeRawAdLIZIZ;
        AwemeRawAd awemeRawAdLIZIZ2;
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        if (aweme != null && AwemeRawAdExtensions.LIZIZ(aweme) != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null && awemeRawAdLIZIZ.getAdStyleType() == 10) {
            bundle.putBoolean("click_enter_detail", true);
            AwemeRawAd awemeRawAdLIZIZ3 = AwemeRawAdExtensions.LIZIZ(aweme);
            if ((awemeRawAdLIZIZ3 != null && awemeRawAdLIZIZ3.getOutFlowButtonStyle() == 3) || ((awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme)) != null && awemeRawAdLIZIZ2.getOutFlowButtonStyle() == 4)) {
                bundle.putString("should_not_show_panel", "0");
            }
        }
    }

    @JvmStatic
    public static final void onSearchMixBulletViewHolderLoadFail(DynamicPatch dynamicPatch, Throwable e) {
        List<Aweme> awemeList;
        Intrinsics.checkNotNullParameter(dynamicPatch, "dynamicPatch");
        Intrinsics.checkNotNullParameter(e, "e");
        String adShowFailRefer = dynamicPatch.getAdShowFailRefer();
        if (adShowFailRefer != null && (awemeList = dynamicPatch.getAwemeList()) != null) {
            Iterator<T> it = awemeList.iterator();
            while (it.hasNext()) {
                AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ((Aweme) it.next());
                if (awemeRawAdLIZIZ != null) {
                    C19818112Zc c19818112ZcLJ = C21400218iD.LIZIZ().LJ("result_ad", awemeRawAdLIZIZ, "othershow_fail", null);
                    c19818112ZcLJ.LIZLLL(adShowFailRefer, "refer");
                    c19818112ZcLJ.LIZJ(e.getMessage(), "failed_reason");
                    c19818112ZcLJ.LJIIIZ();
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v4, types: [int] */
    public final void handleAdTag(AwemeRawAd awemeRawAd, TextView textView) {
        int i;
        AwemeTextLabelModel label;
        boolean zIsNightMode;
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor;
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
        String bgColor;
        String textColor;
        if (textView == null) {
            return;
        }
        if (awemeRawAd != null && awemeRawAd.getLabel() != null) {
            i = 0;
        } else {
            i = 8;
        }
        textView.setVisibility(i);
        if (awemeRawAd != null && (label = awemeRawAd.getLabel()) != null) {
            InterfaceC1572150quA interfaceC1572150quALIZ = C19779812Kj.LIZ.LIZ();
            if (interfaceC1572150quALIZ != null) {
                zIsNightMode = interfaceC1572150quALIZ.isNightMode();
            } else {
                zIsNightMode = true;
            }
            String strCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = "hadtag";
            try {
                if (!zIsNightMode) {
                    textColor = label.getWhiteTextColor();
                } else {
                    textColor = label.getTextColor();
                }
                iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(textColor);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.ut.sea8", "hadtag", "java/lang/Exception", ProfileManager.VERSION);
                iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = -1;
            }
            textView.setTextColor(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
            try {
                if (!zIsNightMode) {
                    bgColor = label.getWhiteBgColor();
                } else {
                    bgColor = label.getBgColor();
                }
                strCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(bgColor);
                iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = strCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor;
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.com1.ut.sea8", strCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor, "java/lang/Exception", ProfileManager.VERSION);
                iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(textView.getContext(), R.color.__res_0x7f0601d8);
            }
            textView.setBackgroundDrawable(ViewUtils.LIZIZ(UnitUtils.dp2px(2.0d), iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2));
            textView.setText(label.getLabelName());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8 */
    @Override // X.C0YG3
    public void handleBrandAdTag(AwemeRawAd awemeRawAd, TextView textView) {
        AwemeTextLabelModel label;
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor;
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = "c.s.a.u.aw.com1.ut.sea8";
        if (textView != null && awemeRawAd != null && (label = awemeRawAd.getLabel()) != null) {
            textView.setVisibility(0);
            try {
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.ut.sea8", "hbraadtag", "java/lang/Exception", ProfileManager.VERSION);
            }
            if (!TextUtils.isEmpty(label.getTextColor())) {
                iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(label.getTextColor());
            } else {
                iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = -1;
            }
            textView.setTextColor(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
            try {
                if (TextUtils.isEmpty(label.getBgColor())) {
                    iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(textView.getContext(), R.color.__res_0x7f060261);
                } else {
                    iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(label.getBgColor());
                }
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2, "hbraadtag", "java/lang/Exception", ProfileManager.VERSION);
                iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(textView.getContext(), R.color.__res_0x7f060261);
            }
            textView.setBackgroundDrawable(ViewUtils.LIZIZ(UnitUtils.dp2px(2.0d), iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2));
            textView.setText(label.getLabelName());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x008a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void handleDualBrandAdTag(com.ss.android.ugc.aweme.feed.model.AwemeRawAd r9, android.widget.TextView r10) {
        /*
            r8 = this;
            java.lang.String r0 = "adTag"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            if (r9 == 0) goto L94
            com.ss.android.ugc.aweme.feed.model.AwemeTextLabelModel r7 = r9.getWaterfallLabel()
            if (r7 == 0) goto L94
            r0 = 0
            r10.setVisibility(r0)
            android.content.Context r1 = r10.getContext()
            r0 = 2131100039(0x7f060187, float:1.7812448E38)
            int r2 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(r1, r0)
            android.content.Context r0 = r10.getContext()
            boolean r0 = X.C0Z8X.LIZ(r0)
            if (r0 == 0) goto L35
            java.lang.String r1 = r7.getTextColor()
        L2a:
            java.lang.String r6 = "1"
            java.lang.String r5 = "java/lang/Exception"
            java.lang.String r4 = "hduabraadtag"
            java.lang.String r3 = "c.s.a.u.aw.com1.ut.sea8"
            if (r1 == 0) goto L49
            goto L3a
        L35:
            java.lang.String r1 = r7.getWhiteTextColor()
            goto L2a
        L3a:
            int r0 = r1.length()     // Catch: java.lang.Exception -> L45
            if (r0 == 0) goto L49
            int r2 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(r1)     // Catch: java.lang.Exception -> L45
            goto L49
        L45:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r3, r4, r5, r6)
        L49:
            r10.setTextColor(r2)
            android.content.Context r0 = r10.getContext()
            boolean r0 = X.C0Z8X.LIZ(r0)
            if (r0 == 0) goto L5e
            java.lang.String r2 = r7.getBgColor()
        L5a:
            r1 = 0
            if (r2 == 0) goto L8a
            goto L63
        L5e:
            java.lang.String r2 = r7.getWhiteBgColor()
            goto L5a
        L63:
            int r0 = r2.length()     // Catch: java.lang.Exception -> L86
            if (r0 == 0) goto L8a
            int r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(r2)     // Catch: java.lang.Exception -> L86
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)     // Catch: java.lang.Exception -> L86
            if (r0 == 0) goto L8a
            int r2 = r0.intValue()
            r0 = 4611686018427387904(0x4000000000000000, double:2.0)
            int r0 = com.ss.android.ugc.aweme.base.utils.UnitUtils.dp2px(r0)
            float r0 = (float) r0
            X.0e2c r0 = com.ss.android.ugc.aweme.base.utils.ViewUtils.LIZIZ(r0, r2)
            r10.setBackground(r0)
            goto L8d
        L86:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r3, r4, r5, r6)
        L8a:
            r10.setBackground(r1)
        L8d:
            java.lang.String r0 = r7.getLabelName()
            r10.setText(r0)
        L94:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commercialize.utils.SearchAdDataUtils.handleDualBrandAdTag(com.ss.android.ugc.aweme.feed.model.AwemeRawAd, android.widget.TextView):void");
    }

    private final void extractAweme(List<AwemeRawAd> list, Object obj) {
        List<Aweme> awemeList;
        AwemeRawAd awemeRawAd;
        AwemeRawAd awemeRawAdLIZIZ;
        Integer numLIZJ;
        Aweme awemeLIZLLL;
        C0YOR adModuleInfo;
        List<Aweme> listLJ;
        AwemeRawAd awemeRawAdLIZ;
        List<Aweme> awemeList2;
        AwemeRawAd awemeRawAd2;
        if (obj instanceof SearchMixFeed) {
            SearchMixFeed searchMixFeed = (SearchMixFeed) obj;
            if (searchMixFeed.getFeedType() == 65514) {
                SearchDynamicPatch dynamicPatch = searchMixFeed.getDynamicPatch();
                if (dynamicPatch != null && (awemeRawAd2 = dynamicPatch.getAwemeRawAd()) != null) {
                    list.add(awemeRawAd2);
                }
                SearchDynamicPatch dynamicPatch2 = searchMixFeed.getDynamicPatch();
                if (dynamicPatch2 != null && (awemeList2 = dynamicPatch2.getAwemeList()) != null) {
                    for (Aweme aweme : awemeList2) {
                        if (AwemeRawAdExtensions.LIZIZ(aweme) != null) {
                            list.add(AwemeRawAdExtensions.LIZIZ(aweme));
                        }
                    }
                    return;
                }
                return;
            }
            if (searchMixFeed.getFeedType() == 65469) {
                C0YOR adModuleInfo2 = searchMixFeed.getAdModuleInfo();
                if (adModuleInfo2 == null) {
                    return;
                }
                C400020FfZ c400020FfZLIZ = adModuleInfo2.LIZ();
                if (c400020FfZLIZ != null && (awemeRawAdLIZ = c400020FfZLIZ.LIZ()) != null) {
                    list.add(awemeRawAdLIZ);
                }
                List<String> listLIZIZ = adModuleInfo2.LIZIZ();
                if (listLIZIZ != null && !listLIZIZ.isEmpty()) {
                    Iterator<String> it = listLIZIZ.iterator();
                    while (it.hasNext()) {
                        try {
                            AwemeRawAd awemeRawAd3 = (AwemeRawAd) GsonUtil.fromJson(it.next(), AwemeRawAd.class);
                            if (awemeRawAd3 != null) {
                                list.add(awemeRawAd3);
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.ut.sea8", "extaw", "java/lang/Exception", ProfileManager.VERSION);
                            e.toString();
                        }
                    }
                }
                C0YOR adModuleInfo3 = searchMixFeed.getAdModuleInfo();
                AwemeRawAd awemeRawAdLIZIZ2 = null;
                if (adModuleInfo3 != null && (numLIZJ = adModuleInfo3.LIZJ()) != null) {
                    if (numLIZJ.intValue() != 3 && numLIZJ.intValue() != 4 && numLIZJ.intValue() != 13) {
                        if (numLIZJ.intValue() == 12 && (adModuleInfo = searchMixFeed.getAdModuleInfo()) != null && (listLJ = adModuleInfo.LJ()) != null) {
                            Iterator<T> it2 = listLJ.iterator();
                            while (it2.hasNext()) {
                                list.add(AwemeRawAdExtensions.LIZIZ((Aweme) it2.next()));
                            }
                            return;
                        }
                        return;
                    }
                    C0YOR adModuleInfo4 = searchMixFeed.getAdModuleInfo();
                    if (adModuleInfo4 != null && (awemeLIZLLL = adModuleInfo4.LIZLLL()) != null) {
                        awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(awemeLIZLLL);
                    }
                    list.add(awemeRawAdLIZIZ2);
                    return;
                }
                return;
            }
            Aweme aweme2 = searchMixFeed.getAweme();
            if (aweme2 != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme2)) != null) {
                list.add(awemeRawAdLIZIZ);
                return;
            }
            return;
        }
        if (obj instanceof DynamicCardData) {
            DynamicCardData dynamicCardData = (DynamicCardData) obj;
            SearchDynamicPatch dynamicPatch3 = dynamicCardData.getDynamicPatch();
            if (dynamicPatch3 != null && (awemeRawAd = dynamicPatch3.getAwemeRawAd()) != null) {
                list.add(awemeRawAd);
            }
            SearchDynamicPatch dynamicPatch4 = dynamicCardData.getDynamicPatch();
            if (dynamicPatch4 != null && (awemeList = dynamicPatch4.getAwemeList()) != null) {
                for (Aweme aweme3 : awemeList) {
                    if (AwemeRawAdExtensions.LIZIZ(aweme3) != null) {
                        list.add(AwemeRawAdExtensions.LIZIZ(aweme3));
                    }
                }
            }
        }
    }

    @Override // X.C0YG3
    public void logBrandClickOuter(AwemeRawAd awemeRawAd, String refer, int i) {
        Intrinsics.checkNotNullParameter(refer, "refer");
        logBrandClick(awemeRawAd, refer, i);
    }

    @JvmStatic
    public static final void handleAppointmentBrandData(ListIterator<SearchMixFeed> iterator, SearchMixFeed mixFeed, String requestId) {
        Intrinsics.checkNotNullParameter(iterator, "iterator");
        Intrinsics.checkNotNullParameter(mixFeed, "mixFeed");
        Intrinsics.checkNotNullParameter(requestId, "requestId");
        SearchAdDataUtils searchAdDataUtils = INSTANCE;
        if (searchAdDataUtils.isBrandData(mixFeed)) {
            iterator.set(searchAdDataUtils.handleBrandData(mixFeed, requestId));
        }
    }

    @JvmStatic
    public static final void handleAppointmentBrandDataInCachalot(BusinessDataItem businessDataItem, Object mixFeed, String requestId) {
        Intrinsics.checkNotNullParameter(businessDataItem, "businessDataItem");
        Intrinsics.checkNotNullParameter(mixFeed, "mixFeed");
        Intrinsics.checkNotNullParameter(requestId, "requestId");
        if (mixFeed instanceof SearchMixFeed) {
            SearchAdDataUtils searchAdDataUtils = INSTANCE;
            SearchMixFeed searchMixFeed = (SearchMixFeed) mixFeed;
            if (searchAdDataUtils.isBrandData(searchMixFeed)) {
                businessDataItem.setData(searchAdDataUtils.handleBrandData(searchMixFeed, requestId));
            }
        }
    }

    @Override // X.C0YG3
    public JSONObject constructEntranceInfoParams(Context context, ItemMobParam itemMobParam, AwemeRawAd awemeRawAd) throws JSONException {
        String logExtra;
        Intrinsics.checkNotNullParameter(context, "context");
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("search_params", constructSearchParams(context, itemMobParam, awemeRawAd));
        if (awemeRawAd != null) {
            logExtra = awemeRawAd.getLogExtra();
        } else {
            logExtra = null;
        }
        jSONObject.put("log_extra", logExtra);
        jSONObject.put("live_tracker_params", jSONObject2);
        jSONObject.put("enter_from_merge", "ad_feedslive_search");
        jSONObject.put("enter_method", "others_photo");
        return jSONObject;
    }

    public final void logBrandClick(AwemeRawAd awemeRawAd, String refer, int i) {
        Intrinsics.checkNotNullParameter(refer, "refer");
        if (awemeRawAd != null) {
            C19818112Zc c19818112ZcLJ = C21400218iD.LIZIZ().LJ("result_ad", awemeRawAd, "click", null);
            c19818112ZcLJ.LIZLLL(refer, "refer");
            String creativeIdStr = awemeRawAd.getCreativeIdStr();
            if (creativeIdStr == null) {
                creativeIdStr = "";
            }
            c19818112ZcLJ.LIZ(C21403418ij.LIZ(creativeIdStr));
            if (i > 0) {
                c19818112ZcLJ.LIZJ(Integer.valueOf(i), "index");
            }
            c19818112ZcLJ.LJIIIZ();
            INSTANCE.sendThirdLog(awemeRawAd, true);
        }
    }

    @Override // X.C0YG3
    public JSONObject constructImageEntranceInfoParams(Context context, ItemMobParam itemMobParam, AwemeRawAd awemeRawAd) throws JSONException {
        String logExtra;
        String strLJJJJZ;
        String ecomSceneId;
        SearchData searchAdData;
        SearchData searchAdData2;
        Intrinsics.checkNotNullParameter(context, "context");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("search_params", constructSearchParams(context, itemMobParam, awemeRawAd));
        String ecomSceneId2 = null;
        if (awemeRawAd != null) {
            logExtra = awemeRawAd.getLogExtra();
        } else {
            logExtra = null;
        }
        jSONObject.put("log_extra", logExtra);
        EcommerceService.LIZ.getClass();
        EcommerceService ecommerceServiceLIZIZ = C895310Yxa.LIZIZ();
        if (ecommerceServiceLIZIZ != null) {
            strLJJJJZ = ecommerceServiceLIZIZ.LJJJJZ(context);
        } else {
            strLJJJJZ = null;
        }
        jSONObject.put("carrier_source", strLJJJJZ);
        jSONObject.put("source_method", "product_card");
        if (SearchAdEcomSceneIdExperiment.LIZ()) {
            if (awemeRawAd != null && (searchAdData2 = awemeRawAd.getSearchAdData()) != null) {
                ecomSceneId = searchAdData2.getEcomSceneId();
            } else {
                ecomSceneId = null;
            }
            if (StringExtKt.isNotNullOrEmpty(ecomSceneId)) {
                if (awemeRawAd != null && (searchAdData = awemeRawAd.getSearchAdData()) != null) {
                    ecomSceneId2 = searchAdData.getEcomSceneId();
                }
                jSONObject.put("ecom_scene_id", ecomSceneId2);
            }
        }
        return jSONObject;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0016  */
    @Override // X.C0YG3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public org.json.JSONObject constructSearchParams(android.content.Context r7, com.ss.android.ugc.aweme.search.mob.ItemMobParam r8, com.ss.android.ugc.aweme.feed.model.AwemeRawAd r9) throws org.json.JSONException {
        /*
            r6 = this;
            java.lang.String r5 = "1"
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            org.json.JSONObject r4 = new org.json.JSONObject
            r4.<init>()
            java.lang.String r1 = "search_id"
            java.lang.String r2 = ""
            if (r8 == 0) goto L16
            java.lang.String r0 = r8.LJIIL     // Catch: org.json.JSONException -> L69
            if (r0 != 0) goto L17
        L16:
            r0 = r2
        L17:
            r4.put(r1, r0)     // Catch: org.json.JSONException -> L69
            java.lang.String r1 = "search_result_id"
            if (r9 == 0) goto L25
            java.lang.String r0 = r9.getCreativeIdStr()     // Catch: org.json.JSONException -> L69
            if (r0 == 0) goto L25
            r2 = r0
        L25:
            r4.put(r1, r2)     // Catch: org.json.JSONException -> L69
            java.lang.String r1 = "value"
            r2 = 0
            if (r9 == 0) goto L66
            java.lang.String r0 = r9.getCreativeIdStr()     // Catch: org.json.JSONException -> L69
        L31:
            r4.put(r1, r0)     // Catch: org.json.JSONException -> L69
            java.lang.String r1 = "search_enter_from_merge"
            X.0Yxa r0 = com.ss.android.ugc.aweme.search.ecommerce.api.EcommerceService.LIZ     // Catch: org.json.JSONException -> L69
            r0.getClass()     // Catch: org.json.JSONException -> L69
            com.ss.android.ugc.aweme.search.ecommerce.api.EcommerceService r0 = X.C895310Yxa.LIZIZ()     // Catch: org.json.JSONException -> L69
            if (r0 == 0) goto L64
            java.lang.String r0 = r0.LJJJJZ(r7)     // Catch: org.json.JSONException -> L69
        L45:
            r4.put(r1, r0)     // Catch: org.json.JSONException -> L69
            java.lang.String r1 = "is_ad"
            java.lang.String r0 = "true"
            r4.put(r1, r0)     // Catch: org.json.JSONException -> L69
            java.lang.String r1 = "previous_page"
            com.ss.android.ugc.aweme.search.ecommerce.api.EcommerceService r0 = X.C895310Yxa.LIZIZ()     // Catch: org.json.JSONException -> L69
            if (r0 == 0) goto L5b
            java.lang.String r2 = r0.LJJJJZ(r7)     // Catch: org.json.JSONException -> L69
        L5b:
            r4.put(r1, r2)     // Catch: org.json.JSONException -> L69
            java.lang.String r0 = "search_jump"
            r4.put(r0, r5)     // Catch: org.json.JSONException -> L69
            goto L68
        L64:
            r0 = r2
            goto L45
        L66:
            r0 = r2
            goto L31
        L68:
            return r4
        L69:
            r3 = move-exception
            java.lang.String r2 = "org/json/JSONException"
            java.lang.String r1 = "c.s.a.u.aw.com1.ut.sea8"
            java.lang.String r0 = "con6seap"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r3, r1, r0, r2, r5)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commercialize.utils.SearchAdDataUtils.constructSearchParams(android.content.Context, com.ss.android.ugc.aweme.search.mob.ItemMobParam, com.ss.android.ugc.aweme.feed.model.AwemeRawAd):org.json.JSONObject");
    }

    @Override // X.C0YG3
    public JSONObject constructShopEntranceInfoParams(Context context, ItemMobParam itemMobParam, AwemeRawAd awemeRawAd) throws JSONException {
        String strLJJJJZ;
        Intrinsics.checkNotNullParameter(context, "context");
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObjectConstructSearchParams = constructSearchParams(context, itemMobParam, awemeRawAd);
        EcommerceService.LIZ.getClass();
        EcommerceService ecommerceServiceLIZIZ = C895310Yxa.LIZIZ();
        String logExtra = null;
        if (ecommerceServiceLIZIZ != null) {
            strLJJJJZ = ecommerceServiceLIZIZ.LJJJJZ(context);
        } else {
            strLJJJJZ = null;
        }
        jSONObjectConstructSearchParams.put("previous_page", strLJJJJZ);
        jSONObjectConstructSearchParams.put("search_jump", ProfileManager.VERSION);
        jSONObject.put("search_params", jSONObjectConstructSearchParams);
        if (awemeRawAd != null) {
            logExtra = awemeRawAd.getLogExtra();
        }
        jSONObject.put("log_extra", logExtra);
        jSONObject.put("enter_from_merge", "store_page");
        return jSONObject;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v4, types: [int] */
    public final void handleAdTag(AwemeRawAd awemeRawAd, DmtTextView adTag, Context context) {
        int i;
        AwemeTextLabelModel label;
        boolean zIsNightMode;
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor;
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
        String bgColor;
        String textColor;
        Intrinsics.checkNotNullParameter(adTag, "adTag");
        Intrinsics.checkNotNullParameter(context, "context");
        if (awemeRawAd != null && awemeRawAd.getLabel() != null && C3190015l.LIZ()) {
            i = 0;
        } else {
            i = 8;
        }
        adTag.setVisibility(i);
        if (awemeRawAd != null && (label = awemeRawAd.getLabel()) != null) {
            InterfaceC1572150quA interfaceC1572150quALIZ = C19779812Kj.LIZ.LIZ();
            if (interfaceC1572150quALIZ != null) {
                zIsNightMode = interfaceC1572150quALIZ.isNightMode();
            } else {
                zIsNightMode = true;
            }
            String strCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = "hadtag";
            try {
                if (!zIsNightMode) {
                    textColor = label.getWhiteTextColor();
                } else {
                    textColor = label.getTextColor();
                }
                iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(textColor);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.ut.sea8", "hadtag", "java/lang/Exception", ProfileManager.VERSION);
                iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = -1;
            }
            adTag.setTextColor(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
            try {
                if (!zIsNightMode) {
                    bgColor = label.getWhiteBgColor();
                } else {
                    bgColor = label.getBgColor();
                }
                strCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(bgColor);
                iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = strCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor;
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.com1.ut.sea8", strCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor, "java/lang/Exception", ProfileManager.VERSION);
                iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f0601d8);
            }
            adTag.setBackgroundDrawable(ViewUtils.LIZIZ(UnitUtils.dp2px(2.0d), iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2));
            adTag.setText(label.getLabelName());
        }
    }

    @Override // X.C0YG3
    public void logSearchResultShowOuter(Context context, ItemMobParam itemMobParam, AwemeRawAd awemeRawAd, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        logSearchResultShow(context, itemMobParam, awemeRawAd, str);
    }

    public final void openAdUrl(Context context, Aweme aweme, String refer, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(refer, "refer");
        if (aweme != null) {
            CommercialFlowFeedDependImpl.LIZ().LJIJ(context, aweme, refer, str);
        }
    }

    @Override // X.C0YG3
    public JSONObject constructMetaEntranceInfoParamsForCommodity(String str, AwemeRawAd awemeRawAd, String sourceMethod, String carrierSource) throws JSONException {
        String logExtra;
        Intrinsics.checkNotNullParameter(sourceMethod, "sourceMethod");
        Intrinsics.checkNotNullParameter(carrierSource, "carrierSource");
        JSONObject jSONObject = new JSONObject();
        if (!C861680XkR.LIZ()) {
            return jSONObject;
        }
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("search_params", buildSearchParamsForCommodity(str, awemeRawAd));
            jSONObject2.put("carrier_source", carrierSource);
            jSONObject2.put("source_method", sourceMethod);
            jSONObject.put("entrance_info", jSONObject2);
            if (awemeRawAd != null) {
                logExtra = awemeRawAd.getLogExtra();
            } else {
                logExtra = null;
            }
            jSONObject2.put("log_extra", logExtra);
            return jSONObject;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.ut.sea8", "con6met1entipfocom16", "java/lang/Exception", ProfileManager.VERSION);
            return jSONObject;
        }
    }

    public final void logSearchResultShow(Context context, ItemMobParam itemMobParam, AwemeRawAd awemeRawAd, String str) {
        String strLJJJJZ;
        String creativeIdStr;
        String logExtra;
        Set<Map.Entry<String, ? extends Object>> setEntrySet;
        Intrinsics.checkNotNullParameter(context, "context");
        if (itemMobParam != null) {
            SearchResultShowMobEvent searchResultShowMobEvent = new SearchResultShowMobEvent(itemMobParam);
            searchResultShowMobEvent.LJLLI("0");
            searchResultShowMobEvent.LJZ("brand_ad_ecom");
            searchResultShowMobEvent.LJJLIIIJL(itemMobParam.LJIILLIIL);
            searchResultShowMobEvent.LJJLIIIJ(itemMobParam.LJIILJJIL);
            searchResultShowMobEvent.LJJLL(itemMobParam.LJIIL);
            searchResultShowMobEvent.LJJZ(itemMobParam.LJFF);
            searchResultShowMobEvent.LJJLIIJ(0);
            EcommerceService.LIZ.getClass();
            EcommerceService ecommerceServiceLIZIZ = C895310Yxa.LIZIZ();
            String creativeIdStr2 = null;
            if (ecommerceServiceLIZIZ != null) {
                strLJJJJZ = ecommerceServiceLIZIZ.LJJJJZ(context);
            } else {
                strLJJJJZ = null;
            }
            searchResultShowMobEvent.LJJIJIIJI(strLJJJJZ);
            if (awemeRawAd != null) {
                creativeIdStr = awemeRawAd.getCreativeIdStr();
            } else {
                creativeIdStr = null;
            }
            searchResultShowMobEvent.LJLI(creativeIdStr);
            C8398039t c8398039t = InterfaceC1992507kW.LIZ;
            searchResultShowMobEvent.LJ("ad_style", "brand_ad_ecom_v2", c8398039t);
            searchResultShowMobEvent.LJ("result_source", "ad", c8398039t);
            if (StringUtilsKt.isNonNullOrEmpty(str)) {
                searchResultShowMobEvent.LIZLLL("live_id", str);
            }
            Map<String, ? extends Object> map = itemMobParam.LJJLJ;
            if (map != null && (setEntrySet = map.entrySet()) != null) {
                Iterator<T> it = setEntrySet.iterator();
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) it.next();
                    searchResultShowMobEvent.LIZLLL((String) entry.getKey(), String.valueOf(entry.getValue()));
                }
            }
            if (awemeRawAd != null) {
                logExtra = awemeRawAd.getLogExtra();
            } else {
                logExtra = null;
            }
            C8398039t c8398039t2 = InterfaceC1992507kW.LIZ;
            searchResultShowMobEvent.LJ("log_extra", logExtra, c8398039t2);
            if (awemeRawAd != null) {
                creativeIdStr2 = awemeRawAd.getCreativeIdStr();
            }
            searchResultShowMobEvent.LJ("value", creativeIdStr2, c8398039t2);
            searchResultShowMobEvent.post();
        }
    }

    @Override // X.C0YG3
    public void logSearchResultClickOuter(Context context, ItemMobParam itemMobParam, AwemeRawAd awemeRawAd, String buttonType, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(buttonType, "buttonType");
        logSearchResultClick(context, itemMobParam, awemeRawAd, buttonType, str);
    }

    public final void logSearchResultClick(Context context, ItemMobParam itemMobParam, AwemeRawAd awemeRawAd, String buttonType, String str) {
        String strLJJJJZ;
        String creativeIdStr;
        String logExtra;
        Set<Map.Entry<String, ? extends Object>> setEntrySet;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(buttonType, "buttonType");
        if (itemMobParam != null) {
            SearchResultClickMobEvent searchResultClickMobEvent = new SearchResultClickMobEvent(itemMobParam);
            searchResultClickMobEvent.LJLLI("0");
            searchResultClickMobEvent.LJZ("brand_ad_ecom");
            searchResultClickMobEvent.LJJLIIIJL(itemMobParam.LJIILLIIL);
            searchResultClickMobEvent.LJJLIIIJ(itemMobParam.LJIILJJIL);
            searchResultClickMobEvent.LJJLL(itemMobParam.LJIIL);
            searchResultClickMobEvent.LJJZ(itemMobParam.LJFF);
            searchResultClickMobEvent.LJJLIIJ(0);
            EcommerceService.LIZ.getClass();
            EcommerceService ecommerceServiceLIZIZ = C895310Yxa.LIZIZ();
            String creativeIdStr2 = null;
            if (ecommerceServiceLIZIZ != null) {
                strLJJJJZ = ecommerceServiceLIZIZ.LJJJJZ(context);
            } else {
                strLJJJJZ = null;
            }
            searchResultClickMobEvent.LJJIJIIJI(strLJJJJZ);
            searchResultClickMobEvent.LJJI("button_type", buttonType);
            if (awemeRawAd != null) {
                creativeIdStr = awemeRawAd.getCreativeIdStr();
            } else {
                creativeIdStr = null;
            }
            searchResultClickMobEvent.LJLI(String.valueOf(creativeIdStr));
            C8398039t c8398039t = InterfaceC1992507kW.LIZ;
            searchResultClickMobEvent.LJ("ad_style", "brand_ad_ecom_v2", c8398039t);
            searchResultClickMobEvent.LJ("result_source", "ad", c8398039t);
            if (StringUtilsKt.isNonNullOrEmpty(str)) {
                searchResultClickMobEvent.LIZLLL("live_id", str);
            }
            Map<String, ? extends Object> map = itemMobParam.LJJLJ;
            if (map != null && (setEntrySet = map.entrySet()) != null) {
                Iterator<T> it = setEntrySet.iterator();
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) it.next();
                    searchResultClickMobEvent.LIZLLL((String) entry.getKey(), String.valueOf(entry.getValue()));
                }
            }
            if (awemeRawAd != null) {
                logExtra = awemeRawAd.getLogExtra();
            } else {
                logExtra = null;
            }
            C8398039t c8398039t2 = InterfaceC1992507kW.LIZ;
            searchResultClickMobEvent.LJ("log_extra", logExtra, c8398039t2);
            if (awemeRawAd != null) {
                creativeIdStr2 = awemeRawAd.getCreativeIdStr();
            }
            searchResultClickMobEvent.LJ("value", creativeIdStr2, c8398039t2);
            searchResultClickMobEvent.post();
        }
    }

    public final void logAd(Aweme aweme, String label, String refer, boolean z, long j, Map<String, ? extends Object> map, boolean z2) {
        AwemeRawAd awemeRawAdLIZIZ;
        String string;
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(refer, "refer");
        if (aweme != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null) {
            String string2 = null;
            C19818112Zc c19818112ZcLJ = C21400218iD.LIZIZ().LJ("result_ad", awemeRawAdLIZIZ, label, null);
            if (z) {
                if (StringUtilsKt.isNonNullOrEmpty(String.valueOf(getLiveRoomAnchorId(aweme)))) {
                    c19818112ZcLJ.LIZJ(String.valueOf(getLiveRoomAnchorId(aweme)), "anchor_id");
                }
                Long liveRoomId = getLiveRoomId(aweme);
                if (liveRoomId != null) {
                    string = liveRoomId.toString();
                } else {
                    string = null;
                }
                if (StringUtilsKt.isNonNullOrEmpty(string)) {
                    Long liveRoomId2 = getLiveRoomId(aweme);
                    if (liveRoomId2 != null) {
                        string2 = liveRoomId2.toString();
                    }
                    c19818112ZcLJ.LIZJ(string2, "room_id");
                }
            }
            if (StringUtilsKt.isNonNullOrEmpty(refer)) {
                c19818112ZcLJ.LIZLLL(refer, "refer");
            }
            if (j > 0) {
                c19818112ZcLJ.LIZLLL(Long.valueOf(j), "duration");
            }
            if (map != null) {
                c19818112ZcLJ.LIZ(map);
            }
            String creativeIdStr = awemeRawAdLIZIZ.getCreativeIdStr();
            if (creativeIdStr == null) {
                creativeIdStr = "";
            }
            c19818112ZcLJ.LIZ(C21403418ij.LIZ(creativeIdStr));
            c19818112ZcLJ.LJIIIZ();
            if (z2) {
                if (Intrinsics.areEqual(label, "click")) {
                    INSTANCE.sendThirdLog(awemeRawAdLIZIZ, true);
                }
                if (Intrinsics.areEqual(label, "show")) {
                    INSTANCE.sendThirdLog(awemeRawAdLIZIZ, false);
                }
            }
        }
    }

    @Override // X.C0YG3
    public void logAdOuter(Aweme aweme, String label, String refer, boolean z, int i, long j, boolean z2, boolean z3) {
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(refer, "refer");
        logAd(aweme, label, refer, z, i, j, z2, z3);
    }

    public final void logAd(Aweme aweme, String label, String refer, boolean z, int i, long j, boolean z2, boolean z3) {
        HashMap mapHashMapOf;
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(refer, "refer");
        if (z2) {
            mapHashMapOf = MapsKt__MapsKt.hashMapOf(TuplesKt.to("index", Integer.valueOf(i)));
        } else {
            mapHashMapOf = null;
        }
        logAd(aweme, label, refer, z, j, mapHashMapOf, z3);
    }
}
