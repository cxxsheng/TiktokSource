package com.ss.android.ugc.aweme.following.unread;

import com.ss.android.ugc.aweme.detail.extensions.component.DetailFeedComponentExtension;
import com.ss.android.ugc.aweme.detail.extensions.component.DetailFeedComponentGroup;

/* loaded from: classes6.dex */
public final class FollowingListUnreadFeedComponentExtension extends DetailFeedComponentExtension<FollowingListUnreadParam> {
    @Override // com.ss.android.ugc.aweme.detail.extensions.component.DetailFeedComponentExtension
    public DetailFeedComponentGroup<FollowingListUnreadParam> createDetailFeedComponent() {
        DetailFeedComponentGroup<FollowingListUnreadParam> detailFeedComponentGroup = new DetailFeedComponentGroup<>(getDetailFeedContext());
        detailFeedComponentGroup.addComponent(new FollowingListUnreadFeedComponent(detailFeedComponentGroup.getDetailFeedContext()));
        return detailFeedComponentGroup;
    }
}
