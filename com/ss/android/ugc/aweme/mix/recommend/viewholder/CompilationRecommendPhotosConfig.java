package com.ss.android.ugc.aweme.mix.recommend.viewholder;

import X.C1671410tUG;
import X.C787702vg;
import X.C938403et;
import android.view.View;
import com.ss.android.ugc.aweme.feed.adapter.FeedTypeConfigKt;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.adapter.TypeParams;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolderProducerParams;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.quick.common.FeedRootModuleConfig;
import com.ss.android.ugc.aweme.feed.quick.common.SimpleFeedRootModuleConfig;
import com.ss.android.ugc.aweme.feed.quick.uimodule.extension.FeedConfigExt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class CompilationRecommendPhotosConfig implements FeedConfigExt {
    public static CompilationRecommendPhotosConfig LJJIIJ() {
        return new CompilationRecommendPhotosConfig();
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.extension.FeedConfigExt
    public final int getFeedType() {
        return 99;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.extension.FeedConfigExt
    public final Function1<C938403et, View> LJI() {
        return FeedTypeConfigKt.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.extension.IFeedExt
    public final String getId() {
        return C787702vg.LIZ(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.extension.FeedConfigExt
    public final void LJIL(FeedRootModuleConfig feedConfig) {
        Intrinsics.checkNotNullParameter(feedConfig, "feedConfig");
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.extension.FeedConfigExt
    public final IFeedViewHolder createViewHolder(VideoViewHolderProducerParams it) {
        Intrinsics.checkNotNullParameter(it, "it");
        SimpleFeedRootModuleConfig simpleFeedRootModuleConfig = new SimpleFeedRootModuleConfig();
        simpleFeedRootModuleConfig.rightModuleVisible(false);
        simpleFeedRootModuleConfig.leftModuleVisible(false);
        simpleFeedRootModuleConfig.enableLongPress(false);
        simpleFeedRootModuleConfig.enablePinch(false);
        it.setSimpleConfig(simpleFeedRootModuleConfig);
        return new CompilationRecommendPhotosVH(it);
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.extension.FeedConfigExt
    public final boolean LJII(TypeParams typeParams, Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(typeParams, "typeParams");
        if (Intrinsics.areEqual(typeParams.getEventType(), "compilation_recommend") && C1671410tUG.LIZLLL(aweme)) {
            return true;
        }
        return false;
    }
}
