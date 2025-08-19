package com.ss.android.ugc.aweme.feed.plato.business.music.card.viewHolder;

import X.C787702vg;
import X.C938403et;
import android.view.View;
import com.ss.android.ugc.aweme.feed.adapter.FeedTypeConfigKt;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.adapter.TypeParams;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolderProducerParams;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.quick.common.FeedRootModuleConfig;
import com.ss.android.ugc.aweme.feed.quick.uimodule.extension.FeedConfigExt;
import com.ss.android.ugc.aweme.feed.utils.MusicCardExtKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class MusicCardViewHolderExt implements FeedConfigExt {
    public static MusicCardViewHolderExt LJJIIJ() {
        return new MusicCardViewHolderExt();
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.extension.FeedConfigExt
    public final int getFeedType() {
        return 98;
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
        return new MusicCardViewHolder(it);
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.extension.FeedConfigExt
    public final boolean LJII(TypeParams typeParams, Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(typeParams, "typeParams");
        return MusicCardExtKt.LIZIZ(aweme);
    }
}
