package com.ss.android.ugc.aweme.feed.detail_page_panel.quick.double_column.detailfeed;

import X.C03B7;
import X.C1091600eP5;
import com.ss.android.ugc.aweme.base.component.AnalysisStayTimeFragmentComponent;
import com.ss.android.ugc.aweme.detail.extensions.mob.DetailFeedMobExtension;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.plato.core.IFeedDataContext;
import com.ss.android.ugc.aweme.metrics.StayTimeEvent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class DPPC2FeedDetailMobExtension extends DetailFeedMobExtension<FeedParam> {
    @Override // com.ss.android.ugc.aweme.detail.extensions.mob.DetailFeedMobExtension
    public boolean enableStayTime() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.mob.DetailFeedMobExtension
    public AnalysisStayTimeFragmentComponent.IEvent stayTimeEvent() {
        return new AnalysisStayTimeFragmentComponent.IEvent() { // from class: X.0Li5
            @Override // com.ss.android.ugc.aweme.base.component.AnalysisStayTimeFragmentComponent.IEvent
            public final void onTimeStart() {
            }

            @Override // com.ss.android.ugc.aweme.base.component.AnalysisStayTimeFragmentComponent.IEvent
            public final void onTimeStop() {
            }

            /* JADX WARN: Type inference failed for: r0v10, types: [com.ss.android.ugc.aweme.feed.param.FeedParam] */
            /* JADX WARN: Type inference failed for: r0v14, types: [com.ss.android.ugc.aweme.feed.param.FeedParam] */
            /* JADX WARN: Type inference failed for: r0v17, types: [com.ss.android.ugc.aweme.feed.param.FeedParam] */
            /* JADX WARN: Type inference failed for: r0v5, types: [com.ss.android.ugc.aweme.feed.param.FeedParam] */
            @Override // com.ss.android.ugc.aweme.base.component.AnalysisStayTimeFragmentComponent.IEvent
            public final void sendEvent(long j) {
                IFeedDataContext iFeedDataContextFeedDataContext;
                Aweme currentItem;
                InterfaceC1659530tB6 feedContextNullable = this.a.getDetailFeedContext().getFeedContextNullable();
                if (feedContextNullable != null && (iFeedDataContextFeedDataContext = feedContextNullable.feedDataContext()) != null && (currentItem = iFeedDataContextFeedDataContext.getCurrentItem()) != null) {
                    String str = this.a.getFeedParam().extra.get("enter_panel_action");
                    StayTimeEvent stayTimeEvent = new StayTimeEvent();
                    stayTimeEvent.LIZJ = "recommend_page";
                    stayTimeEvent.LJJJJZ = String.valueOf(j);
                    stayTimeEvent.LIZLLL = str;
                    stayTimeEvent.LJJJJIZL(currentItem);
                    String fromGroupId = this.a.getFeedParam().getFromGroupId();
                    C8398039t c8398039t = InterfaceC1992507kW.LIZ;
                    stayTimeEvent.LJ("from_item_id", fromGroupId, c8398039t);
                    stayTimeEvent.LJ("stay_from", "feed", c8398039t);
                    stayTimeEvent.LJ("process_id", this.a.getFeedParam().getProcessId(), c8398039t);
                    stayTimeEvent.LJ("previous_page", this.a.getFeedParam().getPreviousPage(), c8398039t);
                    stayTimeEvent.LJ("author_id", C16EO.LIZJ(currentItem), c8398039t);
                    stayTimeEvent.LJ("log_pb", C1972707hK.LIZ.LIZIZ(currentItem.getRequestId()), c8398039t);
                    stayTimeEvent.post();
                }
            }
        };
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [com.ss.android.ugc.aweme.feed.param.FeedParam] */
    @Override // com.ss.android.ugc.aweme.detail.extensions.mob.DetailFeedMobExtension
    public void provideViewHolderParams(C03B7 trackParams, Aweme aweme, IFeedViewHolder viewHolder) {
        Intrinsics.checkNotNullParameter(trackParams, "trackParams");
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        C1091600eP5.LIZ(trackParams, getFeedParam(), aweme, viewHolder);
    }
}
