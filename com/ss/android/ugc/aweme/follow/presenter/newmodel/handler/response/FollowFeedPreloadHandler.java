package com.ss.android.ugc.aweme.follow.presenter.newmodel.handler.response;

import X.AnonymousClass0134;
import X.C1020750cYo;
import X.C1293820jfF;
import X.C20221713xc;
import X.InterfaceC1020340cY9;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.model.VideoUrlModel;
import com.ss.android.ugc.aweme.feed.vs.VSPreviewPreloadOpt;
import com.ss.android.ugc.aweme.follow.presenter.FollowFeed;
import com.ss.android.ugc.aweme.follow.presenter.FollowFeedList;
import com.ss.android.ugc.aweme.follow.presenter.newmodel.FollowFeedModelV2;
import com.ss.android.ugc.aweme.follow.presenter.newmodel.handler.FollowFeedResponseHandler;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.live.ILiveOuterService;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.newfollow.model.BaseFlowFeed;
import com.ss.android.ugc.aweme.poi.PoiServiceImpl;
import com.ss.android.ugc.aweme.poi.service.IPoiService;
import java.util.HashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlinx.coroutines.CoroutineDispatcher;

/* loaded from: classes21.dex */
public final class FollowFeedPreloadHandler extends FollowFeedResponseHandler {
    @Override // com.ss.android.ugc.aweme.follow.presenter.newmodel.handler.FollowFeedResponseHandler, X.InterfaceC1020310cY6
    public CoroutineDispatcher dispatcher() {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO();
    }

    @Override // X.InterfaceC1020310cY6
    public Object handle(InterfaceC1020340cY9<C1020750cYo<FollowFeedList>, FollowFeedModelV2> interfaceC1020340cY9, Continuation<? super Unit> continuation) {
        List<FollowFeed> items;
        List<FollowFeed> items2;
        List<FollowFeed> items3;
        boolean z;
        String sourceId;
        Video video;
        VideoUrlModel playAddr;
        Aweme aweme;
        Aweme aweme2;
        IRoom liveRoom;
        Aweme aweme3;
        List<FollowFeed> items4;
        FollowFeed followFeed;
        Aweme aweme4;
        C1020750cYo<FollowFeedList> c1020750cYoRequest = interfaceC1020340cY9.request();
        FollowFeedList followFeedList = c1020750cYoRequest.LIZ;
        IPoiService iPoiServiceLLJJJJLIIL = PoiServiceImpl.LLJJJJLIIL();
        String aid = null;
        if (followFeedList != null) {
            items = followFeedList.getItems();
        } else {
            items = null;
        }
        iPoiServiceLLJJJJLIIL.LJL(items);
        if (followFeedList != null && (items4 = followFeedList.getItems()) != null && (!items4.isEmpty()) && (followFeed = items4.get(0)) != null && (aweme4 = followFeed.getAweme()) != null) {
            C20221713xc.LIZ(AppContextManager.INSTANCE.getApplicationContext(), aweme4);
        }
        if (followFeedList != null) {
            items2 = followFeedList.getItems();
        } else {
            items2 = null;
        }
        if (((Boolean) VSPreviewPreloadOpt.LIZ.getValue()).booleanValue() && !CollectionUtils.isEmpty(items2) && items2 != null) {
            for (BaseFlowFeed baseFlowFeed : items2) {
                if (baseFlowFeed != null && (aweme = baseFlowFeed.getAweme()) != null && aweme.getLiveRoom() != null && baseFlowFeed != null && (aweme2 = baseFlowFeed.getAweme()) != null && (liveRoom = aweme2.getLiveRoom()) != null && liveRoom.isMergeVSRoom()) {
                    ILiveOuterService iLiveOuterServiceLLLLLLIL = LiveOuterService.LLLLLLIL();
                    if (baseFlowFeed != null) {
                        aweme3 = baseFlowFeed.getAweme();
                    } else {
                        aweme3 = null;
                    }
                    iLiveOuterServiceLLLLLLIL.LJIJJLI(aweme3);
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("vs_preview_start_preload", new HashMap(), "com.ss.android.ugc.aweme.feed.vs.VSPreviewPreloadProcessor", "com.ss.android.ugc.aweme.feed.vs.VSPreviewPreloadProcessor", "preload", "(Ljava/util/List;)V", "0");
                }
            }
        }
        if (AnonymousClass0134.LIZ) {
            if (followFeedList != null) {
                items3 = followFeedList.getItems();
            } else {
                items3 = null;
            }
            if (C1293820jfF.LIZ) {
                C1293820jfF.LIZ = false;
                if (items3 != null && !items3.isEmpty()) {
                    z = false;
                } else {
                    z = true;
                }
                if (z) {
                    CrashlyticsWrapper.log("MessageQueueOptService", "trySetPrerenderVideoId() exception list is null or empty");
                } else {
                    BaseFlowFeed baseFlowFeed2 = (BaseFlowFeed) CollectionsKt___CollectionsKt.first((List) items3);
                    if (baseFlowFeed2.getAweme() == null) {
                        CrashlyticsWrapper.log("MessageQueueOptService", "trySetPrerenderVideoId() exception aweme is null");
                    } else {
                        Aweme aweme5 = baseFlowFeed2.getAweme();
                        if (aweme5 != null && aweme5.isLive()) {
                            CrashlyticsWrapper.log("MessageQueueOptService", "trySetPrerenderVideoId() is live, return");
                        } else {
                            Aweme aweme6 = baseFlowFeed2.getAweme();
                            if (aweme6 != null && (video = aweme6.getVideo()) != null && (playAddr = video.getPlayAddr()) != null) {
                                sourceId = playAddr.getSourceId();
                            } else {
                                sourceId = null;
                            }
                            C1293820jfF.LIZIZ = sourceId;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("trySetPrerenderVideoId() aweme id: ");
                            Aweme aweme7 = baseFlowFeed2.getAweme();
                            if (aweme7 != null) {
                                aid = aweme7.getAid();
                            }
                            sb.append(aid);
                            sb.append(", prerenderVideoId=:");
                            sb.append(C1293820jfF.LIZIZ);
                            CrashlyticsWrapper.log("MessageQueueOptService", StringBuilderCache.release(sb));
                        }
                    }
                }
            }
        }
        Object objLIZ = interfaceC1020340cY9.LIZ(c1020750cYoRequest, continuation);
        if (objLIZ == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return objLIZ;
        }
        return Unit.INSTANCE;
    }
}
