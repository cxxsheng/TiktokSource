package com.ss.android.ugc.aweme.playlet.feed.recommend;

import X.AnonymousClass0380;
import android.widget.FrameLayout;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolderProducerParams;
import com.ss.android.ugc.aweme.feed.adapter.specialviewholder.SimpleFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.BaseFeedPageParams;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.common.FeedRootModuleConfig;
import com.ss.android.ugc.aweme.feed.quick.uimodule.extend.IExtendFeedRootUIModuleExtension;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter2;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class PlayletRecommendVideoViewHolder extends SimpleFeedViewHolder {
    public FeedRootModuleConfig l4;
    public IExtendFeedRootUIModuleExtension m4;

    @Override // com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void handleDoubleClick(Aweme aweme) {
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.specialviewholder.SimpleFeedViewHolder
    public final QIPresenter LJLJJLL() {
        IExtendFeedRootUIModuleExtension iExtendFeedRootUIModuleExtension;
        QGroupPresenter2 qGroupPresenter2 = new QGroupPresenter2();
        FeedRootModuleConfig feedRootModuleConfig = this.l4;
        if (feedRootModuleConfig != null && (iExtendFeedRootUIModuleExtension = this.m4) != null) {
            VideoItemParams videoItemParams = getVideoItemParams();
            Intrinsics.checkNotNullExpressionValue(videoItemParams, "getVideoItemParams(...)");
            FrameLayout mRootView = this.C;
            Intrinsics.checkNotNullExpressionValue(mRootView, "mRootView");
            FrameLayout mRootView2 = this.C;
            Intrinsics.checkNotNullExpressionValue(mRootView2, "mRootView");
            List<QIPresenter> listLIZ = iExtendFeedRootUIModuleExtension.LIZ(feedRootModuleConfig, videoItemParams, mRootView, mRootView2, IExtendFeedRootUIModuleExtension.FeedType.TYPE_ALL);
            if (listLIZ != null) {
                Iterator<T> it = listLIZ.iterator();
                while (it.hasNext()) {
                    qGroupPresenter2.add((QIPresenter) it.next());
                }
            }
        }
        return qGroupPresenter2;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder
    public final FeedRootModuleConfig LJJJIL() {
        FeedRootModuleConfig feedRootModuleConfig = this.l4;
        if (feedRootModuleConfig != null) {
            return feedRootModuleConfig;
        }
        int i = this.H1.LIZIZ;
        String eventType = this.eventType;
        Intrinsics.checkNotNullExpressionValue(eventType, "eventType");
        FeedRootModuleConfig feedRootModuleConfig2 = new FeedRootModuleConfig(i, eventType, getViewHolderType(), null, 139008);
        feedRootModuleConfig2.setShowCommentModule(false);
        feedRootModuleConfig2.setShowDiggModule(false);
        feedRootModuleConfig2.setShowFeedTitleModule(false);
        feedRootModuleConfig2.setShowMusicCoverModule(false);
        feedRootModuleConfig2.setShowShareModule(false);
        feedRootModuleConfig2.setShowAvatarModule(false);
        feedRootModuleConfig2.setShowAutoPlayModule(false);
        feedRootModuleConfig2.setShowCocreatorModule(false);
        feedRootModuleConfig2.setShowCollectModule(false);
        feedRootModuleConfig2.setShowDislikeModule(false);
        feedRootModuleConfig2.setShowVideoRedPackTagModule(false);
        feedRootModuleConfig2.setShowVideoDescModule(false);
        feedRootModuleConfig2.setShowPhotosLeftGenericModule(false);
        this.l4 = feedRootModuleConfig2;
        return feedRootModuleConfig2;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.specialviewholder.SimpleFeedViewHolder
    public final List<QUIModule> LJLJI() {
        List<QUIModule> listEmptyList;
        Object next;
        IExtendFeedRootUIModuleExtension iExtendFeedRootUIModuleExtension;
        ServiceManager.get();
        Set setCom_ss_android_ugc_aweme_feed_quick_uimodule_extend_IExtendFeedRootUIModuleExtension = MonsterSingleTon.com_ss_android_ugc_aweme_feed_quick_uimodule_extend_IExtendFeedRootUIModuleExtension(true);
        Intrinsics.checkNotNullExpressionValue(setCom_ss_android_ugc_aweme_feed_quick_uimodule_extend_IExtendFeedRootUIModuleExtension, "getServices(...)");
        Iterator it = setCom_ss_android_ugc_aweme_feed_quick_uimodule_extend_IExtendFeedRootUIModuleExtension.iterator();
        while (true) {
            listEmptyList = null;
            if (it.hasNext()) {
                next = it.next();
                if (next instanceof AnonymousClass0380) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        this.m4 = (IExtendFeedRootUIModuleExtension) next;
        if (this.l4 == null) {
            LJJJIL();
        }
        FeedRootModuleConfig feedRootModuleConfig = this.l4;
        if (feedRootModuleConfig != null && (iExtendFeedRootUIModuleExtension = this.m4) != null) {
            FrameLayout mRootView = this.C;
            Intrinsics.checkNotNullExpressionValue(mRootView, "mRootView");
            FrameLayout mRootView2 = this.C;
            Intrinsics.checkNotNullExpressionValue(mRootView2, "mRootView");
            String eventType = this.eventType;
            Intrinsics.checkNotNullExpressionValue(eventType, "eventType");
            IExtendFeedRootUIModuleExtension.FeedType feedType = IExtendFeedRootUIModuleExtension.FeedType.TYPE_ALL;
            BaseFeedPageParams mBaseFeedPageParams = this.U;
            Intrinsics.checkNotNullExpressionValue(mBaseFeedPageParams, "mBaseFeedPageParams");
            listEmptyList = iExtendFeedRootUIModuleExtension.LIZIZ(feedRootModuleConfig, mRootView, mRootView2, eventType, feedType, 0, mBaseFeedPageParams);
        }
        List listListOf = CollectionsKt__CollectionsJVMKt.listOf(new PlayletRecommendUIModule());
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        return CollectionsKt___CollectionsKt.plus((Collection) listListOf, (Iterable) listEmptyList);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlayletRecommendVideoViewHolder(VideoViewHolderProducerParams params) {
        super(params);
        Intrinsics.checkNotNullParameter(params, "params");
    }
}
