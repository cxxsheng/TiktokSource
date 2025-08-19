package com.ss.android.ugc.aweme.following.hybrid.fansLike;

import X.C0FWR;
import X.C0FWS;
import X.C0FWT;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.DetailFeedService;
import com.ss.android.ugc.aweme.DetailFeedServiceImpl;
import com.ss.android.ugc.aweme.detail.extensions.data.AwemeIdDataExtension;
import com.ss.android.ugc.aweme.detail.model.BatchDetailList;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.HashMap;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes54.dex */
public final class FansLikeAwemeIdDataExtension extends AwemeIdDataExtension<FansLikeFeedParam> {
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.detail.extensions.data.AwemeIdDataExtension, com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public boolean hasLatest() {
        C0FWT c0fwt;
        String containerId = ((FansLikeFeedParam) getFeedParam()).getContainerId();
        Intrinsics.checkNotNullParameter(containerId, "containerId");
        HashMap<String, C0FWT> map = C0FWS.LIZ;
        if (!map.containsKey(containerId) || (c0fwt = map.get(containerId)) == null || c0fwt.LJFF <= 0) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.detail.extensions.data.AwemeIdDataExtension, com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public boolean hasMore() {
        C0FWT c0fwt;
        int i;
        String containerId = ((FansLikeFeedParam) getFeedParam()).getContainerId();
        Intrinsics.checkNotNullParameter(containerId, "containerId");
        HashMap<String, C0FWT> map = C0FWS.LIZ;
        if (!map.containsKey(containerId) || (c0fwt = map.get(containerId)) == null || (i = c0fwt.LJI) == -1 || i >= c0fwt.LIZJ.size() - 1) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.detail.extensions.data.AwemeIdDataExtension, com.ss.android.ugc.aweme.detail.extensions.data.CommonDataExtension
    public Object doRefresh(Continuation<? super List<? extends Aweme>> continuation) {
        return realRequestAwemeList(C0FWS.LIZ(1, ((FansLikeFeedParam) getFeedParam()).getContainerId()));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.detail.extensions.data.CommonDataExtension
    public Object doLoadLatest(Continuation<? super List<? extends Aweme>> continuation) {
        if (hasLatest()) {
            List<Aweme> listRealRequestAwemeList = realRequestAwemeList(C0FWS.LIZ(0, ((FansLikeFeedParam) getFeedParam()).getContainerId()));
            if (!listRealRequestAwemeList.isEmpty()) {
                String containerId = ((FansLikeFeedParam) getFeedParam()).getContainerId();
                Intrinsics.checkNotNullParameter(containerId, "containerId");
                HashMap<String, C0FWT> map = C0FWS.LIZ;
                map.containsKey(containerId);
                if (map.get(containerId) != null) {
                    r1.LJFF--;
                }
            }
            return listRealRequestAwemeList;
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.detail.extensions.data.CommonDataExtension
    public Object doLoadMore(Continuation<? super List<? extends Aweme>> continuation) {
        if (hasMore()) {
            List<Aweme> listRealRequestAwemeList = realRequestAwemeList(C0FWS.LIZ(2, ((FansLikeFeedParam) getFeedParam()).getContainerId()));
            if (!listRealRequestAwemeList.isEmpty()) {
                String containerId = ((FansLikeFeedParam) getFeedParam()).getContainerId();
                Intrinsics.checkNotNullParameter(containerId, "containerId");
                HashMap<String, C0FWT> map = C0FWS.LIZ;
                map.containsKey(containerId);
                C0FWT c0fwt = map.get(containerId);
                if (c0fwt != null) {
                    c0fwt.LJI++;
                }
            }
            return listRealRequestAwemeList;
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    public final List<Aweme> realRequestAwemeList(String ids) {
        BatchDetailList batchDetailListQueryBatchAweme;
        List<Aweme> items;
        Intrinsics.checkNotNullParameter(ids, "ids");
        if (ids.length() == 0) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        if (!StringsKt__StringsKt.contains$default((CharSequence) ids, '[', false, 2, (Object) null)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append('[');
            sb.append(ids);
            sb.append(']');
            ids = StringBuilderCache.release(sb);
        }
        C0FWR batchQueryParams = getBatchQueryParams();
        DetailFeedService detailFeedServiceLIZ = DetailFeedServiceImpl.LIZ();
        if (detailFeedServiceLIZ != null && (batchDetailListQueryBatchAweme = detailFeedServiceLIZ.queryBatchAweme(ids, batchQueryParams.LIZ, batchQueryParams.LIZIZ, batchQueryParams.LIZJ)) != null && (items = batchDetailListQueryBatchAweme.getItems()) != null) {
            return items;
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }
}
