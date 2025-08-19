package com.ss.android.ugc.aweme.hubble.feed.inner;

import X.C1224760hrr;
import X.C1224770hrs;
import X.C1224780hrt;
import X.C1224800hrv;
import X.C1230240i0h;
import X.C1231880i3L;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.c2page.common.flow.RequestType;
import com.ss.android.ugc.aweme.detail.extensions.data.CommonDataExtension;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.hubble.feed.network.HubbleSearchFeedApi;
import com.ss.android.ugc.aweme.hubble.feed.network.PageC2FeedResponse;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class C2MiddlePageFeedDataExtension extends CommonDataExtension<FeedParam, Aweme> {
    public static final C1224780hrt Companion = new Object() { // from class: X.0hrt
    };
    public static final int MAXRETRIES = 5;
    public volatile boolean hasMore = true;
    public int innerOffset;
    public int requesetCount;

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public boolean hasLatest() {
        return false;
    }

    public final int getInnerOffset() {
        return this.innerOffset;
    }

    public final int getRequesetCount() {
        return this.requesetCount;
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public boolean hasMore() {
        return this.hasMore;
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public List<Aweme> initData() {
        Aweme injectData = getInjectData();
        if (injectData == null) {
            return null;
        }
        return CollectionsKt__CollectionsJVMKt.listOf(injectData);
    }

    public final void setInnerOffset(int i) {
        this.innerOffset = i;
    }

    public final void setRequesetCount(int i) {
        this.requesetCount = i;
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.CommonDataExtension
    public Object doLoadMore(Continuation<? super List<? extends Aweme>> continuation) {
        return doRequest(RequestType.LOAD_MORE);
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.CommonDataExtension
    public Object doRefresh(Continuation<? super List<? extends Aweme>> continuation) {
        return doRequest(RequestType.REFRESH);
    }

    private final Map<String, Object> buildParams(RequestType requestType) {
        int i;
        String aid;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String str = C1224800hrv.LIZLLL;
        String str2 = "";
        if (str == null) {
            str = "";
        }
        linkedHashMap.put("page_id", str);
        linkedHashMap.put("inner_offset", Integer.valueOf(this.innerOffset));
        linkedHashMap.put("offset", Integer.valueOf(C1224800hrv.LJFF));
        RequestType requestType2 = RequestType.REFRESH;
        int i2 = 2;
        if (requestType == requestType2) {
            i = 1;
        } else {
            i = 2;
        }
        linkedHashMap.put("pull_type", Integer.valueOf(i));
        linkedHashMap.put("inner_request", 1);
        linkedHashMap.put("inner_request_count", Integer.valueOf(this.requesetCount));
        linkedHashMap.put("request_count", Integer.valueOf(C1224800hrv.LJI));
        Aweme injectData = getInjectData();
        if (injectData != null && (aid = injectData.getAid()) != null) {
            str2 = aid;
        }
        linkedHashMap.put("enter_inner_doc_id", str2);
        if (requestType == requestType2) {
            i2 = 1;
        }
        linkedHashMap.put("pull_type", Integer.valueOf(i2));
        linkedHashMap.put("inner_offset", Integer.valueOf(this.innerOffset));
        return linkedHashMap;
    }

    private final List<Aweme> doRequest(RequestType requestType) {
        boolean z;
        long jCurrentTimeMillis;
        List<Aweme> feedList;
        int iIntValue;
        boolean z2;
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        if (requestType == RequestType.REFRESH) {
            z = true;
        } else {
            z = false;
        }
        int i = 0;
        while (i < MAXRETRIES) {
            i++;
            try {
                Map<String, Object> extra = buildParams(requestType);
                Intrinsics.checkNotNullParameter(extra, "extra");
                HubbleSearchFeedApi.LIZ.getClass();
                PageC2FeedResponse pageC2FeedResponseBody = C1224760hrr.LIZIZ.getPageFeed(extra).execute().body();
                Intrinsics.checkNotNullExpressionValue(pageC2FeedResponseBody, "body(...)");
                PageC2FeedResponse pageC2FeedResponse = pageC2FeedResponseBody;
                jCurrentTimeMillis = System.currentTimeMillis() - jCurrentTimeMillis2;
                this.requesetCount++;
                feedList = pageC2FeedResponse.getFeedList();
                Integer offset = pageC2FeedResponse.getOffset();
                if (offset != null) {
                    iIntValue = offset.intValue();
                } else {
                    iIntValue = 0;
                }
                this.innerOffset = iIntValue;
                this.hasMore = pageC2FeedResponse.isHasMore();
                if (feedList != null && !feedList.isEmpty()) {
                    z2 = false;
                } else {
                    z2 = true;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.hub1.f.inn1.C2MiddlePageFeedDataExtension", "dore", "java/lang/Exception", ProfileManager.VERSION);
                EventBusWrapper.post(new C1224770hrs(z, System.currentTimeMillis() - jCurrentTimeMillis2, false));
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Failed to refresh feeds on attempt ");
                sb.append(i);
                sb.append(": ");
                sb.append(e.getMessage());
                C1230240i0h.LJ(StringBuilderCache.release(sb));
            }
            if (!z2) {
                EventBusWrapper.post(new C1224770hrs(z, jCurrentTimeMillis, true));
                return feedList;
            }
            EventBusWrapper.post(new C1224770hrs(z, jCurrentTimeMillis, false));
        }
        C1231880i3L.LIZ("No more data in retryFetchFeedListDataAndLoadFlow", null);
        return CollectionsKt__CollectionsKt.emptyList();
    }
}
