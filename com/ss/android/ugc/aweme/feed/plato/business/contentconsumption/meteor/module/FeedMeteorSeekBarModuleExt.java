package com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.meteor.module;

import X.C787702vg;
import com.ss.android.ugc.aweme.feed.model.BaseFeedPageParams;
import com.ss.android.ugc.aweme.feed.quick.common.FeedRootModuleConfig;
import com.ss.android.ugc.aweme.feed.quick.uimodule.extension.FeedModuleExt;
import com.ss.android.ugc.aweme.feed.quick.uimodule.extension.PositionInViewHolder;
import com.ss.android.ugc.aweme.flux.exp.FluxExp;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class FeedMeteorSeekBarModuleExt implements FeedModuleExt {
    public static volatile FeedMeteorSeekBarModuleExt a;

    public static FeedMeteorSeekBarModuleExt LJJIIJ() {
        if (a == null) {
            synchronized (FeedMeteorSeekBarModuleExt.class) {
                if (a == null) {
                    a = new FeedMeteorSeekBarModuleExt();
                }
            }
        }
        return a;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.extension.FeedModuleExt
    public final PositionInViewHolder getPosition() {
        return PositionInViewHolder.BOTTOM_BAR_ABOVE;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.extension.IFeedExt
    public final String getId() {
        return C787702vg.LIZ(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.extension.FeedModuleExt
    public final QUIModule LJIIIIZZ(int i) {
        return new FeedMeteorSeekBarModule(i);
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.extension.FeedModuleExt
    public final boolean LJIIZILJ(int i, BaseFeedPageParams baseFeedPageParam, FeedRootModuleConfig feedRootModuleConfig) {
        Intrinsics.checkNotNullParameter(feedRootModuleConfig, "feedRootModuleConfig");
        Intrinsics.checkNotNullParameter(baseFeedPageParam, "baseFeedPageParam");
        return !FluxExp.LIZJ();
    }
}
