package com.ss.android.ugc.aweme.tools.external.recentdelete.feed;

import X.C0M0H;
import android.text.TextUtils;
import com.ss.android.ugc.aweme.detail.extensions.data.CommonDataExtension;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.tools.external.recentdelete.network.RecentDeleteAwemeApiRx;
import com.ss.android.ugc.aweme.tools.external.recentdelete.network.RecentDeleteAwemeList;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.AFLambdaS304S0000000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes54.dex */
public final class RecentDeleteDetailFeedDataExtension extends CommonDataExtension<FeedParam, List<? extends Aweme>> {
    public final Lazy awemeApi$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS304S0000000_8.get$arr$(346));
    public final HashSet<String> awemeIdList = new HashSet<>();
    public String cursor = "0";
    public final AtomicBoolean hasMore = new AtomicBoolean(true);

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public boolean hasLatest() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public boolean hasMore() {
        return this.hasMore.get();
    }

    private final RecentDeleteAwemeApiRx getAwemeApi() {
        return (RecentDeleteAwemeApiRx) this.awemeApi$delegate.getValue();
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public C0M0H getDetailDataConfig() {
        C0M0H c0m0h = new C0M0H();
        c0m0h.LIZJ = true;
        return c0m0h;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x002a  */
    /* JADX WARN: Type inference failed for: r0v0, types: [com.ss.android.ugc.aweme.feed.param.FeedParam] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.util.List<com.ss.android.ugc.aweme.feed.model.Aweme> queryAwemeListByIds() {
        /*
            r5 = this;
            com.ss.android.ugc.aweme.feed.param.FeedParam r0 = r5.getFeedParam()
            java.lang.String r4 = r0.getIds()
            r3 = 0
            if (r4 == 0) goto L2a
            r2 = 91
            r1 = 2
            r0 = 0
            boolean r0 = kotlin.text.StringsKt.contains$default(r4, r2, r3, r1, r0)
            if (r0 != 0) goto L2c
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r1.append(r2)
            r1.append(r4)
            r0 = 93
            r1.append(r0)
            java.lang.String r4 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            if (r4 != 0) goto L2c
        L2a:
            java.lang.String r4 = ""
        L2c:
            int r0 = r4.length()
            if (r0 != 0) goto L37
            java.util.List r0 = kotlin.collections.CollectionsKt.emptyList()
            return r0
        L37:
            X.0FWR r0 = new X.0FWR
            r0.<init>()
            com.ss.android.ugc.aweme.DetailFeedService r3 = com.ss.android.ugc.aweme.DetailFeedServiceImpl.LIZ()
            if (r3 == 0) goto L55
            java.lang.String r2 = r0.LIZ
            java.lang.String r1 = r0.LIZIZ
            java.lang.String r0 = r0.LIZJ
            com.ss.android.ugc.aweme.detail.model.BatchDetailList r0 = r3.queryBatchAweme(r4, r2, r1, r0)
            if (r0 == 0) goto L55
            java.util.List r0 = r0.getItems()
            if (r0 == 0) goto L55
            return r0
        L55:
            java.util.List r0 = kotlin.collections.CollectionsKt.emptyList()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.external.recentdelete.feed.RecentDeleteDetailFeedDataExtension.queryAwemeListByIds():java.util.List");
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [com.ss.android.ugc.aweme.feed.param.FeedParam] */
    /* JADX WARN: Type inference failed for: r0v7, types: [com.ss.android.ugc.aweme.feed.param.FeedParam] */
    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public List<Aweme> initData() {
        List<? extends Aweme> injectData = getInjectData();
        if (injectData != null) {
            Iterator<T> it = injectData.iterator();
            while (it.hasNext()) {
                String aid = ((Aweme) it.next()).getAid();
                if (aid != null) {
                    this.awemeIdList.add(aid);
                }
            }
        }
        String ids = getFeedParam().getIds();
        if (ids != null && ids.length() != 0) {
            HashSet<String> hashSet = this.awemeIdList;
            String ids2 = getFeedParam().getIds();
            Intrinsics.checkNotNullExpressionValue(ids2, "getIds(...)");
            hashSet.addAll(StringsKt__StringsKt.split$default((CharSequence) ids2, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null));
        }
        return (List) getInjectData();
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.CommonDataExtension
    public Object doLoadMore(Continuation<? super List<? extends Aweme>> continuation) {
        return requestAwemeDetail(false);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.ss.android.ugc.aweme.feed.param.FeedParam] */
    @Override // com.ss.android.ugc.aweme.detail.extensions.data.CommonDataExtension
    public Object doRefresh(Continuation<? super List<? extends Aweme>> continuation) {
        String ids = getFeedParam().getIds();
        if (ids != null && ids.length() != 0) {
            return queryAwemeListByIds();
        }
        return requestAwemeDetail(true);
    }

    private final List<Aweme> requestAwemeDetail(boolean z) {
        RecentDeleteAwemeList recentDeleteAwemeListBlockingFirst;
        Observable<RecentDeleteAwemeList> observableQueryDeleteRecycleView;
        Observable<RecentDeleteAwemeList> observableSubscribeOn;
        Observable<RecentDeleteAwemeList> observableObserveOn;
        boolean z2 = true;
        if (z) {
            this.cursor = "0";
            this.hasMore.set(true);
        }
        RecentDeleteAwemeApiRx awemeApi = getAwemeApi();
        if (awemeApi != null && (observableQueryDeleteRecycleView = awemeApi.queryDeleteRecycleView(this.cursor, 20)) != null && (observableSubscribeOn = observableQueryDeleteRecycleView.subscribeOn(Schedulers.io())) != null && (observableObserveOn = observableSubscribeOn.observeOn(AndroidSchedulers.mainThread())) != null) {
            recentDeleteAwemeListBlockingFirst = observableObserveOn.blockingFirst();
        } else {
            recentDeleteAwemeListBlockingFirst = null;
        }
        ArrayList arrayList = new ArrayList();
        if (recentDeleteAwemeListBlockingFirst != null) {
            List<Aweme> awemeList = recentDeleteAwemeListBlockingFirst.getAwemeList();
            if (awemeList != null) {
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : awemeList) {
                    Aweme aweme = (Aweme) obj;
                    if (!TextUtils.isEmpty(aweme.getAid()) && !CollectionsKt___CollectionsKt.contains(this.awemeIdList, aweme.getAid())) {
                        arrayList2.add(obj);
                    }
                }
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    Aweme aweme2 = (Aweme) it.next();
                    if (aweme2 != null) {
                        arrayList.add(aweme2);
                        HashSet<String> hashSet = this.awemeIdList;
                        String aid = aweme2.getAid();
                        if (aid == null) {
                            aid = "";
                        }
                        hashSet.add(aid);
                    }
                }
            }
            AtomicBoolean atomicBoolean = this.hasMore;
            Integer hasMore = recentDeleteAwemeListBlockingFirst.getHasMore();
            if (hasMore == null || hasMore.intValue() != 1) {
                z2 = false;
            }
            atomicBoolean.set(z2);
            this.cursor = recentDeleteAwemeListBlockingFirst.getNextCursor();
        }
        return arrayList;
    }
}
