package com.ss.android.ugc.aweme.follow.presenter.newmodel.handler.response;

import X.C018D;
import X.C1020750cYo;
import X.C1972707hK;
import X.C19826012at;
import X.C20217013wr;
import X.C20217113ws;
import X.InterfaceC1020340cY9;
import android.text.TextUtils;
import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.portrait.api.PortraitCenterService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.feed.recommenduser.util.RecUserTrigger;
import com.ss.android.ugc.aweme.follow.experiment.data.FollowFeedColdStartOptConfig;
import com.ss.android.ugc.aweme.follow.presenter.FollowFeed;
import com.ss.android.ugc.aweme.follow.presenter.FollowFeedList;
import com.ss.android.ugc.aweme.follow.presenter.newmodel.FollowFeedModelV2;
import com.ss.android.ugc.aweme.follow.presenter.newmodel.handler.FollowFeedResponseHandler;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.live.ILiveOuterService;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import org.json.JSONObject;

/* loaded from: classes36.dex */
public final class UpdateMDataHandler extends FollowFeedResponseHandler {
    private final void monitorLogPbMissing(FollowFeedList followFeedList) {
        String imprId;
        ILiveOuterService iLiveOuterService;
        C19826012at c19826012atLJIILIIL;
        if (!TextUtils.isEmpty(followFeedList.getRequestId()) && followFeedList.getLogPb() != null) {
            LogPbBean logPb = followFeedList.getLogPb();
            Intrinsics.checkNotNull(logPb);
            if (logPb.getImprId() != null) {
                return;
            }
        }
        String requestId = followFeedList.getRequestId();
        if (followFeedList.getLogPb() == null) {
            imprId = null;
        } else {
            LogPbBean logPb2 = followFeedList.getLogPb();
            Intrinsics.checkNotNull(logPb2);
            imprId = logPb2.getImprId();
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("event_module", "vs");
            jSONObject.put("event_type", "bussiness_api_call");
            jSONObject.put("event_source", "live_platform_client");
            if (requestId == null) {
                requestId = "";
            }
            jSONObject.put("requestId", requestId);
            if (imprId == null) {
                imprId = "";
            }
            jSONObject.put("log_pb", imprId);
            ServiceManager serviceManager = ServiceManager.get();
            if (serviceManager != null && (iLiveOuterService = (ILiveOuterService) serviceManager.getService(ILiveOuterService.class)) != null && (c19826012atLJIILIIL = iLiveOuterService.LJIILIIL()) != null) {
                c19826012atLJIILIIL.LIZIZ("ttlive_vs_distribution_feed_logpb_missing", null, null, jSONObject);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.ut.vsf", "movslpbmis2", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    private final void handleLiveIndexInAdvance(FollowFeedList followFeedList, FollowFeedModelV2 followFeedModelV2) {
        Integer numValueOf;
        Iterator<FollowFeed> it;
        Aweme aweme;
        List<FollowFeed> items;
        FollowFeed followFeed;
        final boolean z;
        FollowFeed followFeed2;
        Aweme aweme2;
        List<FollowFeed> items2;
        FollowFeed followFeed3;
        List<FollowFeed> items3;
        List<FollowFeed> items4;
        List<FollowFeed> items5;
        if (C018D.LIZ && C20217113ws.LIZ.LIZJ() && followFeedModelV2.v.get()) {
            if (followFeedList != null && (items5 = followFeedList.getItems()) != null && items5.size() == 0) {
                return;
            }
            followFeedModelV2.v.set(false);
            FollowFeedList data = followFeedModelV2.getData();
            if (data != null && (items4 = data.getItems()) != null && items4.size() == 0) {
                return;
            }
            FollowFeedList data2 = followFeedModelV2.getData();
            Integer numValueOf2 = null;
            if (data2 != null && (items3 = data2.getItems()) != null) {
                numValueOf = Integer.valueOf(items3.size());
            } else {
                numValueOf = null;
            }
            FollowFeedColdStartOptConfig followFeedColdStartOptConfig = C20217013wr.LIZ;
            if (followFeedColdStartOptConfig != null) {
                numValueOf2 = Integer.valueOf(followFeedColdStartOptConfig.getMaxCacheCount());
            }
            if (Intrinsics.areEqual(numValueOf, numValueOf2)) {
                FollowFeedList data3 = followFeedModelV2.getData();
                if ((data3 == null || (items2 = data3.getItems()) == null || (followFeed3 = items2.get(0)) == null || !followFeed3.isFromSort()) && followFeedList != null) {
                    List<FollowFeed> items6 = followFeedList.getItems();
                    if (items6 != null && (followFeed = items6.get(0)) != null) {
                        if (followFeed.getAweme() != null) {
                            List<FollowFeed> items7 = followFeedList.getItems();
                            if (items7 != null && (followFeed2 = items7.get(0)) != null && (aweme2 = followFeed2.getAweme()) != null && aweme2.isLive()) {
                                z = true;
                            } else {
                                z = false;
                            }
                            Task.call(new Callable() { // from class: X.02IT
                                @Override // java.util.concurrent.Callable
                                public final Object call() {
                                    CrashlyticsWrapper.log("FollowFeedColdStartAidHitReporter", "report() first is live: " + z);
                                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                                    eventMapBuilderNewBuilder.appendParam("isLive", z ? 1 : 0);
                                    PortraitCenterService.LJIIJ.getClass();
                                    eventMapBuilderNewBuilder.appendParam("livesdk_live_play_label", C19929112rW.LIZ().LIZJ("livesdk_live_play_label"));
                                    TrackerAttributionWrapper.mobClickHelperOnEventV3("follow_feed_use_cache_aid_opt_hit_rate", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.follow.preload.hitrate.FollowFeedColdStartAidHitReporter", "com.ss.android.ugc.aweme.follow.preload.hitrate.FollowFeedColdStartAidHitReporter$reportIsLive$1", "call", "()V", "0");
                                    return Unit.INSTANCE;
                                }
                            }, MobClickHelper.getExecutorService());
                        } else if (followFeedList == null) {
                            return;
                        }
                    }
                    List<FollowFeed> items8 = followFeedList.getItems();
                    if (items8 != null && (it = items8.iterator()) != null) {
                        while (it.hasNext()) {
                            FollowFeed next = it.next();
                            if (next != null && (aweme = next.getAweme()) != null && aweme.isLive()) {
                                it.remove();
                                if (followFeedList != null && (items = followFeedList.getItems()) != null) {
                                    items.add(0, next);
                                }
                                Aweme aweme3 = next.getAweme();
                                if (aweme3 != null) {
                                    aweme3.getAid();
                                    return;
                                }
                                return;
                            }
                        }
                    }
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v1, types: [T, com.ss.android.ugc.aweme.follow.presenter.FollowFeedList] */
    @Override // X.InterfaceC1020310cY6
    public Object handle(InterfaceC1020340cY9<C1020750cYo<FollowFeedList>, FollowFeedModelV2> interfaceC1020340cY9, Continuation<? super Unit> continuation) {
        Aweme aweme;
        List<FollowFeed> items;
        FollowFeedModelV2 followFeedModelV2LIZIZ = interfaceC1020340cY9.LIZIZ();
        FollowFeedList followFeedList = interfaceC1020340cY9.request().LIZ;
        if (followFeedList == 0) {
            return Unit.INSTANCE;
        }
        C1972707hK.LIZ.LJII(followFeedList.getLogPb(), followFeedList.getRequestId());
        monitorLogPbMissing(followFeedList);
        int listQueryType = followFeedModelV2LIZIZ.getListQueryType();
        if (listQueryType != 1) {
            if (listQueryType == 4) {
                List<FollowFeed> items2 = followFeedList.getItems();
                handleLiveIndexInAdvance(followFeedList, followFeedModelV2LIZIZ);
                if (items2 != null && (items = followFeedModelV2LIZIZ.getData().getItems()) != null) {
                    Boxing.boxBoolean(items.addAll(items2));
                }
                followFeedModelV2LIZIZ.getData().setHasMore(followFeedModelV2LIZIZ.getData().getHasMore() & followFeedList.getHasMore());
                followFeedModelV2LIZIZ.getData().setCursor(followFeedList.getCursor());
                followFeedModelV2LIZIZ.getData().setLevel(followFeedList.getLevel());
                followFeedModelV2LIZIZ.getData().setNextRerankType(followFeedList.getNextRerankType());
                if (followFeedModelV2LIZIZ.getData().getMaxCursor() != 0) {
                    followFeedModelV2LIZIZ.getData().setMaxCursor(RangesKt___RangesKt.coerceAtMost(followFeedModelV2LIZIZ.getData().getMaxCursor(), followFeedList.getMaxCursor()));
                }
                if (followFeedModelV2LIZIZ.getData().getMinCursor() != 0) {
                    followFeedModelV2LIZIZ.getData().setMinCursor(RangesKt___RangesKt.coerceAtLeast(followFeedModelV2LIZIZ.getData().getMinCursor(), followFeedList.getMinCursor()));
                }
                followFeedModelV2LIZIZ.getData().setRefreshCacheTimeout(followFeedList.getRefreshCacheTimeout());
                followFeedModelV2LIZIZ.getData().setIsRecommend(followFeedList.getIsRecommend());
                followFeedModelV2LIZIZ.getData().setUpPhoneNotice(followFeedList.getUpPhoneNotice());
                followFeedModelV2LIZIZ.getData().setUseBackup(followFeedList.isUseBackup());
            } else {
                throw new RuntimeException("not supported operator");
            }
        } else {
            followFeedModelV2LIZIZ.mData = followFeedList;
        }
        followFeedModelV2LIZIZ.LJJJJ(RecUserTrigger.EMPTY_UNREAD_DATA);
        List<FollowFeed> items3 = followFeedModelV2LIZIZ.getData().getItems();
        if (items3 != null) {
            int size = items3.size();
            for (int i = 0; i < size; i++) {
                if (items3.get(i).getFeedType() == 65280 && (aweme = items3.get(i).getAweme()) != null) {
                    aweme.setAwemePosition(i);
                }
            }
        }
        Object objLIZ = interfaceC1020340cY9.LIZ(interfaceC1020340cY9.request(), continuation);
        if (objLIZ == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return objLIZ;
        }
        return Unit.INSTANCE;
    }
}
