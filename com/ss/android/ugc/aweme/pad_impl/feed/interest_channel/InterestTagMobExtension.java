package com.ss.android.ugc.aweme.pad_impl.feed.interest_channel;

import X.C032V;
import X.C03AZ;
import X.C03B7;
import X.C0M2S;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.component.AnalysisStayTimeFragmentComponent;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.detail.extensions.mob.DetailFeedMobExtension;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class InterestTagMobExtension extends DetailFeedMobExtension<InterestTagDetailFeedParam> implements AnalysisStayTimeFragmentComponent.IEvent {
    public static final C0M2S Companion = new Object() { // from class: X.0M2S
    };

    @Override // com.ss.android.ugc.aweme.detail.extensions.mob.DetailFeedMobExtension
    public boolean enableStayTime() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.base.component.AnalysisStayTimeFragmentComponent.IEvent
    public void onTimeStop() {
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.mob.DetailFeedMobExtension
    public AnalysisStayTimeFragmentComponent.IEvent stayTimeEvent() {
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [com.ss.android.ugc.aweme.feed.param.FeedParam] */
    @Override // com.ss.android.ugc.aweme.base.component.AnalysisStayTimeFragmentComponent.IEvent
    public void onTimeStart() {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", getFeedParam().getEventType());
        eventMapBuilderNewBuilder.appendParam("previous_page", "homepage_hot");
        eventMapBuilderNewBuilder.appendParam("label_name", ((InterestTagDetailFeedParam) getFeedParam()).getTagName());
        eventMapBuilderNewBuilder.appendParam("label_order", ((InterestTagDetailFeedParam) getFeedParam()).getLabelOrder());
        TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_interest_channel_page", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.pad_impl.feed.interest_channel.InterestTagMobExtension", "com.ss.android.ugc.aweme.pad_impl.feed.interest_channel.InterestTagMobExtension", "onTimeStart", "()V", "0");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [com.ss.android.ugc.aweme.feed.param.FeedParam] */
    @Override // com.ss.android.ugc.aweme.base.component.AnalysisStayTimeFragmentComponent.IEvent
    public void sendEvent(long j) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", getFeedParam().getEventType());
        eventMapBuilderNewBuilder.appendParam("previous_page", "homepage_hot");
        eventMapBuilderNewBuilder.appendParam("label_name", ((InterestTagDetailFeedParam) getFeedParam()).getTagName());
        eventMapBuilderNewBuilder.appendParam("label_order", ((InterestTagDetailFeedParam) getFeedParam()).getLabelOrder());
        eventMapBuilderNewBuilder.appendParam("duration", j);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("stay_time", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.pad_impl.feed.interest_channel.InterestTagMobExtension", "com.ss.android.ugc.aweme.pad_impl.feed.interest_channel.InterestTagMobExtension", "sendEvent", "(J)V", "0");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.detail.extensions.mob.DetailFeedMobExtension
    public void provideViewHolderParams(C03B7 trackParams, Aweme aweme, IFeedViewHolder viewHolder) {
        Fragment fragment;
        Intrinsics.checkNotNullParameter(trackParams, "trackParams");
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        VideoItemParams videoItemParams = viewHolder.getVideoItemParams();
        String str = null;
        if (videoItemParams != null) {
            fragment = videoItemParams.fragment;
        } else {
            fragment = null;
        }
        C032V c032vLIZ = C03AZ.LIZ(fragment);
        trackParams.LIZJ(((InterestTagDetailFeedParam) getFeedParam()).getTagName(), "label_name", false, "default");
        trackParams.LIZJ(Integer.valueOf(((InterestTagDetailFeedParam) getFeedParam()).getLabelOrder()), "label_order", false, "default");
        if (c032vLIZ != null) {
            str = c032vLIZ.a;
        }
        trackParams.LIZJ(str, "action_type", false, "default");
    }
}
