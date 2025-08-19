package com.ss.android.ugc.aweme.follow.presenter.newmodel.handler.request;

import X.C1020420cYH;
import X.C1020750cYo;
import X.C1024430cek;
import X.C1233880i6Z;
import X.C143X;
import X.C19353610gt;
import X.C19914612pB;
import X.C20135913jm;
import X.C20217413wv;
import X.C20217513ww;
import X.C20217813wz;
import X.C20218813x9;
import X.C202377140m;
import X.C408310Fsw;
import X.InterfaceC1020340cY9;
import X.InterfaceC20123613hn;
import com.bytedance.commerce.base.string.StringUtilKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.ss.android.ugc.aweme.RefreshTrigger;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.follow.experiment.FollowFeedFakeRefresh;
import com.ss.android.ugc.aweme.follow.gson.GsonGetter;
import com.ss.android.ugc.aweme.follow.preload.FollowColdStartOptManager;
import com.ss.android.ugc.aweme.follow.preload.player.FollowAidPreloadPlayDataMgr;
import com.ss.android.ugc.aweme.follow.presenter.FollowFeed;
import com.ss.android.ugc.aweme.follow.presenter.FollowFeedList;
import com.ss.android.ugc.aweme.follow.presenter.newmodel.FollowFeedModelV2;
import com.ss.android.ugc.aweme.follow.presenter.newmodel.handler.FollowFeedFetchHandler;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.newfollow.model.BaseFlowFeed;
import com.ss.android.ugc.aweme.utils.FamiliarFeedCommonExtensionsKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.MutableSharedFlow;

/* loaded from: classes36.dex */
public final class CacheGetHandler extends FollowFeedFetchHandler {
    public FollowFeedList followFeedList;

    @Override // com.ss.android.ugc.aweme.follow.presenter.newmodel.handler.FollowFeedFetchHandler, X.InterfaceC1020310cY6
    public boolean canHandle(InterfaceC1020340cY9<C20218813x9, FollowFeedModelV2> chain) {
        Intrinsics.checkNotNullParameter(chain, "chain");
        if (chain.request().LJJIJIIJIL == RefreshTrigger.BY_FEED_BTN) {
            return false;
        }
        return super.canHandle(chain);
    }

    private final void appendAidLocalParams(FollowFeed followFeed) {
        String aid;
        InterfaceC20123613hn interfaceC20123613hnLIZJ = C19353610gt.LIZJ("homepage_follow");
        Aweme aweme = followFeed.getAweme();
        if (aweme != null && (aid = aweme.getAid()) != null) {
            FollowAidPreloadPlayDataMgr followAidPreloadPlayDataMgr = FollowAidPreloadPlayDataMgr.LIZ;
            String string = FollowAidPreloadPlayDataMgr.LIZJ().getString("follow_aid_pre_cache_aid", "");
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            if (aid.equals(string)) {
                FollowAidPreloadPlayDataMgr followAidPreloadPlayDataMgr2 = FollowAidPreloadPlayDataMgr.LIZ;
                String string2 = FollowAidPreloadPlayDataMgr.LIZJ().getString("follow_aid_pre_cache_trigger", "");
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                if (interfaceC20123613hnLIZJ.isValid()) {
                    interfaceC20123613hnLIZJ.LIZJ(string2, "aid_preload_trigger");
                } else {
                    C19914612pB.LIZ.getClass();
                    C19914612pB.LIZ(string2, "aid_preload_trigger");
                }
                Aweme aweme2 = followFeed.getAweme();
                if (aweme2 != null) {
                    aweme2.putOtherParams("follow_feed_aid_cache_preload_trigger", string2);
                }
            }
        }
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        long jCurrentTimeMillis = System.currentTimeMillis();
        FollowColdStartOptManager.LIZ.getClass();
        long seconds = timeUnit.toSeconds(jCurrentTimeMillis - FollowColdStartOptManager.LJI().getLong(FollowColdStartOptManager.LJFF(), 0L));
        if (interfaceC20123613hnLIZJ.isValid()) {
            interfaceC20123613hnLIZJ.LIZJ(Long.valueOf(seconds), "aid_gap_seconds");
            return;
        }
        C19914612pB c19914612pB = C19914612pB.LIZ;
        Long lValueOf = Long.valueOf(seconds);
        c19914612pB.getClass();
        C19914612pB.LIZ(lValueOf, "aid_gap_seconds");
    }

