package com.ss.android.ugc.aweme.feed.quick.uimodule.function.extension;

import X.C816140VtB;
import android.view.View;
import com.ss.android.ugc.aweme.c2recommend.module.C2RecommendEntryDragMaskModule;
import com.ss.android.ugc.aweme.feed.model.BaseFeedPageParams;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.common.FeedRootModuleConfig;
import com.ss.android.ugc.aweme.feed.quick.uimodule.extend.IExtendFeedRootUIModuleExtension;
import com.ss.android.ugc.aweme.feed.quick.uimodule.function.FeedC2RecommendEntryModule;
import com.ss.android.ugc.aweme.flux.exp.FluxExp;
import com.ss.android.ugc.aweme.flux.register.FluxComponentId;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class FeedC2RecommendRootUIModuleExtension implements IExtendFeedRootUIModuleExtension {
    public static volatile FeedC2RecommendRootUIModuleExtension LIZ;

    public static FeedC2RecommendRootUIModuleExtension LIZJ() {
        if (LIZ == null) {
            synchronized (FeedC2RecommendRootUIModuleExtension.class) {
                if (LIZ == null) {
                    LIZ = new FeedC2RecommendRootUIModuleExtension();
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
        if (FluxExp.LIZJ()) {
            return arrayList;
        }
        if ((type == IExtendFeedRootUIModuleExtension.FeedType.TYPE_ALL || type == IExtendFeedRootUIModuleExtension.FeedType.TYPE_BASIC) && C816140VtB.LIZ(FluxComponentId.C2_RECOMMEND_ENTRANCE, feedRootModuleConfig)) {
            arrayList.add(new FeedC2RecommendEntryModule());
            if (C816140VtB.LIZ(FluxComponentId.C2_RECOMMEND_DRAG_MASK, feedRootModuleConfig)) {
                arrayList.add(new C2RecommendEntryDragMaskModule());
            }
        }
        return arrayList;
    }
}
