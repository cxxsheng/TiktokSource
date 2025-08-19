package com.ss.android.ugc.aweme.following.recent;

import X.C3192015n;
import X.C566370M3c;
import X.C572120MPf;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.detail.extensions.component.DetailFeedComponentExtension;
import com.ss.android.ugc.aweme.detail.extensions.component.DetailFeedComponentGroup;
import com.ss.android.ugc.aweme.feed.plato.core.FeedComponentGroup;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes6.dex */
public final class RecentUpdateUnreadFeedComponentExtension extends DetailFeedComponentExtension<RecentUpdateFeedParam> {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public final ReadWriteProperty mFollowingListToastHasShown$delegate;

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(RecentUpdateUnreadFeedComponentExtension.class, "mFollowingListToastHasShown", "getMFollowingListToastHasShown()Z", 0);
        Reflection.property1(propertyReference1Impl);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl};
    }

    public RecentUpdateUnreadFeedComponentExtension() {
        Boolean defaultValue = Boolean.FALSE;
        Intrinsics.checkNotNullParameter(defaultValue, "defaultValue");
        this.mFollowingListToastHasShown$delegate = new C572120MPf(defaultValue);
    }

    private final boolean getMFollowingListToastHasShown() {
        return ((Boolean) this.mFollowingListToastHasShown$delegate.getValue(this, $$delegatedProperties[0])).booleanValue();
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.component.DetailFeedComponentExtension
    public DetailFeedComponentGroup<RecentUpdateFeedParam> createDetailFeedComponent() {
        DetailFeedComponentGroup<RecentUpdateFeedParam> detailFeedComponentGroup = new DetailFeedComponentGroup<>(getDetailFeedContext());
        detailFeedComponentGroup.addComponent(new C566370M3c(detailFeedComponentGroup.getDetailFeedContext()));
        return detailFeedComponentGroup;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [com.ss.android.ugc.aweme.feed.param.FeedParam] */
    /* JADX WARN: Type inference failed for: r0v4, types: [com.ss.android.ugc.aweme.feed.param.FeedParam] */
    @Override // com.ss.android.ugc.aweme.detail.extensions.component.DetailFeedComponentExtension
    public FeedComponentGroup createFeedComponent() {
        FeedComponentGroup feedComponentGroup = new FeedComponentGroup(getFeedContext());
        if (Intrinsics.areEqual(getFeedParam().getEnterFrom(), "following_unread_feed") && !C3192015n.LIZ && !getMFollowingListToastHasShown()) {
            feedComponentGroup.LJJZ(new UserChangedToastFeedComponent(getFeedContext()));
        }
        if (Intrinsics.areEqual(getFeedParam().extra.get("is_special_follow"), ProfileManager.VERSION)) {
            feedComponentGroup.LJJZ(new SpecialFollowChangedToastFeedComponent(getFeedContext()));
        }
        return feedComponentGroup;
    }
}
