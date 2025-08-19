package com.ss.android.ugc.aweme.feed;

import X.C787602vf;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.detail.extensions.DetailFeedContext;
import com.ss.android.ugc.aweme.detail.extensions.component.AbsDetailFeedComponent;
import com.ss.android.ugc.aweme.detail.extensions.component.IDetailComponentFactory;
import com.ss.android.ugc.aweme.detail.extensions.component.IDetailFeedComponent;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class RelationDetailComponentFactory implements IDetailComponentFactory {
    public static RelationDetailComponentFactory LIZLLL() {
        return new RelationDetailComponentFactory();
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.component.IDetailComponentFactory
    public final boolean LIZ(FeedParam feedParam) {
        Intrinsics.checkNotNullParameter(feedParam, "feedParam");
        return true;
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.component.IDetailComponentFactory
    public final List<String> LIZIZ() {
        return CollectionsKt__CollectionsJVMKt.listOf("all");
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.component.IDetailComponentFactory
    public final String getId() {
        return C787602vf.LIZ(this);
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.component.IDetailComponentFactory
    public final IDetailFeedComponent LIZJ(final DetailFeedContext detailFeedContext) {
        Intrinsics.checkNotNullParameter(detailFeedContext, "detailFeedContext");
        return new AbsDetailFeedComponent<FeedParam>(detailFeedContext) { // from class: X.14IK
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(detailFeedContext);
                Intrinsics.checkNotNullParameter(detailFeedContext, "detailFeedContext");
            }

            @Override // com.ss.android.ugc.aweme.detail.extensions.component.AbsDetailFeedComponent, com.ss.android.ugc.aweme.detail.extensions.component.IDetailFeedComponent
            public final void onDetailSuccess(Aweme aweme) {
                FeedParam feedParamLJJIL = getDetailFeedContext().LJJIL();
                if (aweme == null || aweme.filterDetail != null) {
                    return;
                }
                if ((!C21629219e3.LIZ(getDetailFeedContext().LJJIL().getFrom()) || !aweme.isForwardAweme() || aweme.getForwardItem() != null) && feedParamLJJIL.isOuterPush() && TextUtils.equals(feedParamLJJIL.getGdLabel(), "click_push_offline_friend_post") && !TextUtils.isEmpty(feedParamLJJIL.getPushId())) {
                    aweme.appendMobParam("is_outer_push", ProfileManager.VERSION);
                    aweme.appendMobParam("gd_label", "click_push_offline_friend_post");
                    aweme.appendMobParam("push_id", feedParamLJJIL.getPushId());
                }
            }
        };
    }
}
