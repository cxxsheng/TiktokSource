package com.ss.android.ugc.aweme.c2page.impl.newarchitecture.component;

import X.C0MEN;
import X.C1B8G;
import X.C1B8J;
import X.C1BFW;
import X.C507810Jp2;
import X.InterfaceC1231840i3H;
import android.os.Bundle;
import android.view.View;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.config.C2FeedArguments;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class AutoRefreshComponent extends C1B8J implements InterfaceC1231840i3H {
    public Boolean d;
    public final Lazy b = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 79));
    public final Lazy c = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS844S0100000_13(this, 78));
    public int e = -1;

    @Override // X.InterfaceC1231840i3H
    public final void LJIIIIZZ(Integer num) {
    }

    @Override // X.InterfaceC1231840i3H
    public final void handlePageResume(boolean z) {
    }

    @Override // X.InterfaceC1231840i3H
    public final void handlePageStop(boolean z) {
    }

    @Override // X.InterfaceC1231840i3H
    public final void LJIIJ(Integer num) {
        int iIntValue;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = -1;
        }
        this.e = iIntValue;
    }

    @Override // X.C1B8J
    public final void LJIILJJIL(C2FeedArguments arguments) {
        Intrinsics.checkNotNullParameter(arguments, "arguments");
        C1B8G c1b8g = arguments.LIZ.LIZIZ.LJIIIZ;
        if (c1b8g != null) {
            String scene = LJIILIIL().getScene().getValue();
            Intrinsics.checkNotNullParameter(scene, "scene");
            C1BFW.LIZIZ.put(scene, c1b8g);
        }
    }

    @Override // X.C1B8J
    public final void LJJIII(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        ((C0MEN) this.b.getValue()).c.observe(LJIILIIL().getFragment(), new C507810Jp2(new ALambdaS897S0100000_13(this, 77)));
        LJIILIIL().y31().LJIIIIZZ(new ALambdaS897S0100000_13(this, 78));
    }
}
