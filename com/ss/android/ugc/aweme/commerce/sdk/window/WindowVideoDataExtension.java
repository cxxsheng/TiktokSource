package com.ss.android.ugc.aweme.commerce.sdk.window;

import X.C0O2C;
import com.bytedance.android.shopping.api.window.AwemeInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.detail.extensions.data.CommonDataExtension;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class WindowVideoDataExtension extends CommonDataExtension<FeedParam, WindowFeedsAwemeProvider> {
    public static final C0O2C Companion = new Object() { // from class: X.0O2C
    };
    public boolean hasMore = true;

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public boolean hasLatest() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public boolean hasMore() {
        WindowFeedsAwemeProvider injectData = getInjectData();
        if (injectData != null) {
            return injectData.LIZ.hasMore();
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public List<Aweme> initData() {
        WindowFeedsAwemeProvider injectData = getInjectData();
        if (injectData != null) {
            return (List) injectData.LIZJ.getValue();
        }
        return null;
    }

    private final List<Aweme> doRequest() {
        ArrayList arrayList;
        WindowFeedsAwemeProvider injectData = getInjectData();
        if (injectData != null) {
            List<AwemeInfo> listLoadMore = injectData.LIZ.loadMore();
            arrayList = new ArrayList();
            Iterator<T> it = listLoadMore.iterator();
            while (it.hasNext()) {
                Object objLIZ = ((AwemeInfo) it.next()).LIZ(injectData.LIZIZ, Aweme.class);
                if (objLIZ != null) {
                    arrayList.add(objLIZ);
                }
            }
        } else {
            arrayList = null;
        }
        if (arrayList == null || arrayList.isEmpty()) {
            this.hasMore = false;
            return CollectionsKt__CollectionsKt.emptyList();
        }
        return arrayList;
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.CommonDataExtension
    public Object doLoadMore(Continuation<? super List<? extends Aweme>> continuation) {
        List<Aweme> listDoRequest = doRequest();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("doLoadMore size: ");
        sb.append(listDoRequest.size());
        ALog.i("WindowVideoDataExtensio", StringBuilderCache.release(sb));
        return listDoRequest;
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.CommonDataExtension
    public Object doRefresh(Continuation<? super List<? extends Aweme>> continuation) {
        List<Aweme> listDoRequest = doRequest();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("doRefresh size: ");
        sb.append(listDoRequest.size());
        ALog.i("WindowVideoDataExtensio", StringBuilderCache.release(sb));
        return listDoRequest;
    }
}
