package com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.widget;

import X.C1690660tzJ;
import X.InterfaceC1659530tB6;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class FeedWidgetAnimComponent extends AbsFeedComponent {
    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "FeedWidgetAnimComponent";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeedWidgetAnimComponent(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void handlePauseP(C1690660tzJ params) {
        Intrinsics.checkNotNullParameter(params, "params");
        int i = params.LIZ;
        if (i != 2) {
            if (i == 6 && ((Boolean) FeedWidgetAnimExp.LJ.getValue()).booleanValue()) {
                LJJZ("sideBar", false);
                return;
            }
            return;
        }
        if (!((Boolean) FeedWidgetAnimExp.LJFF.getValue()).booleanValue()) {
            return;
        }
        LJJZ("profile", false);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void handleResumeP(C1690660tzJ params) {
        Intrinsics.checkNotNullParameter(params, "params");
        int i = params.LIZ;
        if (i != 2) {
            if (i == 6 && ((Boolean) FeedWidgetAnimExp.LJ.getValue()).booleanValue()) {
                LJJZ("sideBar", true);
                return;
            }
            return;
        }
        if (!((Boolean) FeedWidgetAnimExp.LJFF.getValue()).booleanValue()) {
            return;
        }
        LJJZ("profile", true);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedComponent
    public final void ce(IFeedViewHolder iFeedViewHolder) {
        VideoViewHolder videoViewHolder;
        QLiveData<String> qLiveData;
        if (((Boolean) FeedWidgetAnimExp.LIZLLL.getValue()).booleanValue()) {
            String value = null;
            if ((iFeedViewHolder instanceof VideoViewHolder) && (videoViewHolder = (VideoViewHolder) iFeedViewHolder) != null) {
                VideoItemParams videoItemParams = videoViewHolder.getVideoItemParams();
                if (videoItemParams != null && videoItemParams.selectPosition == this.a.feedViewPagerContext().LJIIIIZZ()) {
                    return;
                }
                FeedItemFragmentVM feedItemFragmentVM = videoViewHolder.H0;
                if (feedItemFragmentVM != null && (qLiveData = feedItemFragmentVM.f10066m) != null) {
                    value = qLiveData.getValue();
                }
                if (Intrinsics.areEqual(value, "stopPlayAnimation")) {
                    return;
                }
                videoViewHolder.LJL();
            }
        }
    }

    public final void LJJZ(String str, boolean z) {
        String str2;
        VideoViewHolder videoViewHolder;
        VideoViewHolder videoViewHolder2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("try ");
        if (z) {
            str2 = "start";
        } else {
            str2 = "stop";
        }
        sb.append(str2);
        sb.append(" anim, from ");
        sb.append(str);
        StringBuilderCache.release(sb);
        if (z) {
            IFeedViewHolder currentViewHolder = getCurrentViewHolder();
            if ((currentViewHolder instanceof VideoViewHolder) && (videoViewHolder2 = (VideoViewHolder) currentViewHolder) != null) {
                videoViewHolder2.LJJZ();
                return;
            }
            return;
        }
        IFeedViewHolder currentViewHolder2 = getCurrentViewHolder();
        if (!(currentViewHolder2 instanceof VideoViewHolder) || (videoViewHolder = (VideoViewHolder) currentViewHolder2) == null) {
            return;
        }
        videoViewHolder.LJL();
    }
}
