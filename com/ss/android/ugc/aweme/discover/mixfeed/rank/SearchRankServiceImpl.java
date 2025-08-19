package com.ss.android.ugc.aweme.discover.mixfeed.rank;

import X.C13H5;
import X.C890590Ypy;
import androidx.core.util.Pair;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.commercialize.ISearchRankService;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchMixFeed;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchMixFeedList;
import com.ss.android.ugc.aweme.discover.mixfeed.rank.SearchAsyncAdCacheManager;
import com.ss.android.ugc.aweme.discover.mixfeed.rank.SearchAsyncAdCacheManager$cacheAdInfo$1;
import com.ss.android.ugc.aweme.discover.mixfeed.rank.SearchAsyncRequestAdApi;
import com.ss.android.ugc.aweme.discover.mixfeed.rank.SearchMixOutFeedRankDepend;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.newfollow.model.BaseFlowFeed;
import com.ss.android.ugc.aweme.rank.api.IRankDepend;
import com.ss.android.ugc.aweme.rank.api.search.ISearchAsyncParamManager;
import com.ss.android.ugc.aweme.rank.impl.search.SearchAsyncAdParamManagerImpl;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes15.dex */
public final class SearchRankServiceImpl implements ISearchRankService {
    public static volatile SearchRankServiceImpl LIZ;

