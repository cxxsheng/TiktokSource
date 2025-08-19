package com.ss.android.ugc.aweme.c2page.impl.newarchitecture.component;

import X.C14C3;
import X.C1B63;
import X.C1B8J;
import X.C21629419e5;
import X.InterfaceC1067880dmp;
import android.os.Bundle;
import android.view.View;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.C2FeedBaseViewHolder;
import com.ss.android.ugc.aweme.c2page.impl.newarchitecture.card.base.interactive.like.LikePresenter;
import com.ss.android.ugc.aweme.c2page.impl.ui.C2RecommendHolder;
import com.ss.android.ugc.aweme.feed.quick.component.digg.GlobalDiggStateManager;
import com.ss.android.ugc.aweme.o.c2feed.core.C2ItemViewHolder;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.Set;
import java.util.WeakHashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes36.dex */
public final class DiggComponent extends C1B8J implements InterfaceC1067880dmp {
    @Override // X.C1B8J
    public final void onDestroy() {
        EventBusWrapper.unregister(this);
        GlobalDiggStateManager.LIZLLL(this);
    }

    @Subscribe
    public final void onVideoEvent(C21629419e5 event) {
        String str;
        C2ItemViewHolder c2ItemViewHolderLIZJ;
        C2RecommendHolder c2RecommendHolder;
        C2FeedBaseViewHolder c2FeedBaseViewHolder;
        Intrinsics.checkNotNullParameter(event, "event");
        Object obj = event.LIZIZ;
        C2ItemViewHolder c2ItemViewHolderLIZJ2 = null;
        if ((obj instanceof String) && (str = (String) obj) != null && event.LIZ == 13) {
            C1B63 c1b63 = LJIILIIL().getViewContext().LIZ;
            if (c1b63 != null) {
                c2ItemViewHolderLIZJ = c1b63.LIZJ(str);
            } else {
                c2ItemViewHolderLIZJ = null;
            }
            if ((c2ItemViewHolderLIZJ instanceof C2FeedBaseViewHolder) && (c2FeedBaseViewHolder = (C2FeedBaseViewHolder) c2ItemViewHolderLIZJ) != null) {
                LikePresenter likePresenter = (LikePresenter) c2FeedBaseViewHolder.h.LJJIJL(Reflection.getOrCreateKotlinClass(LikePresenter.class));
                if (likePresenter != null) {
                    likePresenter.LIZIZ();
                    return;
                }
                return;
            }
            C1B63 c1b632 = LJIILIIL().getViewContext().LIZ;
            if (c1b632 != null) {
                c2ItemViewHolderLIZJ2 = c1b632.LIZJ(str);
            }
            if (!(c2ItemViewHolderLIZJ2 instanceof C2RecommendHolder) || (c2RecommendHolder = (C2RecommendHolder) c2ItemViewHolderLIZJ2) == null) {
                return;
            }
            c2RecommendHolder.u2();
        }
    }

    @Override // X.C1B8J
    public final void LJJIII(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        EventBusWrapper.register(this);
        WeakHashMap<InterfaceC1067880dmp, C14C3> weakHashMap = GlobalDiggStateManager.LIZ;
        GlobalDiggStateManager.LIZIZ(this, LJIILIIL().getFragment());
    }

    @Override // X.InterfaceC1067880dmp
    public final void LIZIZ(Set<String> aids, boolean z) {
        C2ItemViewHolder c2ItemViewHolderLIZJ;
        C2RecommendHolder c2RecommendHolder;
        C2FeedBaseViewHolder c2FeedBaseViewHolder;
        Intrinsics.checkNotNullParameter(aids, "aids");
        for (String str : aids) {
            C1B63 c1b63 = LJIILIIL().getViewContext().LIZ;
            C2ItemViewHolder c2ItemViewHolderLIZJ2 = null;
            if (c1b63 != null) {
                c2ItemViewHolderLIZJ = c1b63.LIZJ(str);
            } else {
                c2ItemViewHolderLIZJ = null;
            }
            if ((c2ItemViewHolderLIZJ instanceof C2FeedBaseViewHolder) && (c2FeedBaseViewHolder = (C2FeedBaseViewHolder) c2ItemViewHolderLIZJ) != null) {
                LikePresenter likePresenter = (LikePresenter) c2FeedBaseViewHolder.h.LJJIJL(Reflection.getOrCreateKotlinClass(LikePresenter.class));
                if (likePresenter != null) {
                    likePresenter.LIZIZ();
                }
            } else {
                C1B63 c1b632 = LJIILIIL().getViewContext().LIZ;
                if (c1b632 != null) {
                    c2ItemViewHolderLIZJ2 = c1b632.LIZJ(str);
                }
                if ((c2ItemViewHolderLIZJ2 instanceof C2RecommendHolder) && (c2RecommendHolder = (C2RecommendHolder) c2ItemViewHolderLIZJ2) != null) {
                    c2RecommendHolder.u2();
                }
            }
        }
    }
}
