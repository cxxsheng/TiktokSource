package com.ss.android.ugc.aweme.friend_video_share.feed;

import android.os.Bundle;
import com.ss.android.ugc.aweme.detail.extensions.IDetailFeedContext;
import com.ss.android.ugc.aweme.detail.extensions.component.AbsDetailFeedComponent;
import com.ss.android.ugc.aweme.detail.extensions.component.DetailFeedComponentExtension;
import com.ss.android.ugc.aweme.detail.extensions.component.DetailFeedComponentGroup;
import com.ss.android.ugc.aweme.feed.plato.core.FeedComponentGroup;
import com.ss.android.ugc.aweme.friend_video_share.vm.FriendVideoShareVM;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class FriendVideoShareDetailFeedComponentExtension extends DetailFeedComponentExtension<FriendVideoShareFeedParams> {
    @Override // com.ss.android.ugc.aweme.detail.extensions.component.DetailFeedComponentExtension
    public DetailFeedComponentGroup<FriendVideoShareFeedParams> createDetailFeedComponent() {
        DetailFeedComponentGroup<FriendVideoShareFeedParams> detailFeedComponentGroup = new DetailFeedComponentGroup<>(getDetailFeedContext());
        final IDetailFeedContext<PARAM> detailFeedContext = detailFeedComponentGroup.getDetailFeedContext();
        detailFeedComponentGroup.addComponent(new AbsDetailFeedComponent<FriendVideoShareFeedParams>(detailFeedContext) { // from class: X.0M3d
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(detailFeedContext);
                Intrinsics.checkNotNullParameter(detailFeedContext, "detailFeedContext");
            }

            @Override // com.ss.android.ugc.aweme.detail.extensions.component.AbsDetailFeedComponent, com.ss.android.ugc.aweme.detail.extensions.component.IDetailFeedComponent
            public final void onActivityCreate(Bundle bundle) {
                super.onActivityCreate(bundle);
                FriendVideoShareVM friendVideoShareVMLIZ = C995503o6.LIZ(getDetailFeedContext().getActivity());
                if (friendVideoShareVMLIZ != null) {
                    friendVideoShareVMLIZ.Yk1();
                }
            }
        });
        return detailFeedComponentGroup;
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.component.DetailFeedComponentExtension
    public FeedComponentGroup createFeedComponent() {
        FeedComponentGroup feedComponentGroup = new FeedComponentGroup(getFeedContext());
        feedComponentGroup.LJJZ(new FriendVideoShareFeedComponent(getFeedContext(), getDetailFeedContext()));
        return feedComponentGroup;
    }
}
