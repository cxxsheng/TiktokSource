package com.ss.android.ugc.aweme.feed.quick.uimodule;

import X.C787702vg;
import X.C816140VtB;
import com.ss.android.ugc.aweme.feed.model.BaseFeedPageParams;
import com.ss.android.ugc.aweme.feed.quick.common.FeedRootModuleConfig;
import com.ss.android.ugc.aweme.feed.quick.uimodule.extension.FeedModuleExt;
import com.ss.android.ugc.aweme.feed.quick.uimodule.extension.PositionInViewHolder;
import com.ss.android.ugc.aweme.flux.exp.FluxExp;
import com.ss.android.ugc.aweme.flux.register.FluxComponentId;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class FeedTimeModuleExt implements FeedModuleExt {
    public static volatile FeedTimeModuleExt a;

    public static FeedTimeModuleExt LJJIIJ() {
        if (a == null) {
            synchronized (FeedTimeModuleExt.class) {
                if (a == null) {
                    a = new FeedTimeModuleExt();
                }
            }
        }
        return a;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.extension.FeedModuleExt
    public final PositionInViewHolder getPosition() {
        return PositionInViewHolder.LEFT_BELOW_DESC;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.extension.IFeedExt
    public final String getId() {
        return C787702vg.LIZ(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.extension.FeedModuleExt
    public final QUIModule LJIIIIZZ(int i) {
        return new FeedBellowDescTimeModule();
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.extension.FeedModuleExt
    public final boolean LJIIZILJ(int i, BaseFeedPageParams baseFeedPageParam, FeedRootModuleConfig feedRootModuleConfig) {
        Intrinsics.checkNotNullParameter(feedRootModuleConfig, "feedRootModuleConfig");
        Intrinsics.checkNotNullParameter(baseFeedPageParam, "baseFeedPageParam");
        if (FluxExp.LJ() || !C816140VtB.LIZ(FluxComponentId.BELLOW_DESC_TIME, feedRootModuleConfig)) {
            return false;
        }
        if (i != 1 && i != 3) {
            return false;
        }
        return true;
    }
}
