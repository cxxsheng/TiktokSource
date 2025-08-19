package com.ss.android.ugc.aweme.playlet.center.mob;

import X.C03B7;
import X.C566830M4w;
import com.ss.android.ugc.aweme.base.component.AnalysisStayTimeFragmentComponent;
import com.ss.android.ugc.aweme.detail.extensions.mob.DetailFeedMobExtension;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class PlayletCenterMobExtension extends DetailFeedMobExtension<FeedParam> {
    public static final C566830M4w Companion = new Object() { // from class: X.0M4w
    };
    public static final ConcurrentHashMap<String, String> eventNameMap = new ConcurrentHashMap<>();

    @Override // com.ss.android.ugc.aweme.detail.extensions.mob.DetailFeedMobExtension
    public boolean enableStayTime() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.mob.DetailFeedMobExtension
    public AnalysisStayTimeFragmentComponent.IEvent stayTimeEvent() {
        return new AnalysisStayTimeFragmentComponent.IEvent() { // from class: X.0M4x
            @Override // com.ss.android.ugc.aweme.base.component.AnalysisStayTimeFragmentComponent.IEvent
            public final void onTimeStart() {
            }

            @Override // com.ss.android.ugc.aweme.base.component.AnalysisStayTimeFragmentComponent.IEvent
            public final void onTimeStop() {
            }

            @Override // com.ss.android.ugc.aweme.base.component.AnalysisStayTimeFragmentComponent.IEvent
            public final void sendEvent(long j) {
            }
        };
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [com.ss.android.ugc.aweme.feed.param.FeedParam] */
    /* JADX WARN: Type inference failed for: r0v4, types: [com.ss.android.ugc.aweme.feed.param.FeedParam] */
    /* JADX WARN: Type inference failed for: r0v7, types: [com.ss.android.ugc.aweme.feed.param.FeedParam] */
    /* JADX WARN: Type inference failed for: r0v9, types: [com.ss.android.ugc.aweme.feed.param.FeedParam] */
    @Override // com.ss.android.ugc.aweme.detail.extensions.mob.DetailFeedMobExtension
    public void provideViewHolderParams(C03B7 trackParams, Aweme aweme, IFeedViewHolder viewHolder) {
        Intrinsics.checkNotNullParameter(trackParams, "trackParams");
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        super.provideViewHolderParams(trackParams, aweme, viewHolder);
        String enterFrom = getFeedParam().getEnterFrom();
        if (enterFrom == null) {
            enterFrom = "";
        }
        trackParams.LIZJ(enterFrom, "enter_from", false, "default");
        String enterFrom2 = getFeedParam().getEnterFrom();
        if (enterFrom2 == null) {
            enterFrom2 = "";
        }
        trackParams.LIZJ(enterFrom2, "first_page", false, "default");
        trackParams.LIZJ("feed", "sub_enter_method", false, "default");
        String previousPage = getFeedParam().getPreviousPage();
        if (previousPage == null) {
            previousPage = "";
        }
        trackParams.LIZJ(previousPage, "previous_page", false, "default");
        HashMap<String, String> logExtra = getFeedParam().logExtra;
        Intrinsics.checkNotNullExpressionValue(logExtra, "logExtra");
        for (Map.Entry<String, String> entry : logExtra.entrySet()) {
            String key = entry.getKey();
            Intrinsics.checkNotNullExpressionValue(key, "<get-key>(...)");
            String str = key;
            String value = entry.getValue();
            if (value == null) {
                value = "";
            }
            trackParams.LIZJ(value, str, false, "default");
        }
        for (Map.Entry<String, String> entry2 : eventNameMap.entrySet()) {
            trackParams.LIZJ(entry2.getValue(), entry2.getKey(), false, "default");
        }
    }
}
