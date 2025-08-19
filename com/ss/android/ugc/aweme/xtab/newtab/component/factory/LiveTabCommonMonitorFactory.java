package com.ss.android.ugc.aweme.xtab.newtab.component.factory;

import X.AbstractC933230aHe;
import X.C933010aHI;
import X.InterfaceC931920aFX;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.xtab.newtab.experiments.LiveTabPerformanceOptSetting;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes16.dex */
public final class LiveTabCommonMonitorFactory implements ILiveTabFeedChannelComponentFactory {
    public static LiveTabCommonMonitorFactory LIZJ() {
        return new LiveTabCommonMonitorFactory();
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
        return !LiveTabPerformanceOptSetting.LIZ(256);
    }

    @Override // com.ss.android.ugc.aweme.xtab.newtab.component.factory.ILiveTabFeedChannelComponentFactory
    public final AbstractC933230aHe LIZIZ(final InterfaceC931920aFX liveTabChannelContext) {
        Intrinsics.checkNotNullParameter(liveTabChannelContext, "liveTabChannelContext");
        return new AbstractC933230aHe(liveTabChannelContext) { // from class: X.0a9K
            public final String c;

            @Override // X.AbstractC933230aHe
            public final void onDestroy() {
                EventBusWrapper.unregister(this);
            }

            @Override // X.AbstractC933230aHe
            public final void onStart() {
                EventBusWrapper.register(this);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(liveTabChannelContext);
                Intrinsics.checkNotNullParameter(liveTabChannelContext, "liveTabChannelContext");
                this.c = "LiveTabCommonMonitorComponent";
            }

            @Subscribe
            public final void onLivePreviewPlayEvent(C928050a9I event) {
                Intrinsics.checkNotNullParameter(event, "event");
                if (event.LIZIZ == 0 && C932210aG0.LIZLLL()) {
                    C932530aGW.LJ(this.c, "onLivePreviewPlayEvent");
                    C933550aIA.LIZ.getClass();
                    C933550aIA.LIZ();
                }
            }
        };
    }
}
