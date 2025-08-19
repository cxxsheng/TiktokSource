package com.bytedance.locallife.aweme.groupon.bizmodule.multitab.component.guesslike;

import X.AbstractC982660bZN;
import X.C982670bZO;
import X.C983210baG;
import X.InterfaceC984800bcp;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.locallife.aweme.groupon.bizmodule.multitab.component.guesslike.root.IGuessLikeFeedComponentFactory;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class GuessLikeFeedScrollMonitorComponentFactory implements IGuessLikeFeedComponentFactory {
    public static GuessLikeFeedScrollMonitorComponentFactory LIZJ() {
        return new GuessLikeFeedScrollMonitorComponentFactory();
    }

    @Override // com.bytedance.locallife.aweme.groupon.bizmodule.multitab.component.guesslike.root.IGuessLikeFeedComponentFactory
    public final String getId() {
        return "GrouponFeedScrollMonitorComponent";
    }

    @Override // com.bytedance.locallife.aweme.groupon.bizmodule.multitab.component.guesslike.root.IGuessLikeFeedComponentFactory
    public final int priority() {
        return C983210baG.LIZ();
    }

    @Override // com.bytedance.locallife.aweme.groupon.bizmodule.multitab.component.guesslike.root.IGuessLikeFeedComponentFactory
    public final void LIZ(C982670bZO feedContext) {
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
    }

    @Override // com.bytedance.locallife.aweme.groupon.bizmodule.multitab.component.guesslike.root.IGuessLikeFeedComponentFactory
    public final InterfaceC984800bcp LIZIZ(final C982670bZO feedContext) {
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        return new AbstractC982660bZN(feedContext) { // from class: X.0bXs
            public C981720bXr h;

            @Override // X.AbstractC982660bZN, X.InterfaceC984800bcp
            public final void onDestroy() {
                C981720bXr c981720bXr = this.h;
                if (c981720bXr != null) {
                    c981720bXr.LIZ.LJIILLIIL(c981720bXr);
                }
            }

            @Override // X.AbstractC982660bZN, X.InterfaceC984800bcp
            public final void LJJJJLL() {
                C981720bXr c981720bXr;
                MutableLiveData mutableLiveData;
                InterfaceC982810bZc interfaceC982810bZc = this.a.LJIIL;
                if (interfaceC982810bZc != null) {
                    c981720bXr = new C981720bXr(interfaceC982810bZc, this.d);
                } else {
                    c981720bXr = null;
                }
                this.h = c981720bXr;
                if (c981720bXr != null) {
                    c981720bXr.LIZ.LIZLLL(c981720bXr);
                    C980760bWJ c980760bWJ = (C980760bWJ) c981720bXr.LIZIZ.LIZJ(C980760bWJ.class);
                    if (c980760bWJ != null && (mutableLiveData = c980760bWJ.g) != null) {
                        mutableLiveData.observe(c981720bXr.LIZIZ.getLifecycleOwner(), c981720bXr.LJII);
                    }
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(feedContext);
                Intrinsics.checkNotNullParameter(feedContext, "feedContext");
            }

            @Override // X.AbstractC982660bZN, X.InterfaceC984800bcp
            public final void LJJIJLIJ(boolean z) {
                C981740bXt c981740bXt;
                C981720bXr c981720bXr = this.h;
                if (c981720bXr != null && (c981740bXt = c981720bXr.LIZLLL) != null) {
                    c981740bXt.LIZJ = 0;
                }
            }
        };
    }
}
