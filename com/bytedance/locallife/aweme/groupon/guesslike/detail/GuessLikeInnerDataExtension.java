package com.bytedance.locallife.aweme.groupon.guesslike.detail;

import X.C021S;
import X.C0M0H;
import X.C1009660cGv;
import X.C21629419e5;
import X.C976560bPX;
import X.C976730bPo;
import X.C982560bZD;
import X.C998120byJ;
import X.InterfaceC2264641Ddj;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.aweme.groupon.basic.interceptor.NearbyDualFeedNetRetryInterceptor;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.bizmodule.c2feed.feed.api.NearbyDualFeedApi;
import com.ss.android.ugc.aweme.bizmodule.common.detail.GuessLikeInnerFeedParam;
import com.ss.android.ugc.aweme.bizmodule.common.detail.NearbyInnerFeedParam;
import com.ss.android.ugc.aweme.bizmodule.common.detail.NearbyInnerReqParam;
import com.ss.android.ugc.aweme.bizmodule.fullfeed.api.NearbyFeedItemList;
import com.ss.android.ugc.aweme.detail.extensions.data.CommonDataExtension;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.AwemeStatistics;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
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
public final class GuessLikeInnerDataExtension extends CommonDataExtension<GuessLikeInnerFeedParam, Aweme> {
    public static final C998120byJ Companion = new Object() { // from class: X.0byJ
    };
    public volatile boolean hasMore = true;
    public int source = 1;
    public int pullType = PullType.INIT.getValue();
    public final AtomicInteger loadBrush = new AtomicInteger(1);

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public boolean hasLatest() {
        return false;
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

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public List<Aweme> initData() {
        ArrayList arrayList = new ArrayList();
        Object injectData = getInjectData();
        if (injectData != null) {
            arrayList.add(injectData);
        }
        return getResultByRemoveSameData(arrayList);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final List<Aweme> doRequestLoadMore() {
        Object obj;
        String json;
        boolean z;
        int size;
        boolean z2;
        C976560bPX c976560bPX = new C976560bPX((GuessLikeInnerFeedParam) getFeedParam(), "life_feed_in_request_monitor");
        try {
            c976560bPX.LJII = System.currentTimeMillis();
            c976560bPX.LJFF("type", String.valueOf(this.pullType + 1));
            int andAdd = this.loadBrush.getAndAdd(1);
            NearbyInnerReqParam nearbyReqParam = ((GuessLikeInnerFeedParam) getFeedParam()).getNearbyReqParam();
            if (nearbyReqParam != null) {
                json = GsonUtil.toJson(nearbyReqParam.copy(nearbyReqParam.id, nearbyReqParam.poiBackendType, nearbyReqParam.isLocalLifeVideo, nearbyReqParam.nearbyItemInfo, andAdd));
            } else {
                json = null;
            }
            NearbyDualFeedNetRetryInterceptor nearbyDualFeedNetRetryInterceptor = NearbyDualFeedApi.LIZ;
            NearbyFeedItemList nearbyFeedItemList = C976730bPo.LIZ().fetchGuessLikeFeedForInner(getPullType(), this.source, ((GuessLikeInnerFeedParam) getFeedParam()).getGuessLikeScene(), getLocationEnable(), json, andAdd, ((GuessLikeInnerFeedParam) getFeedParam()).getSessionId(), ((GuessLikeInnerFeedParam) getFeedParam()).getEnterFrom(), ((GuessLikeInnerFeedParam) getFeedParam()).getGrouponSignInEnterMethod(), ((GuessLikeInnerFeedParam) getFeedParam()).getRequestParamsPage()).get();
            Intrinsics.checkNotNullExpressionValue(nearbyFeedItemList, "get(...)");
            NearbyFeedItemList nearbyFeedItemList2 = nearbyFeedItemList;
            C982560bZD.LIZIZ(nearbyFeedItemList2, (GuessLikeInnerFeedParam) getFeedParam(), c976560bPX);
            this.hasMore = nearbyFeedItemList2.isHasMore();
            List<Aweme> resultByRemoveSameData = getResultByRemoveSameData(nearbyFeedItemList2.getItems());
            if (resultByRemoveSameData == null || !(!resultByRemoveSameData.isEmpty())) {
                z = false;
            } else {
                z = true;
            }
            if (z) {
                this.pullType = PullType.LOAD_MORE.getValue();
            }
            if (resultByRemoveSameData != null) {
                for (Aweme aweme : resultByRemoveSameData) {
                    aweme.grouponOutRecommendInfo = ((GuessLikeInnerFeedParam) getFeedParam()).getOutRecommendInfo();
                    aweme.lifeGuessLikeSessionId = ((GuessLikeInnerFeedParam) getFeedParam()).getSessionId();
                }
            }
            c976560bPX.LJIIJ = nearbyFeedItemList2.getServerLatency();
            c976560bPX.LJIIIIZZ = System.currentTimeMillis();
            List<Aweme> items = nearbyFeedItemList2.getItems();
            if (items != null) {
                size = items.size();
            } else {
                size = 0;
            }
            if (size > 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            C982560bZD.LIZ(c976560bPX, true, z2, null);
            Object objEmptyList = resultByRemoveSameData;
            if (resultByRemoveSameData == null) {
                objEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            Result.m1866constructorimpl(objEmptyList);
            obj = objEmptyList;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lo.aw.groupon.gue.de.gue13", "dorelomor", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            obj = objCreateFailure;
        }
        if (!Result.m1873isSuccessimpl(obj)) {
            c976560bPX.LJIIIIZZ = System.currentTimeMillis();
            C982560bZD.LIZ(c976560bPX, false, false, Result.m1869exceptionOrNullimpl(obj));
        }
        ResultKt.throwOnFailure(obj);
        return (List) obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [com.ss.android.ugc.aweme.feed.param.FeedParam] */
    private final List<Aweme> doRequestRefresh() {
        Object obj;
        String strLJIIIIZZ;
        int size;
        boolean z;
        boolean z2;
        Aweme awemeById = AwemeService.LJIJI().getAwemeById(getFeedParam().getIds());
        if (awemeById != null) {
            return CollectionsKt__CollectionsKt.mutableListOf(awemeById);
        }
        C976560bPX c976560bPX = new C976560bPX((GuessLikeInnerFeedParam) getFeedParam(), "life_feed_detail_request_monitor");
        c976560bPX.LJII = System.currentTimeMillis();
        try {
            NearbyDualFeedNetRetryInterceptor nearbyDualFeedNetRetryInterceptor = NearbyDualFeedApi.LIZ;
            NearbyDualFeedApi.RetrofitApi retrofitApiLIZ = C976730bPo.LIZ();
            String ids = ((GuessLikeInnerFeedParam) getFeedParam()).getIds();
            int locationEnable = getLocationEnable();
            Integer numValueOf = Integer.valueOf(this.source);
            String guessLikeScene = ((GuessLikeInnerFeedParam) getFeedParam()).getGuessLikeScene();
            Map<String, String> awemeMessage = ((GuessLikeInnerFeedParam) getFeedParam()).getAwemeMessage();
            if (awemeMessage != null) {
                strLJIIIIZZ = C021S.LJIIIIZZ(awemeMessage);
            } else {
                strLJIIIIZZ = null;
            }
            NearbyFeedItemList nearbyFeedItemList = retrofitApiLIZ.fetchGuessLikeInnerDetail(ids, locationEnable, numValueOf, guessLikeScene, strLJIIIIZZ, ((GuessLikeInnerFeedParam) getFeedParam()).getRequestParamsPage()).get();
            Intrinsics.checkNotNull(nearbyFeedItemList);
            C982560bZD.LIZIZ(nearbyFeedItemList, (GuessLikeInnerFeedParam) getFeedParam(), c976560bPX);
            List<Aweme> resultByRemoveSameData = getResultByRemoveSameData(nearbyFeedItemList.getItems());
            if (resultByRemoveSameData != null) {
                Iterator<T> it = resultByRemoveSameData.iterator();
                while (it.hasNext()) {
                    ((Aweme) it.next()).grouponOutRecommendInfo = ((GuessLikeInnerFeedParam) getFeedParam()).getOutRecommendInfo();
                }
            }
            if (resultByRemoveSameData != null) {
                for (Aweme aweme : resultByRemoveSameData) {
                    if (Intrinsics.areEqual(aweme.getAid(), ((GuessLikeInnerFeedParam) getFeedParam()).getAid())) {
                        AwemeStatistics statistics = aweme.getStatistics();
                        if (statistics != null && statistics.getDiggCount() == ((GuessLikeInnerFeedParam) getFeedParam()).getDiggCount()) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (!z2 || aweme.getUserDigg() != ((GuessLikeInnerFeedParam) getFeedParam()).getUserDigged()) {
                            C1009660cGv.LIZ(new C21629419e5(13, aweme.getAid()));
                        }
                    }
                    if (Intrinsics.areEqual(aweme.getAid(), ((GuessLikeInnerFeedParam) getFeedParam()).getAid()) && ((GuessLikeInnerFeedParam) getFeedParam()).getAdData() != null) {
                        AwemeRawAdExtensions.LJIJI(aweme, ((GuessLikeInnerFeedParam) getFeedParam()).getAdData());
                    }
                }
            }
            c976560bPX.LJIIIIZZ = System.currentTimeMillis();
            if (resultByRemoveSameData != null) {
                Iterator<T> it2 = resultByRemoveSameData.iterator();
                while (it2.hasNext()) {
                    ((Aweme) it2.next()).lifeGuessLikeSessionId = ((GuessLikeInnerFeedParam) getFeedParam()).getSessionId();
                }
            }
            List<Aweme> items = nearbyFeedItemList.getItems();
            if (items != null) {
                size = items.size();
            } else {
                size = 0;
            }
            if (size > 0) {
                z = true;
            } else {
                z = false;
            }
            C982560bZD.LIZ(c976560bPX, true, z, null);
            Object objEmptyList = resultByRemoveSameData;
            if (resultByRemoveSameData == null) {
                objEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            Result.m1866constructorimpl(objEmptyList);
            obj = objEmptyList;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lo.aw.groupon.gue.de.gue13", "doreref", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            obj = objCreateFailure;
        }
        if (!Result.m1873isSuccessimpl(obj)) {
            c976560bPX.LJIIIIZZ = System.currentTimeMillis();
            C982560bZD.LIZ(c976560bPX, false, false, Result.m1869exceptionOrNullimpl(obj));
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

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.CommonDataExtension
    public Object buildFullLoadMoreData(List<? extends Aweme> list, Continuation<? super List<? extends Aweme>> continuation) {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(getFeedContext().feedDataContext().v3());
        arrayList.addAll(list);
        return arrayList;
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
}
