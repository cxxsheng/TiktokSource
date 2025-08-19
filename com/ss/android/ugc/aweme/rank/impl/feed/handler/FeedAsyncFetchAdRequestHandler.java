package com.ss.android.ugc.aweme.rank.impl.feed.handler;

import X.C13GW;
import X.C13GX;
import X.C13GY;
import X.C20021813Fl;
import X.C831950Wda;
import X.C938320aPr;
import android.os.Bundle;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.feed.FeedApiService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.rank.api.feed.FeedAsyncFetchConfig;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class FeedAsyncFetchAdRequestHandler extends C13GX<C20021813Fl> {
    public volatile long LIZ = -1;
    public volatile long LIZIZ = -1;
    public final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(853));

    public final List<Long> LIZJ() {
        return (List) this.LIZJ.getValue();
    }

    public final void LIZIZ(FeedAsyncFetchConfig feedAsyncFetchConfig, long j) {
        synchronized (LIZJ()) {
            if (LIZJ().size() >= feedAsyncFetchConfig.LJIIL()) {
                LIZJ().remove(0);
            }
            LIZJ().add(Long.valueOf(j));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C13GX
    public final void LIZ(C13GY c13gy, C13GW chain) {
        String str;
        int i;
        String strJoinToString$default;
        List<Aweme> items;
        Intrinsics.checkNotNullParameter(chain, "chain");
        C20021813Fl c20021813Fl = (C20021813Fl) chain.LIZ;
        c20021813Fl.LJIIIIZZ = System.currentTimeMillis();
        Map<String, String> map = c20021813Fl.LJIIL;
        map.put("cur_item_list", CollectionsKt___CollectionsKt.joinToString$default(c20021813Fl.LIZJ, null, null, null, 0, null, AFLambdaS356S0000000_4.get$arr$(537), 31, null));
        map.put("cur_index", String.valueOf(c20021813Fl.LJFF));
        map.put("item_count", String.valueOf(c20021813Fl.LJII));
        map.put("has_ad_in_unshow_list", String.valueOf(c20021813Fl.LIZLLL));
        if (c20021813Fl.LJIILIIL) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        map.put("is_same_ad", str);
        c20021813Fl.LJIILL.addProperty("async_get_ad_ts", Long.valueOf(c20021813Fl.LJIILJJIL));
        C831950Wda.LIZ(c20021813Fl.LIZ, "pitaya_return_true", "", c20021813Fl.LJIIL);
        FeedAsyncFetchConfig feedAsyncFetchConfig = c20021813Fl.LIZIZ;
        long j = c20021813Fl.LJIIIIZZ;
        long j2 = c20021813Fl.LJ;
        if (j >= this.LIZIZ) {
            synchronized (LIZJ()) {
                if (LIZJ().size() >= feedAsyncFetchConfig.LJIIL()) {
                    if (j - ((Number) CollectionsKt___CollectionsKt.first((List) LIZJ())).longValue() < feedAsyncFetchConfig.LJIILIIL() * 1000) {
                        this.LIZIZ = (feedAsyncFetchConfig.LJIIJ() * 1000) + j;
                    }
                }
            }
            if (j - this.LIZ >= feedAsyncFetchConfig.LIZJ() * 1000 && j - j2 >= feedAsyncFetchConfig.LJIIJJI() * 1000) {
                this.LIZ = j;
                this.LIZ = j;
                C831950Wda.LIZ(c20021813Fl.LIZ, "start_request", "", c20021813Fl.LJIIL);
                try {
                    c20021813Fl.LJIILL.addProperty("req_success", Boolean.TRUE);
                    if (c20021813Fl.LJIILIIL) {
                        i = 22;
                    } else {
                        i = 19;
                    }
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    linkedHashMap.put("async_ad_req_tag", "prime");
                    FeedItemList feedItemListFetchFeedList = FeedApiService.createIFeedApibyMonsterPlugin(false).fetchFeedList(0, 0L, 0L, 1, null, null, i, 0, "", null, null, 0L, null, new Bundle(), 0, linkedHashMap);
                    c20021813Fl.LJIIIZ = feedItemListFetchFeedList;
                    c20021813Fl.LJIILL.addProperty("req_id", feedItemListFetchFeedList.getRequestId());
                    Map<String, String> map2 = c20021813Fl.LJIIL;
                    FeedItemList feedItemList = c20021813Fl.LJIIIZ;
                    if (feedItemList == null || (items = feedItemList.getItems()) == null || (strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(items, null, null, null, 0, null, AFLambdaS356S0000000_4.get$arr$(538), 31, null)) == null) {
                        strJoinToString$default = "null";
                    }
                    map2.put("return_item_list", strJoinToString$default);
                    map2.put("duration", String.valueOf(System.currentTimeMillis() - j));
                    C938320aPr.LIZIZ.LIZIZ(feedItemListFetchFeedList, 11);
                    List<Aweme> items2 = feedItemListFetchFeedList.getItems();
                    if (items2 != null && items2.isEmpty()) {
                        LIZIZ(feedAsyncFetchConfig, j);
                    }
                    chain.LIZ(c13gy);
                    return;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ra.im.f.ha.fee303", "h", "java/lang/Exception", ProfileManager.VERSION);
                    Map<String, String> map3 = c20021813Fl.LJIIL;
                    map3.put("duration", String.valueOf(System.currentTimeMillis() - c20021813Fl.LJIIIIZZ));
                    String message = e.getMessage();
                    if (message == null) {
                        message = "empty msg";
                    }
                    map3.put("err_msg", message);
                    map3.put("err_code", "0");
                    C831950Wda.LIZ(c20021813Fl.LIZ, "request_failed", "", c20021813Fl.LJIIL);
                    LIZIZ(feedAsyncFetchConfig, j);
                    c20021813Fl.LJIILL.addProperty("rsp_has_ad", Boolean.FALSE);
                    if (c13gy != null) {
                        c13gy.LIZ(chain, e);
                        return;
                    }
                    return;
                }
            }
        }
        JsonObject jsonObject = c20021813Fl.LJIILL;
        jsonObject.addProperty("req_success", Boolean.FALSE);
        jsonObject.addProperty("req_failed_reason", "time Interval error");
        if (c13gy != null) {
            c13gy.LIZ(chain, new Exception("request async time interval error"));
        }
    }
}
