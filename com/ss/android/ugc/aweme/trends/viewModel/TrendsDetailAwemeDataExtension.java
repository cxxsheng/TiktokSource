package com.ss.android.ugc.aweme.trends.viewModel;

import X.InterfaceC2264641Ddj;
import android.text.TextUtils;
import com.bytedance.ies.ugc.aweme.category.utils.CommonUtilsKt;
import com.ss.android.ugc.aweme.detail.extensions.data.CommonDataExtension;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.flashmob.detail.FlashMobItem;
import com.ss.android.ugc.aweme.trends.network.TrendsAwemeList;
import com.ss.android.ugc.aweme.trends.network.TrendsAwemeReqParam;
import com.ss.android.ugc.aweme.trends.network.TrendsDetailAwemeApiRx;
import com.ss.android.ugc.aweme.trends.network.TrendsDetailFeedParam;
import com.ss.android.ugc.aweme.trends.utils.TrendsPageReqUtils;
import io.reactivex.Observable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class TrendsDetailAwemeDataExtension extends CommonDataExtension<FeedParam, List<? extends Aweme>> {
    public long cursor;
    public Map<String, ? extends Object> queryMap;
    public final HashSet<String> awemeIdList = new HashSet<>();
    public final AtomicBoolean hasMore = new AtomicBoolean(true);

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public boolean hasLatest() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public boolean hasMore() {
        return this.hasMore.get();
    }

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
        return (List) getInjectData();
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.CommonDataExtension
    public Object doLoadMore(Continuation<? super List<? extends Aweme>> continuation) {
        return requestAwemeList(false);
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.CommonDataExtension
    public Object doRefresh(Continuation<? super List<? extends Aweme>> continuation) {
        return requestAwemeList(true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.detail.extensions.data.CommonDataExtension, com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public boolean onInit(InterfaceC2264641Ddj view) {
        TrendsDetailFeedParam trendsDetailFeedParam;
        HashMap<String, Object> queryMap;
        Intrinsics.checkNotNullParameter(view, "view");
        PARAM feedParam = getFeedParam();
        LinkedHashMap linkedHashMap = null;
        if ((feedParam instanceof TrendsDetailFeedParam) && (trendsDetailFeedParam = (TrendsDetailFeedParam) feedParam) != null && (queryMap = trendsDetailFeedParam.getQueryMap()) != null) {
            linkedHashMap = new LinkedHashMap();
            for (Map.Entry<String, Object> entry : queryMap.entrySet()) {
                String key = entry.getKey();
                TrendsAwemeReqParam.LJIJJ.getClass();
                if (TrendsAwemeReqParam.LJJ.getValue().contains(key)) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
        }
        this.queryMap = linkedHashMap;
        return super.onInit(view);
    }

    private final List<Aweme> requestAwemeList(boolean z) {
        List<FlashMobItem> items;
        Observable<TrendsAwemeList> observableQueryTrendsAwemeList;
        boolean z2 = true;
        if (z) {
            this.cursor = 0L;
            this.hasMore.set(true);
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Map<String, ? extends Object> map = this.queryMap;
        if (map != null) {
            MapsKt.toMap(map, linkedHashMap);
        }
        TrendsAwemeReqParam trendsAwemeReqParam = new TrendsAwemeReqParam(linkedHashMap);
        trendsAwemeReqParam.LJIIZILJ.LIZJ(trendsAwemeReqParam, TrendsAwemeReqParam.LJIJJLI[2], Long.valueOf(this.cursor));
        Lazy lazy = TrendsPageReqUtils.LIZ;
        TrendsDetailAwemeApiRx trendsDetailAwemeApiRx = (TrendsDetailAwemeApiRx) TrendsPageReqUtils.LIZIZ.getValue();
        TrendsAwemeList trendsAwemeListBlockingFirst = null;
        if (trendsDetailAwemeApiRx != null && (observableQueryTrendsAwemeList = trendsDetailAwemeApiRx.queryTrendsAwemeList(CommonUtilsKt.LJIIIZ(trendsAwemeReqParam.LIZLLL))) != null) {
            trendsAwemeListBlockingFirst = observableQueryTrendsAwemeList.blockingFirst();
        }
        ArrayList arrayList = new ArrayList();
        if (trendsAwemeListBlockingFirst != null && (items = trendsAwemeListBlockingFirst.getItems()) != null) {
            Iterator<T> it = items.iterator();
            while (it.hasNext()) {
                Aweme aweme = ((FlashMobItem) it.next()).getAweme();
                if (aweme != null) {
                    String aid = aweme.getAid();
                    if (aid == null) {
                        aid = "";
                    }
                    if (!TextUtils.isEmpty(aid) && !this.awemeIdList.contains(aid)) {
                        this.awemeIdList.add(aid);
                        arrayList.add(aweme);
                    }
                }
            }
            AtomicBoolean atomicBoolean = this.hasMore;
            if (trendsAwemeListBlockingFirst.getHasMore() != 1) {
                z2 = false;
            }
            atomicBoolean.set(z2);
            this.cursor = trendsAwemeListBlockingFirst.getCursor();
            return arrayList;
        }
        return arrayList;
    }
}
