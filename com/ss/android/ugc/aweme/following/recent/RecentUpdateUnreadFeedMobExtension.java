package com.ss.android.ugc.aweme.following.recent;

import X.C03B7;
import X.C1972707hK;
import X.InterfaceC566440M3j;
import com.ss.android.ugc.aweme.base.component.AnalysisStayTimeFragmentComponent;
import com.ss.android.ugc.aweme.detail.extensions.mob.DetailFeedMobExtension;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.metrics.StayTimeEvent;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class RecentUpdateUnreadFeedMobExtension extends DetailFeedMobExtension<RecentUpdateFeedParam> implements AnalysisStayTimeFragmentComponent.IEvent {
    @Override // com.ss.android.ugc.aweme.detail.extensions.mob.DetailFeedMobExtension
    public boolean appendParamForPanelEvent(String panelEventName, InterfaceC566440M3j detailParamProvider) {
        Intrinsics.checkNotNullParameter(panelEventName, "panelEventName");
        Intrinsics.checkNotNullParameter(detailParamProvider, "detailParamProvider");
        return true;
    }

    @Override // com.ss.android.ugc.aweme.base.component.AnalysisStayTimeFragmentComponent.IEvent
    public void onTimeStart() {
    }

    @Override // com.ss.android.ugc.aweme.base.component.AnalysisStayTimeFragmentComponent.IEvent
    public void onTimeStop() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.detail.extensions.mob.DetailFeedMobExtension
    public boolean enableStayTime() {
        if (((RecentUpdateFeedParam) getFeedParam()).getFromScene() == 5 || ((RecentUpdateFeedParam) getFeedParam()).getFromScene() == 1 || ((RecentUpdateFeedParam) getFeedParam()).getFromScene() == 4) {
            return true;
        }
        return super.enableStayTime();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.detail.extensions.mob.DetailFeedMobExtension
    public AnalysisStayTimeFragmentComponent.IEvent stayTimeEvent() {
        if (((RecentUpdateFeedParam) getFeedParam()).getFromScene() != 5 && ((RecentUpdateFeedParam) getFeedParam()).getFromScene() != 1 && ((RecentUpdateFeedParam) getFeedParam()).getFromScene() != 4) {
            return super.stayTimeEvent();
        }
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.base.component.AnalysisStayTimeFragmentComponent.IEvent
    public void sendEvent(long j) {
        String str;
        int fromScene = ((RecentUpdateFeedParam) getFeedParam()).getFromScene();
        if (fromScene != 1) {
            if (fromScene != 4) {
                if (fromScene != 5) {
                    str = "";
                } else {
                    str = "skylight_video_update";
                }
            } else {
                str = "close_author_update";
            }
        } else {
            str = "special_follow_video_play";
        }
        StayTimeEvent stayTimeEvent = new StayTimeEvent();
        stayTimeEvent.LIZJ = "homepage_follow";
        stayTimeEvent.LJJJJZ = String.valueOf(j);
        stayTimeEvent.LJJLIIIJLJLI = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("second_page", str));
        stayTimeEvent.post();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11, types: [com.ss.android.ugc.aweme.feed.param.FeedParam] */
    @Override // com.ss.android.ugc.aweme.detail.extensions.mob.DetailFeedMobExtension
    public void provideViewHolderParams(C03B7 trackParams, Aweme aweme, IFeedViewHolder viewHolder) {
        Integer numValueOf;
        User author;
        Intrinsics.checkNotNullParameter(trackParams, "trackParams");
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        String authorUid = null;
        if (((RecentUpdateFeedParam) getFeedParam()).getFromScene() == 1) {
            trackParams.LIZJ("homepage_follow", "previous_page", true, "default");
            trackParams.LIZJ("special_follow_video_play", "second_page", false, "default");
            if (aweme != null && (author = aweme.getAuthor()) != null) {
                numValueOf = Integer.valueOf(author.specialFollowStatus);
            } else {
                numValueOf = null;
            }
            trackParams.LIZJ(numValueOf, "is_special_follow", false, "default");
        }
        if (((RecentUpdateFeedParam) getFeedParam()).getFromScene() == 5) {
            trackParams.LIZJ("skylight_video_update", "second_page", false, "default");
            Map<String, String> userRecReason = ((RecentUpdateFeedParam) getFeedParam()).getUserRecReason();
            if (userRecReason != null) {
                if (aweme != null) {
                    authorUid = aweme.getAuthorUid();
                }
                authorUid = userRecReason.get(authorUid);
            }
            trackParams.LIZJ(authorUid, "video_rec_reason", false, "default");
        }
        if (((RecentUpdateFeedParam) getFeedParam()).getFromScene() == 4) {
            trackParams.LIZJ("close_author_update", "second_page", false, "default");
        }
        trackParams.LIZJ(C1972707hK.LIZ.LIZIZ(getFeedParam().getmImprId()), "log_pb", false, "default");
    }
}
