package com.ss.android.ugc.aweme.c2page.impl.trait.component.p019new;

import X.C03R9;
import X.C0ME3;
import X.C1B8J;
import X.C2205331BCu;
import X.C569080MDn;
import X.InterfaceC1231840i3H;
import android.os.Bundle;
import android.view.View;
import com.ss.android.ugc.aweme.c2page.impl.trait.collector.C2FeedTraitCollector;
import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.pack.timing.PacKTiming;
import com.xiaomi.camera.sdk.BuildConfig;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.Dispatchers;

/* loaded from: classes42.dex */
public final class FeedTraitComponent extends C1B8J implements InterfaceC1231840i3H {
    public final C2FeedTraitCollector b = new C2FeedTraitCollector();
    public final C03R9 c = new C03R9();

    @Override // X.InterfaceC1231840i3H
    public final void LJIIJ(Integer num) {
    }

    @Override // X.InterfaceC1231840i3H
    public final void handlePageResume(boolean z) {
    }

    @Override // X.InterfaceC1231840i3H
    public final void handlePageStop(boolean z) {
    }

    @Override // X.InterfaceC1231840i3H
    public final void LJIIIIZZ(Integer num) {
        C03R9 c03r9 = this.c;
        String tab = C569080MDn.LIZ(LJIILIIL());
        c03r9.getClass();
        Intrinsics.checkNotNullParameter(tab, "tab");
        PacKTiming.LIZJ(c03r9.LIZ);
    }

    @Override // X.C1B8J
    public final void LJJIII(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        C0ME3 c0me3LJIILIIL = LJIILIIL();
        c0me3LJIILIIL.WE0(Reflection.getOrCreateKotlinClass(C2205331BCu.class), c0me3LJIILIIL.getFragment(), Dispatchers.getMain().getImmediate(), new ALambdaS930S0100000_46(this, BuildConfig.VERSION_CODE));
    }
}
