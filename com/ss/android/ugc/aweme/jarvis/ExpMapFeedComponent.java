package com.ss.android.ugc.aweme.jarvis;

import X.C1261510ip8;
import X.C1261570ipE;
import X.C1282220jMX;
import X.C440490H8y;
import X.InterfaceC1659530tB6;
import Y.ARunnableS11S0200100_27;
import android.os.Bundle;
import android.view.View;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import java.lang.ref.WeakReference;

/* loaded from: classes21.dex */
public class ExpMapFeedComponent extends AbsFeedComponent {
    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "ExpMapFeedComponent";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onViewCreated(View view, Bundle bundle) {
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedComponent
    public final void YE() {
        Aweme currentAweme = getCurrentAweme();
        if (currentAweme != null && C1261570ipE.LIZIZ() && C1261510ip8.LIZ) {
            C1261570ipE.LJ(C1282220jMX.LJJIJIIJIL, System.currentTimeMillis(), currentAweme.getAid(), null);
        }
    }

    public ExpMapFeedComponent(InterfaceC1659530tB6 interfaceC1659530tB6) {
        super(interfaceC1659530tB6);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onPageSelected(int i) {
        super.onPageSelected(i);
        Aweme currentAweme = getCurrentAweme();
        if (currentAweme != null && C1261570ipE.LIZIZ() && C1261510ip8.LJFF) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            C440490H8y.LIZJ().post(new ARunnableS11S0200100_27(this, new WeakReference(currentAweme), jCurrentTimeMillis, 2));
        }
    }
}
