package com.ss.android.ugc.aweme.following.unread;

import X.AbstractC1397200mLz;
import X.C08CP;
import X.C1170804bH;
import X.C140Q;
import X.C140W;
import X.C19470910zo;
import X.C378110ElK;
import X.C556160Lkp;
import X.C566360M3b;
import Y.AObjectS151S0100000_13;
import android.os.Bundle;
import android.view.View;
import com.ss.android.ugc.aweme.detail.extensions.IDetailFeedContext;
import com.ss.android.ugc.aweme.detail.extensions.component.AbsDetailFeedComponent;
import com.ss.android.ugc.aweme.feed.model.FeedPlayReadyParam;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver;
import com.ss.android.ugc.aweme.utils.IUnwatchStateMachine;
import java.util.Collection;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class FollowingListUnreadFeedComponent extends AbsDetailFeedComponent<FollowingListUnreadParam> implements C140W<String> {
    @Override // X.C140W
    public final void LJJIII(String uid) {
        Intrinsics.checkNotNullParameter(uid, "uid");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FollowingListUnreadFeedComponent(IDetailFeedContext<FollowingListUnreadParam> detailFeedContext) {
        super(detailFeedContext);
        Intrinsics.checkNotNullParameter(detailFeedContext, "detailFeedContext");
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

    @Override // com.ss.android.ugc.aweme.detail.extensions.component.AbsDetailFeedComponent, com.ss.android.ugc.aweme.detail.extensions.component.IDetailFeedComponent
    public final void beforeOnViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        getDetailFeedContext().dataContext().y0().observe(getDetailFeedContext().getActivity(), new C1170804bH(new ALambdaS897S0100000_13(this, 174)));
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.component.AbsDetailFeedComponent, com.ss.android.ugc.aweme.detail.extensions.component.IDetailFeedComponent
    public final void afterOnViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.afterOnViewCreated(view, bundle);
        getDetailFeedContext().getFeedContext().feedPlayerContext().observer(getDetailFeedContext().getActivity(), new AbstractC1397200mLz() { // from class: X.0M3p
            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver
            public final long getFeedPlayerContextFlags() {
                return FeedPlayContextObserver.z0;
            }

            @Override // X.AbstractC1397200mLz, com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void LLLJ(FeedPlayReadyParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
                C140Q.b.onPlayEvent(IUnwatchStateMachine.WatchedScene.FollowingUnreadFeed, param.getId());
            }
        });
        C140Q.b.LIZ(getDetailFeedContext().getActivity(), this);
        C556160Lkp.LIZ.LJIJI(C08CP.LIZ(new ALambdaS897S0100000_13(this, 173)), new AObjectS151S0100000_13(this, 46));
    }
}
