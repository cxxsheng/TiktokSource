package com.ss.android.ugc.aweme.watchlater.extension;

import X.C03B7;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.component.AnalysisStayTimeFragmentComponent;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.detail.extensions.mob.DetailFeedMobExtension;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.watchlater.experiment.WatchLaterPageOptExperiment;
import com.ss.android.ugc.aweme.watchlater.model.WatchLaterDetailFeedParams;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class WatchLaterMobExtension extends DetailFeedMobExtension<FeedParam> {
    @Override // com.ss.android.ugc.aweme.detail.extensions.mob.DetailFeedMobExtension
    public boolean enableStayTime() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.mob.DetailFeedMobExtension
    public AnalysisStayTimeFragmentComponent.IEvent stayTimeEvent() {
        return new AnalysisStayTimeFragmentComponent.IEvent() { // from class: X.0LzS
            @Override // com.ss.android.ugc.aweme.base.component.AnalysisStayTimeFragmentComponent.IEvent
            public final void onTimeStart() {
            }

            @Override // com.ss.android.ugc.aweme.base.component.AnalysisStayTimeFragmentComponent.IEvent
            public final void onTimeStop() {
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r0v4, types: [com.ss.android.ugc.aweme.feed.param.FeedParam] */
            @Override // com.ss.android.ugc.aweme.base.component.AnalysisStayTimeFragmentComponent.IEvent
            public final void sendEvent(long j) {
                WatchLaterDetailFeedParams watchLaterDetailFeedParams;
                Integer numIsFinish;
                String ancestorEnterMethod;
                PARAM feedParam = this.a.getFeedParam();
                String ancestorEnterMethod2 = null;
                if (feedParam instanceof WatchLaterDetailFeedParams) {
                    watchLaterDetailFeedParams = (WatchLaterDetailFeedParams) feedParam;
                } else {
                    watchLaterDetailFeedParams = null;
                }
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("duration", j);
                eventMapBuilderNewBuilder.appendParam("enter_from", this.a.getFeedParam().getEventType());
                if (watchLaterDetailFeedParams != null) {
                    ancestorEnterMethod2 = watchLaterDetailFeedParams.getAncestorEnterMethod();
                }
                String str = "";
                if (ancestorEnterMethod2 == null) {
                    ancestorEnterMethod2 = "";
                }
                eventMapBuilderNewBuilder.appendParam("ancestor_enter_method", ancestorEnterMethod2);
                if (watchLaterDetailFeedParams != null && (ancestorEnterMethod = watchLaterDetailFeedParams.getAncestorEnterMethod()) != null) {
                    str = ancestorEnterMethod;
                }
                if (Intrinsics.areEqual(str, "homepage_mediumvideo")) {
                    eventMapBuilderNewBuilder.appendParam("previous_page", "homepage_mediumvideo");
                }
                Lazy lazy = WatchLaterPageOptExperiment.LIZ;
                if (WatchLaterPageOptExperiment.LIZIZ && watchLaterDetailFeedParams != null && (numIsFinish = watchLaterDetailFeedParams.isFinish()) != null) {
                    eventMapBuilderNewBuilder.appendParam("is_finish", numIsFinish.intValue());
                }
                TrackerAttributionWrapper.mobClickHelperOnEventV3("stay_time", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.watchlater.extension.WatchLaterMobExtension", "com.ss.android.ugc.aweme.watchlater.extension.WatchLaterMobExtension$stayTimeEvent$1", "sendEvent", "(J)V", "0");
            }
        };
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.detail.extensions.mob.DetailFeedMobExtension
    public void provideViewHolderParams(C03B7 trackParams, Aweme aweme, IFeedViewHolder viewHolder) {
        WatchLaterDetailFeedParams watchLaterDetailFeedParams;
        String ancestorEnterMethod;
        int itemPosition;
        Integer numIsFinish;
        Intrinsics.checkNotNullParameter(trackParams, "trackParams");
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        PARAM feedParam = getFeedParam();
        String enterMethodValue = null;
        if (feedParam instanceof WatchLaterDetailFeedParams) {
            watchLaterDetailFeedParams = (WatchLaterDetailFeedParams) feedParam;
        } else {
            watchLaterDetailFeedParams = null;
        }
        if (watchLaterDetailFeedParams == null || (ancestorEnterMethod = watchLaterDetailFeedParams.getAncestorEnterMethod()) == null) {
            ancestorEnterMethod = "";
        }
        trackParams.LIZJ(ancestorEnterMethod, "ancestor_enter_method", false, "default");
        if (watchLaterDetailFeedParams != null) {
            enterMethodValue = watchLaterDetailFeedParams.getEnterMethodValue();
        }
        trackParams.LIZJ(enterMethodValue, "enter_method", false, "default");
        if (watchLaterDetailFeedParams != null) {
            itemPosition = watchLaterDetailFeedParams.getItemPosition();
        } else {
            itemPosition = -1;
        }
        trackParams.LIZJ(Integer.valueOf(itemPosition + 1), "watch_later_play_item_position", false, "default");
        if (watchLaterDetailFeedParams != null && (numIsFinish = watchLaterDetailFeedParams.isFinish()) != null) {
            trackParams.LIZJ(Integer.valueOf(numIsFinish.intValue()), "is_finish", false, "default");
        }
    }
}
