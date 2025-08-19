package com.ss.android.ugc.aweme.c2page.impl.newarchitecture.component.performance;

import X.AbstractC20207713vM;
import X.C1B8J;
import X.C20207613vL;
import Y.AContinuationS690S0100000_46;
import Y.AObjectS182S0100000_46;
import Y.ASListenerS32S0100000_46;
import android.os.Bundle;
import android.view.View;
import bolts.Task;
import com.ss.android.ugc.aweme.c2page.common.flow.C2FeedAbsFlow;
import com.ss.android.ugc.aweme.o.c2feed.core.C2Feed;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class VideoPreloadComponentV2 extends C1B8J {
    public final Lazy b = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 246));
    public final Lazy c = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 245));
    public final AObjectS182S0100000_46 d = new AObjectS182S0100000_46(this, 22);
    public final ASListenerS32S0100000_46 e = new ASListenerS32S0100000_46(this, 4);

    public final C2Feed LJJIIJZLJL() {
        return (C2Feed) this.c.getValue();
    }

    @Override // X.C1B8J
    public final void onDestroy() {
        ((C2FeedAbsFlow) this.b.getValue()).H.removeObserver(this.d);
        C2Feed c2FeedLJJIIJZLJL = LJJIIJZLJL();
        if (c2FeedLJJIIJZLJL != null) {
            c2FeedLJJIIJZLJL.LJJ(this.e);
        }
    }

    public final void LJJIIZI() {
        long jLJII;
        AbstractC20207713vM abstractC20207713vMLJIIJ;
        C20207613vL c20207613vL;
        C2Feed c2FeedLJJIIJZLJL = LJJIIJZLJL();
        if (c2FeedLJJIIJZLJL != null && (abstractC20207713vMLJIIJ = c2FeedLJJIIJZLJL.LJIIJ()) != null && (c20207613vL = abstractC20207713vMLJIIJ.LIZIZ) != null) {
            jLJII = c20207613vL.LJII();
        } else {
            jLJII = 100;
        }
        Task.delay(jLJII).continueWith(new AContinuationS690S0100000_46(this, 1));
    }

    @Override // X.C1B8J
    public final void LJJIII(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        ((C2FeedAbsFlow) this.b.getValue()).H.observe(LJIILIIL().getFragment().getViewLifecycleOwner(), this.d);
        C2Feed c2FeedLJJIIJZLJL = LJJIIJZLJL();
        if (c2FeedLJJIIJZLJL != null) {
            c2FeedLJJIIJZLJL.LIZIZ(this.e);
        }
    }
}
