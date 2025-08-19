package com.bytedance.ies.ugc.aweme.horizon.viewholder.config;

import X.C1660490tCe;
import X.C938403et;
import android.view.View;
import com.bytedance.ies.ugc.aweme.horizon.viewholder.HorizonSlidesViewHolder;
import com.ss.android.ugc.aweme.feed.adapter.FeedTypeConfigKt;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.adapter.TypeParams;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolderProducerParams;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.quick.common.FeedRootModuleConfig;
import com.ss.android.ugc.aweme.feed.quick.uimodule.extension.FeedConfigExt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class HorizonSlidesViewHolderConfig implements FeedConfigExt {
    public static HorizonSlidesViewHolderConfig LJJIIJ() {
        return new HorizonSlidesViewHolderConfig();
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.extension.FeedConfigExt
    public final int getFeedType() {
        return 99;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.extension.IFeedExt
    public final String getId() {
        return "com.bytedance.ies.ugc.aweme.horizon.viewholder.config.HorizonSlidesViewHolderConfig";
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.extension.FeedConfigExt
    public final Function1<C938403et, View> LJI() {
        return FeedTypeConfigKt.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.extension.FeedConfigExt
    public final void LJIL(FeedRootModuleConfig feedConfig) {
        Intrinsics.checkNotNullParameter(feedConfig, "feedConfig");
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.extension.FeedConfigExt
    public final IFeedViewHolder createViewHolder(VideoViewHolderProducerParams it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return new HorizonSlidesViewHolder(it);
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.extension.FeedConfigExt
    public final boolean LJII(TypeParams typeParams, Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(typeParams, "typeParams");
        if (!Intrinsics.areEqual(typeParams.getEventType(), "compilation_recommend") && C1660490tCe.LJIIJJI(aweme) && !Intrinsics.areEqual(typeParams.getEventType(), "recent_delete")) {
            return true;
        }
        return false;
    }
}