    public static SearchRankServiceImpl LIZ() {
        if (LIZ == null) {
            synchronized (SearchRankServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new SearchRankServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.ISearchRankService
    public final C13H5<C890590Ypy> getSearchAsyncFetchAdDepend() {
        return new C13H5<C890590Ypy>() { // from class: X.0Ypx
            /* JADX WARN: Multi-variable type inference failed */
            public static String LIZLLL() {
                CallScope callScope = new CallScope();
                AwemePaasTargetUtilsKt.getCurrentAppTarget();
                callScope.getCallResult().value = "40016";
                callScope.setHasMatched(true);
                AwemePaasTargetUtilsKt.getCurrentAppTarget();
                if (!callScope.getHasMatched()) {
                    callScope.getCallResult().value = "";
                }
                return (String) callScope.getCallResult().value;
            }

            @Override // X.C13H5
            public final boolean LIZ(int i) {
                C890560Ypv c890560Ypv = (C890560Ypv) SearchAsyncAdCacheManager.LIZ.get((Object) Integer.valueOf(i));
                if (c890560Ypv == null) {
                    return false;
                }
                return c890560Ypv.LIZ;
            }

            @Override // X.C13H5
            public final List<C890590Ypy> LIZJ(long j, boolean z) throws JSONException {
                Object obj;
                String desc;
                SearchMixOutFeedRankDepend searchMixOutFeedRankDepend = SearchMixOutFeedRankDepend.a;
                Pair pairLIZJ = SearchMixOutFeedRankDepend.LIZJ();
                if (pairLIZJ == null || (obj = pairLIZJ.second) == null) {
                    obj = "";
                }
                SearchAsyncAdCacheManager$cacheAdInfo$1 searchAsyncAdCacheManager$cacheAdInfo$1 = SearchAsyncAdCacheManager.LIZ;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Map.Entry<Integer, C890560Ypv> entry : searchAsyncAdCacheManager$cacheAdInfo$1.entrySet()) {
                    if (Intrinsics.areEqual(entry.getValue().LIZIZ, obj) && entry.getValue().LIZJ > j && !entry.getValue().LIZ) {
                        linkedHashMap.put(entry.getKey(), entry.getValue());
                    }
                }
                ArrayList arrayList = new ArrayList(linkedHashMap.size());
                Iterator it = linkedHashMap.entrySet().iterator();
                while (it.hasNext()) {
                    arrayList.add(((C890560Ypv) ((Map.Entry) it.next()).getValue()).LIZLLL);
                }
                ArrayList arrayList2 = new ArrayList();
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    Object next = it2.next();
                    BaseFlowFeed baseFlowFeed = (BaseFlowFeed) next;
                    if (!z || baseFlowFeed.getAweme() != null) {
                        arrayList2.add(next);
                    }
                }
                ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
                Iterator it3 = arrayList2.iterator();
                while (it3.hasNext()) {
                    SearchMixFeed searchMixFeed = (SearchMixFeed) it3.next();
                    JSONObject jSONObject = new JSONObject();
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("show_time", -1);
                    JSONArray jSONArray = new JSONArray();
                    JSONObject jSONObject3 = new JSONObject();
                    jSONObject3.put("aweme_id", String.valueOf(searchMixFeed.hashCode()));
                    jSONObject3.put("item_pitaya_param", searchMixFeed.itemPitayaParam);
                    jSONObject3.put("doc_type", searchMixFeed.getDocType());
                    jSONObject3.put("provider_doc_id", searchMixFeed.providerDocId);
                    jSONArray.put(jSONObject3);
                    int iHashCode = searchMixFeed.hashCode();
                    String str = searchMixFeed.inFeedAwemeId;
                    if (str == null) {
                        str = "0";
                    }
                    Aweme aweme = searchMixFeed.getAweme();
                    if (aweme == null || (desc = aweme.getDesc()) == null) {
                        desc = "empty desc";
                    }
                    arrayList3.add(new C890590Ypy(iHashCode, str, 3, jSONObject, jSONObject2, jSONArray, desc));
                }
                return arrayList3;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.C13H5
            public final void LIZIZ(String satiParamForPitaya, Function0 onNoDiff, Function1 onSuccess, Function1 onFail) throws ExecutionException, JSONException, InterruptedException {
                List<SearchMixFeed> listFilterNotNull;
                String strLJJLJLI;
                ISearchAsyncParamManager iSearchAsyncParamManagerLIZ;
                String desc;
                List<SearchMixFeed> items;
                Intrinsics.checkNotNullParameter(satiParamForPitaya, "satiParamForPitaya");
                Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
                Intrinsics.checkNotNullParameter(onNoDiff, "onNoDiff");
                Intrinsics.checkNotNullParameter(onFail, "onFail");
                SearchMixOutFeedRankDepend searchMixOutFeedRankDepend = SearchMixOutFeedRankDepend.a;
                Pair pairLIZJ = SearchMixOutFeedRankDepend.LIZJ();
                if (pairLIZJ == null) {
                    onFail.invoke("search param keyword is null");
                    return;
                }
                try {
                    SearchAsyncRequestAdApi.IAsyncRequestApi iAsyncRequestApi = SearchAsyncRequestAdApi.LIZ;
                    String recentItems = SearchMixOutFeedRankDepend.LIZIZ();
                    F first = pairLIZJ.first;
                    Intrinsics.checkNotNullExpressionValue(first, "first");
                    String searchId = (String) first;
                    S second = pairLIZJ.second;
                    Intrinsics.checkNotNullExpressionValue(second, "second");
                    String keyword = (String) second;
                    String rit = LIZLLL();
                    Intrinsics.checkNotNullParameter(recentItems, "recentItems");
                    Intrinsics.checkNotNullParameter(searchId, "searchId");
                    Intrinsics.checkNotNullParameter(keyword, "keyword");
                    Intrinsics.checkNotNullParameter(rit, "rit");
                    SearchMixFeedList searchMixFeedList = SearchAsyncRequestAdApi.LIZ.getAsyncAd(recentItems, satiParamForPitaya, searchId, keyword, rit).get();
                    if (searchMixFeedList != null && (items = searchMixFeedList.getItems()) != null) {
                        listFilterNotNull = CollectionsKt___CollectionsKt.filterNotNull(items);
                    } else {
                        listFilterNotNull = null;
                    }
                    if (listFilterNotNull != null && !listFilterNotNull.isEmpty()) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("cache item list: ");
                        sb.append(listFilterNotNull.size());
                        sb.append(' ');
                        Aweme aweme = ((SearchMixFeed) CollectionsKt___CollectionsKt.first(listFilterNotNull)).getAweme();
                        if (aweme == null || (desc = aweme.getDesc()) == null) {
                            desc = "empty desc";
                        }
                        sb.append(desc);
                        StringBuilderCache.release(sb);
                        S second2 = pairLIZJ.second;
                        Intrinsics.checkNotNullExpressionValue(second2, "second");
                        String query = (String) second2;
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        Intrinsics.checkNotNullParameter(query, "query");
                        for (SearchMixFeed searchMixFeed : listFilterNotNull) {
                            SearchAsyncAdCacheManager.LIZ.put(Integer.valueOf(searchMixFeed.hashCode()), new C890560Ypv(query, jCurrentTimeMillis, searchMixFeed));
                        }
                        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listFilterNotNull, 10));
                        for (SearchMixFeed searchMixFeed2 : listFilterNotNull) {
                            JSONObject jSONObject = new JSONObject();
                            JSONObject jSONObject2 = searchMixFeed2.itemPitayaParam;
                            if (jSONObject2 == null) {
                                jSONObject2 = new JSONObject();
                            }
                            jSONObject.put("item_pitaya_param", jSONObject2);
                            jSONObject.put("doc_type", searchMixFeed2.getDocType());
                            jSONObject.put("provider_doc_id", searchMixFeed2.providerDocId);
                            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                            arrayList.add(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                        }
                        onSuccess.invoke(arrayList);
                    } else {
                        onNoDiff.invoke();
                    }
                    if (searchMixFeedList != null && (strLJJLJLI = searchMixFeedList.LJJLJLI()) != null && strLJJLJLI.length() > 0) {
                        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ISearchAsyncParamManager.class, false);
                        if (serviceFromMap != null) {
                            iSearchAsyncParamManagerLIZ = (ISearchAsyncParamManager) serviceFromMap;
                        } else {
                            iSearchAsyncParamManagerLIZ = SearchAsyncAdParamManagerImpl.LIZ();
                        }
                        iSearchAsyncParamManagerLIZ.setLatestSatiParamForPitaya(searchMixFeedList.LJJLJLI());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.mix.ra.sea380", "gasad", "java/lang/Exception", ProfileManager.VERSION);
                    String message = e.getMessage();
                    if (message == null) {
                        message = "empty msg";
                    }
                    onFail.invoke(message);
                }
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.commercialize.ISearchRankService
    public final IRankDepend<C890590Ypy, double[]> getSearchMixInFeedRankDepend() {
        return SearchMixInFeedRankDepend.a;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.ISearchRankService
    public final IRankDepend<C890590Ypy, double[]> getSearchMixOutFeedRankDepend() {
        return SearchMixOutFeedRankDepend.a;
    }
}
