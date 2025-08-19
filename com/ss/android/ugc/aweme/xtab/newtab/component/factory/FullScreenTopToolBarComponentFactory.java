package com.ss.android.ugc.aweme.xtab.newtab.component.factory;

import X.AbstractC933230aHe;
import X.C932160aFv;
import X.C932210aG0;
import X.C933010aHI;
import X.InterfaceC931920aFX;
import com.ss.android.ugc.aweme.xtab.newtab.experiments.LiveTabV2RevisitOperateFrequencySetting;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class FullScreenTopToolBarComponentFactory implements ILiveTabFeedChannelComponentFactory {
    public final boolean LIZ = LiveTabV2RevisitOperateFrequencySetting.LIZ().LIZ();

    public static FullScreenTopToolBarComponentFactory LIZJ() {
        return new FullScreenTopToolBarComponentFactory();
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
        if (this.LIZ && C932210aG0.LJFF()) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.xtab.newtab.component.factory.ILiveTabFeedChannelComponentFactory
    public final AbstractC933230aHe LIZIZ(InterfaceC931920aFX liveTabChannelContext) {
        Intrinsics.checkNotNullParameter(liveTabChannelContext, "liveTabChannelContext");
        return new C932160aFv(liveTabChannelContext);
    }
}
