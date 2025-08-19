package com.ss.android.ugc.aweme.mix.recommend.viewholder;

import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolderProducerParams;
import com.ss.android.ugc.aweme.feed.adapter.specialviewholder.SimpleFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.quick.common.FeedRootModuleConfig;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.mix.recommend.quick.vh.module.CompilationRecommendUIModule;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public class CompilationRecommendVideoVH extends SimpleFeedViewHolder {
    @Override // com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void handleDoubleClick(Aweme aweme) {
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.specialviewholder.SimpleFeedViewHolder
    public final List<QUIModule> LJLJI() {
        return CollectionsKt__CollectionsJVMKt.listOf(new CompilationRecommendUIModule());
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder
    public final FeedRootModuleConfig LJJJIL() {
        int i = this.H1.LIZIZ;
        String eventType = this.eventType;
        Intrinsics.checkNotNullExpressionValue(eventType, "eventType");
        FeedRootModuleConfig feedRootModuleConfig = new FeedRootModuleConfig(i, eventType, getViewHolderType(), null, 139008);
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
    public CompilationRecommendVideoVH(VideoViewHolderProducerParams params) {
        super(params);
        Intrinsics.checkNotNullParameter(params, "params");
    }
}
