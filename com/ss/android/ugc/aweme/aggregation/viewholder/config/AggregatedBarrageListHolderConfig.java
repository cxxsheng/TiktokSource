package com.ss.android.ugc.aweme.aggregation.viewholder.config;

import X.C1653180t0r;
import X.C19452010wl;
import X.C21629519e6;
import X.C787702vg;
import X.C8247033y;
import X.C938403et;
import android.view.View;
import com.ss.android.ugc.aweme.aggregation.viewholder.extend.AggregatedListHolderExtend;
import com.ss.android.ugc.aweme.aggregation.viewholder.playerprovider.AggregatedListPlayerAbilityProvider;
import com.ss.android.ugc.aweme.familiar.feed.api.FamiliarFeedService;
import com.ss.android.ugc.aweme.feed.adapter.FeedTypeConfigKt;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.adapter.TypeParams;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolderProducerParams;
import com.ss.android.ugc.aweme.feed.experiment.AggregatedPlayerRefactorExperiment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.quick.common.FeedRootModuleConfig;
import com.ss.android.ugc.aweme.feed.quick.uimodule.extension.FeedConfigExt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class AggregatedBarrageListHolderConfig implements FeedConfigExt {
    public static AggregatedBarrageListHolderConfig LJJIIJ() {
        return new AggregatedBarrageListHolderConfig();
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
        C1653180t0r c1653180t0r = it.LJIIJJI;
        c1653180t0r.LIZIZ = true;
        c1653180t0r.LIZ = true;
        c1653180t0r.LJFF = true;
        AggregatedListHolderExtend aggregatedListHolderExtend = new AggregatedListHolderExtend(it);
        C8247033y c8247033y = new C8247033y();
        c8247033y.LIZIZ = aggregatedListHolderExtend;
        AggregatedListPlayerAbilityProvider playerAbilityProvider = aggregatedListHolderExtend.c;
        Intrinsics.checkNotNullParameter(playerAbilityProvider, "playerAbilityProvider");
        c8247033y.LIZJ = playerAbilityProvider;
        c8247033y.LIZ = 43;
        c8247033y.LJ = it;
        VideoViewHolderProducerParams videoViewHolderProducerParams = c8247033y.LJ;
        if (videoViewHolderProducerParams == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mProducerParams");
            videoViewHolderProducerParams = null;
        }
        VideoViewHolder videoViewHolder = new VideoViewHolder(videoViewHolderProducerParams, c8247033y.LIZ, c8247033y.LIZLLL, c8247033y.LIZJ);
        videoViewHolder.LJJIIZI(c8247033y.LIZIZ);
        return videoViewHolder;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.extension.FeedConfigExt
    public final boolean LJII(TypeParams typeParams, Aweme aweme) {
        boolean z;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(typeParams, "typeParams");
        boolean zLJII = C19452010wl.LIZIZ.LIZLLL().LJII(Integer.valueOf(typeParams.LJ), typeParams.getEventType(), aweme, Integer.valueOf(typeParams.LJI));
        if (C21629519e6.LJJLIIIJLJLI(aweme) && FamiliarFeedService.INSTANCE.getFamiliarStoryService().LJJIII(typeParams.getEventType())) {
            z = true;
        } else {
            z = false;
        }
        boolean zLIZLLL = AggregatedPlayerRefactorExperiment.LIZLLL(aweme);
        if (zLJII && z && zLIZLLL) {
            return true;
        }
        return false;
    }
}
