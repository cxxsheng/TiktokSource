package com.ss.android.ugc.aweme.follow.presenter.newmodel.handler.response;

import X.C1020750cYo;
import X.C142S;
import X.C20218813x9;
import X.C20218913xA;
import X.C20219413xF;
import X.InterfaceC1020340cY9;
import android.text.TextUtils;
import com.bytedance.apm.ApmAgent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.helper.FeedModelStatisticsHelper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.util.FollowFeedIndicatorReporter;
import com.ss.android.ugc.aweme.follow.monitor.MonitorCache;
import com.ss.android.ugc.aweme.follow.presenter.FollowFeed;
import com.ss.android.ugc.aweme.follow.presenter.FollowFeedList;
import com.ss.android.ugc.aweme.follow.presenter.FollowFeedListWrapper;
import com.ss.android.ugc.aweme.follow.presenter.newmodel.FollowFeedModelV2;
import com.ss.android.ugc.aweme.follow.presenter.newmodel.handler.FollowFeedResponseHandler;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.newfollow.model.BaseFlowFeed;
import com.ss.android.ugc.aweme.poi.dcard.DCardServiceImpl;
import com.ss.android.ugc.aweme.poi.service.LifeServiceCardLinkType;
import com.ss.android.ugc.aweme.poi.service.LifeServiceCardStatus;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes36.dex */
public final class ModelStatisticsHandler extends FollowFeedResponseHandler {
    private final void monitorRedPointConsume(FollowFeedList followFeedList) {
        boolean z;
        List<FollowFeed> items;
        List<FollowFeed> items2;
        Object next;
        if (C142S.LIZ.length() > 0) {
            z = true;
        } else {
            z = false;
        }
        Object obj = null;
        if (z && !C142S.LJII && C142S.LJI > 0 && (items2 = followFeedList.getItems()) != null) {
            Iterator<T> it = items2.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    FollowFeed followFeed = (FollowFeed) next;
                    Aweme aweme = followFeed.getAweme();
                    if (aweme == null || aweme.getAwemeType() != 101) {
                        if (!followFeed.isPlaceItem()) {
                            break;
                        }
                    }
                } else {
                    next = null;
                    break;
                }
            }
            FollowFeed followFeed2 = (FollowFeed) next;
            if (followFeed2 != null) {
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("is_from_sort", followFeed2.isFromSort() ? 1 : 0);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("homepage_follow_request_with_yellow_dot", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.follow.presenter.newmodel.handler.response.ModelStatisticsHandler", "com.ss.android.ugc.aweme.follow.presenter.newmodel.handler.response.ModelStatisticsHandler", "monitorRedPointConsume", "(Lcom/ss/android/ugc/aweme/follow/presenter/FollowFeedList;)V", "0");
                C142S.LJII = true;
            }
        }
        if (!C142S.LJIIIIZZ && (items = followFeedList.getItems()) != null) {
            Iterator<T> it2 = items.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                Object next2 = it2.next();
                FollowFeed followFeed3 = (FollowFeed) next2;
                Aweme aweme2 = followFeed3.getAweme();
                if (aweme2 == null || aweme2.getAwemeType() != 101) {
                    if (!followFeed3.isPlaceItem()) {
                        obj = next2;
                        break;
                    }
                }
            }
            FollowFeed followFeed4 = (FollowFeed) obj;
            if (followFeed4 != null) {
                EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder2.appendParam("is_from_sort", followFeed4.isFromSort() ? 1 : 0);
                eventMapBuilderNewBuilder2.appendParam("last_follow_push_time", System.currentTimeMillis() - C142S.LIZLLL);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("receive_push_enter_follow_feed", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.follow.presenter.newmodel.handler.response.ModelStatisticsHandler", "com.ss.android.ugc.aweme.follow.presenter.newmodel.handler.response.ModelStatisticsHandler", "monitorRedPointConsume", "(Lcom/ss/android/ugc/aweme/follow/presenter/FollowFeedList;)V", "0");
                C142S.LJIIIIZZ = true;
            }
        }
    }

    private final void monitorFollowFeedReceiveDCard(FollowFeedList followFeedList, FollowFeedModelV2 followFeedModelV2) {
        List<FollowFeed> items;
        Iterator<FollowFeed> it;
        if (followFeedList != null && (items = followFeedList.getItems()) != null && (it = items.iterator()) != null) {
            String str = followFeedModelV2.a;
            while (it.hasNext()) {
                Aweme aweme = it.next().getAweme();
                if (aweme != null && aweme.getAwemeType() == 140) {
                    DCardServiceImpl.LJIJ().LJII(LifeServiceCardStatus.RECEIVE_CARD, aweme, str, LifeServiceCardLinkType.FROM_FEED, null);
                }
            }
        }
    }

    @Override // X.InterfaceC1020310cY6
    public Object handle(InterfaceC1020340cY9<C1020750cYo<FollowFeedList>, FollowFeedModelV2> interfaceC1020340cY9, Continuation<? super Unit> continuation) throws JSONException {
        String aid;
        FollowFeedList followFeedList;
        List<FollowFeed> items;
        String aid2;
        FollowFeedModelV2 followFeedModelV2LIZIZ = interfaceC1020340cY9.LIZIZ();
        final FollowFeedList followFeedList2 = interfaceC1020340cY9.request().LIZ;
        if (followFeedList2 == null) {
            return Unit.INSTANCE;
        }
        followFeedModelV2LIZIZ.f10214t.LJ = followFeedModelV2LIZIZ.f;
        monitorRedPointConsume(followFeedList2);
        C20218813x9 c20218813x9 = followFeedModelV2LIZIZ.n;
        final FollowFeedListWrapper followFeedListWrapper = null;
        if (c20218813x9 != null) {
            followFeedListWrapper = new FollowFeedListWrapper(c20218813x9, followFeedList2, followFeedModelV2LIZIZ.p);
        }
        final int i = followFeedModelV2LIZIZ.l;
        final C20219413xF monitorItem = followFeedModelV2LIZIZ.f10214t;
        final List<String> duplicateDeleteDataList = followFeedModelV2LIZIZ.g;
        Intrinsics.checkNotNullParameter(monitorItem, "monitorItem");
        Intrinsics.checkNotNullParameter(duplicateDeleteDataList, "duplicateDeleteDataList");
        ArrayList arrayList = new ArrayList();
        if (followFeedListWrapper != null && (followFeedList = followFeedListWrapper.b) != null && (items = followFeedList.getItems()) != null) {
            Iterator<T> it = items.iterator();
            while (it.hasNext()) {
                Aweme aweme = ((BaseFlowFeed) it.next()).getAweme();
                if (aweme == null || (aid2 = aweme.getAid()) == null) {
                    aid2 = "";
                }
                arrayList.add(aid2);
            }
        }
        String strJoin = TextUtils.join(Constants.ACCEPT_TIME_SEPARATOR_SP, arrayList);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("all aids=");
        sb.append(strJoin);
        CrashlyticsWrapper.log("FollowMonitor", StringBuilderCache.release(sb));
        MonitorCache.LIZ.getClass();
        MonitorCache.LJ.submit(new Runnable() { // from class: X.13x7
            public CallbackRunnable _d_p;

            /* JADX WARN: Removed duplicated region for block: B:130:0x02f6  */
            /* JADX WARN: Removed duplicated region for block: B:133:0x034e  */
            /* JADX WARN: Removed duplicated region for block: B:137:0x03c9 A[LOOP:7: B:135:0x03c3->B:137:0x03c9, LOOP_END] */
            /* JADX WARN: Removed duplicated region for block: B:138:0x03f7  */
            /* JADX WARN: Removed duplicated region for block: B:142:0x0400 A[PHI: r16
              0x0400: PHI (r16v1 boolean) = (r16v0 boolean), (r16v3 boolean) binds: [B:140:0x03fc, B:126:0x0294] A[DONT_GENERATE, DONT_INLINE]] */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void run() {
                /*
                    Method dump skipped, instructions count: 1098
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.RunnableC20218613x7.run():void");
            }
        });
        String requestId = followFeedList2.getRequestId();
        if (CollectionUtils.isEmpty(followFeedList2.getItems())) {
            C20218913xA.LIZLLL(followFeedModelV2LIZIZ.s, 1, 0, requestId, "empty feed");
            monitorFollowFeedEmpty(C20218913xA.LIZJ(followFeedModelV2LIZIZ.f), followFeedModelV2LIZIZ.l, requestId);
        } else {
            List<FollowFeed> items2 = followFeedList2.getItems();
            if (items2 != null) {
                C20218913xA.LIZLLL(followFeedModelV2LIZIZ.s, followFeedList2.getFeedType(), items2.size(), requestId, "");
            }
        }
        Lazy lazy = FollowFeedIndicatorReporter.LIZ;
        List<FollowFeed> items3 = followFeedList2.getItems();
        if (items3 != null) {
            for (FollowFeed followFeed : items3) {
                Aweme aweme2 = followFeed.getAweme();
                if (aweme2 != null && (aid = aweme2.getAid()) != null) {
                    Lazy lazy2 = FollowFeedIndicatorReporter.LIZ;
                    if (!((HashMap) lazy2.getValue()).containsKey(aid)) {
                        ((HashMap) lazy2.getValue()).put(aid, Long.valueOf(System.currentTimeMillis() / 1000));
                    }
                    Lazy lazy3 = FollowFeedIndicatorReporter.LIZIZ;
                    if (!((HashMap) lazy3.getValue()).containsKey(aid)) {
                        ((HashMap) lazy3.getValue()).put(aid, Boolean.valueOf(followFeed.isFromSort()));
                    }
                }
            }
        }
        FeedModelStatisticsHelper.LIZ(interfaceC1020340cY9.LIZIZ().getListQueryType(), "homepage_follow");
        monitorFollowFeedReceiveDCard(followFeedList2, followFeedModelV2LIZIZ);
        Object objLIZ = interfaceC1020340cY9.LIZ(interfaceC1020340cY9.request(), continuation);
        if (objLIZ == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return objLIZ;
        }
        return Unit.INSTANCE;
    }

    private final void monitorFollowFeedEmpty(String str, int i, String str2) throws JSONException {
        String str3;
        try {
            JSONObject jSONObject = new JSONObject();
            if (i == 0) {
                str3 = "server_empty";
            } else {
                str3 = "client_filter_empty";
            }
            jSONObject.put("type", str3);
            jSONObject.put(MiPushCommandMessage.KEY_REASON, str);
            jSONObject.put("origin_count", i);
            jSONObject.put("request_id", str2);
            CrashlyticsWrapper.log(3, "FollowFeedModelV2", "follow_feed_abnormal_monitor, " + jSONObject);
            ApmAgent.monitorEvent("follow_feed_abnormal_monitor", null, null, jSONObject);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fo.pre.new14.ha.res4.mod26", "mofolfeemp", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
