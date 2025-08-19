package com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.im;

import X.C1349370l6q;
import X.C787702vg;
import X.C938403et;
import android.view.View;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.adapter.MusicViewHolder;
import com.ss.android.ugc.aweme.feed.adapter.TypeParams;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolderProducerParams;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.quick.common.FeedRootModuleConfig;
import com.ss.android.ugc.aweme.feed.quick.uimodule.extension.FeedConfigExt;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.service.IIMService;
import com.ss.android.ugc.aweme.im.service.service.IExternalExperimentService;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS353S0000000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class FamiliarFeedIMGreetConfig implements FeedConfigExt {
    public static FamiliarFeedIMGreetConfig LJJIIJ() {
        return new FamiliarFeedIMGreetConfig();
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.extension.FeedConfigExt
    public final int getFeedType() {
        return 99;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.extension.IFeedExt
    public final String getId() {
        return C787702vg.LIZ(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.extension.FeedConfigExt
    public final Function1<C938403et, View> LJI() {
        return AFLambdaS353S0000000_1.get$arr$(214);
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.extension.FeedConfigExt
    public final void LJIL(FeedRootModuleConfig feedConfig) {
        Intrinsics.checkNotNullParameter(feedConfig, "feedConfig");
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.extension.FeedConfigExt
    public final IFeedViewHolder createViewHolder(VideoViewHolderProducerParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        params.getClass();
        Intrinsics.checkNotNullParameter(this, "<set-?>");
        params.LJIIL = this;
        MusicViewHolder musicViewHolderLJIIJ = C1349370l6q.LIZ().LJIIJ(params);
        Intrinsics.checkNotNullExpressionValue(musicViewHolderLJIIJ, "createIMGreetCardViewHolder(...)");
        return musicViewHolderLJIIJ;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.extension.FeedConfigExt
    public final boolean LJII(TypeParams typeParams, Aweme aweme) {
        IIMService iIMService;
        IExternalExperimentService experimentService;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(typeParams, "typeParams");
        if (aweme.getAwemeType() == 6099 && (iIMService = IMProxy.get()) != null && (experimentService = iIMService.getExperimentService()) != null && experimentService.LIZ()) {
            return true;
        }
        return false;
    }
}
