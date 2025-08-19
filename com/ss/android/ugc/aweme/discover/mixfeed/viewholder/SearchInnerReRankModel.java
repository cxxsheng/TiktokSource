package com.ss.android.ugc.aweme.discover.mixfeed.viewholder;

import X.C0YHF;
import X.C0YOB;
import X.C0YOR;
import X.C0Z5W;
import X.C0Z5Z;
import X.C1181120gjT;
import X.C400020FfZ;
import X.C881030YaY;
import X.C888360YmN;
import X.C888370YmO;
import X.C888730Ymy;
import X.InterfaceC888420YmT;
import android.text.TextUtils;
import com.bytedance.apm.ApmAgent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.commercialize.search.service.CommercialFlowFeedService;
import com.ss.android.ugc.aweme.commercialize.search.service.ISearchAdHotSpotLogHelperService;
import com.ss.android.ugc.aweme.commercialize.search.service.SearchAdHotSpotLogHelperService;
import com.ss.android.ugc.aweme.common.presenter.IFilterCommentCardModel;
import com.ss.android.ugc.aweme.common.presenter.InsertParam;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchMixFeed;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchMixFeedList;
import com.ss.android.ugc.aweme.discover.mixfeed.model.GradientBgData;
import com.ss.android.ugc.aweme.discover.model.SearchApiResult;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.feed.model.search.SearchExtraStruct;
import com.ss.android.ugc.aweme.feed.model.search.SearchMergedLogData;
import com.ss.android.ugc.aweme.newfollow.model.BaseFlowFeed;
import com.ss.android.ugc.aweme.search.abtest.experiment.DetailDataMonitor;
import com.ss.android.ugc.aweme.search.adapter.mutilcolumn.experiment.MixSearchReRankExperiment;
import com.ss.android.ugc.aweme.search.feed.ISearchInnerReRankModel;
import com.ss.android.ugc.aweme.search.mob.SearchInnerFlowDataSourceEvent;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS379S0000000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class SearchInnerReRankModel extends C0YOB implements ISearchInnerReRankModel, IFilterCommentCardModel {
    public static boolean r;
    public static int s = -1;
    public boolean c;
    public String e;
    public C0YHF g;
    public Map<String, ? extends Object> h;
    public Map<String, ? extends Object> i;
    public boolean j;
    public HashSet<String> k;

    /* renamed from: m, reason: collision with root package name */
    public String f9451m;
    public HashMap<String, Integer> n;
    public GradientBgData o;
    public Integer p;
    public final LinkedHashSet<String> b = new LinkedHashSet<>();
    public final int d = 1;
    public String f = LJJJJ();
    public String l = "";
    public final InterfaceC888420YmT q = CommercialFlowFeedService.LIZ().LJIIJJI();

    @Override // X.C0Z3G
    public final boolean LJIILIIL() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.search.feed.ISearchInnerReRankModel
    public final String LJFF() {
        return this.f;
    }

    @Override // com.ss.android.ugc.aweme.search.feed.ISearchInnerReRankModel
    public final boolean LJIIIZ() {
        return this.j;
    }

    /* JADX WARN: Removed duplicated region for block: B:353:0x08cc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJLJLLL(com.ss.android.ugc.aweme.discover.mixfeed.SearchMixFeedList r23, java.util.List r24) {
        /*
            Method dump skipped, instructions count: 2822
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchInnerReRankModel.LJLJLLL(com.ss.android.ugc.aweme.discover.mixfeed.SearchMixFeedList, java.util.List):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1023460cdB
    public final boolean isHasMore() {
        SearchMixFeedList searchMixFeedList = (SearchMixFeedList) this.mData;
        if (searchMixFeedList != null) {
            return searchMixFeedList.hasMore();
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C0YOB, X.C0LMX
    public final List<Aweme> getAwemeList() {
        List<SearchMixFeed> items;
        SearchMixFeedList searchMixFeedList = (SearchMixFeedList) this.mData;
        if (searchMixFeedList != null) {
            items = searchMixFeedList.getItems();
        } else {
            items = null;
        }
        return C0YOB.LJJZZI(items);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC897200Z1n, X.AbstractC1023460cdB
    public final List<SearchMixFeed> getItems() {
        List<SearchMixFeed> items;
        SearchMixFeedList searchMixFeedList = (SearchMixFeedList) this.mData;
        if (searchMixFeedList == null || (items = searchMixFeedList.getItems()) == null) {
            return new ArrayList();
        }
        return items;
    }

    @Override // com.ss.android.ugc.aweme.search.feed.ISearchInnerReRankModel
    public final void LIZIZ() {
        boolean z;
        if (!this.c) {
            z = true;
        } else {
            z = false;
        }
        this.j = z;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("this.updateUseSearchDefaultDataSource: ");
        sb.append(this.j);
        C1181120gjT.LIZLLL("SearchInnerReRankModel", StringBuilderCache.release(sb));
    }

    public final C888360YmN LJLILLLLZI() {
        C888360YmN c888360YmN = new C888360YmN();
        c888360YmN.LIZ = this.e;
        c888360YmN.LIZIZ = LJJJJ();
        c888360YmN.LIZJ = this.f;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[getAnchorDoc] ");
        sb.append(c888360YmN);
        C1181120gjT.LIZ("SearchInnerReRankModel", StringBuilderCache.release(sb));
        return c888360YmN;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJLJJI() {
        Integer numValueOf;
        Integer numValueOf2;
        Object orNull;
        if (MixSearchReRankExperiment.LIZ() && ((Number) MixSearchReRankExperiment.BlockScroll.LIZ.getValue()).intValue() == 1) {
            List<SearchMixFeed> items = ((SearchMixFeedList) this.mData).getItems();
            if (items != null && (orNull = CollectionsKt___CollectionsKt.getOrNull(items, 0)) != null) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(orNull);
                ((SearchMixFeedList) this.mData).setItems(arrayList);
                ((SearchMixFeedList) this.mData).setHasMore(true);
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[handleBlockScroll] first==null! mData:");
            T t2 = this.mData;
            if (t2 != 0) {
                numValueOf = Integer.valueOf(t2.hashCode());
            } else {
                numValueOf = null;
            }
            sb.append(numValueOf);
            sb.append(" items:");
            List<SearchMixFeed> items2 = ((SearchMixFeedList) this.mData).getItems();
            if (items2 != null) {
                numValueOf2 = Integer.valueOf(items2.size());
            } else {
                numValueOf2 = null;
            }
            sb.append(numValueOf2);
            C1181120gjT.LIZJ("SearchInnerReRankModel", StringBuilderCache.release(sb), null);
        }
    }

    @Override // X.AbstractC1023460cdB
    public final int generateListQueryType(Object[] objArr) {
        return super.generateListQueryType(objArr);
    }

    @Override // X.AbstractC1023460cdB
    public final void refreshList(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        LJLJJLL(0, 1, this.a);
    }

    public static final class Companion {
        public static void LIZ(boolean z) {
            if (SearchInnerReRankModel.r != z) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("[scrolledInside] ");
                sb.append(SearchInnerReRankModel.r);
                sb.append(" → ");
                sb.append(z);
                C1181120gjT.LIZ("SearchInnerReRankModel", StringBuilderCache.release(sb));
                SearchInnerReRankModel.r = z;
            }
        }
    }

    @Override // X.AbstractC897200Z1n, X.C0G80
    /* renamed from: LJLJJL, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public final void handleData(SearchMixFeedList searchMixFeedList) {
        try {
            LJLL(searchMixFeedList);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.d.mix.vie.sea33", "hd", "java/lang/Throwable", ProfileManager.VERSION);
            C0Z5W c0z5wLIZ = C888730Ymy.LIZ(hashCode(), C888370YmO.class);
            c0z5wLIZ.LJFF();
            c0z5wLIZ.LJ(this);
            c0z5wLIZ.LJI(new C0Z5Z() { // from class: X.0YmL
                @Override // X.C0Z5Y
                public final void LIZIZ(Throwable e) {
                    Intrinsics.checkNotNullParameter(e, "e");
                    this.LIZIZ.mData = null;
                }
            });
            c0z5wLIZ.LIZLLL(th);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1023460cdB
    public final void loadMoreList(Object... params) {
        int cursor;
        SearchMixFeedList searchMixFeedList;
        Intrinsics.checkNotNullParameter(params, "params");
        if (!CollectionUtils.isEmpty(getItems()) && (searchMixFeedList = (SearchMixFeedList) this.mData) != null) {
            cursor = searchMixFeedList.getCursor();
        } else {
            cursor = 0;
        }
        LJLJJLL(cursor, 4, this.a);
    }

    @Override // com.ss.android.ugc.aweme.common.presenter.IFilterCommentCardModel
    public final boolean needRemove(List<Aweme> awemeList) {
        Intrinsics.checkNotNullParameter(awemeList, "awemeList");
        for (Object obj : awemeList) {
            Integer num = (Integer) ((Aweme) obj).getOtherParam("search_doc_type");
            if (num != null && num.intValue() == 342) {
                if (obj != null) {
                    return true;
                }
                return false;
            }
        }
        return false;
    }

    public final void LJLI(SearchMixFeed searchMixFeed) {
        ISearchAdHotSpotLogHelperService iSearchAdHotSpotLogHelperServiceLIZJ;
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
                    iSearchAdHotSpotLogHelperServiceLIZJ.LIZ(awemeRawAdLIZ, LJJJIL());
                    return;
                }
            }
        }
        ApmAgent.monitorEvent("hotspot_slardar_failed", null, null, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.search.feed.ISearchInnerReRankModel
    public final void insertECSearchAlienCard(InsertParam<Aweme> insertParam) {
        String aid;
        if (insertParam != null) {
            int i = insertParam.position;
            List<Aweme> list = insertParam.toInsertList;
            ArrayList arrayList = new ArrayList();
            if (list != null) {
                int i2 = 0;
                for (Object obj : list) {
                    int i3 = i2 + 1;
                    if (i2 < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    Aweme aweme = (Aweme) obj;
                    SearchMixFeed searchMixFeed = new SearchMixFeed();
                    if (aweme != null) {
                        aid = aweme.getAid();
                    } else {
                        aid = null;
                    }
                    searchMixFeed.docId = aid;
                    searchMixFeed.setAweme(aweme);
                    searchMixFeed.setType(65280);
                    arrayList.add(searchMixFeed);
                    i2 = i3;
                }
            }
            List<SearchMixFeed> items = ((SearchMixFeedList) this.mData).getItems();
            if (items != null) {
                items.addAll(i, arrayList);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.search.feed.ISearchInnerReRankModel
    public final void onCurrentPageDataChanged(int i) {
        String str;
        List<SearchMixFeed> items;
        SearchMixFeed searchMixFeed;
        String str2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[onCurrentPageDataChanged] currentScrolledInside:");
        sb.append(r);
        sb.append(" currentItem:");
        sb.append(i);
        sb.append(" firstOrNull:");
        sb.append((String) CollectionsKt___CollectionsKt.firstOrNull(this.b));
        StringBuilder sb2 = new StringBuilder(StringBuilderCache.release(sb));
        Companion.LIZ(true);
        if (MixSearchReRankExperiment.LIZIZ() && !this.c) {
            HashMap<String, Integer> map = this.n;
            if (map != null && (str = (String) CollectionsKt___CollectionsKt.firstOrNull(this.b)) != null && str.length() != 0) {
                Integer num = map.get(str);
                if (num != null && num.intValue() >= i) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(" currentIndex(");
                    sb3.append(str);
                    sb3.append(", ");
                    sb3.append(num);
                    sb3.append(')');
                    sb2.append(StringBuilderCache.release(sb3));
                } else {
                    map.put(str, Integer.valueOf(i));
                    SearchMixFeedList searchMixFeedList = (SearchMixFeedList) this.mData;
                    if (searchMixFeedList != null && (items = searchMixFeedList.getItems()) != null && (searchMixFeed = (SearchMixFeed) CollectionsKt___CollectionsKt.getOrNull(items, i)) != null && (str2 = searchMixFeed.inFeedAwemeId) != null && str2.length() != 0) {
                        this.b.add(str2);
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append(" addAid:");
                        sb4.append(str2);
                        sb2.append(StringBuilderCache.release(sb4));
                    }
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append(" saveIndex(");
                    sb5.append(str);
                    sb5.append(", ");
                    sb5.append(i);
                    sb5.append(')');
                    sb2.append(StringBuilderCache.release(sb5));
                }
            }
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append(" rerankApiIndex:");
            sb6.append(this.n);
            sb2.append(StringBuilderCache.release(sb6));
        }
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        C1181120gjT.LIZ("SearchInnerReRankModel", string);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:130:0x02ac A[PHI: r8
      0x02ac: PHI (r8v8 java.lang.String) = (r8v7 java.lang.String), (r8v9 java.lang.String) binds: [B:125:0x029e, B:129:0x02aa] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:137:0x02c2  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x02ce  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x02f9  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0316  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x036b  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x036d  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x036f  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0372  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x03d6  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x03e3  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x0447  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJLL(com.ss.android.ugc.aweme.discover.mixfeed.SearchMixFeedList r15) {
        /*
            Method dump skipped, instructions count: 1172
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchInnerReRankModel.LJLL(com.ss.android.ugc.aweme.discover.mixfeed.SearchMixFeedList):void");
    }

    public final Map<String, String> LJLJI(SearchMixFeed searchMixFeed, String str) {
        HashMap map = new HashMap();
        map.put("impr_id", str);
        if (this.mListQueryType != 1) {
            str = LJJJJ();
        }
        map.put("search_id", str);
        map.put("search_keyword", LJJIJIL());
        map.put("rank", String.valueOf(searchMixFeed.rank));
        map.put("enter_from", "general_search");
        map.put("search_type", "general");
        return map;
    }

    public final void LJLJL(Boolean bool, String str) {
        String str2;
        SearchInnerFlowDataSourceEvent searchInnerFlowDataSourceEvent = new SearchInnerFlowDataSourceEvent();
        searchInnerFlowDataSourceEvent.LJJI("type", "general");
        searchInnerFlowDataSourceEvent.LJJI("data_type", str);
        searchInnerFlowDataSourceEvent.LJLI(this.e);
        searchInnerFlowDataSourceEvent.LJJI("outside_search_id", LJJJJ());
        if (bool != null) {
            if (bool.booleanValue()) {
                str2 = ProfileManager.VERSION;
            } else {
                str2 = "0";
            }
            searchInnerFlowDataSourceEvent.LJJI("use_datasource_by_cache", str2);
        }
        searchInnerFlowDataSourceEvent.post();
    }

    @Override // com.ss.android.ugc.aweme.common.presenter.IFilterCommentCardModel
    public final List<Aweme> removeCommentCardDuplicateAwemes(List<Aweme> awemeList, Aweme aweme) {
        List mutableList;
        Intrinsics.checkNotNullParameter(awemeList, "awemeList");
        ArrayList arrayList = new ArrayList();
        for (Object obj : awemeList) {
            Integer num = (Integer) ((Aweme) obj).getOtherParam("search_doc_type");
            if (num != null && num.intValue() == 342) {
                arrayList.add(obj);
            }
        }
        if (!arrayList.isEmpty()) {
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add(((Aweme) it.next()).getAid());
            }
            Set mutableSet = CollectionsKt___CollectionsKt.toMutableSet(arrayList2);
            ArrayList arrayList3 = new ArrayList();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Object obj2 : mutableSet) {
                if (obj2 != null) {
                    ArrayList arrayList4 = new ArrayList();
                    for (Object obj3 : awemeList) {
                        if (Intrinsics.areEqual(((Aweme) obj3).getAid(), obj2)) {
                            arrayList4.add(obj3);
                        }
                    }
                    linkedHashMap.put(obj2, arrayList4);
                }
            }
            Iterator it2 = linkedHashMap.keySet().iterator();
            while (it2.hasNext()) {
                List list = (List) linkedHashMap.get(it2.next());
                if (list != null && (mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) list)) != null && mutableList.size() != 1) {
                    if (aweme != null) {
                        Iterator it3 = mutableList.iterator();
                        while (it3.hasNext()) {
                            if (it3.next() == aweme) {
                                Iterator it4 = mutableList.iterator();
                                while (true) {
                                    if (!it4.hasNext()) {
                                        break;
                                    }
                                    if (it4.next() == aweme) {
                                        it4.remove();
                                        break;
                                    }
                                }
                                arrayList3.addAll(mutableList);
                            }
                        }
                    }
                    mutableList.remove(CollectionsKt___CollectionsKt.first(mutableList));
                    arrayList3.addAll(mutableList);
                }
            }
            Iterator it5 = arrayList3.iterator();
            while (it5.hasNext()) {
                Object next = it5.next();
                Iterator<Aweme> it6 = awemeList.iterator();
                while (true) {
                    if (!it6.hasNext()) {
                        break;
                    }
                    if (it6.next() == next) {
                        it6.remove();
                        break;
                    }
                }
            }
        }
        return awemeList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJLIL(String str, HashSet<String> hashSet, int i) {
        Map<String, Object> ecomEnterInnerInfo;
        Map<String, Object> enterInnerInfo;
        List<SearchMixFeed> items;
        SearchMixFeed searchMixFeed;
        Object objLIZJ;
        String aid;
        SearchMergedLogData searchLogData;
        Integer num;
        List<SearchMixFeed> items2;
        int iIntValue;
        String str2;
        List<SearchMixFeed> items3;
        BaseFlowFeed baseFlowFeed;
        Aweme aweme;
        SearchExtraStruct searchExtraStruct;
        List<SearchMixFeed> items4;
        BaseFlowFeed baseFlowFeed2;
        Aweme aweme2;
        SearchExtraStruct searchExtraStruct2;
        List<SearchMixFeed> items5;
        SearchMixFeed searchMixFeed2;
        String str3;
        C1181120gjT.LIZLLL("SearchInnerReRankModel", "start fetchList");
        this.e = str;
        s = i;
        SearchMixFeedList searchMixFeedList = (SearchMixFeedList) this.mData;
        if (searchMixFeedList != null && (items5 = searchMixFeedList.getItems()) != null && (searchMixFeed2 = (SearchMixFeed) CollectionsKt___CollectionsKt.firstOrNull((List) items5)) != null && (str3 = searchMixFeed2.inFeedAwemeId) != null && hashSet != null && hashSet.contains(str3)) {
            LJLJL(Boolean.TRUE, "outside_stream");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("fetchList end, hit useDefaultDataSourceAidSet. aid: ");
            sb.append(str3);
            C1181120gjT.LIZLLL("SearchInnerReRankModel", StringBuilderCache.release(sb));
            return;
        }
        this.mListQueryType = 1;
        SearchMixFeedList searchMixFeedList2 = (SearchMixFeedList) this.mData;
        String aid2 = null;
        if (searchMixFeedList2 != null && (items4 = searchMixFeedList2.getItems()) != null && (baseFlowFeed2 = (BaseFlowFeed) CollectionsKt___CollectionsKt.firstOrNull((List) items4)) != null && (aweme2 = baseFlowFeed2.getAweme()) != null && (searchExtraStruct2 = aweme2.getSearchExtraStruct()) != null) {
            ecomEnterInnerInfo = searchExtraStruct2.getEcomEnterInnerInfo();
        } else {
            ecomEnterInnerInfo = null;
        }
        this.h = ecomEnterInnerInfo;
        SearchMixFeedList searchMixFeedList3 = (SearchMixFeedList) this.mData;
        if (searchMixFeedList3 != null && (items3 = searchMixFeedList3.getItems()) != null && (baseFlowFeed = (BaseFlowFeed) CollectionsKt___CollectionsKt.firstOrNull((List) items3)) != null && (aweme = baseFlowFeed.getAweme()) != null && (searchExtraStruct = aweme.getSearchExtraStruct()) != null) {
            enterInnerInfo = searchExtraStruct.getEnterInnerInfo();
        } else {
            enterInnerInfo = null;
        }
        this.i = enterInnerInfo;
        C0YHF c0yhf = new C0YHF();
        SearchMixFeedList searchMixFeedList4 = (SearchMixFeedList) this.mData;
        if (searchMixFeedList4 != null && (items = searchMixFeedList4.getItems()) != null && (searchMixFeed = (SearchMixFeed) CollectionsKt___CollectionsKt.firstOrNull((List) items)) != null) {
            this.b.add(searchMixFeed.inFeedAwemeId);
            if (MixSearchReRankExperiment.LIZIZ()) {
                HashMap<String, Integer> map = this.n;
                if (map != null) {
                    num = map.get(searchMixFeed.inFeedAwemeId);
                } else {
                    num = null;
                }
                SearchMixFeedList searchMixFeedList5 = (SearchMixFeedList) this.mData;
                if (searchMixFeedList5 != null && (items2 = searchMixFeedList5.getItems()) != null && items2.size() > 0 && num != null && num.intValue() > 0 && 1 <= (iIntValue = num.intValue())) {
                    int i2 = 1;
                    while (true) {
                        SearchMixFeed searchMixFeed3 = (SearchMixFeed) CollectionsKt___CollectionsKt.getOrNull(items2, i2);
                        if (searchMixFeed3 != null && (str2 = searchMixFeed3.inFeedAwemeId) != null && str2.length() != 0) {
                            this.b.add(str2);
                        }
                        if (i2 == iIntValue) {
                            break;
                        } else {
                            i2++;
                        }
                    }
                }
            }
            Map<String, String> serverLogData = searchMixFeed.getServerLogData();
            if (serverLogData == null || (aid = serverLogData.get("search_result_id")) == null) {
                Aweme aweme3 = searchMixFeed.getAweme();
                if (aweme3 != null && (searchLogData = aweme3.getSearchLogData()) != null) {
                    objLIZJ = searchLogData.LIZJ("search_result_id");
                } else {
                    objLIZJ = null;
                }
                if (!(objLIZJ instanceof String) || (aid = (String) objLIZJ) == null) {
                    Aweme aweme4 = searchMixFeed.getAweme();
                    if (aweme4 != null) {
                        aid = aweme4.getAid();
                    } else {
                        aid = null;
                    }
                }
            }
            StringBuilder sb2 = new StringBuilder("[fetchList AnchorInfo#init] docType:");
            sb2.append(searchMixFeed.getDocType());
            sb2.append(" alaSrc:");
            sb2.append(searchMixFeed.getAlaSrc());
            sb2.append(" searchResultId:");
            sb2.append(aid);
            sb2.append(" aid:");
            Aweme aweme5 = searchMixFeed.getAweme();
            if (aweme5 != null) {
                aid2 = aweme5.getAid();
            }
            sb2.append(aid2);
            sb2.append(" inFeedAwemeId:");
            sb2.append(searchMixFeed.inFeedAwemeId);
            sb2.append(" aidItemSet:");
            sb2.append(this.b);
            C1181120gjT.LIZ("SearchInnerReRankModel", sb2.toString());
            c0yhf.LIZ = aid;
            c0yhf.LIZIZ = Integer.valueOf(searchMixFeed.getDocType());
            c0yhf.LIZJ = searchMixFeed.getAlaSrc();
        }
        this.g = c0yhf;
        refreshList(1);
    }

    /* JADX WARN: Removed duplicated region for block: B:110:0x02e9  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x02f5  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0301  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x030f  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0312  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x031c  */
    /* JADX WARN: Removed duplicated region for block: B:144:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x01a0  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x01b0  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x020b  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0219  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x022c  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0254  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0281  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x028c  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0291  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0296  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x029d  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x02a0  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x02a6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJLJJLL(int r15, int r16, java.lang.String r17) {
        /*
            Method dump skipped, instructions count: 876
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchInnerReRankModel.LJLJJLL(int, int, java.lang.String):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [T, com.ss.android.ugc.aweme.discover.mixfeed.SearchMixFeedList] */
    public final void LJLIIL(C0YOB model, HashSet<String> hashSet, HashMap<String, Integer> map, String str, Integer num, String docLayoutType) {
        String aid;
        String str2;
        String imprId;
        LogPbBean logPb;
        String imprId2;
        LogPbBean logPb2;
        String strJoinToString$default;
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(docLayoutType, "docLayoutType");
        List<SearchMixFeed> items = model.getItems();
        String strJoinToString$default2 = null;
        if (DetailDataMonitor.LIZ) {
            if (items != null) {
                strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(items, null, null, null, 0, null, AFLambdaS379S0000000_21.get$arr$(36), 31, null);
            } else {
                strJoinToString$default = null;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("SearchInnerReRankModel [buildSearchMixFeedList] 1. ");
            sb.append(strJoinToString$default);
            DetailDataMonitor.LIZJ(StringBuilderCache.release(sb));
        }
        this.a = model.LJJIJIL();
        LJJLI(model.LJJIJL());
        this.l = model.LJJJJIZL();
        if (TextUtils.isEmpty(this.f)) {
            C881030YaY c881030YaY = C881030YaY.LIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("buildSearchMixFeedList() - innerRerankSearchId = ");
            sb2.append(this.f);
            sb2.append(", searchId = ");
            sb2.append(LJJJJ());
            sb2.append(", model.data?.logPb?.imprId = ");
            SearchApiResult searchApiResult = (SearchApiResult) model.getData();
            if (searchApiResult != null && (logPb2 = searchApiResult.getLogPb()) != null) {
                imprId = logPb2.getImprId();
            } else {
                imprId = null;
            }
            sb2.append(imprId);
            sb2.append(", hashCode = ");
            sb2.append(hashCode());
            c881030YaY.report("SearchInnerReRankModel", null, new Exception(StringBuilderCache.release(sb2)));
            SearchApiResult searchApiResult2 = (SearchApiResult) model.getData();
            if (searchApiResult2 != null && (logPb = searchApiResult2.getLogPb()) != null && (imprId2 = logPb.getImprId()) != null) {
                this.f = imprId2;
            }
        }
        this.k = hashSet;
        ?? searchMixFeedList = new SearchMixFeedList();
        if (num != null && num.intValue() >= 0 && items.size() > 0) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("[buildSearchMixFeedList] aid:");
            sb3.append(str);
            sb3.append(" rankInList:");
            sb3.append(num);
            sb3.append(' ');
            C1181120gjT.LIZ("SearchInnerReRankModel", StringBuilderCache.release(sb3));
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(items.subList(num.intValue(), items.size()));
            searchMixFeedList.setItems(arrayList);
        } else {
            ArrayList arrayList2 = new ArrayList();
            boolean z = false;
            for (SearchMixFeed searchMixFeed : items) {
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("[buildSearchMixFeedList] aid:");
                sb4.append(str);
                sb4.append(" hasInnerFeed:");
                sb4.append(z);
                sb4.append(" innerFeedNumber:");
                sb4.append(0);
                sb4.append(" item.aid:");
                Aweme aweme = searchMixFeed.getAweme();
                if (aweme != null) {
                    aid = aweme.getAid();
                } else {
                    aid = null;
                }
                sb4.append(aid);
                sb4.append(" search_result_id:");
                Map<String, String> serverLogData = searchMixFeed.getServerLogData();
                if (serverLogData != null) {
                    str2 = serverLogData.get("search_result_id");
                } else {
                    str2 = null;
                }
                sb4.append(str2);
                sb4.append(" inFeedAwemeId:");
                sb4.append(searchMixFeed.inFeedAwemeId);
                C1181120gjT.LIZ("SearchInnerReRankModel", StringBuilderCache.release(sb4));
                if (Intrinsics.areEqual(searchMixFeed.inFeedAwemeId, str)) {
                    z = true;
                } else if (z) {
                }
                if (C0YOB.LJJZ(searchMixFeed) != null) {
                    Intrinsics.checkNotNull(searchMixFeed);
                    arrayList2.add(searchMixFeed);
                }
            }
            searchMixFeedList.setItems(arrayList2);
        }
        if (DetailDataMonitor.LIZ) {
            List<SearchMixFeed> items2 = searchMixFeedList.getItems();
            if (items2 != null) {
                strJoinToString$default2 = CollectionsKt___CollectionsKt.joinToString$default(items2, null, null, null, 0, null, AFLambdaS379S0000000_21.get$arr$(35), 31, null);
            }
            DetailDataMonitor.LIZJ("SearchInnerReRankModel [buildSearchMixFeedList] " + strJoinToString$default2);
        }
        searchMixFeedList.setHasMore(MixSearchReRankExperiment.LIZIZ());
        searchMixFeedList.setCursor(0);
        this.f9451m = docLayoutType;
        this.mData = searchMixFeedList;
        LJLJJI();
        this.n = map;
    }

    /* JADX WARN: Code restructure failed: missing block: B:135:0x022b, code lost:
    
        continue;
     */
    /* JADX WARN: Type inference failed for: r3v5, types: [T, com.ss.android.ugc.aweme.discover.mixfeed.SearchMixFeedList] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJLIIIL(X.AbstractC888220Ym9<?> r18, java.util.HashSet<java.lang.String> r19, java.util.HashMap<java.lang.String, java.lang.Integer> r20, java.lang.String r21, com.ss.android.ugc.aweme.feed.model.Aweme r22, java.lang.Integer r23, java.lang.String r24) {
        /*
            Method dump skipped, instructions count: 702
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchInnerReRankModel.LJLIIIL(X.0Ym9, java.util.HashSet, java.util.HashMap, java.lang.String, com.ss.android.ugc.aweme.feed.model.Aweme, java.lang.Integer, java.lang.String):void");
    }
}
