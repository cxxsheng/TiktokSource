package com.ss.android.ugc.aweme.following.unread;

import X.AbstractC1397200mLz;
import X.C140Q;
import X.C140W;
import X.C19470910zo;
import X.C378110ElK;
import X.C566360M3b;
import X.InterfaceC1659530tB6;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.feed.model.FeedPlayReadyParam;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver;
import com.ss.android.ugc.aweme.utils.IUnwatchStateMachine;
import java.util.Collection;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class FollowingListUnreadProfilePostFeedComponent extends AbsFeedComponent implements C140W<String> {
    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "FollowingListUnreadProfilePostFeedComponent";
    }

    @Override // X.C140W
    public final void LJJIII(String uid) {
        Intrinsics.checkNotNullParameter(uid, "uid");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FollowingListUnreadProfilePostFeedComponent(InterfaceC1659530tB6 feedContext) {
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

    @Override // X.C140W
    public final void LJJJJI(IUnwatchStateMachine.WatchedScene scene, C19470910zo<String> item) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(item, "item");
        C378110ElK.a.LIZJ(1, item.LIZ);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onViewCreated(View view, Bundle bundle) {
        LifecycleOwner viewLifecycleOwner;
        Fragment fragment = getFragment();
        if (fragment != null && (viewLifecycleOwner = fragment.getViewLifecycleOwner()) != null) {
            this.a.feedPlayerContext().observer(viewLifecycleOwner, new AbstractC1397200mLz() { // from class: X.0M3o
                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver
                public final long getFeedPlayerContextFlags() {
                    return FeedPlayContextObserver.z0;
                }

                @Override // X.AbstractC1397200mLz, com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void LLLJ(FeedPlayReadyParam param) {
                    Intrinsics.checkNotNullParameter(param, "param");
                    C140Q.b.onPlayEvent(IUnwatchStateMachine.WatchedScene.OthersProfilePostFeed, param.getId());
                }
            });
            C140Q c140q = C140Q.b;
            Fragment fragment2 = getFragment();
            Intrinsics.checkNotNull(fragment2);
            LifecycleOwner viewLifecycleOwner2 = fragment2.getViewLifecycleOwner();
            Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
            c140q.LIZ(viewLifecycleOwner2, this);
        }
    }
}
