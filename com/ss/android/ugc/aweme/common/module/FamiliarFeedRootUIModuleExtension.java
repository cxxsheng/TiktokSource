package com.ss.android.ugc.aweme.common.module;

import X.C1653190t0s;
import X.C2248551Css;
import android.view.View;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aggregation.story.module.StoryMomentToProfileModule;
import com.ss.android.ugc.aweme.aggregation.story.module.newstyle.FeedSocialStyleRootModule;
import com.ss.android.ugc.aweme.closefriends.service.MomentService;
import com.ss.android.ugc.aweme.degrade.BizDegradeStrategy;
import com.ss.android.ugc.aweme.familiar.feed.api.FamiliarFeedService;
import com.ss.android.ugc.aweme.familiar.feed.api.FeedPinchService;
import com.ss.android.ugc.aweme.feed.model.BaseFeedPageParams;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.common.FeedRootModuleConfig;
import com.ss.android.ugc.aweme.feed.quick.uimodule.extend.IExtendFeedRootUIModuleExtension;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.nunki.NunkiOptAB;
import com.ss.android.ugc.aweme.story.fusion.quick.StoryMomentTagModule;
import com.ss.android.ugc.aweme.story.fusion.quick.posttime.StoryMomentPostTimeModule;
import com.ss.android.ugc.aweme.story.reply.FeedStoryReplyModule;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class FamiliarFeedRootUIModuleExtension implements IExtendFeedRootUIModuleExtension {
    public static volatile FamiliarFeedRootUIModuleExtension LIZ;

    public static FamiliarFeedRootUIModuleExtension LIZJ() {
        if (LIZ == null) {
            synchronized (FamiliarFeedRootUIModuleExtension.class) {
                if (LIZ == null) {
                    LIZ = new FamiliarFeedRootUIModuleExtension();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.extend.IExtendFeedRootUIModuleExtension
    public final List<QIPresenter> LIZ(FeedRootModuleConfig feedRootModuleConfig, VideoItemParams videoItemParams, View rootView, View quickRootView, IExtendFeedRootUIModuleExtension.FeedType type) {
        QGroupPresenter videoPinchPresenter;
        Intrinsics.checkNotNullParameter(feedRootModuleConfig, "feedRootModuleConfig");
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(quickRootView, "quickRootView");
        Intrinsics.checkNotNullParameter(type, "type");
        ArrayList arrayList = new ArrayList();
        if (!feedRootModuleConfig.LJI && !feedRootModuleConfig.LIZLLL && !feedRootModuleConfig.LJFF && !feedRootModuleConfig.LJIILIIL && (videoPinchPresenter = FeedPinchService.INSTANCE.getVideoPinchPresenter(quickRootView)) != null) {
            arrayList.add(videoPinchPresenter);
        }
        arrayList.add(FamiliarFeedService.INSTANCE.getFamiliarFeedGroupPresenter(quickRootView));
        return arrayList;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.extend.IExtendFeedRootUIModuleExtension
    public final List<QUIModule> LIZIZ(FeedRootModuleConfig feedRootModuleConfig, View rootView, View quickRootView, String eventType, IExtendFeedRootUIModuleExtension.FeedType type, int i, BaseFeedPageParams baseFeedPageParams) {
        Intrinsics.checkNotNullParameter(feedRootModuleConfig, "feedRootModuleConfig");
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(quickRootView, "quickRootView");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(baseFeedPageParams, "baseFeedPageParams");
        ArrayList arrayList = new ArrayList();
        IExtendFeedRootUIModuleExtension.FeedType feedType = IExtendFeedRootUIModuleExtension.FeedType.TYPE_ALL;
        if (type == feedType || type == IExtendFeedRootUIModuleExtension.FeedType.TYPE_BASIC) {
            if (feedRootModuleConfig.LIZJ()) {
                FamiliarFeedService familiarFeedService = FamiliarFeedService.INSTANCE;
                if (!familiarFeedService.getFamiliar24StoryService().LJIL()) {
                    MomentService momentService = MomentService.INSTANCE;
                    arrayList.add(momentService.LJJIIZ());
                    arrayList.add(momentService.LJIL());
                }
                if (familiarFeedService.getFamiliar24StoryService().LIZJ()) {
                    arrayList.add(new StoryMomentTagModule(R.id.u6z));
                    arrayList.add(new StoryMomentPostTimeModule());
                    arrayList.add(new StoryMomentToProfileModule(0));
                } else if (Intrinsics.areEqual(feedRootModuleConfig.LIZIZ, "close_friends_moment")) {
                    arrayList.add(new StoryMomentToProfileModule(0));
                }
            }
            if (!feedRootModuleConfig.LIZLLL && !feedRootModuleConfig.LJFF && !feedRootModuleConfig.LJIILIIL && !feedRootModuleConfig.LJJIJL) {
                arrayList.add(new FeedStoryReplyModule());
            }
            arrayList.add(FeedPinchService.INSTANCE.getSpeedService().LJIJ(quickRootView));
            if (feedRootModuleConfig.LJJIJ) {
                arrayList.add(new FeedSocialStyleRootModule(rootView, feedRootModuleConfig.LJJIJIIJI));
            }
        }
        if (type == feedType || type == IExtendFeedRootUIModuleExtension.FeedType.TYPE_ALL_EXCEPT_BASIC) {
            if (C2248551Css.LIZIZ.LJIILL()) {
                arrayList.add(FamiliarFeedService.INSTANCE.getFamiliarStoryService().LJIILIIL(R.id.iff, feedRootModuleConfig.LJIIL));
            } else {
                arrayList.add(FamiliarFeedService.INSTANCE.getFamiliarStoryService().LJIILIIL(R.id.y9_, feedRootModuleConfig.LJIIL));
            }
            if (!feedRootModuleConfig.LJIIL && !feedRootModuleConfig.LJI) {
                arrayList.add(FamiliarFeedService.INSTANCE.getFamiliarStoryService().LJIILIIL(R.id.teh, feedRootModuleConfig.LJIIL));
            }
            if (!feedRootModuleConfig.LJ && !feedRootModuleConfig.LIZLLL && !feedRootModuleConfig.LJFF && !feedRootModuleConfig.LJIILIIL) {
                arrayList.add(FamiliarFeedService.INSTANCE.getFamiliarStoryService().LJIIJ());
            }
            if ((NunkiOptAB.LIZ() || !BizDegradeStrategy.LIZ("enable_bottom_comment_degrade")) && !feedRootModuleConfig.LIZJ && !feedRootModuleConfig.LJ && !feedRootModuleConfig.LIZLLL && !feedRootModuleConfig.LJFF && !feedRootModuleConfig.LJIILIIL) {
                Intrinsics.checkNotNullExpressionValue(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.h7i), "findViewById(...)");
                arrayList.add(C1653190t0s.LIZIZ.LIZ());
            }
            arrayList.add(FeedPinchService.INSTANCE.getPinchPagePausedImageModule(R.id.if4));
        }
        return arrayList;
    }
}
