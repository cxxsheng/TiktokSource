package com.ss.android.ugc.aweme.xtab.newtab.component.factory;

import X.AbstractC933230aHe;
import X.C933010aHI;
import X.InterfaceC931920aFX;
import com.ss.android.ugc.aweme.xtab.newtab.component.MainTitleBarShadowControlComponent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class MainTitleBarShadowControlFactory implements ILiveTabFeedChannelComponentFactory {
    public static MainTitleBarShadowControlFactory LIZJ() {
        return new MainTitleBarShadowControlFactory();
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
    public final AbstractC933230aHe LIZIZ(InterfaceC931920aFX liveTabChannelContext) {
        Intrinsics.checkNotNullParameter(liveTabChannelContext, "liveTabChannelContext");
        return new MainTitleBarShadowControlComponent(liveTabChannelContext);
    }
}
