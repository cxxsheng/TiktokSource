package com.ss.android.ugc.aweme.hotspot.hotflow.fullfeed;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.component.AnalysisStayTimeFragmentComponent;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.detail.extensions.mob.DetailFeedMobExtension;
import com.ss.android.ugc.aweme.feed.param.FeedParam;

/* loaded from: classes22.dex */
public final class HotSpotDetailFlowMobExt extends DetailFeedMobExtension<FeedParam> {
    @Override // com.ss.android.ugc.aweme.detail.extensions.mob.DetailFeedMobExtension
    public boolean enableStayTime() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.mob.DetailFeedMobExtension
    public AnalysisStayTimeFragmentComponent.IEvent stayTimeEvent() {
        return new AnalysisStayTimeFragmentComponent.IEvent() { // from class: X.0kfn
            @Override // com.ss.android.ugc.aweme.base.component.AnalysisStayTimeFragmentComponent.IEvent
            public final void onTimeStart() {
            }

            @Override // com.ss.android.ugc.aweme.base.component.AnalysisStayTimeFragmentComponent.IEvent
            public final void onTimeStop() {
            }

            /* JADX WARN: Type inference failed for: r0v1, types: [com.ss.android.ugc.aweme.feed.param.FeedParam] */
            /* JADX WARN: Type inference failed for: r0v3, types: [com.ss.android.ugc.aweme.feed.param.FeedParam] */
            @Override // com.ss.android.ugc.aweme.base.component.AnalysisStayTimeFragmentComponent.IEvent
            public final void sendEvent(long j) {
                String hotSearch = this.a.getFeedParam().getHotSearch();
                Long lValueOf = Long.valueOf(j);
                String aid = this.a.getFeedParam().getAid();
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("enter_from", "trending_detail_subpage");
                eventMapBuilderNewBuilder.appendParam("trending_detail_page_trending_topic", hotSearch);
                eventMapBuilderNewBuilder.appendParam("duration", lValueOf);
                eventMapBuilderNewBuilder.appendParam("group_id", aid);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("trending_detail_page_stay_duration", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.hotspot.hotflow.common.HotSpotDetailFlowMobHelper", "com.ss.android.ugc.aweme.hotspot.hotflow.common.HotSpotDetailFlowMobHelper", "mobStayTime", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;)V", "0");
            }
        };
    }
}