    private final void getCacheByFakeRefresh(C20218813x9 c20218813x9, FollowFeedModelV2 followFeedModelV2) {
        if (this.followFeedList == null && c20218813x9.LJIILLIIL) {
            boolean z = true;
            FollowFeedList followFeedListLIZ = C20217513ww.LIZ.LIZ(1);
            this.followFeedList = followFeedListLIZ;
            if (followFeedListLIZ == null) {
                z = false;
            }
            followFeedModelV2.p = z;
        }
    }

    private final FollowFeedList getLoadMoreLazyParseData(String str, FollowFeedModelV2 followFeedModelV2) {
        List<FollowFeed> items;
        FollowFeedList followFeedList = (FollowFeedList) GsonProtectorUtils.fromJson(GsonGetter.LIZ(), str, FollowFeedList.class);
        if (followFeedList == null || (items = followFeedList.getItems()) == null || items.size() <= 1) {
            return null;
        }
        followFeedList.setItems(items.subList(1, items.size()));
        followFeedList.setRequestId(followFeedModelV2.k);
        followFeedModelV2.k = "";
        followFeedList.setLastViewData(null);
        return followFeedList;
    }

    @Override // X.InterfaceC1020310cY6
    public Object handle(InterfaceC1020340cY9<C20218813x9, FollowFeedModelV2> interfaceC1020340cY9, Continuation<? super Unit> continuation) throws Exception {
        FollowFeedModelV2 followFeedModelV2LIZIZ = interfaceC1020340cY9.LIZIZ();
        int listQueryType = followFeedModelV2LIZIZ.getListQueryType();
        C20218813x9 c20218813x9Request = interfaceC1020340cY9.request();
        this.followFeedList = null;
        followFeedModelV2LIZIZ.p = false;
        followFeedModelV2LIZIZ.r = false;
        Object objTryGetCache = tryGetCache(listQueryType, followFeedModelV2LIZIZ, c20218813x9Request, interfaceC1020340cY9, continuation);
        if (objTryGetCache == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return objTryGetCache;
        }
        return Unit.INSTANCE;
    }

    private final void handleForColdMonitor(C20218813x9 c20218813x9, FollowFeedModelV2 followFeedModelV2) {
        FollowColdStartOptManager.LIZ.getClass();
        long j = FollowColdStartOptManager.LJI().getLong(FollowColdStartOptManager.LIZJ(), 0L);
        long jCurrentTimeMillis = System.currentTimeMillis();
        FollowColdStartOptManager.LJI().storeLong(FollowColdStartOptManager.LIZJ(), jCurrentTimeMillis);
        if (j == 0) {
            return;
        }
        long j2 = jCurrentTimeMillis - j;
        if (j2 > 0) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("last_start_time_diff", j2);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("follow_start_monitor", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.follow.presenter.newmodel.handler.request.CacheGetHandler", "com.ss.android.ugc.aweme.follow.presenter.newmodel.handler.request.CacheGetHandler", "handleForColdMonitor", "(Lcom/ss/android/ugc/aweme/follow/presenter/FollowFeedParams;Lcom/ss/android/ugc/aweme/follow/presenter/newmodel/FollowFeedModelV2;)V", "0");
        }
    }

