package com.bytedance.ies.ugc.aweme.book.book.detail;

import X.C03B7;
import X.C10EW;
import com.bytedance.ies.ugc.aweme.book.book.utils.VideoBookDetailFeedParam;
import com.ss.android.ugc.aweme.base.component.AnalysisStayTimeFragmentComponent;
import com.ss.android.ugc.aweme.detail.extensions.mob.DetailFeedMobExtension;
import com.ss.android.ugc.aweme.detail.param.DetailFeedParam;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class BookMobExtension extends DetailFeedMobExtension<DetailFeedParam> implements AnalysisStayTimeFragmentComponent.IEvent {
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
    /* JADX WARN: Type inference failed for: r0v4, types: [com.ss.android.ugc.aweme.feed.param.FeedParam] */
    @Override // com.ss.android.ugc.aweme.base.component.AnalysisStayTimeFragmentComponent.IEvent
    public void sendEvent(long j) {
        if (getFeedParam() instanceof VideoBookDetailFeedParam) {
            C10EW.LIZLLL(getFeedParam().getExtra(), j, "book_bottom_bar_related_video");
        } else {
            C10EW.LIZLLL(getFeedParam().getExtra(), j, "book_detail");
        }
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [com.ss.android.ugc.aweme.feed.param.FeedParam] */
    @Override // com.ss.android.ugc.aweme.detail.extensions.mob.DetailFeedMobExtension
    public void provideViewHolderParams(C03B7 trackParams, Aweme aweme, IFeedViewHolder viewHolder) {
        Intrinsics.checkNotNullParameter(trackParams, "trackParams");
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        HashMap<String, String> extra = getFeedParam().getExtra();
        Intrinsics.checkNotNullExpressionValue(extra, "getExtra(...)");
        for (Map.Entry<String, String> entry : extra.entrySet()) {
            String key = entry.getKey();
            Intrinsics.checkNotNullExpressionValue(key, "<get-key>(...)");
            trackParams.LIZJ(entry.getValue(), key, false, "default");
        }
        LearningBookDetailDataExtension.Companion.getClass();
        String str = LearningBookDetailDataExtension.awemeToLogPb.get(aweme);
        if (str == null) {
            str = "";
        }
        trackParams.LIZJ(str, "log_pb", false, "default");
        trackParams.LIZJ(Integer.valueOf(getFeedContext().feedDataContext().getCurrentPosition()), "inner_rank", false, "default");
    }
}
