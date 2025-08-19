package com.ss.android.ugc.aweme.xtab.newtab.component.factory;

import X.AbstractC933230aHe;
import X.C933010aHI;
import X.InterfaceC931920aFX;
import android.app.Activity;
import com.ss.android.ugc.aweme.xtab.newtab.strategy.LiveTabRevisitLoadStrategyManager;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class LiveTabCommonComponentFactory implements ILiveTabFeedChannelComponentFactory {
    public static LiveTabCommonComponentFactory LIZJ() {
        return new LiveTabCommonComponentFactory();
    }

    @Override // com.ss.android.ugc.aweme.xtab.newtab.component.factory.ILiveTabFeedChannelComponentFactory
    public final boolean LIZ() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.xtab.newtab.component.factory.ILiveTabFeedChannelComponentFactory
    public final int priority() {
        return 1;
    }

    @Override // com.ss.android.ugc.aweme.xtab.newtab.component.factory.ILiveTabFeedChannelComponentFactory
    public final LiveTabFeedChannelComponentScope[] scope() {
        return C933010aHI.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.xtab.newtab.component.factory.ILiveTabFeedChannelComponentFactory
    public final AbstractC933230aHe LIZIZ(final InterfaceC931920aFX liveTabChannelContext) {
        Intrinsics.checkNotNullParameter(liveTabChannelContext, "liveTabChannelContext");
        return new AbstractC933230aHe(liveTabChannelContext) { // from class: X.0aBY
            @Override // X.AbstractC933230aHe
            public final void LJIIL() {
                LiveTabRevisitLoadStrategyManager liveTabRevisitLoadStrategyManager = LiveTabRevisitLoadStrategyManager.LIZ;
                LiveTabRevisitLoadStrategyManager.LJ.LIZLLL = null;
            }

            @Override // X.AbstractC933230aHe
            public final void LJIILIIL() {
                String str = C932210aG0.LIZ;
                LiveTabRevisitLoadStrategyManager.LJ.LIZJ = false;
                C932210aG0.LIZIZ = false;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(liveTabChannelContext);
                Intrinsics.checkNotNullParameter(liveTabChannelContext, "liveTabChannelContext");
            }

            @Override // X.AbstractC933230aHe
            public final void LJIIIZ(Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                String str = C932210aG0.LIZ;
                LiveTabRevisitLoadStrategyManager.LJ.LIZJ = true;
                C932210aG0.LIZIZ = true;
            }
        };
    }
}
