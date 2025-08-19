package com.ss.android.ugc.aweme.detail.extensions.data;

import X.C0FWR;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import java.util.List;
import kotlin.coroutines.Continuation;

/* loaded from: classes54.dex */
public class AwemeIdDataExtension<PARAM extends FeedParam> extends CommonDataExtension {
    @Override // com.ss.android.ugc.aweme.detail.extensions.data.CommonDataExtension
    public Object doRefresh(Continuation<? super List<? extends Aweme>> continuation) {
        return doRefresh$suspendImpl((AwemeIdDataExtension) this, continuation);
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public boolean hasLatest() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public boolean hasMore() {
        return false;
    }

    public C0FWR getBatchQueryParams() {
        return new C0FWR();
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x002a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static <PARAM extends com.ss.android.ugc.aweme.feed.param.FeedParam> java.lang.Object doRefresh$suspendImpl(com.ss.android.ugc.aweme.detail.extensions.data.AwemeIdDataExtension<PARAM> r5, kotlin.coroutines.Continuation<? super java.util.List<? extends com.ss.android.ugc.aweme.feed.model.Aweme>> r6) {
        /*
            com.ss.android.ugc.aweme.feed.param.FeedParam r0 = r5.getFeedParam()
            java.lang.String r4 = r0.getIds()
            if (r4 == 0) goto L2a
            r3 = 91
            r2 = 0
            r1 = 2
            r0 = 0
            boolean r0 = kotlin.text.StringsKt.contains$default(r4, r3, r2, r1, r0)
            if (r0 != 0) goto L2c
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r1.append(r3)
            r1.append(r4)
            r0 = 93
            r1.append(r0)
            java.lang.String r4 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            if (r4 != 0) goto L2c
        L2a:
            java.lang.String r4 = ""
        L2c:
            X.0FWR r0 = r5.getBatchQueryParams()
            com.ss.android.ugc.aweme.DetailFeedService r3 = com.ss.android.ugc.aweme.DetailFeedServiceImpl.LIZ()
            if (r3 == 0) goto L49
            java.lang.String r2 = r0.LIZ
            java.lang.String r1 = r0.LIZIZ
            java.lang.String r0 = r0.LIZJ
            com.ss.android.ugc.aweme.detail.model.BatchDetailList r0 = r3.queryBatchAweme(r4, r2, r1, r0)
            if (r0 == 0) goto L49
            java.util.List r0 = r0.getItems()
            if (r0 == 0) goto L49
            return r0
        L49:
            java.util.List r0 = kotlin.collections.CollectionsKt.emptyList()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.detail.extensions.data.AwemeIdDataExtension.doRefresh$suspendImpl(com.ss.android.ugc.aweme.detail.extensions.data.AwemeIdDataExtension, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
