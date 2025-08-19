package com.bytedance.ies.ugc.aweme.hangout.detail.extension;

import X.C0M0H;
import X.C105Y;
import X.C20291914Li;
import X.C20292314Lm;
import X.C20292614Lp;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.hangout.cache.HangoutInnerCacheManager;
import com.bytedance.ies.ugc.aweme.hangout.feed.api.HangoutFeedApi;
import com.bytedance.ies.ugc.aweme.hangout.feed.api.HangoutFeedRequestParam;
import com.bytedance.ies.ugc.aweme.hangout.feed.bean.HangoutFeedListResponse;
import com.bytedance.ies.ugc.aweme.hangout.feed.bean.HangoutFeedListResponseKt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2CommonParamExp;
import com.ss.android.ugc.aweme.detail.extensions.data.CommonDataExtension;
import com.ss.android.ugc.aweme.detail.param.DetailFeedParam;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.hangout.HangoutClientExtra;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.AFLambdaS362S0000000_9;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes36.dex */
public final class HangoutInnerDataExtension extends CommonDataExtension<DetailFeedParam, Aweme> {
    public static final C20292314Lm Companion = new Object() { // from class: X.14Lm
    };
    public int pullCount = 1;
    public volatile boolean hasMore = true;
    public final Lazy cacheList$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(116));
    public final Function1<Aweme, Boolean> predicate = AFLambdaS362S0000000_9.get$arr$(20);

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public boolean hasLatest() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public boolean hasMore() {
        return this.hasMore;
    }

    private final List<Aweme> getCacheList() {
        return (List) this.cacheList$delegate.getValue();
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public C0M0H getDetailDataConfig() {
        C0M0H c0m0h = new C0M0H();
        c0m0h.LIZJ = true;
        return c0m0h;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public List<Aweme> initData() {
        List listEmptyList;
        HangoutClientExtra hangoutClientExtra;
        ArrayList arrayList = new ArrayList();
        Aweme injectData = getInjectData();
        String aid = null;
        if (injectData != null) {
            arrayList.add(injectData);
            aid = injectData.getAid();
        }
        HangoutInnerCacheManager hangoutInnerCacheManager = HangoutInnerCacheManager.LIZ;
        if (HangoutInnerCacheManager.LIZLLL && HangoutInnerCacheManager.LIZIZ().LIZLLL >= 1) {
            Iterator it = HangoutInnerCacheManager.LIZ().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (Intrinsics.areEqual(((Aweme) next).getAid(), aid)) {
                    if (next != null) {
                        HangoutInnerCacheManager hangoutInnerCacheManager2 = HangoutInnerCacheManager.LIZ;
                        HangoutInnerCacheManager.LIZ().remove(next);
                    }
                }
            }
            boolean z = !HangoutInnerCacheManager.LIZ().isEmpty();
            while (z) {
                Aweme aweme = (Aweme) HangoutInnerCacheManager.LIZ().get(0);
                if (aweme == null || (hangoutClientExtra = aweme.getHangoutClientExtra()) == null || hangoutClientExtra.LIZLLL() <= 0 || System.currentTimeMillis() - hangoutClientExtra.LIZLLL() > HangoutInnerCacheManager.LIZIZ().LJ * 1000) {
                    if (!HangoutInnerCacheManager.LIZ().isEmpty()) {
                        HangoutInnerCacheManager.LIZ().remove(0);
                    }
                    if (!HangoutInnerCacheManager.LIZ().isEmpty()) {
                        z = true;
                    }
                }
                z = false;
            }
            if (HangoutInnerCacheManager.LIZ().isEmpty()) {
                HangoutInnerCacheManager.LIZLLL();
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            } else {
                listEmptyList = HangoutInnerCacheManager.LIZ().subList(0, Math.min(HangoutInnerCacheManager.LIZIZ().LIZLLL, HangoutInnerCacheManager.LIZ().size()));
                Intrinsics.checkNotNullExpressionValue(listEmptyList, "subList(...)");
            }
        } else {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        for (Object obj : listEmptyList) {
            getCacheList().add(obj);
            arrayList.add(obj);
        }
        return arrayList;
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.CommonDataExtension
    public Object doLoadMore(Continuation<? super List<? extends Aweme>> continuation) {
        return doRequest(HangoutFeedRequestParam.PullType.DETAIL_LOAD_MORE);
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.CommonDataExtension
    public Object doRefresh(Continuation<? super List<? extends Aweme>> continuation) {
        return doRequest(HangoutFeedRequestParam.PullType.DETAIL_REFRESH);
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [com.ss.android.ugc.aweme.feed.param.FeedParam] */
    /* JADX WARN: Type inference failed for: r0v4, types: [com.ss.android.ugc.aweme.feed.param.FeedParam] */
    private final List<Aweme> doRequest(HangoutFeedRequestParam.PullType pullType) throws JSONException {
        Object objCreateFailure;
        HangoutFeedRequestParam hangoutFeedRequestParamLIZIZ = C20292614Lp.LIZIZ(HangoutFeedRequestParam.Companion, pullType);
        hangoutFeedRequestParamLIZIZ.count(6);
        hangoutFeedRequestParamLIZIZ.fromGid(getFeedParam().getAid());
        hangoutFeedRequestParamLIZIZ.fromAwemeType(getFeedParam().getFromAwemeType());
        int i = this.pullCount;
        this.pullCount = i + 1;
        hangoutFeedRequestParamLIZIZ.pullCount(i);
        if (C2CommonParamExp.LIZ()) {
            hangoutFeedRequestParamLIZIZ.addInnerLatestItemNum(getFeedContext().feedDataContext().getItemCount());
        }
        hangoutFeedRequestParamLIZIZ.updateRequestStartTime();
        try {
            HangoutFeedListResponse hangoutFeedListResponseLIZIZ = HangoutFeedApi.LIZIZ(hangoutFeedRequestParamLIZIZ);
            this.hasMore = hangoutFeedListResponseLIZIZ.isHasMore();
            hangoutFeedRequestParamLIZIZ.updateResponseCnt(hangoutFeedListResponseLIZIZ.getCount());
            objCreateFailure = HangoutFeedListResponseKt.LIZ(hangoutFeedListResponseLIZIZ, 0, this.predicate, 7);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.han.de.ext1.han15", "dore", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        hangoutFeedRequestParamLIZIZ.updateRequestEndTime();
        if (Result.m1873isSuccessimpl(objCreateFailure)) {
            if (pullType == HangoutFeedRequestParam.PullType.DETAIL_REFRESH && (!getCacheList().isEmpty())) {
                getCacheList().clear();
            }
            C20291914Li.LIZIZ(pullType, 0, hangoutFeedRequestParamLIZIZ, null);
        } else {
            C20291914Li.LIZIZ(pullType, 1, hangoutFeedRequestParamLIZIZ, Result.m1869exceptionOrNullimpl(objCreateFailure));
        }
        ResultKt.throwOnFailure(objCreateFailure);
        return (List) objCreateFailure;
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.CommonDataExtension
    public Object buildFullLoadMoreData(List<? extends Aweme> list, Continuation<? super List<? extends Aweme>> continuation) {
        boolean z;
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(getFeedContext().feedDataContext().v3());
        if (!getCacheList().isEmpty()) {
            List<Aweme> cacheList = getCacheList();
            ArrayList arrayList2 = new ArrayList();
            Iterator<T> it = cacheList.iterator();
            while (true) {
                z = false;
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                HangoutClientExtra hangoutClientExtra = ((Aweme) next).getHangoutClientExtra();
                if (hangoutClientExtra != null && hangoutClientExtra.LIZ() == HangoutClientExtra.CacheType.INNER_CACHE_UNCONSUMED) {
                    arrayList2.add(next);
                }
            }
            Iterator it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                Aweme aweme = (Aweme) it2.next();
                arrayList.remove(aweme);
                C105Y.LIZIZ(this, new ALambdaS835S0100000_4(aweme, 80));
                z = true;
            }
            if (z) {
                getCacheList().clear();
            }
        }
        arrayList.addAll(list);
        return arrayList;
    }
}
