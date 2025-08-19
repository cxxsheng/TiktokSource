package com.ss.android.ugc.aweme.search.entrance.siyuzhanghao.danmaku;

import O.O;
import X.C0X80;
import X.C830600WbP;
import X.InterfaceC830620WbR;
import android.net.Uri;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.danmaku.IDanmakuEventDelegate;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class IDanmakuSearchWordsEventDelegate implements IDanmakuEventDelegate {
    public static volatile IDanmakuSearchWordsEventDelegate LIZIZ;

    public static IDanmakuSearchWordsEventDelegate LIZJ() {
        if (LIZIZ == null) {
            synchronized (IDanmakuSearchWordsEventDelegate.class) {
                if (LIZIZ == null) {
                    LIZIZ = new IDanmakuSearchWordsEventDelegate();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.feed.danmaku.IDanmakuEventDelegate
    public final void LIZ(C0X80 data) {
        Intrinsics.checkNotNullParameter(data, "data");
        String searchSchema = data.getSearchSchema();
        if (searchSchema != null && searchSchema.length() != 0) {
            TrackerAttributionWrapper.mobClickHelperOnEventV3("trending_words_show", LIZLLL(data).builder(), "com.ss.android.ugc.aweme.search.entrance.siyuzhanghao.danmaku.IDanmakuSearchWordsEventDelegate", "com.ss.android.ugc.aweme.search.entrance.siyuzhanghao.danmaku.IDanmakuSearchWordsEventDelegate", "onDanmakuShow", "(Lcom/ss/android/ugc/aweme/feed/danmaku/IDanmaku;)V", "0");
        }
    }

    public static EventMapBuilder LIZLLL(InterfaceC830620WbR interfaceC830620WbR) {
        String searchSchema = interfaceC830620WbR.getSearchSchema();
        if (searchSchema != null && searchSchema.length() != 0) {
            Uri uri = Uri.parse(searchSchema);
            String queryParameter = uri.getQueryParameter("danmaku_group_id");
            String queryParameter2 = uri.getQueryParameter("danmaku_impr_id");
            String queryParameter3 = uri.getQueryParameter("danmaku_sort_tags");
            String queryParameter4 = uri.getQueryParameter("danmaku_words_position");
            String queryParameter5 = uri.getQueryParameter("keyword");
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("danmaku_id", interfaceC830620WbR.LIZLLL());
            eventMapBuilderNewBuilder.appendParam("enter_from", interfaceC830620WbR.getEnterFrom());
            eventMapBuilderNewBuilder.appendParam("enter_group_id", interfaceC830620WbR.getAwemeId());
            eventMapBuilderNewBuilder.appendParam("group_id", queryParameter);
            eventMapBuilderNewBuilder.appendParam("impr_id", queryParameter2);
            eventMapBuilderNewBuilder.appendParam("sort_tags", String.valueOf(queryParameter3));
            eventMapBuilderNewBuilder.appendParam("words_content", queryParameter5);
            eventMapBuilderNewBuilder.appendParam("words_position", queryParameter4);
            eventMapBuilderNewBuilder.appendParam("words_source", "danmaku");
            return eventMapBuilderNewBuilder;
        }
        EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
        Intrinsics.checkNotNullExpressionValue(eventMapBuilderNewBuilder2, "newBuilder(...)");
        return eventMapBuilderNewBuilder2;
    }

    @Override // com.ss.android.ugc.aweme.feed.danmaku.IDanmakuEventDelegate
    public final void LIZIZ(C830600WbP data) {
        Intrinsics.checkNotNullParameter(data, "data");
        String searchSchema = data.getSearchSchema();
        if (searchSchema != null && searchSchema.length() != 0) {
            new StringBuilder();
            SmartRouter.buildRoute(AppMonitor.INSTANCE.getCurrentActivity(), O.C(searchSchema, "&enter_from=", data.getEnterFrom(), "&group_id=", data.getAwemeId(), "&search_from=danmaku")).open();
            TrackerAttributionWrapper.mobClickHelperOnEventV3("trending_words_click", LIZLLL(data).builder(), "com.ss.android.ugc.aweme.search.entrance.siyuzhanghao.danmaku.IDanmakuSearchWordsEventDelegate", "com.ss.android.ugc.aweme.search.entrance.siyuzhanghao.danmaku.IDanmakuSearchWordsEventDelegate", "onDanmakuSearchBubbleClick", "(Lcom/ss/android/ugc/aweme/feed/danmaku/IDanmaku;)V", "0");
        }
    }
}
