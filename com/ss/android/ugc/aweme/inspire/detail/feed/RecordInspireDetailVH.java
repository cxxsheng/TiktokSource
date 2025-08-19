package com.ss.android.ugc.aweme.inspire.detail.feed;

import X.C21629519e6;
import android.view.View;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosService;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolderProducerParams;
import com.ss.android.ugc.aweme.feed.adapter.specialviewholder.SimpleFeedViewHolder;
import com.ss.android.ugc.aweme.feed.quick.common.FeedRootModuleConfig;
import com.ss.android.ugc.aweme.feed.quick.common.LegacyParams;
import com.ss.android.ugc.aweme.feed.quick.uimodule.FeedStickerModule;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class RecordInspireDetailVH extends SimpleFeedViewHolder {
    @Override // com.ss.android.ugc.aweme.feed.adapter.specialviewholder.SimpleFeedViewHolder
    public final QIPresenter LJLJJLL() {
        return new RecordInspireDetailLogicPresenter();
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.specialviewholder.SimpleFeedViewHolder
    public final List<QUIModule> LJLJI() {
        PhotosService photosService = PhotosService.LIZIZ;
        FrameLayout mRootView = this.C;
        Intrinsics.checkNotNullExpressionValue(mRootView, "mRootView");
        LegacyParams mLegacyParams = this.mLegacyParams;
        Intrinsics.checkNotNullExpressionValue(mLegacyParams, "mLegacyParams");
        FrameLayout mRootView2 = this.C;
        Intrinsics.checkNotNullExpressionValue(mRootView2, "mRootView");
        return CollectionsKt__CollectionsKt.mutableListOf(photosService.getSlidesRootModule(mRootView), new RecordInspireDetailFakeCoverModule(), new RecordInspireDetailInfoModule(), new FeedStickerModule(R.id.ikp, mLegacyParams, mRootView2));
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.specialviewholder.SimpleFeedViewHolder, com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder
    public final void bindView() {
        super.bindView();
        if (C21629519e6.LJJJIL(getVideoItemParams().getAweme())) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.C, R.id.yk4);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
                return;
            }
            return;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.C, R.id.yk4);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 == null) {
            return;
        }
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(8);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder
    public final FeedRootModuleConfig LJJJIL() {
        int i = this.H1.LIZIZ;
        String eventType = this.eventType;
        Intrinsics.checkNotNullExpressionValue(eventType, "eventType");
        FeedRootModuleConfig feedRootModuleConfig = new FeedRootModuleConfig(i, eventType, getViewHolderType(), this.H1.LJIIL.getId(), 7936);
        feedRootModuleConfig.setShowCommentModule(false);
        feedRootModuleConfig.setShowDiggModule(false);
        feedRootModuleConfig.setShowFeedTitleModule(false);
        feedRootModuleConfig.setShowMusicCoverModule(false);
        feedRootModuleConfig.setShowShareModule(false);
        feedRootModuleConfig.setShowAvatarModule(false);
        feedRootModuleConfig.setShowAutoPlayModule(false);
        feedRootModuleConfig.setShowCocreatorModule(false);
        feedRootModuleConfig.setShowCollectModule(false);
        feedRootModuleConfig.setShowDislikeModule(false);
        feedRootModuleConfig.setShowVideoRedPackTagModule(false);
        feedRootModuleConfig.setShowVideoDescModule(false);
        feedRootModuleConfig.setShowPhotosLeftGenericModule(false);
        return feedRootModuleConfig;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecordInspireDetailVH(VideoViewHolderProducerParams params) {
        super(params);
        Intrinsics.checkNotNullParameter(params, "params");
    }
}
