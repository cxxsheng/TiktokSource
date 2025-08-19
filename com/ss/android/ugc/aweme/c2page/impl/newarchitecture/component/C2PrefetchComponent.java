package com.ss.android.ugc.aweme.c2page.impl.newarchitecture.component;

import X.C0ME3;
import X.C1B63;
import X.C1B8J;
import X.C1BBG;
import X.C704502iG;
import Y.ASListenerS32S0100000_46;
import android.os.Bundle;
import android.view.View;
import com.ss.android.ugc.aweme.c2feed.helper.C2PrefetchBeat;
import com.ss.android.ugc.aweme.exp.C2PrefetchStrategy;
import com.ss.android.ugc.aweme.o.focusplay.OScrollStateHelper;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* loaded from: classes42.dex */
public final class C2PrefetchComponent extends C1B8J {
    public Job b;

    @Override // X.C1B8J
    public final void LJJIII(View view, Bundle bundle) {
        C1B63 c1b63;
        OScrollStateHelper oScrollStateHelperLJIIJJI;
        Intrinsics.checkNotNullParameter(view, "view");
        ((C704502iG) C2PrefetchBeat.LIZ.getValue()).LIZJ();
        if (((Boolean) C2PrefetchStrategy.LIZJ.getValue()).booleanValue() || ((Boolean) C2PrefetchStrategy.LJ.getValue()).booleanValue()) {
            C0ME3 c0me3LJIILIIL = LJIILIIL();
            this.b = c0me3LJIILIIL.WE0(Reflection.getOrCreateKotlinClass(C1BBG.class), c0me3LJIILIIL.getFragment(), Dispatchers.getMain().getImmediate(), new ALambdaS930S0100000_46(this, 104));
        }
        if ((((Boolean) C2PrefetchStrategy.LIZLLL.getValue()).booleanValue() || ((Boolean) C2PrefetchStrategy.LJ.getValue()).booleanValue()) && (c1b63 = LJIILIIL().getViewContext().LIZ) != null && (oScrollStateHelperLJIIJJI = c1b63.LJIIJJI()) != null) {
            oScrollStateHelperLJIIJJI.LIZIZ(new ASListenerS32S0100000_46(this, 1));
        }
    }
}
