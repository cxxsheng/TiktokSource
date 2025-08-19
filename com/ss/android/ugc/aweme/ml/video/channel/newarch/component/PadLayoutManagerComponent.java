package com.ss.android.ugc.aweme.ml.video.channel.newarch.component;

import X.C0M82;
import X.C0ME3;
import X.C10JU;
import X.C1B8J;
import X.C2384211IEu;
import android.os.Bundle;
import android.view.View;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.ALambdaS924S0100000_40;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.Dispatchers;

/* loaded from: classes36.dex */
public final class PadLayoutManagerComponent extends C1B8J {
    public int b;

    @Override // X.C1B8J
    public final void LJIL() {
        C2384211IEu.LIZIZ.LJIIJJI();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [X.14IH] */
    @Override // X.C1B8J
    public final void LJJIII(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        C0ME3 c0me3LJIILIIL = LJIILIIL();
        c0me3LJIILIIL.WE0(Reflection.getOrCreateKotlinClass(C0M82.class), c0me3LJIILIIL.getFragment(), Dispatchers.getMain().getImmediate(), new ALambdaS924S0100000_40(this, 186));
        C2384211IEu.LIZIZ.LJIJJLI(new C10JU() { // from class: X.14IH
            @Override // X.C10JU
            public final boolean LIZ(int i) {
                if (this.LIZ.LJIILIIL().getDataContext().size() - 1 >= i) {
                    Aweme aweme = this.LIZ.LJIILIIL().getDataContext().get(i);
                    if ((aweme != null && Intrinsics.areEqual(aweme.getOtherParam("is_filter_skeleton"), Boolean.TRUE) && i == 0) || C1688430tvi.LIZIZ(aweme)) {
                        return true;
                    }
                } else if (i == 0) {
                    return true;
                }
                return false;
            }
        });
    }
}
