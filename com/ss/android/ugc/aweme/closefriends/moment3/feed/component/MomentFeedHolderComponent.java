package com.ss.android.ugc.aweme.closefriends.moment3.feed.component;

import X.C03DM;
import X.C1025120cfr;
import X.C968603jl;
import X.C979603lX;
import X.InterfaceC1659530tB6;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.closefriends.moment3.base.MomentBaseFeedComponent;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class MomentFeedHolderComponent extends MomentBaseFeedComponent {
    @Override // com.ss.android.ugc.aweme.closefriends.moment3.base.MomentBaseFeedComponent
    public final void LJL(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "MomentFeedHolderComponent";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MomentFeedHolderComponent(InterfaceC1659530tB6 context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedComponent
    public final boolean rq(Aweme aweme) {
        String aid;
        VideoItemParams videoItemParams;
        Aweme aweme2;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        IFeedViewHolder currentViewHolder = getCurrentViewHolder();
        C1025120cfr c1025120cfr = null;
        if (currentViewHolder != null && (aweme2 = currentViewHolder.getAweme()) != null) {
            aid = aweme2.getAid();
        } else {
            aid = null;
        }
        if (Intrinsics.areEqual(aid, aweme.getAid())) {
            if (currentViewHolder != null && (videoItemParams = currentViewHolder.getVideoItemParams()) != null) {
                c1025120cfr = videoItemParams.feedItemFragment;
            }
            C968603jl c968603jlLIZ = C03DM.LIZ(c1025120cfr);
            if (c968603jlLIZ != null) {
                c968603jlLIZ.d.setValue(new C979603lX<>("click_pic"));
                return false;
            }
            return false;
        }
        return false;
    }
}
