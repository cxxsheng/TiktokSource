package com.ss.android.ugc.aweme.bizmodule.common.detail;

import X.C0G28;
import X.C0M0H;
import X.C1006140cBF;
import X.C891403Tp;
import X.C973850bLA;
import X.C976490bPQ;
import X.C976500bPR;
import X.C976730bPo;
import X.C976740bPp;
import X.C979750bUg;
import X.C994330bsC;
import X.C998130byK;
import X.InterfaceC2264641Ddj;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.aweme.groupon.basic.interceptor.NearbyDualFeedNetRetryInterceptor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.basic.monitor.NearbyMonitorParameterType;
import com.ss.android.ugc.aweme.bizmodule.c2feed.feed.api.NearbyDualFeedApi;
import com.ss.android.ugc.aweme.bizmodule.fullfeed.api.NearbyFeedItemList;
import com.ss.android.ugc.aweme.detail.extensions.data.CommonDataExtension;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.NearbyCities;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyInnerClientExtra;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import com.ss.android.ugc.aweme.profile.FunctoolsKt;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class NearbyInnerDataExtension extends CommonDataExtension<NearbyInnerFeedParam, Aweme> {
    public static final C998130byK Companion = new Object() { // from class: X.0byK
    };
    public boolean hasAddCache;
    public volatile boolean hasMore = true;
    public int source = 1;
    public int pullType = PullType.INIT.getValue();
    public final AtomicInteger loadBrush = new AtomicInteger(1);

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public boolean hasLatest() {
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public List<Aweme> rebuildData(List<? extends Aweme> list) {
        return list;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes13.dex */
    public static final class PullType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ PullType[] $VALUES;
        public static final PullType INIT;
        public static final PullType LOAD_MORE;
        public final int value;

        public static EnumEntries<PullType> getEntries() {
            return $ENTRIES;
        }

        public final int getValue() {
            return this.value;
        }

        public static PullType[] values() {
            return (PullType[]) $VALUES.clone();
        }

        static {
            PullType pullType = new PullType("INIT", 0, 0);
            INIT = pullType;
            PullType pullType2 = new PullType("LOAD_MORE", 1, 2);
            LOAD_MORE = pullType2;
            PullType[] pullTypeArr = {pullType, pullType2};
            $VALUES = pullTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(pullTypeArr);
        }

        public static PullType valueOf(String str) {
            return (PullType) Enum.valueOf(PullType.class, str);
        }

        public PullType(String str, int i, int i2) {
            this.value = i2;
        }
    }

    private final int getPullType() {
        return this.pullType;
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public boolean hasMore() {
        return this.hasMore;
    }

    private final int getLocationEnable() {
        return SimpleLocationHelper.Companion.isLocationEnabled() ? 1 : 0;
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public C0M0H getDetailDataConfig() {
        C0M0H c0m0h = new C0M0H();
        c0m0h.LIZJ = true;
        return c0m0h;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final List<Aweme> doRequestRefresh() {
        Object obj;
        Integer numValueOf;
        int size;
        long jCurrentTimeMillis = System.currentTimeMillis();
        C976500bPR c976500bPR = new C976500bPR("nearby_inner_detail_request_monitor");
        try {
            c976500bPR.LIZIZ("source", String.valueOf(this.source), NearbyMonitorParameterType.METRIC);
            NearbyDualFeedNetRetryInterceptor nearbyDualFeedNetRetryInterceptor = NearbyDualFeedApi.LIZ;
            NearbyDualFeedApi.RetrofitApi retrofitApiLIZ = C976730bPo.LIZ();
            String ids = ((NearbyInnerFeedParam) getFeedParam()).getIds();
            int locationEnable = getLocationEnable();
            Integer numValueOf2 = Integer.valueOf(this.source);
            NearbyPageType nearbyPageType = ((NearbyInnerFeedParam) getFeedParam()).getNearbyPageType();
            if (nearbyPageType != null) {
                numValueOf = Integer.valueOf(nearbyPageType.getServerCode());
            } else {
                numValueOf = null;
            }
            NearbyFeedItemList nearbyFeedItemList = retrofitApiLIZ.fetchNearbyInnerDetail(ids, locationEnable, numValueOf2, numValueOf).get();
            Intrinsics.checkNotNull(nearbyFeedItemList);
            C0G28.LIZ(nearbyFeedItemList, false);
            List<Aweme> resultByRemoveSameData = getResultByRemoveSameData(nearbyFeedItemList.getItems());
            if (resultByRemoveSameData != null) {
                Iterator<T> it = resultByRemoveSameData.iterator();
                while (it.hasNext()) {
                    ((Aweme) it.next()).grouponOutRecommendInfo = ((NearbyInnerFeedParam) getFeedParam()).getOutRecommendInfo();
                }
            }
            List<Aweme> items = nearbyFeedItemList.getItems();
            if (items != null) {
                size = items.size();
            } else {
                size = 0;
            }
            C976490bPQ.LIZJ(c976500bPR, nearbyFeedItemList, size, System.currentTimeMillis() - jCurrentTimeMillis, nearbyFeedItemList.getServerLatency(), false);
            Object objEmptyList = resultByRemoveSameData;
            if (resultByRemoveSameData == null) {
                objEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            Result.m1866constructorimpl(objEmptyList);
            obj = objEmptyList;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.bi.com.de.nea48", "doreref", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            obj = objCreateFailure;
        }
        if (!Result.m1873isSuccessimpl(obj)) {
            C976490bPQ.LIZ(c976500bPR, Result.m1869exceptionOrNullimpl(obj), System.currentTimeMillis() - jCurrentTimeMillis, false);
        }
        ResultKt.throwOnFailure(obj);
        return (List) obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x007b  */
    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.util.List<com.ss.android.ugc.aweme.feed.model.Aweme> initData() {
        /*
            r8 = this;
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            java.lang.Object r7 = r8.getInjectData()
            com.ss.android.ugc.aweme.feed.model.Aweme r7 = (com.ss.android.ugc.aweme.feed.model.Aweme) r7
            if (r7 == 0) goto Lee
            r4.add(r7)
            com.ss.android.ugc.aweme.feed.param.FeedParam r0 = r8.getFeedParam()
            java.lang.String r0 = r0.getEnterFrom()
            boolean r0 = X.C979750bUg.LJII(r0)
            if (r0 == 0) goto Lee
            com.ss.android.ugc.aweme.bizmodule.common.detail.NearbyInnerCacheManager r0 = com.ss.android.ugc.aweme.bizmodule.common.detail.NearbyInnerCacheManager.a
            boolean r0 = com.ss.android.ugc.aweme.bizmodule.common.detail.NearbyInnerCacheManager.d
            r6 = 0
            r3 = 1
            if (r0 == 0) goto Le9
            com.ss.android.ugc.aweme.bizmodule.c2feed.experiment.NearbyInnerCacheConfig r0 = com.ss.android.ugc.aweme.bizmodule.common.detail.NearbyInnerCacheManager.LJ()
            int r0 = r0.getPollCnt()
            if (r0 < r3) goto Le9
            java.util.concurrent.CopyOnWriteArrayList r0 = com.ss.android.ugc.aweme.bizmodule.common.detail.NearbyInnerCacheManager.LIZLLL()
            java.util.Iterator r5 = r0.iterator()
        L38:
            boolean r0 = r5.hasNext()
            if (r0 == 0) goto Le6
            java.lang.Object r2 = r5.next()
            r0 = r2
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = (com.ss.android.ugc.aweme.feed.model.Aweme) r0
            java.lang.String r1 = r0.getAid()
            java.lang.String r0 = r7.getAid()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L38
        L53:
            com.ss.android.ugc.aweme.bizmodule.common.detail.NearbyInnerCacheManager r0 = com.ss.android.ugc.aweme.bizmodule.common.detail.NearbyInnerCacheManager.a
            if (r2 == 0) goto L5e
            java.util.concurrent.CopyOnWriteArrayList r0 = com.ss.android.ugc.aweme.bizmodule.common.detail.NearbyInnerCacheManager.LIZLLL()
            r0.remove(r2)
        L5e:
            com.ss.android.ugc.aweme.bizmodule.common.detail.NearbyInnerCacheManager.LJII()
            java.util.concurrent.CopyOnWriteArrayList r0 = com.ss.android.ugc.aweme.bizmodule.common.detail.NearbyInnerCacheManager.LIZLLL()
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto Lac
            java.util.List r5 = kotlin.collections.CollectionsKt.emptyList()
        L6f:
            if (r5 == 0) goto Lee
        L71:
            java.util.Iterator r5 = r5.iterator()
        L75:
            boolean r0 = r5.hasNext()
            if (r0 == 0) goto Lee
            java.lang.Object r2 = r5.next()
            com.ss.android.ugc.aweme.feed.model.Aweme r2 = (com.ss.android.ugc.aweme.feed.model.Aweme) r2
            r4.add(r2)
            r8.hasAddCache = r3
            com.ss.android.ugc.aweme.bizmodule.common.detail.NearbyInnerCacheManager r0 = com.ss.android.ugc.aweme.bizmodule.common.detail.NearbyInnerCacheManager.a
            com.ss.android.ugc.aweme.profile.FunctoolsKt.LIZIZ(r0)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "add cache aweme="
            r1.append(r0)
            com.ss.android.ugc.aweme.profile.model.User r0 = r2.getAuthor()
            if (r0 == 0) goto Laa
            java.lang.String r0 = r0.getNickname()
        L9e:
            r1.append(r0)
            r0 = 32
            r1.append(r0)
            com.bytedance.memoryx.StringBuilderCache.release(r1)
            goto L75
        Laa:
            r0 = r6
            goto L9e
        Lac:
            com.ss.android.ugc.aweme.bizmodule.c2feed.experiment.NearbyInnerCacheConfig r0 = com.ss.android.ugc.aweme.bizmodule.common.detail.NearbyInnerCacheManager.LJ()
            int r1 = r0.getPollCnt()
            java.util.concurrent.CopyOnWriteArrayList r0 = com.ss.android.ugc.aweme.bizmodule.common.detail.NearbyInnerCacheManager.LIZLLL()
            int r0 = r0.size()
            int r2 = java.lang.Math.min(r1, r0)
            java.util.concurrent.CopyOnWriteArrayList r1 = com.ss.android.ugc.aweme.bizmodule.common.detail.NearbyInnerCacheManager.LIZLLL()
            r0 = 0
            java.util.List r0 = r1.subList(r0, r2)
            com.google.common.collect.ImmutableList r5 = com.google.common.collect.ImmutableList.copyOf(r0)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r5)
            java.util.Iterator r2 = r5.iterator()
        Ld4:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L71
            java.lang.Object r1 = r2.next()
            java.util.concurrent.CopyOnWriteArrayList r0 = com.ss.android.ugc.aweme.bizmodule.common.detail.NearbyInnerCacheManager.LIZLLL()
            r0.remove(r1)
            goto Ld4
        Le6:
            r2 = r6
            goto L53
        Le9:
            java.util.List r5 = kotlin.collections.CollectionsKt.emptyList()
            goto L6f
        Lee:
            java.util.List r0 = r8.getResultByRemoveSameData(r4)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.bizmodule.common.detail.NearbyInnerDataExtension.initData():java.util.List");
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final List<Aweme> doRequestLoadMore() {
        String strLIZLLL;
        Object obj;
        String json;
        String strLJIIJ;
        int size;
        int size2;
        long jCurrentTimeMillis = System.currentTimeMillis();
        C976500bPR c976500bPR = new C976500bPR("nearby_feed_in_request_monitor");
        NearbyPageType nearbyPageType = ((NearbyInnerFeedParam) getFeedParam()).getNearbyPageType();
        if (nearbyPageType != null) {
            strLIZLLL = C979750bUg.LIZLLL(nearbyPageType);
        } else {
            strLIZLLL = null;
        }
        c976500bPR.LIZIZ("page_type", strLIZLLL, NearbyMonitorParameterType.METRIC);
        try {
            String cityCode = getCityCode(((NearbyInnerFeedParam) getFeedParam()).getNearbyPageType());
            String roamCityName = getRoamCityName(((NearbyInnerFeedParam) getFeedParam()).getNearbyPageType());
            boolean z = true;
            c976500bPR.LIZIZ("type", String.valueOf(this.pullType + 1), NearbyMonitorParameterType.METRIC);
            c976500bPR.LIZIZ("city_code", cityCode, NearbyMonitorParameterType.METRIC);
            c976500bPR.LIZIZ("roam_city_name", roamCityName, NearbyMonitorParameterType.METRIC);
            c976500bPR.LIZIZ("source", String.valueOf(this.source), NearbyMonitorParameterType.METRIC);
            NearbyInnerReqParam nearbyReqParam = ((NearbyInnerFeedParam) getFeedParam()).getNearbyReqParam();
            if (nearbyReqParam != null) {
                json = GsonUtil.toJson(nearbyReqParam.copy(nearbyReqParam.id, nearbyReqParam.poiBackendType, nearbyReqParam.isLocalLifeVideo, nearbyReqParam.nearbyItemInfo, this.loadBrush.getAndAdd(1)));
            } else {
                json = null;
            }
            NearbyPageType pageType = ((NearbyInnerFeedParam) getFeedParam()).getNearbyPageType();
            if (pageType == null) {
                pageType = NearbyPageType.TAB_NEARBY;
            }
            Intrinsics.checkNotNullParameter(pageType, "pageType");
            C973850bLA c973850bLALIZ = C976740bPp.LIZ(null, pageType);
            NearbyDualFeedNetRetryInterceptor nearbyDualFeedNetRetryInterceptor = NearbyDualFeedApi.LIZ;
            NearbyDualFeedApi.RetrofitApi retrofitApiLIZ = C976730bPo.LIZ();
            int pullType = getPullType();
            int i = this.source;
            int locationEnable = getLocationEnable();
            String roamCityCode = getRoamCityCode(((NearbyInnerFeedParam) getFeedParam()).getNearbyPageType());
            String enterFrom = ((NearbyInnerFeedParam) getFeedParam()).getEnterFrom();
            String str = c973850bLALIZ.LIZIZ;
            String strLIZ = C891403Tp.LIZ();
            NearbyPageType nearbyPageType2 = ((NearbyInnerFeedParam) getFeedParam()).getNearbyPageType();
            if (nearbyPageType2 == null) {
                nearbyPageType2 = NearbyPageType.TAB_NEARBY;
            }
            int serverCode = nearbyPageType2.getServerCode();
            String sessionId = ((NearbyInnerFeedParam) getFeedParam()).getSessionId();
            if (this.source == 3) {
                strLJIIJ = ((NearbyInnerFeedParam) getFeedParam()).getEnterFrom();
            } else {
                strLJIIJ = C979750bUg.LJIIJ(((NearbyInnerFeedParam) getFeedParam()).getNearbyPageType());
            }
            NearbyFeedItemList nearbyFeedItemList = retrofitApiLIZ.fetchNearbyFeedForInner(pullType, i, locationEnable, json, cityCode, roamCityName, roamCityCode, enterFrom, str, strLIZ, serverCode, sessionId, strLJIIJ, null, ((NearbyInnerFeedParam) getFeedParam()).getGrouponSignInEnterMethod(), ((NearbyInnerFeedParam) getFeedParam()).getFeedTabId()).get();
            Intrinsics.checkNotNullExpressionValue(nearbyFeedItemList, "get(...)");
            NearbyFeedItemList nearbyFeedItemList2 = nearbyFeedItemList;
            NearbyPageType nearbyPageType3 = ((NearbyInnerFeedParam) getFeedParam()).getNearbyPageType();
            if (nearbyPageType3 == null) {
                nearbyPageType3 = NearbyPageType.TAB_NEARBY;
            }
            List<Aweme> items = nearbyFeedItemList2.getItems();
            if (items != null) {
                size = items.size();
            } else {
                size = 0;
            }
            C994330bsC.LJIIIZ(size, nearbyPageType3, "fresh_inner_feed");
            C0G28.LIZ(nearbyFeedItemList2, true);
            this.hasMore = nearbyFeedItemList2.isHasMore();
            List<Aweme> resultByRemoveSameData = getResultByRemoveSameData(nearbyFeedItemList2.getItems());
            if (resultByRemoveSameData == null || !(!resultByRemoveSameData.isEmpty())) {
                z = false;
            }
            if (z) {
                this.pullType = PullType.LOAD_MORE.getValue();
            }
            List<Aweme> items2 = nearbyFeedItemList2.getItems();
            if (items2 != null) {
                size2 = items2.size();
            } else {
                size2 = 0;
            }
            C976490bPQ.LIZJ(c976500bPR, nearbyFeedItemList2, size2, System.currentTimeMillis() - jCurrentTimeMillis, nearbyFeedItemList2.getServerLatency(), false);
            if (resultByRemoveSameData != null) {
                Iterator<T> it = resultByRemoveSameData.iterator();
                while (it.hasNext()) {
                    ((Aweme) it.next()).grouponOutRecommendInfo = ((NearbyInnerFeedParam) getFeedParam()).getOutRecommendInfo();
                }
            }
            if (resultByRemoveSameData == null) {
                resultByRemoveSameData = CollectionsKt__CollectionsKt.emptyList();
            }
            Result.m1866constructorimpl(resultByRemoveSameData);
            obj = resultByRemoveSameData;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.bi.com.de.nea48", "dorelomor", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            obj = objCreateFailure;
        }
        if (!Result.m1873isSuccessimpl(obj)) {
            C976490bPQ.LIZ(c976500bPR, Result.m1869exceptionOrNullimpl(obj), System.currentTimeMillis() - jCurrentTimeMillis, false);
        }
        ResultKt.throwOnFailure(obj);
        return (List) obj;
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.CommonDataExtension
    public Object doLoadLatest(Continuation<? super List<? extends Aweme>> continuation) {
        return super.doLoadLatest(continuation);
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.CommonDataExtension
    public Object doLoadMore(Continuation<? super List<? extends Aweme>> continuation) {
        return doRequestLoadMore();
    }

    private final List<Aweme> getResultByRemoveSameData(List<? extends Aweme> list) {
        List<Aweme> mutableList;
        if (list != null) {
            mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) list);
        } else {
            mutableList = null;
        }
        removeSameData(mutableList);
        return mutableList;
    }

    private final String getRoamCityCode(NearbyPageType nearbyPageType) {
        NearbyCities.CityBean cityBeanLJIIJ = C1006140cBF.LJIIJ(nearbyPageType);
        if (cityBeanLJIIJ != null) {
            return cityBeanLJIIJ.roamCityCode;
        }
        return null;
    }

    private final String getRoamCityName(NearbyPageType nearbyPageType) {
        NearbyCities.CityBean cityBeanLJIIJ = C1006140cBF.LJIIJ(nearbyPageType);
        if (cityBeanLJIIJ != null) {
            return cityBeanLJIIJ.getName();
        }
        return null;
    }

    private final String getCityCode(NearbyPageType nearbyPageType) {
        if (TextUtils.isEmpty(C1006140cBF.LJIIL(nearbyPageType))) {
            return C1006140cBF.LIZLLL(nearbyPageType);
        }
        return C1006140cBF.LJIIL(nearbyPageType);
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.CommonDataExtension
    public Object doRefresh(Continuation<? super List<? extends Aweme>> continuation) {
        if (getInjectData() == null) {
            if (this.source == 3) {
                return doLoadMore(continuation);
            }
            return doRequestRefresh();
        }
        return super.doRefresh(continuation);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [com.ss.android.ugc.aweme.feed.param.FeedParam] */
    @Override // com.ss.android.ugc.aweme.detail.extensions.data.CommonDataExtension, com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public boolean onInit(InterfaceC2264641Ddj view) {
        Intrinsics.checkNotNullParameter(view, "view");
        getFeedParam().getEnterFrom();
        Integer source = ((NearbyInnerFeedParam) getFeedParam()).getSource();
        if (source != null) {
            this.source = source.intValue();
        }
        return super.onInit(view);
    }

    private final void removeSameData(List<Aweme> list) {
        if (list != null && !list.isEmpty()) {
            ListIterator<Aweme> listIterator = list.listIterator();
            ArrayList arrayList = new ArrayList();
            while (listIterator.hasNext()) {
                Aweme next = listIterator.next();
                if (next != null && !TextUtils.equals(next.getAid(), "") && containAweme(next.getAid(), currentFeedData())) {
                    listIterator.remove();
                    arrayList.add(next.getAid());
                }
            }
        }
    }

    private final boolean containAweme(String str, List<? extends Aweme> list) {
        String aid;
        if (str == null || str.length() == 0) {
            return false;
        }
        for (Aweme aweme : list) {
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            if (Intrinsics.areEqual(aid, str)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.CommonDataExtension
    public Object buildFullLoadMoreData(List<? extends Aweme> list, Continuation<? super List<? extends Aweme>> continuation) {
        NearbyInnerClientExtra.CacheType cacheTypeLIZ;
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(getFeedContext().feedDataContext().v3());
        if (this.hasAddCache) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                Aweme aweme = (Aweme) it.next();
                NearbyInnerClientExtra nearbyInnerClientExtra = aweme.getNearbyInnerClientExtra();
                String nickname = null;
                if (nearbyInnerClientExtra != null) {
                    cacheTypeLIZ = nearbyInnerClientExtra.LIZ();
                } else {
                    cacheTypeLIZ = null;
                }
                if (cacheTypeLIZ == NearbyInnerClientExtra.CacheType.INNER_CACHE_UNCONSUMED) {
                    it.remove();
                    FunctoolsKt.LIZIZ(NearbyInnerCacheManager.a);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("remove unconsumed aweme=");
                    User author = aweme.getAuthor();
                    if (author != null) {
                        nickname = author.getNickname();
                    }
                    sb.append(nickname);
                    sb.append(' ');
                    StringBuilderCache.release(sb);
                }
            }
            this.hasAddCache = false;
        }
        arrayList.addAll(list);
        return arrayList;
    }
}
