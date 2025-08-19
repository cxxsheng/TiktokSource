package com.ss.android.ugc.aweme.xtab.newtab.component.factory;

import X.AbstractC933230aHe;
import X.C932210aG0;
import X.C933010aHI;
import X.C933040aHL;
import X.InterfaceC931920aFX;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class LiveKMPGestureGuideComponentFactory implements ILiveTabFeedChannelComponentFactory {
    public static LiveKMPGestureGuideComponentFactory LIZJ() {
        return new LiveKMPGestureGuideComponentFactory();
    }

    @Override // com.ss.android.ugc.aweme.xtab.newtab.component.factory.ILiveTabFeedChannelComponentFactory
    public final int priority() {
        return 1;
    }

    @Override // com.ss.android.ugc.aweme.xtab.newtab.component.factory.ILiveTabFeedChannelComponentFactory
    public final boolean LIZ() {
        return !C932210aG0.LJFF();
    }

    @Override // com.ss.android.ugc.aweme.xtab.newtab.component.factory.ILiveTabFeedChannelComponentFactory
    public final LiveTabFeedChannelComponentScope[] scope() {
        return C933010aHI.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.xtab.newtab.component.factory.ILiveTabFeedChannelComponentFactory
    public final AbstractC933230aHe LIZIZ(InterfaceC931920aFX liveTabChannelContext) {
        Intrinsics.checkNotNullParameter(liveTabChannelContext, "liveTabChannelContext");
        return new C933040aHL(liveTabChannelContext);
    }
}
