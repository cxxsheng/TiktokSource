package com.bytedance.ies.ugc.aweme.hangout.detail.extension;

import X.C03B7;
import X.C1068800doJ;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.component.AnalysisStayTimeFragmentComponent;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.detail.extensions.mob.DetailFeedMobExtension;
import com.ss.android.ugc.aweme.detail.param.DetailFeedParam;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.hangout.HangoutTagInfo;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class HangoutInnerMobExtension extends DetailFeedMobExtension<DetailFeedParam> implements AnalysisStayTimeFragmentComponent.IEvent {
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
    private final String getLabelType(Aweme aweme) {
        HangoutTagInfo hangoutTagInfo;
        String str;
        if (aweme == null || !StringUtilsKt.isNonNullOrEmpty(aweme.getAid()) || !Intrinsics.areEqual(aweme.getAid(), getFeedParam().getAid()) || (hangoutTagInfo = aweme.hangoutTagInfo) == null || (str = hangoutTagInfo.labelType) == null) {
            return "";
        }
        return str;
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
        TrackerAttributionWrapper.mobClickHelperOnEventV3("stay_time", eventMapBuilderNewBuilder.builder(), "com.bytedance.ies.ugc.aweme.hangout.detail.extension.HangoutInnerMobExtension", "com.bytedance.ies.ugc.aweme.hangout.detail.extension.HangoutInnerMobExtension", "sendEvent", "(J)V", "0");
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [com.ss.android.ugc.aweme.feed.param.FeedParam] */
    /* JADX WARN: Type inference failed for: r0v8, types: [com.ss.android.ugc.aweme.feed.param.FeedParam] */
    @Override // com.ss.android.ugc.aweme.detail.extensions.mob.DetailFeedMobExtension
    public void provideViewHolderParams(C03B7 trackParams, Aweme aweme, IFeedViewHolder viewHolder) {
        Intrinsics.checkNotNullParameter(trackParams, "trackParams");
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        trackParams.LIZJ(isOuter(aweme), "is_outer", false, "default");
        trackParams.LIZJ("0", "is_related_sug", false, "default");
        C1068800doJ.LIZJ(trackParams, "hangout_label_type", getLabelType(aweme), "default");
        trackParams.LIZJ("video_detail", "from_page", false, "default");
        trackParams.LIZJ(getFeedParam().getTabName(), "tab_name", false, "default");
        C1068800doJ.LIZJ(trackParams, "pre_enter_method", getFeedParam().getPreEnterMethod(), "default");
    }
}
