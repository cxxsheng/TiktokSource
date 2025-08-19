package com.ss.android.ugc.aweme.power.frame;

import X.C1690660tzJ;
import X.C20038213Lt;
import X.InterfaceC1659530tB6;
import Y.ARunnableS376S0100000_40;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;

/* loaded from: classes36.dex */
public class PowerFeedComponent extends AbsFeedComponent {
    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "PowerFeedComponent";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onStart() {
        PowerFeedManager.LIZJ().getClass();
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onStop() {
        PowerFeedManager.LIZJ().getClass();
    }

    public PowerFeedComponent(InterfaceC1659530tB6 interfaceC1659530tB6) {
        super(interfaceC1659530tB6);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void handlePauseP(C1690660tzJ c1690660tzJ) {
        PowerFeedManager powerFeedManagerLIZJ = PowerFeedManager.LIZJ();
        if (powerFeedManagerLIZJ.f == this) {
            powerFeedManagerLIZJ.f = null;
            if (powerFeedManagerLIZJ.b || powerFeedManagerLIZJ.e) {
                powerFeedManagerLIZJ.g = 4;
                C20038213Lt.LIZ().LIZIZ(0L, powerFeedManagerLIZJ.f11776t);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void handleResumeP(C1690660tzJ c1690660tzJ) {
        PowerFeedManager powerFeedManagerLIZJ = PowerFeedManager.LIZJ();
        if (powerFeedManagerLIZJ.f != this) {
            powerFeedManagerLIZJ.f = this;
            if (powerFeedManagerLIZJ.b || powerFeedManagerLIZJ.c || powerFeedManagerLIZJ.e) {
                C20038213Lt.LIZ().LIZIZ(0L, new ARunnableS376S0100000_40(powerFeedManagerLIZJ, 18));
            }
            if (powerFeedManagerLIZJ.b || powerFeedManagerLIZJ.e) {
                powerFeedManagerLIZJ.g = 3;
                C20038213Lt.LIZ().LIZIZ(0L, powerFeedManagerLIZJ.f11776t);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onPageScrollStateChanged(int i) {
        PowerFeedManager powerFeedManagerLIZJ = PowerFeedManager.LIZJ();
        if (this == powerFeedManagerLIZJ.f) {
            if ((powerFeedManagerLIZJ.b || powerFeedManagerLIZJ.e) && powerFeedManagerLIZJ.g != i) {
                powerFeedManagerLIZJ.g = i;
                C20038213Lt.LIZ().LIZIZ(0L, powerFeedManagerLIZJ.f11776t);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onPageSelected(int i) {
        PowerFeedManager powerFeedManagerLIZJ = PowerFeedManager.LIZJ();
        if (powerFeedManagerLIZJ.b || powerFeedManagerLIZJ.c || powerFeedManagerLIZJ.e) {
            C20038213Lt.LIZ().LIZIZ(0L, new ARunnableS376S0100000_40(powerFeedManagerLIZJ, 17));
        }
    }
}