    private final void getAidLocalData(C20218813x9 c20218813x9, FollowFeedModelV2 followFeedModelV2) throws Exception {
        List<FollowFeed> items;
        List<FollowFeed> items2;
        final FollowFeed followFeed;
        List<FollowFeed> items3;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getAidLocalData enter aidLocal=");
        boolean z = C202377140m.LIZJ;
        sb.append(z);
        C143X.LIZJ(StringBuilderCache.release(sb));
        if (!z || !c20218813x9.LJIILL || C20217413wv.LIZ(c20218813x9)) {
            return;
        }
        FollowFeedList followFeedList = this.followFeedList;
        if (followFeedList != null && (items3 = followFeedList.getItems()) != null && (!items3.isEmpty())) {
            C143X.LIZJ("getAidLocalData followFeedList is not empty, return");
            return;
        }
        FollowColdStartOptManager.LIZ.getClass();
        long j = FollowColdStartOptManager.LJI().getLong(FollowColdStartOptManager.LIZJ(), 0L);
        if (j <= 0) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("getAidLocalData return lastStartTime=");
            sb2.append(j);
            C143X.LIZJ(StringBuilderCache.release(sb2));
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - j;
        long j2 = C202377140m.LJ * 1000;
        if (jCurrentTimeMillis > j2) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("getAidLocalData return, timeDiff=");
            sb3.append(jCurrentTimeMillis);
            sb3.append(", threshold=");
            sb3.append(j2);
            C143X.LIZJ(StringBuilderCache.release(sb3));
            return;
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        List listLJII = FollowColdStartOptManager.LJII(true);
        if (c20218813x9.LJIILL && this.followFeedList == null) {
            ArrayList arrayList = new ArrayList();
            Iterator it = ((ArrayList) listLJII).iterator();
            while (it.hasNext()) {
                Object next = it.next();
                if (((FollowColdStartOptManager.CacheItem) next).getItem() != null) {
                    arrayList.add(next);
                }
            }
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                arrayList2.add(((FollowColdStartOptManager.CacheItem) it2.next()).getItem());
            }
            if (arrayList2.isEmpty()) {
                return;
            }
            FollowFeedList followFeedList2 = new FollowFeedList();
            followFeedList2.setItems(arrayList2);
            followFeedList2.setHasMore(1);
            followFeedList2.setLevel(1);
            followFeedList2.setNextRerankType(3);
            List<FollowFeed> items4 = followFeedList2.getItems();
            if (items4 != null) {
                for (FollowFeed followFeed2 : items4) {
                    followFeed2.setIsAidLocal(true);
                    Aweme aweme = followFeed2.getAweme();
                    if (aweme != null) {
                        aweme.putOtherParams("follow_feed_cache_type", 1);
                    }
                }
            }
            this.followFeedList = followFeedList2;
            C143X.LIZJ("get local aid");
            final InterfaceC20123613hn interfaceC20123613hnLIZJ = C19353610gt.LIZJ("homepage_follow");
            FamiliarFeedCommonExtensionsKt.LIZIZ(new Runnable() { // from class: X.13k9
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    if (interfaceC20123613hnLIZJ.isValid()) {
                        interfaceC20123613hnLIZJ.LIZJ(1, "aid_local");
                        interfaceC20123613hnLIZJ.LIZJ("aid_cache", "preload_from");
                    } else {
                        C19914612pB.LIZ.getClass();
                        C19914612pB.LIZ(1, "aid_local");
                        C19914612pB.LIZ("aid_cache", "preload_from");
                    }
                }
            });
            FollowFeedList followFeedList3 = this.followFeedList;
            if (followFeedList3 != null && (items2 = followFeedList3.getItems()) != null && (followFeed = (FollowFeed) CollectionsKt___CollectionsKt.getOrNull(items2, 0)) != null) {
                appendAidLocalParams(followFeed);
                C143X.LIZJ("use aid local");
                if (C202377140m.LJIILL) {
                    C20135913jm.LIZ(followFeed.getAweme());
                } else {
                    FamiliarFeedCommonExtensionsKt.LIZIZ(new Runnable() { // from class: X.0jap
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            C20135913jm.LIZ(followFeed.getAweme());
                        }
                    });
                }
            }
            FollowFeedList followFeedList4 = this.followFeedList;
            if (followFeedList4 != null && (items = followFeedList4.getItems()) != null && items.size() > 0) {
                C1233880i6Z.LIZ("request_cache_feed_cost", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis2));
            }
        }
    }

    private final void getCacheByJsonOptimize(int i, FollowFeedModelV2 followFeedModelV2) {
        int size;
        List<FollowFeed> items;
        FollowFeedList followFeedListLIZ;
        List<FollowFeed> items2;
        List<? extends FollowFeed> list;
        String aid;
        C20217813wz.LIZ.getClass();
        String str = C20217813wz.LIZJ;
        FollowFeedList followFeedList = null;
        C20217813wz.LIZJ = null;
        if (i == 4 && StringUtilKt.isNotNullOrEmpty(str)) {
            FollowFeedList loadMoreLazyParseData = getLoadMoreLazyParseData(str, followFeedModelV2);
            if (loadMoreLazyParseData != null) {
                if (followFeedModelV2.q) {
                    if (FollowFeedFakeRefresh.LIZJ()) {
                        C20217513ww.LIZ.getClass();
                        List<FollowFeed> items3 = loadMoreLazyParseData.getItems();
                        if (items3 != null && (list = C20217513ww.LJIIJ) != null) {
                            ArrayList arrayList = new ArrayList();
                            for (Object obj : list) {
                                FollowFeed followFeed = (FollowFeed) obj;
                                if (followFeed.getItemType() == 3 || followFeed.getItemType() == 4) {
                                    arrayList.add(obj);
                                }
                            }
                            List<C408310Fsw> list2 = C20217513ww.LJIIJJI;
                            if (list2 != null) {
                                LinkedHashSet linkedHashSet = new LinkedHashSet();
                                Iterator<T> it = list2.iterator();
                                while (it.hasNext()) {
                                    linkedHashSet.add(((C408310Fsw) it.next()).LIZ());
                                }
                                if (!arrayList.isEmpty() && !linkedHashSet.isEmpty()) {
                                    C20217513ww.LJIIJ = null;
                                    C20217513ww.LJIIJJI = null;
                                    ArrayList arrayList2 = new ArrayList();
                                    int i2 = 0;
                                    for (BaseFlowFeed baseFlowFeed : items3) {
                                        Aweme aweme = baseFlowFeed.getAweme();
                                        if (aweme != null) {
                                            aid = aweme.getAid();
                                        } else {
                                            aid = null;
                                        }
                                        if (linkedHashSet.contains(aid) && i2 >= 0 && i2 <= CollectionsKt__CollectionsKt.getLastIndex(arrayList)) {
                                            arrayList2.add(arrayList.get(i2));
                                            i2++;
                                        }
                                        Intrinsics.checkNotNull(baseFlowFeed);
                                        arrayList2.add(baseFlowFeed);
                                    }
                                    loadMoreLazyParseData.setItems(arrayList2);
                                    C1024430cek lastViewData = loadMoreLazyParseData.getLastViewData();
                                    if (lastViewData != null) {
                                        Iterator it2 = arrayList2.iterator();
                                        int i3 = 0;
                                        while (true) {
                                            if (it2.hasNext()) {
                                                if (!((FollowFeed) it2.next()).isFromSort()) {
                                                    break;
                                                } else {
                                                    i3++;
                                                }
                                            } else {
                                                i3 = -1;
                                                break;
                                            }
                                        }
                                        lastViewData.LJII(i3);
                                    }
                                }
                            }
                        }
                    }
                } else if (FollowFeedFakeRefresh.LIZIZ()) {
                    C20217513ww.LIZ.getClass();
                    if (FollowFeedFakeRefresh.LIZIZ()) {
                        C20217513ww.LJI = System.currentTimeMillis();
                    }
                    List<FollowFeed> items4 = loadMoreLazyParseData.getItems();
                    if (items4 != null) {
                        if ((items4 instanceof Collection) && items4.isEmpty()) {
                            followFeedListLIZ = C20217513ww.LIZ.LIZ(3);
                            if (followFeedListLIZ != null) {
                                items4.addAll(items2);
                            }
                        } else {
                            Iterator<T> it3 = items4.iterator();
                            while (it3.hasNext()) {
                                if (!((FollowFeed) it3.next()).isFromSort()) {
                                    break;
                                }
                            }
                            followFeedListLIZ = C20217513ww.LIZ.LIZ(3);
                            if (followFeedListLIZ != null && (items2 = followFeedListLIZ.getItems()) != null) {
                                items4.addAll(items2);
                            }
                        }
                    }
                }
                followFeedList = loadMoreLazyParseData;
            }
            this.followFeedList = followFeedList;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getCacheByJsonOptimize data queryType=");
        sb.append(i);
        sb.append(", result.size=");
        FollowFeedList followFeedList2 = this.followFeedList;
        if (followFeedList2 != null && (items = followFeedList2.getItems()) != null) {
            size = items.size();
        } else {
            size = 0;
        }
        sb.append(size);
        CrashlyticsWrapper.log("newFollowOpt", StringBuilderCache.release(sb));
        followFeedModelV2.q = false;
    }

    public final Object tryGetCache(int i, FollowFeedModelV2 followFeedModelV2, C20218813x9 c20218813x9, InterfaceC1020340cY9<C20218813x9, FollowFeedModelV2> interfaceC1020340cY9, Continuation<? super Unit> continuation) throws Exception {
        getCacheByJsonOptimize(i, followFeedModelV2);
        getCacheByFakeRefresh(c20218813x9, followFeedModelV2);
        if (c20218813x9.LJIILL) {
            getAidLocalData(c20218813x9, followFeedModelV2);
            handleForColdMonitor(c20218813x9, followFeedModelV2);
        }
        if (this.followFeedList != null) {
            followFeedModelV2.n = c20218813x9;
            MutableSharedFlow<C1020750cYo<FollowFeedList>> mutableSharedFlowLJIILIIL = followFeedModelV2.LJIILIIL();
            C1020420cYH c1020420cYH = C1020750cYo.LIZLLL;
            FollowFeedList followFeedList = this.followFeedList;
            Intrinsics.checkNotNull(followFeedList);
            Object objEmit = mutableSharedFlowLJIILIIL.emit(C1020420cYH.LIZ(c1020420cYH, followFeedList), continuation);
            if (objEmit == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                return objEmit;
            }
            return Unit.INSTANCE;
        }
        Object objLIZ = interfaceC1020340cY9.LIZ(c20218813x9, continuation);
        if (objLIZ == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return objLIZ;
        }
        return Unit.INSTANCE;
    }
}
