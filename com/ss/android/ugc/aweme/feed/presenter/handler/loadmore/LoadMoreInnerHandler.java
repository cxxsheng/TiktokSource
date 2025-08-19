package com.ss.android.ugc.aweme.feed.presenter.handler.loadmore;

import X.AbstractC1020580cYX;
import X.C1020630cYc;
import X.InterfaceC1020340cY9;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.presenter.handler.RecommendFeedFetchGroupHandler;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* loaded from: classes17.dex */
public final class LoadMoreInnerHandler extends RecommendFeedFetchGroupHandler {
    public final String TAG;
    public final int count;

    public LoadMoreInnerHandler(int i) {
        super(true);
        this.count = i;
        this.TAG = "FeedFetchModel";
    }

    @Override // com.ss.android.ugc.aweme.handler.TetrisHandlerGroup
    public Object handleSelf(InterfaceC1020340cY9<AbstractC1020580cYX, C1020630cYc> interfaceC1020340cY9, Continuation<? super Unit> continuation) {
        long maxCursor;
        C1020630cYc c1020630cYcLIZIZ = interfaceC1020340cY9.LIZIZ();
        AbstractC1020580cYX abstractC1020580cYXRequest = interfaceC1020340cY9.request();
        if (c1020630cYcLIZIZ.getData() != null) {
            c1020630cYcLIZIZ.f = c1020630cYcLIZIZ.getData().getCursor();
        }
        c1020630cYcLIZIZ.d = abstractC1020580cYXRequest.LIZIZ;
        c1020630cYcLIZIZ.e = abstractC1020580cYXRequest.LIZJ;
        String str = this.TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("loadMoreList call,type:");
        sb.append(abstractC1020580cYXRequest.LIZIZ);
        sb.append(",pullType:");
        sb.append(abstractC1020580cYXRequest.LIZJ);
        sb.append(",countryCode:");
        sb.append(abstractC1020580cYXRequest.LJIILJJIL);
        CrashlyticsWrapper.log(4, str, StringBuilderCache.release(sb));
        if (CollectionUtils.isEmpty(c1020630cYcLIZIZ.getItems())) {
            maxCursor = 0;
        } else {
            maxCursor = c1020630cYcLIZIZ.getData().getMaxCursor();
        }
        abstractC1020580cYXRequest.LJIIJ = maxCursor;
        abstractC1020580cYXRequest.LJIIJJI = -1L;
        abstractC1020580cYXRequest.LJIIL = this.count;
        return Unit.INSTANCE;
    }
}
