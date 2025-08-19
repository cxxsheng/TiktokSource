package com.ss.android.ugc.aweme.profile;

import X.AbstractC1397200mLz;
import X.C140S;
import X.C140W;
import X.C19470910zo;
import X.C19471010zp;
import X.C566360M3b;
import X.C797102xC;
import X.InterfaceC1659530tB6;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.ies.xbridge.event.Event;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedPlayReadyParam;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver;
import com.ss.android.ugc.aweme.framework.services.IFollowingListUnreadService;
import com.ss.android.ugc.aweme.utils.IUnwatchStateMachine;
import java.util.Collection;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class FrequentlyVisitedListUnreadProfilePostFeedComponent extends AbsFeedComponent implements C140W<String> {
    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "FrequentlyVisitedListUnreadProfilePostFeedComponent";
    }

    @Override // X.C140W
    public final void LJJIII(String uid) {
        Intrinsics.checkNotNullParameter(uid, "uid");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FrequentlyVisitedListUnreadProfilePostFeedComponent(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
    }

    @Override // X.C140W
    public final void LJJIL(String str, Collection<C19470910zo<String>> collection) {
        C566360M3b.LIZ(str, collection);
    }

    @Override // X.C140W
    public final void LJJJJL(IUnwatchStateMachine.WatchedScene watchedScene, String str) {
        C566360M3b.LIZIZ(watchedScene, str);
    }

    @Override // X.C140W
    public final void LJJLIIIJLJLI(String str, Collection<C19470910zo<String>> collection) {
        C566360M3b.LIZJ(str, collection);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onViewCreated(View view, Bundle bundle) {
        LifecycleOwner viewLifecycleOwner;
        Fragment fragment = getFragment();
        if (fragment != null && (viewLifecycleOwner = fragment.getViewLifecycleOwner()) != null) {
            this.a.feedPlayerContext().observer(viewLifecycleOwner, new AbstractC1397200mLz() { // from class: X.0M3m
                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver
                public final long getFeedPlayerContextFlags() {
                    return FeedPlayContextObserver.z0;
                }

                @Override // X.AbstractC1397200mLz, com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void LLLJ(FeedPlayReadyParam param) {
                    Intrinsics.checkNotNullParameter(param, "param");
                    C140S c140s = C140S.b;
                    IUnwatchStateMachine.WatchedScene watchedScene = IUnwatchStateMachine.WatchedScene.OthersProfilePostFeed;
                    c140s.onPlayEvent(watchedScene, param.getId());
                    C566450M3k.LIZIZ.LIZJ().onPlayEvent(watchedScene, param.getId());
                }
            });
            C140S c140s = C140S.b;
            Fragment fragment2 = getFragment();
            Intrinsics.checkNotNull(fragment2);
            LifecycleOwner viewLifecycleOwner2 = fragment2.getViewLifecycleOwner();
            Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
            c140s.LIZ(viewLifecycleOwner2, this);
        }
    }

    @Override // X.C140W
    public final void LJJJJI(IUnwatchStateMachine.WatchedScene scene, C19470910zo<String> item) {
        String aid;
        VideoItemParams videoItemParams;
        Aweme aweme;
        String authorUid;
        VideoItemParams videoItemParams2;
        Aweme aweme2;
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(item, "item");
        if (C797102xC.LIZ != 0 || Intrinsics.areEqual(this.a.getFeedParamP().getPreviousPage(), "homepage_frequent")) {
            IFeedViewHolder currentViewHolderP = this.a.getCurrentViewHolderP();
            String str = "";
            if (currentViewHolderP == null || (videoItemParams2 = currentViewHolderP.getVideoItemParams()) == null || (aweme2 = videoItemParams2.getAweme()) == null || (aid = aweme2.getAid()) == null) {
                aid = "";
            }
            IFeedViewHolder currentViewHolderP2 = this.a.getCurrentViewHolderP();
            if (currentViewHolderP2 != null && (videoItemParams = currentViewHolderP2.getVideoItemParams()) != null && (aweme = videoItemParams.getAweme()) != null && (authorUid = aweme.getAuthorUid()) != null) {
                str = authorUid;
            }
            Event event = new Event("onItemWatched", System.currentTimeMillis(), null);
            event.setMapParams(MapsKt__MapsKt.mapOf(TuplesKt.to("aid", aid), TuplesKt.to("uid", str)));
            EventCenter.enqueueEvent(event);
            IFollowingListUnreadService iFollowingListUnreadServiceLJIJI = C19471010zp.LIZIZ.LJIJI();
            if (iFollowingListUnreadServiceLJIJI != null) {
                iFollowingListUnreadServiceLJIJI.onPlayedAsync(item.LIZ, 1);
            }
        }
    }
}
