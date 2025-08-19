package com.ss.android.ugc.aweme.feed.extension;

import android.view.View;
import com.bytedance.ies.ugc.nunki.utils.NunkiKt;
import com.ss.android.ugc.aweme.degrade.BizDegradeStrategy;
import com.ss.android.ugc.aweme.feed.model.BaseFeedPageParams;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.common.FeedRootModuleConfig;
import com.ss.android.ugc.aweme.feed.quick.uimodule.extend.IExtendFeedRootUIModuleExtension;
import com.ss.android.ugc.aweme.feed.uimodule.FeedPoiCardGroupModule;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.nunki.NunkiOptAB;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class PoiFeedRootUIModuleExtension implements IExtendFeedRootUIModuleExtension {
    public static volatile PoiFeedRootUIModuleExtension LIZ;

    public static PoiFeedRootUIModuleExtension LIZJ() {
        if (LIZ == null) {
            synchronized (PoiFeedRootUIModuleExtension.class) {
                if (LIZ == null) {
                    LIZ = new PoiFeedRootUIModuleExtension();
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
        ArrayList arrayList = new ArrayList();
        if (type == IExtendFeedRootUIModuleExtension.FeedType.TYPE_ALL || type == IExtendFeedRootUIModuleExtension.FeedType.TYPE_BASIC) {
            feedRootModuleConfig.getClass();
            if ((NunkiOptAB.LIZ() || !BizDegradeStrategy.LIZ("enable_feed_anchor_degrade")) && !feedRootModuleConfig.LIZLLL && !feedRootModuleConfig.LJIILIIL) {
                arrayList.add(NunkiKt.LJ(new FeedPoiCardGroupModule(), "FeedPoiCardGroupModule"));
                return arrayList;
            }
        }
        return arrayList;
    }
}
