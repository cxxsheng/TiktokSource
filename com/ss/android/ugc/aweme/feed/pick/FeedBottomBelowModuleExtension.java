package com.ss.android.ugc.aweme.feed.pick;

import X.C2248551Css;
import android.view.View;
import com.bytedance.ies.ugc.nunki.utils.NunkiKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.BaseFeedPageParams;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.common.FeedRootModuleConfig;
import com.ss.android.ugc.aweme.feed.quick.uimodule.FeedBottomProgressModule;
import com.ss.android.ugc.aweme.feed.quick.uimodule.extend.IExtendFeedRootUIModuleExtension;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class FeedBottomBelowModuleExtension implements IExtendFeedRootUIModuleExtension {
    public static volatile FeedBottomBelowModuleExtension LIZ;

    public static FeedBottomBelowModuleExtension LIZJ() {
        if (LIZ == null) {
            synchronized (FeedBottomBelowModuleExtension.class) {
                if (LIZ == null) {
                    LIZ = new FeedBottomBelowModuleExtension();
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
        if (!C2248551Css.LIZIZ.LJ()) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        return CollectionsKt__CollectionsJVMKt.listOf(NunkiKt.LJ(new FeedBottomProgressModule(R.id.ife), "FeedBottomProgressModule"));
    }
}
