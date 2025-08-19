package com.ss.android.ugc.aweme.follow.presenter.newmodel.handler.response;

import X.C1020750cYo;
import X.C920790Zxa;
import X.InterfaceC1020340cY9;
import com.bytedance.ies.abmock.ABManager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.follow.presenter.FollowFeed;
import com.ss.android.ugc.aweme.follow.presenter.FollowFeedList;
import com.ss.android.ugc.aweme.follow.presenter.newmodel.FollowFeedModelV2;
import com.ss.android.ugc.aweme.follow.presenter.newmodel.handler.FollowFeedResponseHandler;
import com.ss.android.ugc.aweme.newfollow.model.BaseFlowFeed;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class FollowLiveRedistributeHandler extends FollowFeedResponseHandler {
    @Override // X.InterfaceC1020310cY6
    public Object handle(InterfaceC1020340cY9<C1020750cYo<FollowFeedList>, FollowFeedModelV2> interfaceC1020340cY9, Continuation<? super Unit> continuation) {
        if (ABManager.getInstance().getIntValue(true, "live_follow_duplicate_filter_time_interval", 31744, 0) > 0) {
            C1020750cYo<FollowFeedList> c1020750cYoRequest = interfaceC1020340cY9.request();
            FollowFeedModelV2 followFeedModelV2LIZIZ = interfaceC1020340cY9.LIZIZ();
            FollowFeedList followFeedList = c1020750cYoRequest.LIZ;
            if (followFeedModelV2LIZIZ.getListQueryType() != 1) {
                checkRedistributeLive(followFeedList, followFeedModelV2LIZIZ);
            }
        }
        Object objLIZ = interfaceC1020340cY9.LIZ(interfaceC1020340cY9.request(), continuation);
        if (objLIZ == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return objLIZ;
        }
        return Unit.INSTANCE;
    }

    private final void checkRedistributeLive(FollowFeedList followFeedList, FollowFeedModelV2 followFeedModelV2) {
        FollowFeedList data;
        List<FollowFeed> items;
        BaseFlowFeed baseFlowFeed;
        Aweme aweme;
        Long l;
        Object next;
        Aweme aweme2;
        String aid;
        Aweme aweme3;
        if (followFeedList != null && (data = followFeedModelV2.getData()) != null && (items = data.getItems()) != null) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            long millis = TimeUnit.SECONDS.toMillis(ABManager.getInstance().getIntValue(true, "live_follow_duplicate_filter_time_interval", 31744, 0));
            List<FollowFeed> items2 = followFeedList.getItems();
            if (items2 != null) {
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(items2, 10));
                Iterator<T> it = items2.iterator();
                while (true) {
                    String aid2 = null;
                    if (!it.hasNext()) {
                        break;
                    }
                    Aweme aweme4 = ((BaseFlowFeed) it.next()).getAweme();
                    if (aweme4 != null) {
                        aid2 = aweme4.getAid();
                    }
                    arrayList.add(aid2);
                }
                if (arrayList.isEmpty()) {
                    return;
                }
                Iterator<FollowFeed> it2 = items.iterator();
                boolean z = false;
                while (it2.hasNext()) {
                    Aweme aweme5 = it2.next().getAweme();
                    if (aweme5 == null) {
                        return;
                    }
                    if (aweme5.isLive() && ((l = aweme5.liveUnSelectTime) == null || l.longValue() != 0)) {
                        Long liveUnSelectTime = aweme5.liveUnSelectTime;
                        Intrinsics.checkNotNullExpressionValue(liveUnSelectTime, "liveUnSelectTime");
                        if (jCurrentTimeMillis - liveUnSelectTime.longValue() > millis && arrayList.contains(aweme5.getAid())) {
                            List<FollowFeed> items3 = followFeedList.getItems();
                            if (items3 != null) {
                                Iterator<T> it3 = items3.iterator();
                                while (true) {
                                    if (it3.hasNext()) {
                                        next = it3.next();
                                        BaseFlowFeed baseFlowFeed2 = (BaseFlowFeed) next;
                                        Aweme aweme6 = baseFlowFeed2.getAweme();
                                        if (aweme6 != null) {
                                            aid = aweme6.getAid();
                                        } else {
                                            aid = null;
                                        }
                                        if (Intrinsics.areEqual(aid, aweme5.getAid()) && (aweme3 = baseFlowFeed2.getAweme()) != null && aweme3.isLive()) {
                                            break;
                                        }
                                    } else {
                                        next = null;
                                        break;
                                    }
                                }
                                BaseFlowFeed baseFlowFeed3 = (BaseFlowFeed) next;
                                if (baseFlowFeed3 != null && (aweme2 = baseFlowFeed3.getAweme()) != null) {
                                    aweme2.liveFeedFilterNoNeed = true;
                                }
                            }
                            it2.remove();
                            C920790Zxa.LIZIZ("homepage_follow", 2, jCurrentTimeMillis, aweme5);
                            z = true;
                        }
                    }
                }
                if (z && (baseFlowFeed = (BaseFlowFeed) CollectionsKt___CollectionsKt.firstOrNull((List) items)) != null && (aweme = baseFlowFeed.getAweme()) != null) {
                    aweme.setDeleteWhenLoadMoreOnRecommendPage(true);
                }
            }
        }
    }
}
