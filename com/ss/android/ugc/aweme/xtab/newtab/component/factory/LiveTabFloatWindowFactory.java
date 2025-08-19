package com.ss.android.ugc.aweme.xtab.newtab.component.factory;

import X.AbstractC933230aHe;
import X.C919340ZvF;
import X.C933010aHI;
import X.InterfaceC931920aFX;
import com.ss.android.ugc.aweme.live.experiment.LiveInnerFeedMoreLeftEntranceExperiment;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class LiveTabFloatWindowFactory implements ILiveTabFeedChannelComponentFactory {
    public static LiveTabFloatWindowFactory LIZJ() {
        return new LiveTabFloatWindowFactory();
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
    public final boolean LIZ() {
        return LiveInnerFeedMoreLeftEntranceExperiment.LIZ().LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.xtab.newtab.component.factory.ILiveTabFeedChannelComponentFactory
    public final AbstractC933230aHe LIZIZ(InterfaceC931920aFX liveTabChannelContext) {
        Intrinsics.checkNotNullParameter(liveTabChannelContext, "liveTabChannelContext");
        return new C919340ZvF(liveTabChannelContext);
    }
}
