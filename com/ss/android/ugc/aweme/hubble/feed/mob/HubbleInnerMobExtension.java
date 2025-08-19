package com.ss.android.ugc.aweme.hubble.feed.mob;

import X.C03B7;
import X.C1224800hrv;
import X.C1230240i0h;
import X.InterfaceC566440M3j;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.component.AnalysisStayTimeFragmentComponent;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.detail.extensions.mob.DetailFeedMobExtension;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.hubble.feed.ab.DetailFeedRouterUseV2;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class HubbleInnerMobExtension extends DetailFeedMobExtension<FeedParam> implements AnalysisStayTimeFragmentComponent.IEvent {
    @Override // com.ss.android.ugc.aweme.detail.extensions.mob.DetailFeedMobExtension
    public boolean enableStayTime() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.base.component.AnalysisStayTimeFragmentComponent.IEvent
    public void onTimeStart() {
    }

    @Override // com.ss.android.ugc.aweme.base.component.AnalysisStayTimeFragmentComponent.IEvent
    public void onTimeStop() {
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.mob.DetailFeedMobExtension
    public AnalysisStayTimeFragmentComponent.IEvent stayTimeEvent() {
        return this;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [com.ss.android.ugc.aweme.feed.param.FeedParam] */
    private final String isOuter(Aweme aweme) {
        if (aweme == null || !StringUtilsKt.isNonNullOrEmpty(aweme.getAid()) || !Intrinsics.areEqual(aweme.getAid(), getFeedParam().getAid())) {
            return "0";
        }
        return ProfileManager.VERSION;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.ss.android.ugc.aweme.feed.param.FeedParam] */
    /* JADX WARN: Type inference failed for: r0v4, types: [com.ss.android.ugc.aweme.feed.param.FeedParam] */
    @Override // com.ss.android.ugc.aweme.base.component.AnalysisStayTimeFragmentComponent.IEvent
    public void sendEvent(long j) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", getFeedParam().getEventType());
        eventMapBuilderNewBuilder.appendParam("duration", j);
        eventMapBuilderNewBuilder.appendParam("is_outer", "0");
        eventMapBuilderNewBuilder.appendParam("pre_enter_method", getFeedParam().getPreEnterMethod());
        TrackerAttributionWrapper.mobClickHelperOnEventV3("stay_time", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.hubble.feed.mob.HubbleInnerMobExtension", "com.ss.android.ugc.aweme.hubble.feed.mob.HubbleInnerMobExtension", "sendEvent", "(J)V", "0");
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.mob.DetailFeedMobExtension
    public boolean appendParamForPanelEvent(String panelEventName, InterfaceC566440M3j detailParamProvider) {
        Intrinsics.checkNotNullParameter(panelEventName, "panelEventName");
        Intrinsics.checkNotNullParameter(detailParamProvider, "detailParamProvider");
        return super.appendParamForPanelEvent(panelEventName, detailParamProvider);
    }

    /* JADX WARN: Type inference failed for: r0v18, types: [com.ss.android.ugc.aweme.feed.param.FeedParam] */
    /* JADX WARN: Type inference failed for: r0v21, types: [com.ss.android.ugc.aweme.feed.param.FeedParam] */
    @Override // com.ss.android.ugc.aweme.detail.extensions.mob.DetailFeedMobExtension
    public void provideViewHolderParams(C03B7 trackParams, Aweme aweme, IFeedViewHolder viewHolder) {
        int i;
        Intrinsics.checkNotNullParameter(trackParams, "trackParams");
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        trackParams.LIZJ(isOuter(aweme), "is_outer", false, "default");
        trackParams.LIZJ(C1224800hrv.LIZLLL, "process_id", false, "default");
        int iLJIJ = 0;
        if (aweme != null && aweme.isAutoPlay) {
            i = 1;
        } else {
            i = 0;
        }
        trackParams.LIZJ(Integer.valueOf(i), "is_auto_play", false, "default");
        trackParams.LIZJ(ProfileManager.VERSION, "flow_type", false, "default");
        trackParams.LIZJ(C1230240i0h.LIZIZ(aweme), "search_dual_params", false, "default");
        if (((Boolean) DetailFeedRouterUseV2.LIZ.getValue()).booleanValue()) {
            trackParams.LIZJ(getFeedParam().extra.get("search_params"), "search_params", false, "default");
        }
        VideoItemParams videoItemParams = viewHolder.getVideoItemParams();
        if (videoItemParams != null) {
            iLJIJ = videoItemParams.LJIJ();
        }
        trackParams.LIZJ(Integer.valueOf(iLJIJ + 1), "item_rank", false, "default");
        if (Intrinsics.areEqual(isOuter(aweme), "0")) {
            trackParams.LIZJ(getFeedParam().extra.get("from_gid"), "from_gid", false, "default");
        }
    }
}
