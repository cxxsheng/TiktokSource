package com.ss.android.ugc.aweme.feed.avatar_entrance.quick;

import android.view.View;
import com.ss.android.ugc.aweme.feed.avatar_entrance.ab.FeedCommonAvatarEntranceExp;
import com.ss.android.ugc.aweme.feed.model.BaseFeedPageParams;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.common.FeedRootModuleConfig;
import com.ss.android.ugc.aweme.feed.quick.uimodule.extend.IExtendFeedRootUIModuleExtension;
import com.ss.android.ugc.aweme.flux.exp.FluxExp;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class FeedAvatarEntranceExtension implements IExtendFeedRootUIModuleExtension {
    public static volatile FeedAvatarEntranceExtension LIZ;

    public static FeedAvatarEntranceExtension LIZJ() {
        if (LIZ == null) {
            synchronized (FeedAvatarEntranceExtension.class) {
                if (LIZ == null) {
                    LIZ = new FeedAvatarEntranceExtension();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.extend.IExtendFeedRootUIModuleExtension
    public final List<QIPresenter> LIZ(FeedRootModuleConfig feedRootModuleConfig, VideoItemParams videoItemParams, View rootView, View quickRootView, IExtendFeedRootUIModuleExtension.FeedType type) {
        Intrinsics.checkNotNullParameter(feedRootModuleConfig, "feedRootModuleConfig");
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(quickRootView, "quickRootView");
        Intrinsics.checkNotNullParameter(type, "type");
        return CollectionsKt__CollectionsKt.emptyList();
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.extend.IExtendFeedRootUIModuleExtension
    public final List<QUIModule> LIZIZ(FeedRootModuleConfig feedRootModuleConfig, View rootView, View quickRootView, String eventType, IExtendFeedRootUIModuleExtension.FeedType type, int i, BaseFeedPageParams baseFeedPageParams) {
        Intrinsics.checkNotNullParameter(feedRootModuleConfig, "feedRootModuleConfig");
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(quickRootView, "quickRootView");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(baseFeedPageParams, "baseFeedPageParams");
        if (FeedCommonAvatarEntranceExp.LIZIZ() && !FluxExp.LIZJ()) {
            return CollectionsKt__CollectionsJVMKt.listOf(new FeedAvatarEntranceModule(i, feedRootModuleConfig.LIZIZ));
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }
}
